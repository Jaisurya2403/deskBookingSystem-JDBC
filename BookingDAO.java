package com.cowork.dao;
import java.util.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

import com.cowork.bean.Booking;
import com.cowork.util.DBUtil;

public class BookingDAO {
	Connection con=DBUtil.getDBConnection();
	public int generateBookingID() {
		int id=0;
		try {
			PreparedStatement ps=con.prepareStatement("select max(booking_id)from booking_tbl");
			ResultSet rs=ps.executeQuery();
			if(rs.next()){
				id=rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return id+1;
	}
	public boolean recordBooking(Booking booking){
		int n=0;
		try {
			PreparedStatement ps=con.prepareStatement("Insert into booking_tbl values(?,?,?,?,?,?,?)");
			ps.setInt(1,booking.getBookingID());
			ps.setString(2,booking.getMemberID());
			ps.setString(3,booking.getDeskCode());
			ps.setDate(4,new java.sql.Date(booking.getBookingdate().getTime()));
			ps.setString(5,booking.getStartTime());
			ps.setString(6,booking.getEndTime() );
			ps.setString(7,booking.getStatus());
			n=ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if(n==1){
			return true;
		}
		return false;
	}
	public List<Booking> findBookingsForDeskAndDate(String deskCode,Date bookingDate){
		List<Booking> list=new ArrayList<>();
		try {
			PreparedStatement ps=con.prepareStatement("select * from booking_tbl where desk_code=? and booking_date=?");
			ps.setString(1, deskCode);
			ps.setDate(2,bookingDate);
			ResultSet rs=ps.executeQuery();
			while(rs.next()){
			Booking b=new Booking(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDate(4),rs.getString(5),rs.getString(6),rs.getString(7));
			list.add(b);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
		
	}
	public boolean updateBookingStatus(int bookingID,String status){
		int n=0;
		try {
			con.setAutoCommit(false);
			PreparedStatement ps=con.prepareStatement("update booking_tbl set status=? where booking_id=?");
			ps.setString(1,status);
			ps.setInt(2,bookingID);
			n=ps.executeUpdate();
			con.commit();
		} catch (SQLException e) {
			try {
				con.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		if(n==1){
			return true;
		}
		return false;
	}
	public List<Booking> findBookingsByMember(String memberID){
		List<Booking> list =new ArrayList<>();
		try {
			PreparedStatement ps=con.prepareStatement("select * from booking_tbl where member_id=?");
			ps.setString(1,memberID);
			ResultSet rs=ps.executeQuery();
			while(rs.next()){
				Booking booking=new Booking(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDate(4),rs.getString(5),rs.getString(6),rs.getString(7));
				list.add(booking);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
		
	}
	public Booking findBookingsByID(int bookingID){
		Booking booking=null;
		try {
			PreparedStatement ps=con.prepareStatement("select * from booking_tbl where booking_id=?");
			ps.setInt(1,bookingID);
			ResultSet rs=ps.executeQuery();
			if(rs.next()){
				booking=new Booking(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDate(4),rs.getString(5),rs.getString(6),rs.getString(7));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return booking;
	}

}
