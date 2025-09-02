package test.multiple_datasources.repository.datasource2;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import test.multiple_datasources.entity.datasource2.Employee2;

@Repository("employee2Repository")
public interface Employee2Repository extends JpaRepository<Employee2,Long>{}
