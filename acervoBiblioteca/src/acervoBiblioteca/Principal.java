package acervoBiblioteca;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
	    // configura o padrão brasileiro (pt-BR) para aceitar caracteres e formatação do português
        Locale.setDefault(Locale.forLanguageTag("pt-BR"));
		Scanner entrada = new Scanner(System.in);
		
		//dados de login corretos usando constante(final) para que não possam ser alterados
		final String USUARIO_CORRETO = "bibliotecario";
		final String SENHA_CORRETA = "1234";
		
		int tentativas = 0;
		boolean autenticado = false;
		
		//área de login que bloqueia o acesso ao errar usuário ou senha 3 vezes
		while(tentativas < 3) {
		    System.out.println("====================================");
			System.out.println("ACERVO DE BIBLIOTECA / ÁREA DE LOGIN");
			System.out.println("====================================\n");
			System.out.print("Digite o seu usuário: ");
		    String usuario = entrada.nextLine();
		    
		    System.out.print("Digite a sua senha: ");
		    String senha = entrada.nextLine();
		    
		    if(usuario.equals(USUARIO_CORRETO) && senha.equals(SENHA_CORRETA)) {
		    	System.out.println("\nAcesso permitido! Bem-vindo ao acervo da biblioteca.\n");
		    	autenticado = true;
		    	// break interrompe o laço while porque o login deu certo
		    	break;
		    }else {
		    	tentativas++;
		    	int restantes = 3 - tentativas;
		    	if(restantes > 0) {
		    		System.out.println("Erro: Usuário ou senha inválidos. Tentativas restantes: " + restantes + "\n");
		    	}
		    }
		    
		}
		
		if(!autenticado) {
			System.out.print("Sistema bloqueado! Tentativa de login atingiu o limite de 3 tentativas.");
			entrada.close();
			// encerra o método main e fecha o sistema
			return;
		}
        // lista (ArrayList) para armazenamento dos dados (livros) usando a classe Livro criada
        ArrayList<Livro> acervo = new ArrayList<>();
        
        //menu principal que roda até que o usuário escolha a opção 4 (sair) para encerrar o sistema
        int opcao = 0;
        while(opcao != 4){
            System.out.println("===============================");
            System.out.println("      ACERVO DE BIBLIOTECA     ");
            System.out.println("===============================\n");
            System.out.println("1. Incluir Livro");
            System.out.println("2. Consultar Livro");
            System.out.println("3. Relatório do Acervo");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            
            // try-catch usado para evitar que o sistema trave caso o usuário digite letras no lugar de números
            try{
                opcao = entrada.nextInt();
                entrada.nextLine(); // serve para limpar o buffer (o Enter que sobra do nextInt)
            }catch(InputMismatchException e){
                System.out.println("\nAlerta: Digite apenas números de 1 a 4.");
                entrada.nextLine();// limpa o que foi digitado errado
                continue; // volta direto para o início do menu
            }
            if(opcao == 1){
                //opção para incluir novos dados(Livros)
                System.out.println("\n===============================");
                System.out.println("     CADASTRAR NOVO LIVRO      ");
                System.out.println("===============================\n");
                 try {
                    System.out.print("Código do livro (número): ");
                    int codigo = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Título do livro: ");
                    String titulo = entrada.nextLine();

                    System.out.print("Autor(a): ");
                    String autor = entrada.nextLine();

                    System.out.print("Categoria (ex: Ficção, Técnico, Romance): ");
                    String categoria = entrada.nextLine();

                    Livro novoLivro = new Livro(codigo, titulo, autor, categoria);
                    acervo.add(novoLivro);

                    System.out.println("Livro cadastrado no acervo com sucesso!\n");
                } catch (InputMismatchException e) {
                    System.out.println("Erro: O código deve ser um número inteiro.\n");
                    entrada.nextLine();
                }

            }else if(opcao == 2){
             //opção para consultar os dados (livros) pelo código
             System.out.println("\n===============================");
             System.out.println("        CONSULTAR LIVRO       ");
             System.out.println("===============================\n");
                //isEmpty é o método que verifica se a lista acervo está vazia
                if (acervo.isEmpty()) {
                    System.out.println("O acervo está vazio no momento.\n");
                } else {
                    System.out.print("Digite o código do livro para buscar: ");
                    // trim remove espaços extras antes ou depois do código digitado
                    String termoBusca = entrada.nextLine().trim();
                    boolean encontrado = false;
                    
                    // for-each que percorre cada livro guardado no acervo usando a variável l
                    for (Livro l : acervo) {
                        // converte o código (int) do livro para texto para comparar com o que foi digitado
                        if (String.valueOf(l.getCodigo()).equals(termoBusca)) {
                            System.out.println("\nLivro Encontrado:");
                            System.out.println("Código: " + l.getCodigo());
                            System.out.println("Título: " + l.getTitulo());
                            System.out.println("Autor: " + l.getAutor());
                            System.out.println("Categoria: " + l.getCategoria() + "\n");
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Nenhum livro encontrado com o código informado.\n");
                    }
                }

            }  else if (opcao == 3) {
                //opção que gera o relatório de saída exibindo todos os dados (livros) armazenados na lista (acervo)
                System.out.println("\n===============================");
                System.out.println("      RELATÓRIO DO ACERVO      ");
                System.out.println("===============================\n");
                if (acervo.isEmpty()) {
                    System.out.println("Nenhum livro cadastrado até o momento.\n");
                } else {
                    // for-each que percorre toda a lista acervo pegando um livro por vez na variável l
                    for (Livro l : acervo) {
                        System.out.println("Cód: " + l.getCodigo() + 
                                           " | Título: " + l.getTitulo() + 
                                           " | Autor: " + l.getAutor() + 
                                           " | Categoria: " + l.getCategoria());
                    }
                    System.out.println("----------------------------------");
                    System.out.println("Total de livros cadastrados no acervo: " + acervo.size() + "\n");
                }

            }else if (opcao == 4) {
                // opção para encerrar sistema(sair)
                System.out.println("\nEncerrando o sistema da biblioteca. Até logo!");

            }  else {
                // Validação para qualquer número diferente de 1, 2, 3 ou 4
                System.out.println("\nAlerta: Opção inválida! Escolha entre 1 e 4.\n");
            }
        }
        entrada.close();
        }
}

