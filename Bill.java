package com.cowork.bean;

import java.util.Date; 

public class Bill {
	private int billID;
	private String memberID;
	private Date billPeriodFrom;
	private Date billPeriodTo;
	private double totalHours;
	private double amount;
	private String status;
	
	public Bill() {
	}
	public Bill(int billID, String memberID,Date periodFrom, Date periodTo, double totalHours, double amount,
			String status) {
		super();
		this.billID = billID;
		this.memberID = memberID;
		this.billPeriodFrom = periodFrom;
		this.billPeriodTo = periodTo;
		this.totalHours = totalHours;
		this.amount = amount;
		this.status = status;
	}
	@Override
	public String toString() {
		return "Bill [billID=" + billID + ", memberID=" + memberID + ", billPeriodFrom=" + billPeriodFrom
				+ ", billPeriodTo=" + billPeriodTo + ", totalHours=" + totalHours + ", amount=" + amount + ", status="
				+ status + "]";
	}
	public int getBillID() {
		return billID;
	}
	public void setBillID(int billID) {
		this.billID = billID;
	}
	public String getMemberID() {
		return memberID;
	}
	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}
	public Date getBillPeriodFrom() {
		return billPeriodFrom;
	}
	public void setBillPeriodFrom(Date billPeriodFrom) {
		this.billPeriodFrom = billPeriodFrom;
	}
	public Date getBillPeriodTo() {
		return billPeriodTo;
	}
	public void setBillPeriodTo(Date billPeriodTo) {
		this.billPeriodTo = billPeriodTo;
	}
	public double getTotalHours() {
		return totalHours;
	}
	public void setTotalHours(double totalHours) {
		this.totalHours = totalHours;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
}
