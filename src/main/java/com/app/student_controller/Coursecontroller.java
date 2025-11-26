package com.app.student_controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.student_entity.Course;
import com.app.student_entity.Students;
import com.app.student_service.Courseservice;

@Controller
public class Coursecontroller {

	@Autowired
	Courseservice ss;

	@GetMapping("/viewcourseform")
	public String viewform() {
		return "courseform";
	}

	@PostMapping("/addcourse")
	public String addorupdatecourse(@RequestParam(value = "id", required = false) Integer id,
			@RequestParam("coursehead") String coursehead, @RequestParam("coursename") String coursename,
			@RequestParam("date") String date) {

		Course c;
		    boolean isUpdate = false;

		    if (id != null) {
		        c = ss.findbyid(id).orElse(new Course());
		        isUpdate = true;
		    } else {
		        c = new Course();
		    }
			   c.setCoursehead(coursehead);
		   c.setCoursename(coursename);
		   c.setDate(date);

		    
		    if (isUpdate) {
                 ss.updatecourse(c);
		    } else {
		        ss.addcourse(c);
		    }

		    return "redirect:/allcourse";
		}

	@GetMapping("/allcourse")
	public String getallcourse(Model model) {

		List<Course> ls = ss.getallcourse();
		model.addAttribute("course", ls);

		return "viewcourse";

	}
	
	@GetMapping("/updatec/{id}")
	public String fillupdateinbox(@PathVariable Integer id, Model model) {
		
		
		Course c = ss.findbyid(id).orElse(new Course()); // get actual object
    	
		   model.addAttribute("upcds", c);
		return "courseform";
		
		
	}
	
	@GetMapping("/deletecourse/{id}")
	public String deletecoursesbyid(@PathVariable Integer id) {
		
		ss.deletecoursesbyid(id);
		
	    return "redirect:/allcourse";
		
		
		
		
	}
	
	
	
	

		
		
	
	
	
	
	

}
