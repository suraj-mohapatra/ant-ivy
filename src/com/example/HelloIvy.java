package com.uglyeagle;

// This import will FAIL if Ivy doesn't download the JAR
import org.apache.commons.lang3.StringUtils;

public class HelloIvy {

    public static void main(String[] args) {
        String message = "hello ivy!";
        
        // We use a function from the external library
        String capitalizedMessage = StringUtils.capitalize(message);
        
        System.out.println("Original: " + message);
        System.out.println("Capitalized: " + capitalizedMessage);
    }
}