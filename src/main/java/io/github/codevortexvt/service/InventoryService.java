package io.github.codevortexvt.service;

import io.github.codevortexvt.model.Product;
import io.github.codevortexvt.model.ProductNotFoundException;
import io.github.codevortexvt.persistence.Inventory;

import java.util.List;
import java.sql.SQLException;

public class InventoryService {

    private final Inventory repository;

    public InventoryService(Inventory repository){
        this.repository = repository;
    }

    public void start() throws SQLException{
        repository.createTable();
    }

    public Product register(String name, double price, int quantity) throws SQLException{
        Product product = new Product(name, price, quantity);
        return repository.insert(product);

    }

    public Product searchById(int id) throws SQLException {
        return repository.selectById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public List<Product> searchAll() throws SQLException{
        return repository.selectAll();
    }

    public Product updatePrice(int id, double price) throws SQLException{
        Product product = searchById(id);
        product.changePrice(price);
        repository.update(product);
        return product;
    }

    public Product addQuantity(int id, int quantity) throws SQLException{
        Product product = searchById(id);
        product.addProducts(quantity);
        repository.update(product);
        return product;
    }

    public Product removeQuantity(int id, int quantity) throws SQLException{
        Product product = searchById(id);
        product.removeProducts(quantity);
        repository.update(product);
        return product;
    }

    public Product deleteProduct(int id) throws SQLException{
        Product product = searchById(id);
        repository.delete(product);
        return product;
    }

    public double totalValueInStock() throws SQLException{
        double total = 0.0;

        for (Product produto : repository.selectAll()){
            total += produto.totalValueInStock();
        }
        return total;
    }
}
