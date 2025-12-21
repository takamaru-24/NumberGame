package com.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Todo;
import com.example.demo.form.TodoForm;
import com.example.demo.service.TodoService;

@Controller
public class TodoController {

	@Autowired
	private TodoService todoService;

	@GetMapping("/")
	public String getAllTodos(Model model) {
		List<Todo> todos = todoService.findAllTodos();

		model.addAttribute("todos", todos);

		return "todos";
	}

	@GetMapping("/create")
	public String showCreateTodoForm(Model model) {
		model.addAttribute("todoForm", new TodoForm());
		return "create-todo";
	}

	@PostMapping("/addTodo")
	public String submitForm(@Valid TodoForm todoForm, BindingResult result) {
		if (result.hasErrors()) {
			return "create-todo";//エラーがある場合、フォームに戻る
		}
		//フォームのデータを処理
		todoService.addTodo(todoForm.getTitle(), todoForm.getDescription(), todoForm.isStatus());
		return "redirect:/";//処理後のリダイレクト先

	}

	//指定されたIDを持つ、ToDoアイテムを編集するためのページを表示する
	@GetMapping("/todo/edit/{id}")
	public String showEditTodo(@PathVariable Long id, Model model) {
		Todo todo = todoService.getTodoItemById(id);
		model.addAttribute("todoForm", todo);
		return "edit-todo";
	}

	//ToDoアイテムの編集内容を保存する
	@PostMapping("/todo/edit/{id}")
	public String editTodo(@PathVariable("id") Long id, @ModelAttribute("todo") Todo todo) {
		todoService.editTodo(id, todo.getTitle(), todo.getDescription(), todo.getStatus());
		return "redirect:/";//更新後に一覧のページにリダイレクト	
	}

	//指定されたIDを持つToDoアイテムを削除する
	@GetMapping("/todo/delete/{id}")
	public String deleteTodoItem(@PathVariable("id") Long id) {
		todoService.deleteTodoItem(id);//データベースからToDoアイテムを削除
		return "redirect:/";//ToDoリストのページにリダイレクト
	}

}
