package com.app.student_service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.student_entity.Course;
import com.app.student_entity.Students;
import com.app.student_jparepositry.Courserepostry;

@Service
public class Courseservice {
	@Autowired
	Courserepostry cr;
	
	public void addcourse(Course course) {
		
	
		cr.save(course);
		
		
		
		
	}
	
	   public List<Course> getallcourse(){
			
	    	return cr.findAll();
	    	 
	    	 
	    	 
	    	 
	    	 
	    	 
	     }
	
	   
	   public Optional<Course> findbyid(Integer id) {
	    	 
	    	 
	    	 
	    	return cr.findById(id);
	     }
	     
	     
	     public void updatecourse(Course course){
				
	    	 cr.save(course);    	 
	    	 
	    	 	 
	     }
	     
	     public void deletecoursesbyid(Integer id){
				
	    	 
	    	 cr.deleteById(id);;    	 
	    	 
	    	 	 
	     }
	
	
	  
	
	
	
	
	
}
