package io.github.codevortexvt.model;

public class Product {
    private static final int NO_ID = 0;
    private final int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome inválido. Informe o nome do produto.");
        }
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Preço inválido. Informe um valor igual ou maior que zero.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantidade inválida. Informe zero ou mais.");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    @Override
    public String toString(){
        return "Produto: %s\nPreço: R$ %.2f\nQuantidade: %d\nValor total em estoque: R$ %.2f".formatted(name, price, quantity, totalValueInStock());
    }

    public Product(String name, double price, int quantity){
        this(NO_ID, name, price, quantity);
    }

    public double totalValueInStock(){
        return price * quantity;
    }

    public void addProducts(int quantity){
        if (quantity <= 0){
            throw new IllegalArgumentException("Quantidade inválida. Informe uma quantidade acima de zero.");
        }
        try {
            this.quantity = Math.addExact(this.quantity, quantity);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Quantidade excede o limite máximo do estoque.", e);
        }

    }

    public void removeProducts(int quantity){
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantidade inválida. Informe uma quantidade acima de zero.");
        }
        if (quantity > this.quantity) {
            throw new IllegalArgumentException(
                    "Quantidade informada é superior à disponível em estoque (" + this.quantity + ").");
        }
        this.quantity -= quantity;
    }
    public void changePrice(double price){
        if (!Double.isFinite(price) || price < 0){
            throw new IllegalArgumentException("Preço inválido. Informe um valor igual ou maior que zero.");
        }
        this.price = price;
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    public int getQuantity(){
        return quantity;
    }
}