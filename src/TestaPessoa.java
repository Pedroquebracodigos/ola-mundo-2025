public class TestaPessoa {
    public static void main(String[] args) {
        // Classe objeto = new classe
        //Linha abaixo cria (instancia) o objeto olá
        Pessoa ze = new Pessoa();
        ze.nome = "Zé da Silva";
        ze.idade = 30;
        System.out.println(ze.nome);
        System.out.println(ze.idade);

        //Cria um oobjeto "pedro", preenche os atributos e os imprime
        Pessoa pedro = new Pessoa();
        ze.nome = "Pedro A. Zardo";
        ze.idade = 19;
        System.out.println(ze.nome);
        System.out.println(ze.idade);
    }
}
