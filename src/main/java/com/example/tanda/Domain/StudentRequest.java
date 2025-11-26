package com.example.tanda.Domain;



import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest {
    private String nim;
    private String fullname;
    private String address;
    private String dob;
}
