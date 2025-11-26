package com.app.student_service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.student_entity.Students;
import com.app.student_jparepositry.Studentreposetry;

@Service
public class Student_service {
	
	@Autowired
	Studentreposetry sr;
	
	
	     public List<Students> getallstudents(){
			
	    	return sr.findAll();
	    	 
	    	 
	    	 
	    	 
	    	 
	    	 
	     }
	     
	     
	     public void addstudents(Students student){
				
		    	 sr.save(student);
		    	 
		    	 
		    	 	 
		     }
	     
	     public Optional<Students> findbyid(Integer id) {
	    	 
	    	 
	    	 
	    	return sr.findById(id);
	     }
	     
	     
	     public void updatestudents(Students student){
				
	    	 sr.save(student);    	 
	    	 
	    	 	 
	     }
	     
	     public void deletestudentsbyid(Integer id) {
				
	    	 
	    	 sr.deleteById(id);;    	 
	    	 
	    	 	 
	     }
     
	     
		
	
	
	
	
	
	

}
