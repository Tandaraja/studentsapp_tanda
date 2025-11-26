package com.example.tanda.Domain;



import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    private Long id;
    private String nim;
    private String fullname;
    private String address;
    private String dob;
}
