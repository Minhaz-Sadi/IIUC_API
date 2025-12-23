package com.iiuc.csecms.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.iiuc.csecms.Model.Course;
import com.iiuc.csecms.Model.Staff;
import com.iiuc.csecms.Model.Student;
import com.iiuc.csecms.Model.Teacher;

@Service
public class ApiServiceImplement implements ApiService{
    
    List<Student> students = new ArrayList<>();
    List<Teacher> teachers = new ArrayList<>();
    List<Staff> staffs = new ArrayList<>();
    List<Course> courses = new ArrayList<>();

    // Auto id update
    private Long nextId = 100L; 
    private Long generateId() { 
        return nextId++; 
    }

    //  Student
    @Override
    public String createStudent(Student s){
        s.setId(generateId());
        students.add(s);
        return "Saved successfully";
    }
    @Override
    public List<Student> readStudents(){
        return students;
    }
    @Override
    public boolean deleteStudent(Long id){ 
        return students.removeIf(s -> s.getId().equals(id)); 
    }
    @Override
    public Student updateStudent(Long id, Student updated){
        Student s = students.stream().filter(st -> st.getId().equals(id)).findFirst().orElse(null);
        if(s != null){
            s.setName(updated.getName());
            s.setSection(updated.getSection());
            s.setPhone(updated.getPhone());
            s.setEmail(updated.getEmail());
            s.setSemester(updated.getSemester());
            s.setGender(updated.getGender());
            s.setDateOfBirth(updated.getDateOfBirth());
        }
        return s;
    }

    // Teacher
    @Override
    public String createTeacher(Teacher t){ 
        t.setId(generateId());
        teachers.add(t);
        return "Saved successfully";
    }
    @Override
    public List<Teacher> readTeachers(){ 
        return teachers; 
    }
    @Override
    public boolean deleteTeacher(Long id){ 
        return teachers.removeIf(t -> t.getId().equals(id)); 
    }
     @Override
    public Teacher updateTeacher(Long id, Teacher updated){
        Teacher t = teachers.stream().filter(te -> te.getId().equals(id)).findFirst().orElse(null);
        if(t != null){
            t.setName(updated.getName());
            t.setPhone(updated.getPhone());
            t.setEmail(updated.getEmail());
            t.setOfficeRoom(updated.getOfficeRoom());
        }
        return t;
    }

    //  Staff
    @Override
    public String createStaff(Staff s){ 
        s.setId(generateId());
        staffs.add(s); 
        return "Saved successfully"; 
    }
    @Override
    public List<Staff> readStaffs(){ 
        return staffs; 
    }
    @Override
    public boolean deleteStaff(Long id){ 
        return staffs.removeIf(s -> s.getId().equals(id)); 
    }
    @Override
    public Staff updateStaff(Long id, Staff updated){
        Staff s = staffs.stream().filter(st -> st.getId().equals(id)).findFirst().orElse(null);
        if(s != null){
            s.setName(updated.getName());
            s.setOccupation(updated.getOccupation());
            s.setPhone(updated.getPhone());
        }
        return s;
    }

    //  Course 
    @Override
    public String createCourse(Course c){
        c.setId(generateId());
        courses.add(c); 
        return "Saved successfully"; 
    }
    @Override
    public List<Course> readCourses(){ 
        return courses; 
    }
    @Override
    public boolean deleteCourse(Long id){ 
        return courses.removeIf(c -> c.getId().equals(id)); 
    }
    @Override
    public Course updateCourse(Long id, Course updated){
        Course c = courses.stream()
            .filter(co -> co.getId().equals(id))
            .findFirst()
            .orElse(null);

        if(c != null){
            c.setCourseCode(updated.getCourseCode());
            c.setCourseTitle(updated.getCourseTitle());
            c.setCourseTeacher(updated.getCourseTeacher());
            c.setCredit(updated.getCredit());
        }
        return c;
    }

}
