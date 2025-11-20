package maran.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service

public class DemoService {

	
	@Autowired
	DemoDAO dao;
	
	public void toCreateTodo(Todo todo) {
		dao.toCreateTodo(todo);
		
	}

	public List<Todo> toShow() {
		return dao.toShow();
	}

	public void toUpdate(Todo todo, int id) {
		 dao.toUpdate(todo, id);
		
	}

	public void toDelete(int id) {
		dao.toDelete(id);
		
	}

	public void toToggle(Integer id) {
		dao.toToggle(id);
		
		
	}

	
	
}
