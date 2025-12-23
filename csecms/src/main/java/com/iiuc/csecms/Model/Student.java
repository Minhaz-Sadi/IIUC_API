package com.iiuc.csecms.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private Long id;
    private String name;
    private String department;
    private String section;
    private String phone;
    private String email;
    private String semester;
    private String gender;
    private String dateOfBirth;
}
