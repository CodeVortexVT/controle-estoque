package io.github.codevortexvt;


import io.github.codevortexvt.persistence.Estoque;
import io.github.codevortexvt.model.Product;

import java.util.List;

public class Main {
    private static final String BANNER = """
        ==================================================
                  SISTEMA DE CONTROLE DE ESTOQUE
                            Bem-vindo!
        ==================================================
        """;
    private final Estoque estoque = new Estoque();

    void main() {
        IO.println(BANNER);
        estoque.add(new Product("Arroz 5kg", 26.79, 20));
        estoque.add(new Product("Guaraná Amazonas 2 L", 5.69, 12));
        estoque.add(new Product("Filé de Peito 1 Kg", 18.95, 20));

        while (true) {
            IO.println("Escolha uma opção:");
            IO.println("1 - Cadastrar novo produto");
            List<Product> products = estoque.getAll();
            for (int i = 0; i < products.size(); i++) {
                IO.println((i + 2) + " - " + products.get(i).getName());   // products start at 2
            }

            int choice;
            try {
                choice = Integer.parseInt(IO.readln("0 - Sair\n").trim());
            } catch (NumberFormatException e) {
                IO.println("Digite apenas o número da opção.\n");
                continue;
            }

            if (choice == 0) {
                break;
            }
            if (choice == 1) {
                cadastrarProduto();
                continue;
            }

            int lastOption = products.size() + 1;
            if (choice < 0 || choice > lastOption) {
                IO.println("Opção inválida. Escolha de 0 a " + lastOption + ".\n");
                continue;
            }

            Product product = estoque.findByNumber(choice - 1);   // menu option 2 = product 1
            IO.println(product);
            int methodChoice = -1;
            while (methodChoice != 0) {
                try {
                    methodChoice = Integer.parseInt(IO.readln("\nDigite o número da opção:\n1 - Adicionar produtos ao estoque\n2 - Remover produtos do estoque\n3 - Alterar preço\n0 - Sair\n").trim());
                } catch (NumberFormatException e) {
                    IO.println("Digite apenas o número da opção.");
                    continue;
                }
                switch (methodChoice) {
                    case 1:
                        try {
                            int quantity = Integer.parseInt(IO.readln("Digite a quantidade a ser adicionada ao estoque: ").trim());
                            product.addProducts(quantity);
                            IO.println(product);
                        } catch (NumberFormatException e) {
                            IO.println("Digite um número inteiro. (Exemplo: 5)");
                        } catch (IllegalArgumentException e) {
                            IO.println(e.getMessage());
                        }
                        break;
                    case 2:
                        try {
                            int quantity = Integer.parseInt(IO.readln("Digite a quantidade a ser removida do estoque: ").trim());
                            product.removeProducts(quantity);
                            IO.println(product);
                        } catch (NumberFormatException e) {
                            IO.println("Digite um número inteiro. (Exemplo: 5)");
                        } catch (IllegalArgumentException e) {
                            IO.println(e.getMessage());
                        }
                        break;
                    case 3:
                        try {
                            double price = Double.parseDouble(IO.readln("Digite o novo preço do produto: ").trim().replace(',', '.'));
                            product.changePrice(price);
                            IO.println(product);
                        } catch (NumberFormatException e) {
                            IO.println("Digite um número. (Exemplo: 12,99)");
                        } catch (IllegalArgumentException e) {
                            IO.println(e.getMessage());
                        }
                        break;
                    case 0:
                        break;
                    default:
                        IO.println("Opção inválida!");
                        break;
                }
            }
        }
    }

    private void cadastrarProduto() {
        String name = IO.readln("Nome do produto: ").trim();

        double price;
        try {
            price = Double.parseDouble(IO.readln("Preço: ").trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            IO.println("Preço inválido. Digite um número, por exemplo 12,99.\n");
            return;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(IO.readln("Quantidade em estoque: ").trim());
        } catch (NumberFormatException e) {
            IO.println("Quantidade inválida. Digite um número inteiro, por exemplo 5.\n");
            return;
        }

        try {
            Product product = new Product(name, price, quantity);
            estoque.add(product);
            IO.println("\nProduto cadastrado com sucesso!");
            IO.println(product + "\n");
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage() + "\n");
        }
    }
}