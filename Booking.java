package com.cowork.bean;

import java.util.Date;

public class Booking {
	private int bookingID;
	private String memberID;
	private String deskCode;
	private Date bookingdate;
	private String startTime;
	private String endTime;
	private String status;
	public int getBookingID() {
		return bookingID;
	}
	public void setBookingID(int bookingID) {
		this.bookingID = bookingID;
	}
	public String getMemberID() {
		return memberID;
	}
	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}
	public String getDeskCode() {
		return deskCode;
	}
	public void setDeskCode(String deskCode) {
		this.deskCode = deskCode;
	}
	public Date getBookingdate() {
		return bookingdate;
	}
	public void setBookingdate(Date bookingdate) {
		this.bookingdate = bookingdate;
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Booking [bookingID=" + bookingID + ", memberID=" + memberID + ", deskCode=" + deskCode
				+ ", bookingdate=" + bookingdate + ", startTime=" + startTime + ", endTime=" + endTime + ", status="
				+ status + "]";
	}
	public Booking(int bookingID, String memberID, String deskCode,Date bookingDate2, String startTime, String endTime,
			String status) {
		super();
		this.bookingID = bookingID;
		this.memberID = memberID;
		this.deskCode = deskCode;
		this.bookingdate =bookingDate2;
		this.startTime = startTime;
		this.endTime = endTime;
		this.status = status;
	}
	public Booking() {
	}
	
	

}
