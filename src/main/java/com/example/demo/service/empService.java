package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.empEntity;
import com.example.demo.repository.empRepository;

@Service
public class empService {
	@Autowired
	private empRepository repo;
		
		public List<empEntity> getallemp() {
			return repo.findAll();
		}

		
		public void saveuser(empEntity u) {
			 repo.save(u);

		}

		
		public void deleteuser(long id) {
			repo.deleteById(id);
		}

		public empEntity getbyid(long id) {
			return repo.findById(id).orElse(null);
			
		}

}
