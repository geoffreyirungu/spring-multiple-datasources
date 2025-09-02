package test.multiple_datasources.repository.datasource1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import test.multiple_datasources.entity.datasource1.Employee1;


@Repository("employee1Repository")
public interface Employee1Repository extends JpaRepository<Employee1,Long>{}
