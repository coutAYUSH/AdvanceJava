package org.example;

import java.util.*;

public class CustomHashMap extends HashMap<String,String> {

    public void putData(String key, String val){

        if(super.containsKey(key)){
            throw new UsernameExistsException("UserName already exists!");
        }

        super.put(key,val);
    }
}