package carro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AppCarro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc = -1;
        String marca;
        int ano;
        String cor;
        double preco;
        boolean encontrado;
        double precoMaximo;
        String marcaBusca;

        List<Carro> carros = new ArrayList<Carro>();
        System.out.println("Bem-vindo ao gerenciamento de carros!");
        while (opc != 0) {
            System.out.println("1 - Inserir carro ");
            System.out.println("2 - Listar carros por preço ");
            System.out.println("3 - Listar carros por marca ");
            System.out.println("4 - Buscar carro ");
            System.out.println("0 - Sair ");
            System.out.print("Digite qual opção você deseja realizar: ");
            opc = sc.nextInt();

            switch (opc) {
                case 1:
                    System.out.println("\nDigite a marca do carro:");
                    marca = sc.next();
                    System.out.println("Digite o ano do carro:");
                    ano = sc.nextInt();;
                    System.out.println("Digite a cor do carro:");
                    cor = sc.next();
                    System.out.println("Digite o preço do carro:");
                    preco = sc.nextDouble();
                    Carro c = new Carro(marca, ano, cor, preco);
                    carros.add(c);
                    System.out.println("Carro adicionado com sucesso!");
                    break;

                case 2:
                    System.out.print("\nDigite o preço máximo: ");
                    precoMaximo = sc.nextDouble();
                    encontrado = false;

                    System.out.println("Carros encontrados (preço <= " + String.format("R$ %.2f", precoMaximo) + "):");
                    for (Carro carro : carros) {
                        if (carro.getPreco() <= precoMaximo) {
                            System.out.println(carro);
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Nenhum carro encontrado com preço igual ou inferior ao limite.");
                    }
                    break;

                case 3:
                    System.out.print("\nDigite a marca para buscar: ");
                    marcaBusca = sc.next();
                    encontrado = false;

                    System.out.println("Carros encontrados da marca '" + marcaBusca + "':");
                    for (Carro carro : carros) {
                        if (carro.getMarca().equalsIgnoreCase(marcaBusca)) {
                            System.out.println(carro);
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Nenhum carro encontrado desta marca.");
                    }
                    break;

                case 4:
                    System.out.print("Digite a marca: ");
                    marca = sc.nextLine();

                    System.out.print("Digite a cor: ");
                    cor = sc.nextLine();

                    System.out.print("Digite o ano: ");
                    ano = Integer.parseInt(sc.nextLine());

                    Carro carroEncontrado = null;
                    for (Carro carro : carros) {
                        if (carro.getMarca().equalsIgnoreCase(marca) && carro.getCor().equalsIgnoreCase(cor) &&
                                carro.getAno() == ano) {

                            carroEncontrado = carro;
                        }
                    }

                    if (carroEncontrado != null) {
                        System.out.println("Carro ENCONTRADO!");
                        System.out.println("Preço: " + String.format("R$ %.2f", carroEncontrado.getPreco()));
                    } else {
                        System.out.println("Carro NÃO encontrado com essas características.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando a aplicação...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        }
    }
}
