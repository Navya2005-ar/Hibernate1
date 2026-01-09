package com.project1.Hibernate1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user_table2")
public class User {
	@Id
	@Column(name="user_id")
	private Integer uid;
	@Column(name="user_name")
	private String uName;
	@Column(name="user_dept")
	private String uDept;
	@Column(name="user_salary")
	private Double uSalary;
	@Column(name="user_phoneno")
	private Long uPhno;
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(Integer uid, String uName, String uDept, Double uSalary, Long uPhno) {
		super();
		this.uid = uid;
		this.uName = uName;
		this.uDept = uDept;
		this.uSalary = uSalary;
		this.uPhno = uPhno;
	}
	public Integer getUid() {
		return uid;
	}
	public void setUid(Integer uid) {
		this.uid = uid;
	}
	public String getuName() {
		return uName;
	}
	public void setuName(String uName) {
		this.uName = uName;
	}
	public String getuDept() {
		return uDept;
	}
	public void setuDept(String uDept) {
		this.uDept = uDept;
	}
	public Double getuSalary() {
		return uSalary;
	}
	public void setuSalary(Double uSalary) {
		this.uSalary = uSalary;
	}
	public Long getuPhno() {
		return uPhno;
	}
	public void setuPhno(Long uPhno) {
		this.uPhno = uPhno;
	}
	@Override
	public String toString() {
		return "User [uid=" + uid + ", uName=" + uName + ", uDept=" + uDept + ", uSalary=" + uSalary + ", uPhno="
				+ uPhno + "]";
	}
	
	

}
