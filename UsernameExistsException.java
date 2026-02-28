package org.example;

public class UsernameExistsException extends RuntimeException{

    public UsernameExistsException(String name){
        super(name);
    }
}
