package com.cowork.dao;

import java.util.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.cowork.bean.Member;
import com.cowork.util.DBUtil;

public class MemberDAO {
	Connection con=DBUtil.getDBConnection();
	public Member findMember(String memberID){
		try {
			PreparedStatement ps=con.prepareStatement("select * from member_tbl where member_id=?");
			ps.setString(1,memberID);
			ResultSet rs=ps.executeQuery();
			if(rs.next()){
				Member m=new Member(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getDouble(6));;
				return m;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;	
	}
	public List<Member> viewAllMembers(){
		List<Member> list=new ArrayList<>();
		PreparedStatement ps;
		try {
			ps = con.prepareStatement("select * from member_tbl");
			ResultSet rs=ps.executeQuery();
			while(rs.next()){
				Member m=new Member(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getDouble(6));
				list.add(m);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public boolean insertMember(Member member){
		int n=0;
		try {
			PreparedStatement ps=con.prepareStatement("insert into member_tbl values(?,?,?,?,?,?)");
			ps.setString(1,member.getMember_id());
			ps.setString(2, member.getFullName());
			ps.setString(3, member.getEmail());
			ps.setString(4, member.getMobile());
			ps.setString(5,member.getMembershipTire());
			ps.setDouble(6, member.getOutstandingBalance());
			n=ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(n==1){
			return true;
		}
		return false;
	}
	public boolean updateOutstandingBalance(String memberID,double newBalance){
		int n=0;
		try {
			con.setAutoCommit(false);
			PreparedStatement ps=con.prepareStatement("update member_tbl set outstanding_balance=? where member_id=?");
			ps.setDouble(1,newBalance);
			ps.setString(2,memberID);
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
	public boolean deleteMember(String memberID){
		int n=0;
		try {
			con.setAutoCommit(false);
			PreparedStatement ps=con.prepareStatement("delete from member_tbl where member_id=?");
			ps.setString(1,memberID);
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
	

}
