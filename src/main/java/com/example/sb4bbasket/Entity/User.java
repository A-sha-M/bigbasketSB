package com.example.sb4bbasket.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
//@Table(name="User")
@Data  //getter and setter method
@AllArgsConstructor
@NoArgsConstructor //default constructor
public class User
{
    @Id
    //@GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer userid;
    //@Column(name="uname")  //column name in mysql
    private String username; //column name
    //@Column(name="uaddress")
    private String useraddress;
    //@Column(name="uphno")
    private String userphno;
}
