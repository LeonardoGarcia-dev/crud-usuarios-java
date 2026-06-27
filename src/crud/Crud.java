
package crud;

import java.util.Scanner;

public class Crud {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        UserService service = new UserService();
        
        int opcao;
        
        do {
            System.out.println("\n==== MENU ====");
            System.out.println("\n1 - Cadastrar usuario");
            System.out.println("2 - Listar usuarios");
            System.out.println("3 - Atualizar usuario");
            System.out.println("4 - Deletar usuario");
            System.out.println("0 - Sair\n");
            
            opcao = entrada.nextInt();
            entrada.nextLine(); // Limpar buffer teclado
            
            switch(opcao) {
                
                //CREATE
                case 1:
                    System.out.println("\nNome:");
                    String nome = entrada.nextLine();
                    
                    System.out.println("\nE-mail:");
                    String email = entrada.nextLine();
                    
                    System.out.println("\nContato:");
                    String telefone = entrada.nextLine();
                    
                    User u = new User (nome, email, telefone);
                    service.adicionarUser(u);
                    
                    break;
                
                    
                //READ 
                case 2:
                    service.listarUsers();
                    break;
                    
                    
                //UPDATE 
                case 3:
                    System.out.println("Digite o índice: ");
                    int i = entrada.nextInt();
                    entrada.nextLine();
                    
                    System.out.println("Novo nome: ");
                    String novoNome = entrada.nextLine();
                    
                    System.out.println("Novo e-mail: ");
                    String novoEmail = entrada.nextLine();
                    
                    System.out.println("Novo telefone: ");
                    String novoTelefone = entrada.nextLine();
                    
                    service.atualizarUser(i, novoNome, novoEmail, novoTelefone);
                    
                    break;
                    
                    
                //DELETE 
                case 4:
                    
                    System.out.println("Digite o índice: ");
                    int remover = entrada.nextInt();
                    
                    service.removerUser(remover);
                    
                    break;
         
            }
            }while(opcao !=0);
        
            entrada.close();
        }
    }
    

