package view;  
// Define que esta classe pertence ao pacote 'view'.
// No padrão MVC, o pacote 'view' contém as telas ou interfaces de interação com o usuário.
// Pode ser uma tela gráfica (JFrame) ou, neste caso, uma interface simples via JOptionPane.

import a4e1.A4E1.;  // Importa a classe PessoaController (camada de controle, regras de negócio).
import model.Pessoa;                 // Importa a classe Pessoa (entidade de dados, camada Model).
import util.Msg;                     // Importa a classe Msg (classe utilitária para exibir mensagens na tela).

public class PessoaCadastro {  
// Declara a classe pública PessoaCadastro, que representa a tela ou módulo de cadastro de pessoas.

    public static void main(String[] args) {
        // Método principal (ponto de entrada do programa).
        // Aqui será executado o fluxo de cadastro de uma nova pessoa.

        // Solicita ao usuário o código da pessoa e converte o texto digitado em número inteiro.
        int codigo = Integer.parseInt(Msg.input("Código:"));

        // Solicita ao usuário o nome da pessoa.
        String nome = Msg.input("Nome:");

        // Solicita ao usuário o CPF da pessoa.
        String cpf = Msg.input("CPF:");

        // Cria um novo objeto 'Pessoa' com os dados informados pelo usuário.
        Pessoa pessoa = new Pessoa(codigo, nome, cpf);

        // Chama o método 'cadastrar' da classe PessoaController para salvar a pessoa.
        // O método retorna 'true' se o cadastro foi bem-sucedido e 'false' caso contrário.
        if (PessoaController.cadastrar(pessoa)) {
            // Se o retorno for verdadeiro, exibe uma mensagem de sucesso.
            Msg.info("Sucesso ao cadastrar!");
        } else {
            // Se o retorno for falso, exibe uma mensagem de erro.
            Msg.erro("Erro ao cadastrar!");
        }
    }
}