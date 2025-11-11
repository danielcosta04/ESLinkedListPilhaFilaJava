package controller;

import java.util.*;

public class ListaExerciciosEstruturas {

    public static void main(String[] args) {
        System.out.println("=== 1. Exercícios básicos com LinkedList ===\n");

        // 1.1 – Criar e manipular uma LinkedList
        System.out.println("1.1 – Manipulação de LinkedList<String>");
        LinkedList<String> alunos = new LinkedList<>();
        // a) Adicionar 5 nomes
        alunos.add("Ana");
        alunos.add("Bruno");
        alunos.add("Carlos");
        alunos.add("Diana");
        alunos.add("Eduardo");
        System.out.println("Após adicionar: " + alunos);

        // b) Remover o primeiro nome
        alunos.removeFirst();
        System.out.println("Após remover primeiro: " + alunos);

        // c) Exibir o último nome
        System.out.println("Último nome: " + alunos.getLast());

        // d) Exibir todos com for-each
        System.out.print("Todos os nomes: ");
        for (String nome : alunos) {
            System.out.print(nome + " ");
        }
        System.out.println("\n");

        // 1.2 – Inserção em posições específicas
        System.out.println("1.2 – Inserção em posições específicas");
        LinkedList<Integer> numeros = new LinkedList<>(Arrays.asList(10, 20, 30, 40, 50));
        System.out.println("Inicial: " + numeros);

        // a) Inserir 5 no início
        numeros.addFirst(5);
        // b) Inserir 60 no final
        numeros.addLast(60);
        // c) Inserir 25 na posição 3 (índice 3)
        numeros.add(3, 25);

        System.out.println("Lista final: " + numeros + "\n");

        // 1.3 – Remover elementos específicos
        System.out.println("1.3 – Remoção específica");
        LinkedList<String> linguagens = new LinkedList<>();
        linguagens.add("Java");
        linguagens.add("Python");
        linguagens.add("C++");
        linguagens.add("Java");
        linguagens.add("Go");
        System.out.println("Inicial: " + linguagens);

        // Remover apenas a primeira ocorrência de "Java"
        linguagens.removeFirstOccurrence("Java");
        // Remover "C++"
        linguagens.remove("C++");

        System.out.println("Final: " + linguagens + "\n");

        System.out.println("=== 2. Exercícios com Fila ===\n");

        // 2.1 – Simulação de fila de atendimento
        System.out.println("2.1 – Fila de atendimento");
        Queue<String> filaAtendimento = new LinkedList<>();
        filaAtendimento.offer("João");
        filaAtendimento.offer("Maria");
        filaAtendimento.offer("Pedro");
        filaAtendimento.offer("Clara");

        System.out.println("Fila: " + filaAtendimento);
        System.out.println("Próximo: " + filaAtendimento.peek());

        // Atender 2 pessoas
        System.out.println("Atendido: " + filaAtendimento.poll());
        System.out.println("Atendido: " + filaAtendimento.poll());

        System.out.println("Fila restante: " + filaAtendimento + "\n");

        // 2.2 – Controle de pedidos
        System.out.println("2.2 – Controle de pedidos");
        Queue<String> pedidos = new LinkedList<>();
        pedidos.offer("Pedido #1");
        pedidos.offer("Pedido #2");
        pedidos.offer("Pedido #3");

        pedidos.offer("Pedido #4");
        System.out.println("Após adicionar #4: " + pedidos);

        pedidos.poll(); // Atende #1
        pedidos.poll(); // Atende #2
        System.out.println("Após atender 2: " + pedidos);
        System.out.println("Tamanho: " + pedidos.size());
        System.out.println("Vazia? " + pedidos.isEmpty() + "\n");

        // 2.3 – Verificação de prioridade simples
        System.out.println("2.3 – Fila de pacientes");
        Queue<String> pacientes = new LinkedList<>(Arrays.asList("Lucas", "Bruna", "José", "Ana"));
        pacientes.offer("Maria");
        System.out.println("Fila: " + pacientes);

        // Atender 3
        for (int i = 0; i < 3; i++) {
            System.out.println("Atendido: " + pacientes.poll());
        }

        System.out.println("Próximo: " + pacientes.peek());
        System.out.println("Restantes: " + pacientes + "\n");

        System.out.println("=== 3. Exercícios com Pilha ===\n");

        // 3.1 – Pilha de navegação
        System.out.println("3.1 – Pilha de navegação");
        Stack<String> navegacao = new Stack<>();
        navegacao.push("Home");
        navegacao.push("Produtos");
        navegacao.push("Carrinho");
        navegacao.push("Pagamento");

        System.out.println("Pilha: " + navegacao);
        System.out.println("Página atual: " + navegacao.peek());

        navegacao.pop(); // Sai de Pagamento
        navegacao.pop(); // Sai de Carrinho

        System.out.println("Pilha final: " + navegacao + "\n");

        // 3.2 – Pilha de números
        System.out.println("3.2 – Pilha de números");
        Stack<Integer> pilhaNumeros = new Stack<>();
        int[] nums = {2, 4, 6, 8, 10};
        for (int n : nums) pilhaNumeros.push(n);

        System.out.println("Pilha inicial: " + pilhaNumeros);

        // Desempilhar até sobrar 2
        while (pilhaNumeros.size() > 2) {
            pilhaNumeros.pop();
        }

        System.out.println("Topo: " + pilhaNumeros.peek());
        System.out.println("Tamanho: " + pilhaNumeros.size() + "\n");

        // 3.3 – Verificação de sequência invertida
        System.out.println("3.3 – Sequência invertida");
        int[] array = {7, 14, 21, 28};
        Stack<Integer> pilhaInversa = new Stack<>();
        for (int n : array) {
            pilhaInversa.push(n);
        }
        System.out.println("Empilhado: " + pilhaInversa);

        System.out.print("Desempilhando: ");
        while (!pilhaInversa.isEmpty()) {
            System.out.print(pilhaInversa.pop() + " ");
        }
        System.out.println("\n→ Ordem invertida confirmada!\n");

        System.out.println("=== 4. Exercícios integrados ===\n");

        // 4.1 – Sistema de edição com undo
        System.out.println("4.1 – Undo com pilha");
        Stack<String> operacoes = new Stack<>();
        operacoes.push("Digitar A");
        operacoes.push("Digitar B");
        operacoes.push("Digitar C");

        System.out.println("Operações: " + operacoes);
        operacoes.pop(); // Desfazer última
        System.out.println("Após undo: " + operacoes + "\n");

        // 4.2 – Controle de ônibus
        System.out.println("4.2 – Ônibus: fila + pilha");
        Queue<String> pessoas = new LinkedList<>(Arrays.asList("Pessoa 1", "Pessoa 2", "Pessoa 3"));
        Stack<String> malas = new Stack<>();
        malas.push("Mala A");
        malas.push("Mala B");
        malas.push("Mala C");

        // Atender 2 pessoas
        pessoas.poll();
        pessoas.poll();

        // Guardar 2 malas (já estão na pilha, mas vamos empilhar mais se quiser)
        malas.push("Mala D");
        malas.push("Mala E");

        System.out.println("Pessoas na fila: " + pessoas);
        System.out.println("Malas na pilha: " + malas + "\n");

        // 4.3 – Armazenamento híbrido com LinkedList
        System.out.println("4.3 – LinkedList como fila e pilha");
        LinkedList<Integer> listaHibrida = new LinkedList<>();
        listaHibrida.addFirst(10);  // início
        listaHibrida.addLast(20);   // final
        listaHibrida.push(30);      // topo (início)
        listaHibrida.pop();         // remove 30

        System.out.println("Lista final: " + listaHibrida + "\n");

        System.out.println("Todos os exercícios concluídos com sucesso!");
    }
}
