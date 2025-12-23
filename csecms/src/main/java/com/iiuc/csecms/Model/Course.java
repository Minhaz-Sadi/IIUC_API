package com.iiuc.csecms.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    private Long id; 
    private String courseCode;
    private String courseTeacher;
    private String courseTitle;
    private Double credit;
    private String department;
}
