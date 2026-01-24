public class Leitura {
    public static void main(String [] args){
        Pessoa[] p = new Pessoa[2];
        Livro[] l = new Livro[3];

        p[0] = new Pessoa("joao", 25, "M");
        p[1] = new Pessoa("maria", 23,"F");

        l[0] = new Livro("jujutsu kaisen", "gege akutame", 2000, p[0]);
        l[1] = new Livro("naruto", "masashi kishimoto", 1000, p[0]);
        l[2] = new Livro("lilly grover", "o lado feio do amor", 20000,p[1]);

        System.out.println(l[2].detahes());
    }
}
