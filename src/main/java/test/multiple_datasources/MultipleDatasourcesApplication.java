package test.multiple_datasources;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import test.multiple_datasources.entity.datasource1.Employee1;
import test.multiple_datasources.entity.datasource2.Employee2;
import test.multiple_datasources.repository.datasource1.Employee1Repository;
import test.multiple_datasources.repository.datasource2.Employee2Repository;


@Configuration
@SpringBootApplication
public class MultipleDatasourcesApplication {

	public static void main(String[] args) {
		SpringApplication.run(MultipleDatasourcesApplication.class, args);
	}

	@Bean
	public CommandLineRunner dataLoader(Employee1Repository employee1Repository,
	Employee2Repository employee2Repository){
		return args -> {
			Employee1 employee1 = new Employee1("Employee1");
			Employee2 employee2 = new Employee2("Employee2");

			employee1Repository.save(employee1);
			employee2Repository.save(employee2);
		};
	}

}
