package io.papermc.paperclip;

import java.lang.Exception;
import java.lang.Throwable;
import java.lang.String;

public class FileTooBigException extends Exception {

    public FileTooBigException() {
        super();
    }

    public FileTooBigException(String message) {
        super(message);
    }

    public FileTooBigException(String message, Throwable cause) {
        super(message, cause);
    }
}
