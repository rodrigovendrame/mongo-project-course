package com.cursorodrigo.workshopmongo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cursorodrigo.workshopmongo.domain.User;
import com.cursorodrigo.workshopmongo.repository.UserRepository;
import com.cursorodrigo.workshopmongo.services.exception.ObjectNotFoundException;

@Service
public class UserService {

	private final UserRepository repo;

	UserService(UserRepository repo) {
		this.repo = repo;
	}
	
	public List<User> findAll(){
		return repo.findAll();
	}
	public User findById(String id) {
	    User user = repo.findById(id).orElse(null);
	    if (user == null) {
	        throw new ObjectNotFoundException("Objeto não encontrado");
	    }
	    return user;
	}
}
