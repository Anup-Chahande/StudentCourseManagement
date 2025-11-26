package com.app.student_entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long id;
	String coursename;
	String date;
	String coursehead;
	
	@OneToMany(mappedBy = "courseid")
	List<Students> lst;

	public Course() {
		super();
	}

	public Course(long id, String coursename, String date, String coursehead) {
		super();
		this.id = id;
		this.coursename = coursename;
		this.date = date;
		this.coursehead = coursehead;
	}

	@Override
	public String toString() {
		return "Course [id=" + id + ", coursename=" + coursename + ", date=" + date + ", coursehead=" + coursehead
				+ "]";
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCoursename() {
		return coursename;
	}

	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getCoursehead() {
		return coursehead;
	}

	public void setCoursehead(String coursehead) {
		this.coursehead = coursehead;
	}

}
