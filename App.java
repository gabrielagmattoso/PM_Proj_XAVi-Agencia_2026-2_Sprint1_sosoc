public class App{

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

                Cidade[] cidades = Cidade.values();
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
                }
                break;
            }
            case 4:
                procurarVoos();
                break;
            case 5:
                criarBilhete();
                break;
            case 0:
                System.out.println("Encerrando...");
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}

public void procurarVoos(){
    Cidade[] cidades = Cidade.values();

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

        Cidade origem = cidades[o - 1];
        Cidade destino = cidades[d - 1];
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
