import java.util.Scanner;

public class Main {
        public static void main(String[] args) {
            GerenciadorContatos gerenciador = new GerenciadorContatos();
            Scanner scanner = new Scanner(System.in);

            gerenciador.carregarContatosEmArquivo("contato.txt");

            while(true){
                System.out.println("Bem vindo ao gerenciador de contatos do Bruno\n Escolha abaixo uma das opções\n 1- Adicionar Contato\n 2- Listar todos os contatos\n 3 - Busque um contato especifico\n 4 - Deletar um contato \n 5 - Transformar em arquivo");
                int opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        try {
                            System.out.println("Digite o nome do contato: ");
                            String nomeContato = scanner.nextLine();
                            if(nomeContato.isEmpty()){
                                System.out.println("Nao pode ser vazio");
                                break;
                            }
                            System.out.println("Digite o email do contato: ");
                            String emailContato = scanner.nextLine();
                            if(emailContato.isEmpty()){
                                System.out.println("Nao pode ser vazio");
                                break;
                            }
                            System.out.println("Digite o telefone do contato: ");
                            String telefoneContato = scanner.nextLine();
                            if(telefoneContato.isEmpty()){
                                System.out.println("Nao pode ser vazio");
                                break;
                            }
                            System.out.println("Digite a data de nascimento do contato: ");
                            String nascimentoContato = scanner.nextLine();
                            if(nascimentoContato.isEmpty()){
                                System.out.println("Nao pode ser vazio");
                                break;
                            }
                            Contato contatoEncontrado = gerenciador.buscarContato(nomeContato);
                            if(contatoEncontrado != null){
                                    System.out.println("Nome do contato já cadastrado");
                                    break;
                            }
                            else{
                                gerenciador.adicionarContato(new Contato(nomeContato, emailContato, telefoneContato, nascimentoContato));
                                break;
                            }
                        }catch (java.util.InputMismatchException e){
                            System.out.println("Erro ao tentar adicionar o contato");
                            break;
                        }
                    case 2:
                        gerenciador.listarContatos();
                        break;

                    case 3:
                        System.out.println("Digite o nome do contato: ");
                        String nomeBuscar = scanner.nextLine();
                        Contato contatoEncontrado = gerenciador.buscarContato(nomeBuscar);
                        if (contatoEncontrado != null) {
                            System.out.println("Contato encontrado: " + contatoEncontrado);
                        } else {
                            System.out.println("Contato não encontrado.");
                        }
                        break;

                    case 4:
                        System.out.println("Digite o nome do contato: ");
                        String nomeRemover = scanner.nextLine();
                        Contato removerContato = gerenciador.removerContato(nomeRemover);
                        break;

                    case 5:
                        gerenciador.salvarContatosEmArquivo("contato.txt");
                        break;

                }

                System.out.println("\n\nRetornando ao menu\n\n");
            }
        }
    }

