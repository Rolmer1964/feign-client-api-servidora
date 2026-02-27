package com.acesso.apiserver.service;

import com.acesso.apiserver.model.User;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class UserService {


    public List<User> listaUsuarios(){
        User user1 = new User("Weslley", "weslley@yahoo.com");
        User user2 = new User("Juca", "juca@yahoo.com");
        User user3 = new User("Paco", "paco@yahoo.com");

        return Arrays.asList(user1,user2,user3);

    }

}
