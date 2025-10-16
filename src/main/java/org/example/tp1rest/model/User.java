package org.example.tp1rest.model;

import lombok.*;
import org.apache.naming.factory.SendMailFactory;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    private int id;
    private String nom;
    private String email;
}
