package com.cwa.book_manage_java;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/books")
public class BookController {
	
	final BookRepository bookRepository;
	
	public BookController(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	
	@GetMapping()
	public ResponseEntity<List<Book>> getAllBook(){
		return new ResponseEntity<>(bookRepository.findAll(), HttpStatus.OK);
	}
	
	@PostMapping()
	public ResponseEntity<Book> addBook(@RequestBody Book book){
		Book newBook = bookRepository.save(book);
		return new ResponseEntity<>(newBook, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Book> getBookById(@PathVariable Long id){
		Optional<Book> book = bookRepository.findById(id);
		
		if(book.isPresent()) {
			return new ResponseEntity<>(book.get(), HttpStatus.OK);
		}
		
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book){
		Optional<Book> oldBook = bookRepository.findById(id);
		
		if(oldBook.isPresent()) {
			Book finalBook = oldBook.get();
			finalBook.setTitle(book.getTitle());
			finalBook.setAuthor(book.getAuthor());
			finalBook.setEditionYear(book.getEditionYear());
			
			Book bookUpdated = bookRepository.save(finalBook);
			
			return new ResponseEntity<>(bookUpdated, HttpStatus.OK);
		}
		
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Book> deleBook(@PathVariable Long id){
		Optional<Book> book = bookRepository.findById(id);
		
		if(book.isPresent()) {
			bookRepository.deleteById(id);
			return new ResponseEntity<>(HttpStatus.OK);
		}
		
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
}