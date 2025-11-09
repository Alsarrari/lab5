package com.springbootstudent.systemstudent.Controller;

import com.springbootstudent.systemstudent.Api.ApiResponse;
import com.springbootstudent.systemstudent.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/Student")
public class StudentController {
    ArrayList<Student> students = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Student> getStudents() {
        return students;
    }

    @GetMapping("/get/{id}")
    public ApiResponse getId(@PathVariable int id) {
        return new ApiResponse("get id");
    }

    @PostMapping("/add")
    public ApiResponse getName(@RequestBody Student student) {
        students.add(student);
        return new ApiResponse("add Student");
    }

    @PutMapping("/update/{index}")
    public ApiResponse upDate(@PathVariable int index, @RequestBody Student student) {
        if (index < 0 && index >= students.size()) {
            students.set(index, student);
            return new ApiResponse("invalid student");
        }
        return new ApiResponse("update student");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteStudent(@PathVariable int index) {
        if (index < 0 && index >= students.size()) {
            students.remove(index);
            return new ApiResponse("invalid student");
        }
        return new ApiResponse("delete student");

    }

    @GetMapping("/honor/{id}")
    public ApiResponse getHonor(@PathVariable int id) {
        for (Student stu : students) {
            if (stu.getGPA()==id){
                String grade;

            if (stu.getGPA() >= 4.5) {
                grade=  "Honor";
            } else if (stu.getGPA() >= 3.5) {
                grade="Excellent";
            } else if (stu.getGPA() >= 3) {
                grade= "very good";
            } else if (stu.getGPA() >= 2.5) {
                grade="good";
            } else {
                grade="fail";
            }
return new ApiResponse(stu.getName()+grade);            }
        }
        return new ApiResponse(" students not found ");

    }

    @GetMapping("/average")
    public ArrayList<Student> getAverStudents(){
        double total = 0;
        for (Student stu  : students) {
            total += stu.getGPA();
        }
        double average=total / students.size();
        ArrayList<Student>result= new ArrayList<>();
        for (Student stu   : students) {
            if (stu.getGPA() > average) result.add(stu);
        }
        return result;
    }

        }



