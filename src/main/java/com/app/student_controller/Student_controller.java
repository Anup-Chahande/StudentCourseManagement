package com.app.student_controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.student_entity.Students;
import com.app.student_service.Courseservice;
import com.app.student_service.Student_service;

@Controller
public class Student_controller {

	@Autowired
      Student_service ss;	
	
	@Autowired
	Courseservice cs;
	
	
	@GetMapping("/viewform")
	public String viewform(Model model) {

	    model.addAttribute("students",ss.getallstudents());
	    model.addAttribute("courses",cs.getallcourse());
	    

		return "studentsform";

	}
	
	@PostMapping("/addstudents")
	public String saveOrUpdateStudent(
	        @RequestParam(value = "id", required = false) Integer id,
	        @RequestParam("fullname") String fullname,
	        @RequestParam("address") String address,
	        @RequestParam("email") String email,
	        @RequestParam("mobile") String mobile,
	        @RequestParam("collage") String collage,
	        @RequestParam("dateofbirth") String dateofbirth,
	        @RequestParam("gender") String gender,
	        @RequestParam("password") String password,
	        @RequestParam("selectcourse") String selectcourse,
	        @RequestParam("yearsemester") String yearsemester,      
	        @RequestParam(value = "cid", required = false) Integer cid)

	{

	    Students s;
	    boolean isUpdate = false;

	    if (id != null) {
	        s = ss.findbyid(id).orElse(new Students());
	        isUpdate = true;
	    } else {
	        s = new Students();
	    }

	    s.setFullname(fullname);
	    s.setAddress(address);
	    s.setEmail(email);
	    s.setMobile(mobile);
	    s.setCollage(collage);
	    s.setDateofbirth(dateofbirth);
	    s.setGender(gender);
	    s.setPassword(password);
	    s.setSelectcourse(selectcourse);
	    s.setYearsemester(yearsemester);
	    s.setCourseid(cs.findbyid(cid).orElse(null));
	    
	    if (isUpdate) {
	        ss.updatestudents(s);
	    } else {
	        ss.addstudents(s);
	    }

	    return "redirect:/viewstudent";
	}

	
	@GetMapping("/viewstudent")
    public String getallstudents(Model model){

    	List<Students> ls= ss.getallstudents();
    	
		model.addAttribute("studs", ls);
    	
    	return "viewstudent";
	
	
    }
	


	
	
	
	
	
	
	@GetMapping("/update/{id}")
	public String updatestudents(@PathVariable Integer id, Model model) {
		
	    Students s = ss.findbyid(id).orElse(new Students()); // get actual object
    	
		   model.addAttribute("upstuds", s);
		    model.addAttribute("courses", cs.getallcourse());
		
		
		
		
		return "studentsform" ;


	}
	
	@GetMapping("/delete/{id}")
	public String deletecoursesbyid(@PathVariable Integer id) {
		
		
		ss.deletestudentsbyid(id);
		
	    return "redirect:/viewstudent";
		
		
		
		
	}
	
	
	
	@GetMapping("/courseandstudents")
	public String viewstudentsandcourse(Model model) {
	
List<Students> ls= ss.getallstudents();
    	
		model.addAttribute("studs", ls);
		
		
		return "viewcourseandstudents";
		
		
		
		
		
	}
	
	
	
	
	
}
