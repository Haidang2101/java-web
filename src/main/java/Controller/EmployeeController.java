package Controller;

import model.Employee;
import org.springframework.stereotype.controller;
import org.springframework.ui.model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/Employee")
public class EmployeeController {

    @GetMapping
    public String listEmployees(Model model) {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(1, "Nguyễn Hải Đăng", "IT", 12000));
        employeeList.add(new Employee(2, "Trần Thị Lan Anh", "HR", 8500));
        employeeList.add(new Employee(3, "Lê Văn Luyện", "Marketing", 10500));


        model.addAttribute("employees", employeeList);
        return "employee-list";
    }
}


