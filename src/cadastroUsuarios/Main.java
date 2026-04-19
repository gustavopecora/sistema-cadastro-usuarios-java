package cadastroUsuarios;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner leia = new Scanner(System.in);
		ArrayList<String> usuarios = new ArrayList<>();
		
		int opcao;
				
		do {
			System.out.println("\n=== SISTEMA DE CADASTRO ===");
			System.out.println("1 - Cadastrar Usuário");
			System.out.println("2 - Listar Usuários");
			System.out.println("3 - Atualizar Usuário");
			System.out.println("4 - Remover Usuário");
			System.out.println("0 - Sair");
			System.out.println("Escreva: ");
			
		opcao = leia.nextInt();
		leia.nextLine(); //limparbuffer
		
		switch (opcao) {
		
		case 1:
			System.out.println("Digite o Nome: ");
			String nome = leia.nextLine();
			usuarios.add(nome);
			System.out.println("Usuário Cadastrado");
			break;
		
		case 2:
			System.out.println("\n--- Lista de Usuários ---");
			for (int i = 0; i<usuarios.size(); i++) {
				System.out.println(i + " - " + usuarios.get(i));
			}
				break;
		case 3:
			System.out.println("Digite o índice do usuário: ");
			int indexAtualizar = leia.nextInt();
			leia.nextLine();
			
			System.out.println("Novo Nome: ");
			String novoNome = leia.nextLine();
			
			usuarios.set(indexAtualizar, novoNome);
			System.out.println("Atualizado com Sucesso!");
			break;
		
		case 4:
			System.out.println("Digite o índice para remover: ");
			int indexRemover = leia.nextInt();
			usuarios.remove(indexRemover);
			System.out.println("Removido com Sucesso!");
			break;
			
		case 0:
			System.out.println("Saindo...");
			break;
			
		default:
			System.out.println("Opção Inválida");
		}
		
		} while (opcao != 0);
		
		leia.close();
		
		}
		
		
		

	}
