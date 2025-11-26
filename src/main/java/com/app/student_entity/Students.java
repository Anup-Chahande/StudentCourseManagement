package com.app.student_entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Students {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long id;
	String fullname;
	String email;
	String mobile;
	String dateofbirth;
	String gender;
	String selectcourse;
	String collage;
	String yearsemester;
	String address;
	String password;
	  
	
	@ManyToOne
	@JoinColumn(name="cid")
	 Course courseid;


	public Students() {
		super();
	}


	public Students(long id, String fullname, String email, String mobile, String dateofbirth, String gender,
			String selectcourse, String collage, String yearsemester, String address, String password,
			Course courseid) {
		super();
		this.id = id;
		this.fullname = fullname;
		this.email = email;
		this.mobile = mobile;
		this.dateofbirth = dateofbirth;
		this.gender = gender;
		this.selectcourse = selectcourse;
		this.collage = collage;
		this.yearsemester = yearsemester;
		this.address = address;
		this.password = password;
		this.courseid = courseid;
	}


	@Override
	public String toString() {
		return "Students [id=" + id + ", fullname=" + fullname + ", email=" + email + ", mobile=" + mobile
				+ ", dateofbirth=" + dateofbirth + ", gender=" + gender + ", selectcourse=" + selectcourse
				+ ", collage=" + collage + ", yearsemester=" + yearsemester + ", address=" + address + ", password="
				+ password + ", courseid=" + courseid + "]";
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getFullname() {
		return fullname;
	}


	public void setFullname(String fullname) {
		this.fullname = fullname;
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


	public String getDateofbirth() {
		return dateofbirth;
	}


	public void setDateofbirth(String dateofbirth) {
		this.dateofbirth = dateofbirth;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public String getSelectcourse() {
		return selectcourse;
	}


	public void setSelectcourse(String selectcourse) {
		this.selectcourse = selectcourse;
	}


	public String getCollage() {
		return collage;
	}


	public void setCollage(String collage) {
		this.collage = collage;
	}


	public String getYearsemester() {
		return yearsemester;
	}


	public void setYearsemester(String yearsemester) {
		this.yearsemester = yearsemester;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public Course getCourseid() {
		return courseid;
	}


	public void setCourseid(Course courseid) {
		this.courseid = courseid;
	}



	
	
	


	

	
	
}
	
	
	
	


