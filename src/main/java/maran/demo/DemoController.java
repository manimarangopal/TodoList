package maran.demo;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/api")
public class DemoController {

    @Autowired
    private DemoService service;

    
    //CREATE TODO
    @PostMapping("/todos")
    public String toCreateTodo(@RequestBody Todo todo) {
        service.toCreateTodo(todo);
        return "Todo saved successfully!";
    }
    //SHOW TODO
    @GetMapping("/todos")
    public List<Todo> toShow() {
    	return service.toShow();
    }
    //UPDATE TODO
    @PostMapping("/update/{id}")
    public String toUpdate(@PathVariable int id, @RequestBody Todo todo) {
    	service.toUpdate(todo, id);
    	return "Todo updated successfully";
    }
    //DELETE TODO
    @DeleteMapping("/delete/{id}")
    public String toDelete(@PathVariable int id) {
    	service.toDelete(id);
    	return "Todo deleted successfully";
    }
    //TOGGLE TODO
    @PostMapping("/toggle/{id}")
    public String toToggle(@PathVariable Integer id) {
    	service.toToggle(id);
    	return "Todo toggled successfully";
    }
    
 

}

