
package crud;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    // Lista que armazena os usuários cadastrados em memória
	List <User> usuarios = new ArrayList<>();
   
	/**
	 * Adiciona um novo usuário à lista
	 * @param u objeto Usuario a ser adicionado
	 */
	public void adicionarUser(User u) {
		usuarios.add(u);
                
	}
	
	/**
	 * Lista todos os usuários cadastrados no console
	 */
	public void listarUsers() {
		for (User u : usuarios){
			System.out.println("----------------------");
			System.out.println("Nome: " + u.getNome());
			System.out.println("Email: " + u.getEmail());
			System.out.println("Numero: " + u.getNumero());
			System.out.println("----------------------");
		}
	}
		
	/**
	 * Atualiza os dados de um usuário existente com base no índice da lista
	 * 
	 * @param indice posição do usuário na lista
	 * @param novoNome novo nome a ser atualizado
	 * @param novoEmail novo email a ser atualizado
	 * @param novoNumero novo número de telefone a ser atualizado
	 */
		public void atualizarUser(int indice, String novoNome, String novoEmail, String novoNumero) {
			if(indice >= 0 && indice < usuarios.size()) {
				User u = usuarios.get(indice);
				u.setNome(novoNome);
				u.setEmail(novoEmail);
				u.setNumero(novoNumero);
				System.out.println("Usuário atualizado com sucesso!!!");
			} else {
				System.out.println("Índice inválido!");
			}
		}
		
		/**
		 * Remove um usuário da lista com base no índice informado
                 * 
		 * @param indice posição do usuário a ser removido
		 */
		public void removerUser(int indice) {
			if (indice > 0 && indice < usuarios.size()) {
				usuarios.remove(indice);
				System.out.println("Usuário deletado com sucesso!");
			} else {
				System.out.println("Índice inválido!");
			}
		}
}
