import model.Employee;
import model.Gift;
import repository.EmployeeRepository;
import repository.GenericRepository;
import repository.GiftRepository;
import util.HibernateUtil;

import java.util.List;

public class Main {

    public static void main(String[] args) {
//        HibernateUtil.getSessionFactory();  //pasikurem employee repository
        EmployeeRepository repository = new EmployeeRepository();

        Employee john = new Employee("John Snow", "john@snow.wf", 24);
        Employee peter = new Employee("Peter Parker", "peter@parker.wf", 34);
        Employee will = new Employee("Will Smith", "will@smith.wf", 29);

        //List<Employee> employees = List.of(john, peter, will);
        //employees.forEach(repository::save);
//        List.of(john, peter, will).forEach(repository::save);

        Employee foundEmployee = repository.findById(2L);
        System.out.println(foundEmployee);

        System.out.println();
        List<Employee> allEmployees = repository.findAll();
        System.out.println(allEmployees);

        Gift triusikai = new Gift("Triusikai Spiderman", 10.5);
        Gift pirstines = new Gift("Odines pirstines", 20.99);

        GenericRepository genericRepository = new GenericRepository();

        genericRepository.save(triusikai);
        genericRepository.save(pirstines);

        genericRepository.save(john);
        genericRepository.save(peter);

        System.out.println(genericRepository.findById(2L, Gift.class));
        System.out.println(genericRepository.findById(2L, Employee.class));




    }
}
