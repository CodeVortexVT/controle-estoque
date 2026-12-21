package io.github.codevortexvt.model;

public class ProductNotFoundException extends RuntimeException{

    public ProductNotFoundException(int id){
        super("Funcionário com id " + id + " não encontrado.");
    }
}
