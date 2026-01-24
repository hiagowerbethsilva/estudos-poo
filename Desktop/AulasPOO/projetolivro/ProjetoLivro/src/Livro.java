public class Livro implements Publicacao {
    private String titulo;
    private boolean aberto;
    private String autor;
    private int totalpaginas;
    private Pessoa leitor;
    private int pagAtual;
    
    public String detahes() {
        return "Livro [titulo=" + titulo + ", aberto=" + aberto + ", autor=" + autor + ", totalpaginas=" + totalpaginas
                + ", leitor=" + leitor.getNome() + "]";
    }

    public Livro(String titulo, String autor, int totalpaginas, Pessoa leitor) {
        this.titulo = titulo;
        this.autor = autor;
        this.totalpaginas = totalpaginas;
        this.leitor = leitor;
        this.aberto = false;
        this.pagAtual = 0;
    }
    
    public int getPagAtual() {
        return pagAtual;
    }

    public void setPagAtual(int pagAtual) {
        this.pagAtual = pagAtual;
    }


    public boolean getAberto() {
        return aberto;
    }


    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }


    public String getAutor() {
        return autor;
    }


    public void setAutor(String autor) {
        this.autor = autor;
    }


    public int getTotalpaginas() {
        return totalpaginas;
    }


    public void setTotalpaginas(int totalpaginas) {
        this.totalpaginas = totalpaginas;
    }


    public Pessoa getLeitor() {
        return leitor;
    }


    public void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }




    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void abrir() {
        this.aberto = true;
    }

    @Override
    public void fechar() {
        this.aberto = false;
    }

    @Override
    public void folhear(int p) {
       this.pagAtual = p;
    }

    @Override
    public void avancarPag() {
        this.pagAtual++;
    }

    @Override
    public void voltarPag() {
        this.pagAtual--;
    }


}