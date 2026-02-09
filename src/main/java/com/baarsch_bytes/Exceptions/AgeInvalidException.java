package com.baarsch_bytes.Exceptions;

public class AgeInvalidException extends Exception {
    public AgeInvalidException(int age) { super("An invalid number of nights was selected: " + age);
    }
}
