package com.example.jwt.Service;

import com.example.jwt.Model.Users;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class UserService {

    private List <Users> store =  new ArrayList<Users>();

    public UserService() {
        store.add(new Users(UUID.randomUUID().toString(),"Anant","anant@anant.com"));
        store.add(new Users(UUID.randomUUID().toString(),"Bum","bum@anant.com"));
        store.add(new Users(UUID.randomUUID().toString(),"Nam","nam@anant.com"));
    }

    public List<Users> getUsers(){
        return this.store;
    }
}
