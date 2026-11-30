import src.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Agencia{
    private final List<Rota> rotas;
    private final List<Cliente> clientes;
    private final List<Voo> voos;
    private final List<Bilhete> bilhetesCriados;
    private final Scanner entrada;

    public Agencia(){
        rotas = new ArrayList<>();
        clientes = new ArrayList<>();
        voos = new ArrayList<>();
        bilhetesCriados = new ArrayList<>();
        entrada = new Scanner(System.in);
    }

    public void mostrarMenu(){
        System.out.println("-- Agencia de Viagens --");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Gerar rotas");
        System.out.println("3 - Cadastrar voo");
        System.out.println("4 - Procurar voos");
        System.out.println("5 - Criar bilhete");
        System.out.println("6 - Comprar bilhete");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }

    public void loopPrincipal(){
        int opcao = -1;

        while (opcao != 0) {
            System.out.println();
            mostrarMenu();

            try {
                opcao = Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida.");
                opcao = -1;
                continue;
            }

            switch (opcao) {
                case 1:
                    cadastrarCliente();
                    break;
                case 2:
                    gerarRotas();
                    break;
                case 3: {
                    if (rotas.isEmpty()) {
                        System.out.println("Gere as rotas primeiro (opção 2).");
                        break;
                    }

                    ECidade[] cidades = ECidade.values();
                    System.out.println("\nCidades:");
                    for (int i = 0; i < cidades.length; i++) {
                        System.out.println((i + 1) + " - " + cidades[i]);
                    }

                    try {
                        System.out.print("Origem: ");
                        int o = Integer.parseInt(entrada.nextLine().trim());
                        System.out.print("Destino: ");
                        int d = Integer.parseInt(entrada.nextLine().trim());

                        if (o < 1 || o > cidades.length || d < 1 || d > cidades.length) {
                            System.out.println("Opção inválida.");
                            break;
                        }

                        if (o == d) {
                            System.out.println("Origem e destino devem ser diferentes.");
                            break;
                        }

                        Rota rotaEscolhida = null;
                        for (Rota r : rotas) {
                            if (r.getOrigem() == cidades[o - 1] && r.getDestino() == cidades[d - 1]) {
                                rotaEscolhida = r;
                                break;
                            }
                        }

                        if (rotaEscolhida == null) {
                            System.out.println("Rota não encontrada.");
                            break;
                        }

                        System.out.print("Data (dd/MM/yyyy): ");
                        LocalDate data = LocalDate.parse(
                                entrada.nextLine().trim(),
                                DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                        System.out.print("Preço base: ");
                        double preco = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));

                        Voo voo = new Voo(rotaEscolhida, data, preco);
                        System.out.println(cadastrarVoos(voo));
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida.");
                    } catch (DateTimeParseException e) {
                        System.out.println("Data inválida. Use o formato dd/MM/yyyy.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 4:
                    procurarVoos();
                    break;
                case 5:
                    criarBilhete();
                    break;
                case 6: {
                    try {
                        System.out.print("Digite o registro do cliente: ");
                        int registro = Integer.parseInt(entrada.nextLine().trim());

                        Cliente cliente = null;
                        for (Cliente c : clientes) {
                            if (c.getRegistro() == registro) {
                                cliente = c;
                                break;
                            }
                        }
                        if (cliente == null) {
                            System.out.println("Cliente não encontrado.");
                            break;
                        }

                        List<Bilhete> pendentes = new ArrayList<>();
                        for (Bilhete b : bilhetesCriados) {
                            if (b.getCliente() == cliente && !cliente.getBilhetes().contains(b)) {
                                pendentes.add(b);
                            }
                        }
                        if (pendentes.isEmpty()) {
                            System.out.println("Nenhum bilhete pendente para este cliente (crie um na opção 5).");
                            break;
                        }

                        for (int i = 0; i < pendentes.size(); i++) {
                            Bilhete b = pendentes.get(i);
                            System.out.println((i + 1) + " - " + b.getCodigo() + ": "
                                    + b.getOrigem() + " -> " + b.getDestino()
                                    + " - R$" + String.format("%.2f", b.precoVenda()));
                        }
                        System.out.print("Bilhete desejado (0 para cancelar): ");
                        int escolha = Integer.parseInt(entrada.nextLine().trim());

                        if (escolha == 0) {
                            break;
                        }
                        if (escolha < 1 || escolha > pendentes.size()) {
                            System.out.println("Opção inválida.");
                            break;
                        }

                        Bilhete bilhete = pendentes.get(escolha - 1);
                        comprarBilhete(cliente, bilhete);
                        if (cliente.getBilhetes().contains(bilhete)) {
                            System.out.println("Bilhete " + bilhete.getCodigo() + " comprado.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida.");
                    }
                    break;
                }
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    public void cadastrarCliente(){
        System.out.print("Nome: ");
        String nome = entrada.nextLine().trim();
        System.out.print("Sobrenome: ");
        String sobrenome = entrada.nextLine().trim();

        if (nome.isEmpty() || sobrenome.isEmpty()) {
            System.out.println("Nome e sobrenome são obrigatórios.");
            return;
        }

        Cliente cliente = new Cliente(nome, sobrenome);
        clientes.add(cliente);
        System.out.println("Cliente cadastrado. Registro: " + cliente.getRegistro());

    }

    public void gerarRotas(){
        System.out.println("\nRotas disponiveis:");

        for (ECidade origem : ECidade.values()) {
            for (ECidade destino : ECidade.values()) {
                if (origem != destino) {
                    Rota rota = new Rota(origem, destino);
                    rotas.add(rota);
                    System.out.println(
                            rota.getCodigo() + " - "
                            + origem + " -> " + destino
                    );
                }
            }
        }
    }

    public String cadastrarVoos(Voo voo){  
        voos.add(voo);
        return ("Voo de " + voo.getOrigem() + " para " + voo.getDestino() 
                + " na data " + voo.getData() 
                + " pelo valor de " + voo.getPrecoBase());
    }

    public void procurarVoos(){
        ECidade[] cidades = ECidade.values();

        System.out.println("\nCidades:");
        for (int i = 0; i < cidades.length; i++) {
            System.out.println((i + 1) + " - " + cidades[i]);
        }

        try {
            System.out.print("Origem: ");
            int o = Integer.parseInt(entrada.nextLine().trim());
            System.out.print("Destino: ");
            int d = Integer.parseInt(entrada.nextLine().trim());

            if (o < 1 || o > cidades.length || d < 1 || d > cidades.length) {
                System.out.println("Opção inválida.");
                return;
            }

            ECidade origem = cidades[o - 1];
            ECidade destino = cidades[d - 1];
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            boolean encontrou = false;

            for (Voo voo : voos) {
                if (voo.getOrigem() == origem && voo.getDestino() == destino) {
                    System.out.println(voo.getCodigo() + " - " + voo.getOrigem() + " -> " + voo.getDestino()
                            + " / Data: " + voo.getData().format(formato)
                            + " / Preço base: R$" + String.format("%.2f", voo.getPrecoBase())
                            + (voo.temVaga() ? "" : " (lotado)"));
                    encontrou = true;
                }
            }

            if (!encontrou) {
                System.out.println("Nenhum voo encontrado para essa rota.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
    }

    public Bilhete criarBilhete(){
        try {
            System.out.print("Digite o registro do cliente: ");
            int registro = Integer.parseInt(entrada.nextLine().trim());

            Cliente cliente = null;
            for (Cliente c : clientes){
                if (c.getRegistro() == registro) {
                    cliente = c;
                }
            }
            if (cliente == null || voos.isEmpty()){
                System.out.println("Cliente ou voos não cadastrados.");
                return null;
            }

            Bilhete bilhete = new Bilhete(cliente);
            int opcao = -1;
            while (opcao != 0) {
                for (int i = 0; i < voos.size(); i++) {
                    System.out.println((i + 1) + " - Origem: " + voos.get(i).getOrigem() + " / Destino: " + voos.get(i).getDestino() + "/ Data: " + voos.get(i).getData());
                }
                System.out.print("Voo desejado (digite 0 para finalizar): ");
                opcao = Integer.parseInt(entrada.nextLine().trim());

                if (opcao != 0) {
                    if (opcao < 1 || opcao > voos.size()) {
                        System.out.println("Opção inválida.");
                    } else {
                            Voo escolhido = voos.get(opcao - 1);
                            List<Voo> atuais = bilhete.getVoos();

                            if (!escolhido.temVaga()) {
                                System.out.println("Voo lotado.");
                            } else if (!atuais.isEmpty() && escolhido.getOrigem() != atuais.get(atuais.size() - 1).getDestino()) {
                                System.out.println("A origem deste voo deve ser " + atuais.get(atuais.size() - 1).getDestino() + ".");
                            } else if (!bilhete.adicionarVoo(escolhido)) {
                                System.out.println("A data deve ser no mesmo dia ou no dia seguinte ao voo anterior.");
                            }
                        }
                }
            }

            if (bilhete.getVoos().isEmpty()) {
                System.out.println("Bilhete não criado.");
                return null;
            }
            System.out.println("Bilhete " + bilhete.getCodigo() + ", no valor de R$" + String.format("%.2f", bilhete.precoVenda()) + " criado.");
            bilhetesCriados.add(bilhete);
            return bilhete;
        }

        catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
            return null;
        }

    }

    public void comprarBilhete(Cliente cliente, Bilhete bilhete){
        if (!bilhete.temVagas()) {
            System.out.println("Bilhete sem vagas em algum voo.");
            return;
        }

        for (Voo v : bilhete.getVoos()) {
            v.reservarVaga();
        }
        cliente.registrarBilhete(bilhete);
    }
    
    public static void main(String[] args){
        new Agencia().loopPrincipal();
    }

}
