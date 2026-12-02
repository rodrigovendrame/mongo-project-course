package com.cursorodrigo.workshopmongo.services;

import org.springframework.stereotype.Service;

import com.cursorodrigo.workshopmongo.domain.Post;
import com.cursorodrigo.workshopmongo.repository.PostRepository;
import com.cursorodrigo.workshopmongo.services.exception.ObjectNotFoundException;

@Service
public class PostService {

	private final PostRepository repo;

	PostService(PostRepository repo) {
		this.repo = repo;
	}

	public Post findById(String id) {
	    Post obj = repo.findById(id).orElse(null);
	    if (obj == null) {
	        throw new ObjectNotFoundException("Objeto não encontrado");
	    }
	    return obj;
	}
	
}
