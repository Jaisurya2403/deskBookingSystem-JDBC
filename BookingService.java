package com.cowork.service;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

import com.cowork.bean.Bill;
import com.cowork.bean.Booking;
import com.cowork.bean.Member;
import com.cowork.dao.BillDAO;
import com.cowork.dao.BookingDAO;
import com.cowork.dao.MemberDAO;
import com.cowork.util.ValidationException;

public class BookingService {
	MemberDAO m=new MemberDAO();
	BookingDAO b=new BookingDAO();
	BillDAO bb=new BillDAO();
	public Member viewMemberDetails(String memberID){
		Member out=null;
		if(memberID!=null){
			out=m.findMember(memberID);
		}
		return out;
	}
public List<Member> viewAllMembers(){
	return m.viewAllMembers();	
}
public boolean addNewMember(Member member)throws ValidationException{
	boolean res=false;
	if(member.getFullName()!=null && member.getEmail()!=null && member.getMobile()!=null){
		String email=member.getEmail();
		Member g=m.findMember(member.getMember_id());
		if((email.contains("@")&& (email.indexOf('@')==email.lastIndexOf('@'))
	            && email.substring(email.indexOf('@') + 1).contains(".")) && (g==null) ){
			member.setOutstandingBalance(0);
			res=m.insertMember(member);
		}
		else{
			throw new ValidationException();
		}
	}
	else{
		throw new ValidationException();
	}	
	return res;	
}
public boolean updateOutstandingBalance(String memberID,double newBalance){
	Member g=m.findMember(memberID);
	boolean res=false;
	if(g!=null){
		res=m.updateOutstandingBalance(memberID, newBalance);
	}
	return res;
}
public boolean removeMember(String memberID){
	Member g=m.findMember(memberID);
	boolean res=false;
	if(g!=null){
		res=m.deleteMember(memberID);
	}
	return res;
}

public boolean createBooking(String memberID,String deskCode,Date bookingDate,String startTime,String endTime) throws ValidationException{
	if(memberID==null || deskCode==null){
		throw new ValidationException();
	}
	if(startTime.compareTo(endTime)>0){
		throw new ValidationException();
	}
	Date today=new Date();
	long sec=Math.abs(today.getTime()-bookingDate.getTime());
	double days=sec/(1000.0*60*60*24);
	if(days>5){
		throw new ValidationException();
	}
	Member g=m.findMember(memberID);
	if(g==null){
		return false;
	}
	List<Booking> list=b.findBookingsForDeskAndDate(deskCode,new java.sql.Date(bookingDate.getTime()));
	if(list!=null){
		for(Booking i:list){
			if(i.getStatus().equals("BOOKED")){
				throw new ValidationException();
			}
		}
	}
	int id=b.generateBookingID();
	Booking booking=new Booking(id,memberID,deskCode,bookingDate,startTime,endTime,"BOOKED");
	boolean res=b.recordBooking(booking);
	return res;
	
}
public boolean cancelBooking(int bookingID) throws ValidationException {
	if(bookingID<1) {
		throw new ValidationException();
	}
     Booking booking=b.findBookingsByID(bookingID);
	if(booking==null) {
		return false;
	}
	if(booking.getStatus().equals("CANCELLED") || booking.getStatus().equals("COMPLETED")) {
		return false;
	}
	boolean res=b.updateBookingStatus(bookingID,"CANCELLED");
	return res;
}
public boolean generateUsageBill(String memberID,Date periodFrom,Date periodTo) throws ValidationException {
	if(memberID==null) {
		throw new ValidationException();
	}
	long millisecond=(periodFrom.getTime()-periodTo.getTime());
	if(millisecond>0) {
		throw new ValidationException();
	}
	Member member=m.findMember(memberID);
	if(member==null) {
		return false;
	}
	double totalHours=0;
	List<Booking> bookings=b.findBookingsByMember(memberID);
	for(Booking booking:bookings) {
		if(booking.getStatus().equals("COMPLETED") && !booking.getBookingdate().before(periodFrom) && !booking.getBookingdate().after(periodTo)) {
			
			LocalTime start = LocalTime.parse(booking.getStartTime());
	        LocalTime end = LocalTime.parse(booking.getEndTime());

	        totalHours += Duration.between(start, end).toHours();
		}
	}
	double rate;
	if(member.getMembershipTire().equals("BASIC")) {
		rate=100;
	}
	else if(member.getMembershipTire().equals("PREMIUM")) {
	    rate = 50;
	}
	else {
	    rate = 75;
	}
	double amount=totalHours*rate;
	int billID=bb.generateBillID();
	Bill bill=new Bill(billID,memberID,periodFrom,periodTo,totalHours,amount,"PENDING");
	boolean res1=bb.recordBill(bill);
	member.setOutstandingBalance(member.getOutstandingBalance()+amount);
	boolean res2=m.updateOutstandingBalance(memberID,member.getOutstandingBalance());
	return res1 && res2;
	
}



}
