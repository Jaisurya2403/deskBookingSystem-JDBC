package com.cowork.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.cowork.bean.Bill;
import com.cowork.util.DBUtil;

public class BillDAO {
	Connection con=DBUtil.getDBConnection();
	public int generateBillID() {
		int n = 0;
		try {
			PreparedStatement ps=con.prepareStatement("select max(bill_id) from bill_tbl");
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				n=rs.getInt(1);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n+1;
		
	}
	public boolean recordBill(Bill bill) {
		int n=0;
		try {
			PreparedStatement ps=con.prepareStatement("insert into bill_tbl values(?,?,?,?,?,?,?)");
			ps.setInt(1, bill.getBillID());
			ps.setString(2, bill.getMemberID());
			ps.setDate(3,new java.sql.Date(bill.getBillPeriodFrom().getTime()));
			ps.setDate(4,new java.sql.Date(bill.getBillPeriodTo().getTime()));
			ps.setDouble(5, bill.getTotalHours());
			ps.setDouble(6,bill.getAmount());
			ps.setString(7, bill.getStatus());
			n=ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if(n==1) {
			return true;
		}
		return false;
		
	}
	public boolean updateBillStatus(int billID,String status) {
		int n=0;
		try {
			con.setAutoCommit(false);
			PreparedStatement ps=con.prepareStatement("update bill_tbl set status=? where bill_id=?");
			ps.setString(1, status);
			ps.setInt(2, billID);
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
		if(n==1) {
			return true;
		}
		return false;
		
	}
	public List<Bill> findPendingBillsByMember(String memberID){
		List<Bill> list=new ArrayList<>();
		try {
			PreparedStatement ps=con.prepareStatement("select * from bill_tbl where member_id=? and status='PENDING'");
			ps.setString(1, memberID);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Bill b=new Bill(rs.getInt(1),rs.getString(2),rs.getDate(3),rs.getDate(4),rs.getDouble(5),rs.getDouble(6),rs.getString(7));
				list.add(b);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return  list;
		
	}

}
