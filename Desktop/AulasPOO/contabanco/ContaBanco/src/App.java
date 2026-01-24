public class App {
    public static void main(String[] args) {
        ContaBanco p1 = new ContaBanco();
        p1.setnumConta(1111);
        p1.setDono("jubileu");
        p1.abrirConta("CC");

        ContaBanco p2 = new ContaBanco();
        p2.setnumConta(2222);
        p2.setDono("creuza");
        p2.abrirConta("CP");
        p2.pagarMensal();


        p1.estadoAtual();
        p2.estadoAtual();

    }
}
