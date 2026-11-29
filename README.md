# PM_Proj_XAVi-Agencia_2026-2_Sprint1_sosoc
Sistema de gerenciamento da XAVi (Xulambs Agência de Viagens), desenvolvido como trabalho prático da disciplina de Programação Modular da PUC Minas. Contempla o cadastro e gerenciamento de clientes, rotas, voos e bilhetes, além da consulta de viagens e geração de relatórios.


## Classe 'Rota' e Classe 'Cidade'
**Branch:** 'educreates/Tarefa3'
**Arquivos:** 'Cidade.java' e 'Rota.java'
**Status:** Classes implementadas conforme UML e instruções do professor. Os testes ainda não foram adicionados.

## Classe 'Voo'
### 18/11/2026
**Branch:** 'dudaSilva/Tarefa3'
**Arquivo:** 'Voo.java'
**Status:** classe implementada conforme UML. Os testes ainda não foram adicionados.

## Classe 'VooTest'
### 23/11/2026
**Branch:** 'dudaSilva/Tarefa3'
**Status:** classe `Voo` e testes (`VooTest.java`) concluídos. Os 9 testes passam, mas após ajustar erros pontuais cometidos.
- Primeira execução: 5 testes passaram e 4 falharam (os de getters). A causa estava no próprio teste, e não no `Voo`: os valores usados para criar o voo e a rota eram diferentes dos valores esperados nas verificações. Corrigido, e todos passam.

## Classe 'Agencia'
### 25/11/2026
**Branch:** 'dudaSilva/Agencia'
**Arquivo:** 'Agencia.java'
**Status:** método `cadastrarCliente()` implementado.

**O que foi feito**
- `cadastrarCliente()`: lê nome e sobrenome pelo teclado (`Scanner`), recusa valores vazios, cria o `Cliente` e o guarda numa lista.
- Campos novos em `Agencia`: `private final List<Cliente> clientes;`, `private final List<Voo> voos;` e `private final Scanner entrada;`, que foram inicializados no construtor.

**Pendências**
- `criarBilhete()`

## Classe 'Agencia'

### 26/11/2026
**Branch:** 'dudaSilva/Agencia'
**Arquivo:** 'Agencia.java'
**Status:** método `criarBilhete()`implementado.

**O que foi feito**
- `criarBilhete()`: Pede e confere a existência do registro do cliente. Avisa sobre clientes ou voos não cadastrados. Cria o objeto `bilhete` e pede os voos de interesse, que são adicionados quando válidos. Verifica `bilhete.getVoos().isEmpty()` e em caso contrário, cria o bilhete. Para evitar que *NumberFormatException* quebre o código, foi feito uso de `try{}` e `catch{}`.

### 28/11/2026
**Branch:** 'dudaSilva/CorrigirAgencia' 
**Arquivo:** 'Agencia.java'
**Status:** métodos `cadastrarVoos()` e `comprarBilhete()` ajustados.

**O que foi feito**
- `cadastrarVoos()`: passou a guardar o voo na lista (`voos.add(voo)`) e o texto retornado ganhou espaços e a origem do voo.
- `comprarBilhete()`: confere antes se todos os voos do bilhete têm vaga (`temVagas()`), reserva uma vaga em cada voo (`reservarVaga()`) e registra o bilhete no cliente. Foi removida a chamada a `cliente.totalGasto()`, cujo resultado era descartado.

