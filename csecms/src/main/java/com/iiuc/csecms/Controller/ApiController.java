package com.iiuc.csecms.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iiuc.csecms.Model.Course;
import com.iiuc.csecms.Model.Staff;
import com.iiuc.csecms.Model.Student;
import com.iiuc.csecms.Model.Teacher;
import com.iiuc.csecms.Service.ApiService;

@RestController
@RequestMapping("/{department}")
public class ApiController {
    @Autowired
    private ApiService service;

    //  student

    @GetMapping("/students")
    public List<Student> getAllStudents(@PathVariable String department) {
        return service.readStudents().stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department))
                .toList();
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable String department, 
                                  @PathVariable Long id) {
    return service.readStudents().stream()
            .filter(s -> s.getId().equals(id) 
            && s.getDepartment().equalsIgnoreCase(department))
            .findFirst()
            .orElse(null);
    }


    @PostMapping("/students")
    public String createStudent(@RequestBody Student student, @PathVariable String department) {
        student.setDepartment(department);
        return service.createStudent(student);
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable Long id) {
        if(service.deleteStudent(id)){
            return "Found and Deleted";
        }
        return "Not Found";
    }

    //teacher

    @GetMapping("/teachers")
    public List<Teacher> getAllTeachers(@PathVariable String department) {
        return service.readTeachers().stream()
                .filter(t -> t.getDepartment().equalsIgnoreCase(department))
                .toList();
    }

    @GetMapping("/teachers/{id}")
    public Teacher getTeacherById(@PathVariable String department,
                                  @PathVariable Long id) {
        return service.readTeachers().stream()
            .filter(t -> t.getId().equals(id)
            && t.getDepartment().equalsIgnoreCase(department))
            .findFirst()
            .orElse(null);
    }

    @PostMapping("/teachers")
    public String createTeacher(@RequestBody Teacher teacher,
                                @PathVariable String department) {
        teacher.setDepartment(department);
        return service.createTeacher(teacher);
    }

    @PutMapping("/teachers/{id}")
    public Teacher updateTeacher(@PathVariable Long id,
                                 @RequestBody Teacher teacher) {
        return service.updateTeacher(id, teacher);
    }

    @DeleteMapping("/teachers/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        if(service.deleteTeacher(id)){
            return "Found and Deleted";
        }
        return "Not Found";
    }

    // staff

    @GetMapping("/staffs")
    public List<Staff> getAllStaffs(@PathVariable String department) {
        return service.readStaffs().stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department))
                .toList();
    }

    @GetMapping("/staffs/{id}")
    public Staff getStaffById(@PathVariable String department,
                              @PathVariable Long id) {
        return service.readStaffs().stream()
            .filter(s -> s.getId().equals(id)
            && s.getDepartment().equalsIgnoreCase(department))
            .findFirst()
            .orElse(null);
    }

    @PostMapping("/staffs")
    public String createStaff(@RequestBody Staff staff,
                              @PathVariable String department) {
        staff.setDepartment(department);
        return service.createStaff(staff);
    }

    @PutMapping("/staffs/{id}")
    public Staff updateStaff(@PathVariable Long id,
                             @RequestBody Staff staff) {
        return service.updateStaff(id, staff);
    }

    @DeleteMapping("/staffs/{id}")
    public String deleteStaff(@PathVariable Long id) {
        if(service.deleteStaff(id)){
            return "Found and Deleted";
        }
        return "Not Found";
    }

    // course

    @GetMapping("/courses")
    public List<Course> getAllCourses(@PathVariable String department) {
        return service.readCourses().stream()
                .filter(c -> c.getDepartment().equalsIgnoreCase(department))
                .toList();
    }

    @GetMapping("/courses/{id}")
    public Course getCourseById(@PathVariable String department,
                                @PathVariable Long id) {
        return service.readCourses().stream()
            .filter(c -> c.getId().equals(id)
            && c.getDepartment().equalsIgnoreCase(department))
            .findFirst()
            .orElse(null);
    }

    @PostMapping("/courses")
    public String createCourse(@RequestBody Course course,
                               @PathVariable String department) {
        course.setDepartment(department);
        return service.createCourse(course);
    }

   @PutMapping("/courses/{id}")
    public Course updateCourse(@PathVariable String department,
                               @PathVariable Long id,
                               @RequestBody Course course) {

        Course updated = service.updateCourse(id, course);
        if (updated != null) {
            updated.setDepartment(department);
        }
        return updated;
    }
   @DeleteMapping("/courses/{id}")
    public String deleteCourse(@PathVariable Long id) {
        if(service.deleteCourse(id)){
            return "Found and Deleted";
        }
        return "Not Found";
    }

}
