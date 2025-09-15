import java.io.*;
import java.util.ArrayList;

public class GerenciadorContatos {
        public ArrayList<Contato> contatos;
        public int proximaPosicao;

        public GerenciadorContatos(){
            this.contatos = new ArrayList<Contato>();
            proximaPosicao = 0;
        }

        public void adicionarContato(Contato novoContato){
         this.contatos.add(novoContato);
         System.out.println("Contato adicionado com sucesso");
        }

        public void listarContatos(){
            for(Contato contatoAtual : contatos){
                System.out.println(contatoAtual);
            }
        }

        public Contato buscarContato(String nome){
            for(Contato contatoAtual : contatos){
                if (contatoAtual.getNome().equals(nome)){
                    return contatoAtual;
                }
            }
            return null;
        }

        public  Contato removerContato(String nome){
            for(int i = 0; i < contatos.size(); i++){
                Contato contatoAtual = contatos.get(i);

                if(contatoAtual.getNome().equals(nome)){
                   contatos.remove(i);
                    System.out.println("Contato " + nome + " removido");
                    return contatoAtual;
                }
            }
            System.out.println("Contato não encontrado");
            return null;
        }

        public void salvarContatosEmArquivo(String nomeArquivo) {
            try{
                FileWriter fileWriter = new FileWriter("contato.txt");
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

                for(Contato contatoAtual : contatos){
                    String linha = contatoAtual.getNome() + ", " + contatoAtual.getIdade() + ", " + contatoAtual.getEmail() + ", " + contatoAtual.getTelefone();
                    bufferedWriter.write(linha);
                    bufferedWriter.newLine();
                }
                bufferedWriter.close();
                System.out.println("Contatos Salvos");
            }
            catch(IOException e){
                System.out.println("Erro");
                }
        }

        public void carregarContatosEmArquivo(String nomeArquivo) {
           try {
               FileReader fileReader = new FileReader(nomeArquivo);
               BufferedReader bufferedReader = new BufferedReader(fileReader);
               String linha;
               while ((linha = bufferedReader.readLine()) != null) {
                   String dados[] = linha.split(",");

                   String nome = dados[0].trim();
                   String idade = dados[1].trim();
                   String email = dados[2].trim();
                   String telefone = dados[3].trim();

                 adicionarContato(new Contato(nome, email, telefone, idade));
               }
               System.out.println("Contatos carregados com sucesso de " + nomeArquivo);
               bufferedReader.close();
               }
           catch (IOException e){
               System.out.println("Erro ao carregar contatos: " + e.getMessage());
           }
        }

}