package com.cowork.bean;

public class Member {
	private String memberID;
	private String fullName;
	private String email;
	private String mobile;
	private String membershipTire;
	private double outstandingBalance;
	public String getMember_id() {
		return memberID;
	}
	public void setMember_id(String member_id) {
		this.memberID = member_id;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getMembershipTire() {
		return membershipTire;
	}
	public void setMembershipTire(String membershipTire) {
		this.membershipTire = membershipTire;
	}
	public double getOutstandingBalance() {
		return outstandingBalance;
	}
	public void setOutstandingBalance(double outstandingBalance) {
		this.outstandingBalance = outstandingBalance;
	}
	@Override
	public String toString() {
		return "Member [member_id=" + memberID + ", fullName=" + fullName + ", email=" + email + ", mobile=" + mobile
				+ ", membershipTire=" + membershipTire + ", outstandingBalance=" + outstandingBalance + "]";
	}
	public Member(String memberID, String fullName, String email, String mobile, String membershipTire,
			double outstandingBalance) {
		super();
		this.memberID = memberID;
		this.fullName = fullName;
		this.email = email;
		this.mobile = mobile;
		this.membershipTire = membershipTire;
		this.outstandingBalance = outstandingBalance;
	}
	

}
