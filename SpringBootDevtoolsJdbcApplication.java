package com.pavan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.pavan.repository.AccountRepository;

@SpringBootApplication
public class SpringBootDevtoolsJdbcApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SpringBootDevtoolsJdbcApplication.class, args);
	
		System.out.println("Bean count ->" + context.getBeanDefinitionCount());
		
		AccountRepository repo = context.getBean("accrepo", AccountRepository.class);
		
		repo.save(5, "sri", 44000);
	}

}
