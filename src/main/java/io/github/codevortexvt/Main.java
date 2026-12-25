package io.github.codevortexvt;

import io.github.codevortexvt.persistence.Inventory;
import io.github.codevortexvt.model.Product;
import io.github.codevortexvt.model.ProductNotFoundException;
import io.github.codevortexvt.persistence.Inventory;
import io.github.codevortexvt.service.InventoryService;

import java.util.List;
import java.sql.SQLException;

public class Main {
    private static final String BANNER = """
        ==================================================
                  SISTEMA DE CONTROLE DE ESTOQUE
                            Bem-vindo!
        ==================================================
        """;
    private final InventoryService stock = new InventoryService(new Inventory("controle-estoque.db"));

    private int readInt(String prompt){
        while (true){
            try{
                return Integer.parseInt(IO.readln(prompt).trim());
            } catch (NumberFormatException e){
                IO.println("Digite número inteiro.");
            }
        }
    }

    private double readDouble(String prompt){
        while (true){
            try{
                return Double.parseDouble(IO.readln().trim().replace(",","."));
            } catch (NumberFormatException e){
                IO.println("Digite um número válido. Ex: 12,50");
            }
        }
    }

    private void register() throws SQLException{
        String product_name = IO.readln("Digite o nome do produto: ");
        double price = readDouble("Digite o preço do produto: R$");
        int quantity = readInt("Digite a quantidade do produto em estoque: ");
        Product new_product = stock.register(product_name, price, quantity);
        IO.println("Produto: " + new_product + " (id " + new_product.getId() + ")");
    }

    private void listAllProducts() throws SQLException{
        List<Product> products = stock.searchAll();
        if (products.isEmpty()) {
            IO.println("Nenhum produto cadastrado.");
            return;
        }
        for (Product product : products){
            IO.println("ID: " + product.getId() + "\n" + product);
        }
    }

    private void changePrice() throws SQLException{
        Product product = stock.searchById(readInt("Digite o ID do produto: "));
        IO.println(product);
        double newPrice = readDouble("Digite o novo preço para o produto: R$ ");
        Product updatedProduct = stock.updatePrice(product.getId(), newPrice);
        IO.println("Preço alterado!\n" + updatedProduct);
    }

    private void addQuantity() throws SQLException{
        Product product = stock.searchById(readInt("Digite o ID do produto: "));
        IO.println(product);
        int Quantity = readInt("Digite o valor a adicionar: ");
        Product updatedProduct = stock.addQuantity(product.getId(), Quantity);
        IO.println(Quantity + " unidades adicionadas.\n" + updatedProduct);
    }

    private void removeQuantity() throws SQLException{
        Product product = stock.searchById(readInt("Digite o ID do produto: "));
        IO.println(product);
        int Quantity = readInt("Digite o valor a retirar: ");
        Product updateProduct = stock.removeQuantity(product.getId(), Quantity);
        IO.println(Quantity + " unidades removidas\n" + updateProduct);
    }

    private void deleteProduct() throws SQLException{
        int id = readInt("Digite o id do produto: "));
        IO.println(stock.searchById(id));
        String escolha = IO.readln("Tem certeza que dejesa excluir o produto acima? (sim/nao)").trim();
        if(escolha.equalsIgnoreCase("sim")){
            Product deleted = stock.deleteProduct(id);
            IO.println("Produto: " + deleted.getName() + " excluído.");
        } else if (escolha.equalsIgnoreCase("nao")){
            IO.println("Operação cancelada. Retornando ao menu inicial.");
        } else{
            IO.println("Opção não válida. Retornando ao menu inicial");

        }
    }

    private void listProducts() throws SQLException{
        IO.println(stock.searchAll());
    }

    void main() {
        IO.println(BANNER);

}