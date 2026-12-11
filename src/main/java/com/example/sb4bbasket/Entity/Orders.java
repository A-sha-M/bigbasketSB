package com.example.sb4bbasket.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orders {
    @Id
    private Integer orderid;
    //private Integer userid; //indiviual id
    @ManyToOne
    private User user;
    @ManyToOne
    private Product product;
    private Integer quantity;
    private String orderstatus;
}
