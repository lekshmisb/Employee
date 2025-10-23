package MachineTest.example.MT.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import MachineTest.example.MT.Entity.Employee;

public interface EmpRepository extends JpaRepository<Employee, Long> {

}
