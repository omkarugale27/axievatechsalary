package com.axievatechsalary;

import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/salary")
public class Controller {

	@GetMapping("/emp-acc")
	public ResponseEntity<EmpAccDetl> getEmpAccountDetails() {
		EmpAccDetl detls = new EmpAccDetl(new Random().nextLong(80000), new Random().nextLong(800000),
				new Random().nextLong(1000));
		return new ResponseEntity<EmpAccDetl>(detls, HttpStatus.OK);
	}

}
