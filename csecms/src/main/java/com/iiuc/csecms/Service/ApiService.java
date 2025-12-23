package com.iiuc.csecms.Service;

import java.util.List;

import com.iiuc.csecms.Model.Course;
import com.iiuc.csecms.Model.Staff;
import com.iiuc.csecms.Model.Student;
import com.iiuc.csecms.Model.Teacher;

public interface ApiService {

    //  Student
    String createStudent(Student student);
    List<Student> readStudents();
    boolean deleteStudent(Long id);
    Student updateStudent(Long id, Student student);
    
    // Teacher 
    String createTeacher(Teacher teacher);
    List<Teacher> readTeachers();
    boolean deleteTeacher(Long id);
    Teacher updateTeacher(Long id, Teacher teacher);

    //  Staff
    String createStaff(Staff staff);
    List<Staff> readStaffs();
    boolean deleteStaff(Long id);
    Staff updateStaff(Long id, Staff staff);

    //  Course 
    String createCourse(Course course);
    List<Course> readCourses();
    boolean deleteCourse(Long id);
    Course updateCourse(Long id, Course course);

}