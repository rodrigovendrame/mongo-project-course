package com.cursorodrigo.workshopmongo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cursorodrigo.workshopmongo.domain.User;
import com.cursorodrigo.workshopmongo.dto.UserDTO;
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
	
	public User insert(User obj) {
		return repo.insert(obj);
	}
	
	public void delete(String id) {
		findById(id);
		repo.deleteById(id);
	}
	
	public User update(User obj) {
	    User newObj = repo.findById(obj.getId()).get();
	    updateData(newObj, obj);
	    return repo.save(newObj);
	}

	private void updateData(User newObj, User obj) {
	    newObj.setName(obj.getName());
	    newObj.setEmail(obj.getEmail());
	}

	public User fromDTO(UserDTO objDto) {
		return new User(objDto.getId(), objDto.getName(), objDto.getEmail());
	}
}
