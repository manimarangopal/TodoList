package maran.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class DemoDAO {

	@Autowired
	TodoRepository repo;
	
	public void toCreateTodo(Todo todo) {
		
		repo.save(todo);
	}

	public List<Todo> toShow() {
		return repo.findAll();
	}

	public void toUpdate(Todo todo, long id) {
	    Todo existing = repo.findById(id)
	                        .orElseThrow(() -> new RuntimeException("Todo not found with id " + id));

	    
	    existing.setTitle(todo.getTitle());
	    existing.setDescription(todo.getDescription());
	    existing.setCompleted(todo.isCompleted());

	    repo.save(existing);
	}
	
	public void toDelete(int id) {
		repo.deleteById((long) id);
	}

	public void toToggle(Integer id) {
		 Todo existing = repo.findById((long) id)
                 .orElseThrow(() -> new RuntimeException("Todo not found with id " + id));
		 if(existing.isCompleted()) {
			 existing.setCompleted(false);
		 }
		 else {
			 existing.setCompleted(true);
		 }
		
		 repo.save(existing);
		
	}

	
	

}
