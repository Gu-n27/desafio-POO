import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Imovel> imoveis = new ArrayList<>();

        while (true) {
            System.out.println("\n=== CORRETORA IMOBILIÁRIA ===");
            System.out.println("1. Cadastrar imóvel");
            System.out.println("2. Listar imóveis");
            System.out.println("3. Alugar/Disponibilizar");
            System.out.println("4. Calcular valor de aluguel");
            System.out.println("5. Deletar imóvel");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Casa ou Apartamento? ");
                    String tipo = sc.nextLine();
                    System.out.print("Endereço: ");
                    String end = sc.nextLine();
                    System.out.print("Número: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome do proprietário: ");
                    String nome = sc.nextLine();
                    System.out.print("Telefone: ");
                    String tel = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    Proprietario p = new Proprietario(nome, tel, cpf);

                    if (tipo.equalsIgnoreCase("casa")) {
                        imoveis.add(new Casa(end, num, p));
                    } else {
                        imoveis.add(new Apartamento(end, num, p));
                    }
                    System.out.println("Imóvel cadastrado com sucesso!");
                    break;

                case 2:
                    for (Imovel i : imoveis) {
                        System.out.println(i.estaAlugado() + " Proprietário: " + i.contatoProprietario());
                    }
                    break;

                case 3:
                    System.out.print("Digite o número do imóvel: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    for (Imovel i : imoveis) {
                        if (i.getNumero() == n) {
                            i.setAlugado(!i.isAlugado());
                            System.out.println(i.estaAlugado());
                        }
                    }
                    break;

                case 4:
                    System.out.print("Digite o número do imóvel: ");
                    int numCalc = sc.nextInt();
                    System.out.print("Meses de aluguel: ");
                    int meses = sc.nextInt();
                    for (Imovel i : imoveis) {
                        if (i.getNumero() == numCalc) {
                            System.out.println("Valor total: R$ " + i.calcularAluguel(meses));
                        }
                    }
                    break;

                case 5:
                    System.out.print("Digite o número do imóvel para deletar: ");
                    int numDel = sc.nextInt();
                    imoveis.removeIf(i -> i.getNumero() == numDel);
                    System.out.println("Imóvel removido!");
                    break;

                case 0:
                    System.out.println("Saindo...");
                    sc.close();
                    return;
            }
        }
    }
}
