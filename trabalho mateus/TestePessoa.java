public class TestePessoa {

    public static void main(String[] args) {

        Pessoa p1 = new Pessoa("Gabriel", 19, 1.87);

        System.out.println(p1);
        System.out.println("Maior de idade? " + p1.maiorDeIdade());
    }
}