package io.github.codevortexvt.model;

import java.util.List;
import java.util.ArrayList;

public class Estoque {

    private final List<Produto> produtos = new ArrayList<>();

    public void add(Produto produto){
        produtos.add(produto);
    }

    public Produto findByNumber(int number){
        if (number < 1 || number > produtos.size()) {
            throw new IllegalArgumentException("Produto Inválido. Escolha de 1 a " + produtos.size() + ".");
        }
        return produtos.get(number - 1);
    }

    public List<Produto> getAll() {
        return List.copyOf(produtos);
    }
}
