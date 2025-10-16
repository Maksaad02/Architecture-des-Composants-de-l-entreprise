package org.example.tp1rest.service;
import org.example.tp1rest.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class UserService {
    private List<User> listUsers;

    public UserService() {
        listUsers = new ArrayList<>();
        User usr1=new User(1,"Med","med@gmail.com");
        User usr2=new User(2,"Med2","med2@gmail.com");
        User usr3=new User(3,"Med3","med3@gmail.com");
        listUsers.addAll(Arrays.asList(usr1,usr2,usr3));
    }
    public User getUser(Integer id){
        for(User usr:listUsers)
            if(id==usr.getId()) {
                return usr;
            }
        return null;
    }

    public String updateUser(int id,User user){
        int i=0;
        for(User usr:listUsers) {
            if (usr.getId() == id) {
                listUsers.set(i, user);
                return String.format("l'utilisateur %s est bien modifié !", id);
            } else
                i++;
        }
        return String.format("lutilisateur %s n'existe pas !",id);
    }
    public String addUser(User user){
        listUsers.add(user);
        return String.format("lutilisateur %s est bien ajouté !",user.getId());
    }

    public void suppUser(Integer id){
        for(User usr:listUsers)
            if(id==usr.getId()) {
                listUsers.remove(usr);
            }
    }
    public List<User> getUsers(){
        return listUsers;
    }


}
