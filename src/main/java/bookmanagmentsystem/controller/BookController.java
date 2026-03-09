package bookmanagmentsystem.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import bookmanagmentsystem.dao.BookDao;
import bookmanagmentsystem.dto.Book;



@Controller
public class BookController {

	@RequestMapping("/bookdetails")
	public ModelAndView getBookDetails() {
		
		BookDao bookdao = new BookDao();
		List<Book> list= bookdao.bookList();
		
		ModelAndView modelAndView=new ModelAndView("bookList.jsp");
		modelAndView.addObject("data",list);
		return modelAndView;
		
		
	}

	@RequestMapping("/savebook")
	@ResponseBody
	public ModelAndView addBook(@ModelAttribute Book book) {
		System.out.println(book);
		BookDao bookdao = new BookDao();
		 bookdao.addBook(book);
		List<Book> list =bookdao.bookList();
		ModelAndView modelAndView=new ModelAndView("bookList.jsp");
		modelAndView.addObject("data",list);
		return modelAndView;

	}

	@RequestMapping("/editbook")
	public ModelAndView editBook( @ModelAttribute Book book) {
		
		System.out.println(book);
		BookDao bookdao = new BookDao();
		bookdao.editBook(book);
		List<Book> list =bookdao.bookList();
		ModelAndView modelAndView=new ModelAndView("bookList.jsp");
		modelAndView.addObject("data",list);
		return modelAndView;
		
		
	}

	@RequestMapping("/deletebook")
	public ModelAndView deleteBook(@ModelAttribute Book b)
	{
		System.out.println(b);
		
		BookDao bookDao = new BookDao();
		
		bookDao.deleteBook(b.getId());
		
		List<Book> list = bookDao.bookList();
		
		ModelAndView modelAndView = new ModelAndView("bookList.jsp");
		modelAndView.addObject("data", list);
		
		return modelAndView;
	}
	


}
