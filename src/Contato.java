public class Contato {
    String nome;
    String email;
    String dataNascimento;
    String telefone;

    public String toString() {
        return "Contato{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", idade=" + dataNascimento +
                ", telefone='" + telefone + '\'' +
                '}';
    }

    public Contato(String nome, String email, String idade, String telefone){
        this.nome = nome;
        this.email = email;
        this.dataNascimento = idade;
        this.telefone = telefone;

    }

    public String getNome(){
        return this.nome;
    }

    public String getEmail(){
        return this.email;
    }

    public String getIdade(){return this.dataNascimento;}

    public String getTelefone(){
        return this.telefone;
    }

}


