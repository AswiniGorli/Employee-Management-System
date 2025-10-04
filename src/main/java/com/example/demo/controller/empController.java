package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.models.empEntity;
import com.example.demo.service.empService;

@Controller
@RequestMapping("/users")

public class empController {
		
		@Autowired
		private empService service;
		@GetMapping
		public String getalluser(Model m)
		{
			m.addAttribute("users", service.getallemp());
			return "employees";
		}
		@GetMapping("/adduser")
		public String adduser(Model m)
		{
			m.addAttribute("user",new empEntity());
			return "add-emp";
		}
		@PostMapping("/saveuser")
		public String saveuser(@ModelAttribute("user") empEntity u)
		{
			service.saveuser(u);
			return "redirect:/users";
		}
		@GetMapping("/deleteuser/{id}")
		public String deletebyid(@PathVariable("id") long id)
		{
			service.deleteuser(id);
			return "redirect:/users";
		}
		@PostMapping("/updateuser/{id}")
		public String updateuser(@ModelAttribute("user") empEntity u, @PathVariable("id") long id )
		{
			u.setId(id);
			service.saveuser(u);
			return "redirect:/users";
		}
		
		@GetMapping("/edituser/{id}")
		public String editform(@PathVariable("id") long id, Model m)
		{
			m.addAttribute("user",service.getbyid(id));
			return "edit";
		}
		
		
	}