public class ContaBanco {
    
    public int numConta;
    protected String tipo;
    private String dono;
    private float saldo;
    private boolean status;

    public void estadoAtual(){
        System.out.println("------------------------------");
        System.out.println("Conta: " + this.getnumConta());
        System.out.println("Tipo: " + this.getTipo());
        System.out.println("Dono: " + this.getDono());
        System.out.println("Saldo: " + this.getSaldo());
        System.out.println("Status: " + this.getStatus());
        
                                             
    }

    public void abrirConta( String t){
       this.setTipo(t);
       this.setStatus(true);
       if (t.equals("CC")){
           this.setSaldo(50);

       }else if (t.equals("CP")){
           this.setSaldo(150);
       } 
        
    }

    public void fecharConta(){
        if (this.getSaldo() > 0){
            System.out.println("faça um saque antes de fechar a conta");
        
        } else if (this.getSaldo() < 0) {
            System.out.println("não é possivel fechar a conta com saldo negativo");
       
        } else{
            this.setStatus(false);
            System.out.println("conta fechada");
        }  
    }
    
    public void depositar(float v) {
    if (this.getStatus()) {
        this.setSaldo(this.getSaldo() + v);
        System.out.println("Depósito realizado com sucesso na conta:" + getDono());
    } else {
        System.out.println("Impossível depositar em uma conta fechada");
    }
}


    public void sacar(float v){
        if(this.getStatus()){
            if (this.getSaldo() >= v){
                this.setSaldo(getSaldo() - v);
            } else {
                System.out.println("Saldo insuficiente");
            }
        }else {
            System.out.println("Impossivel sacar de uma conta fechada");
        }

    }

    public void pagarMensal(){
        int v = 0;
        if("CC".equals(this.getTipo())){
            v = 12;
       } else if ("CP".equals(this.getTipo())){
            v = 20;
       }
       if (this.getStatus()){
        this.setSaldo(this.getSaldo() - v);
        System.out.println("Mensalidade paga por:" + this.getDono());
       } else {
        System.out.println("Impossivel pagar uma conta fechada ");
       }
    }

    //metodos especiais

    public ContaBanco(){
        this.saldo = 0;
        this.status = false;
    }
    

    public void setnumConta(int n){
        this.numConta = n;
    }

    public int getnumConta(){
        return this.numConta;

    }

    public void setTipo(String tipo){
        this.tipo = tipo;
    }

    public String getTipo(){
        return this.tipo;
    }

    public void setDono( String dono){
        this.dono = dono;
    }

    public String getDono(){
        return this.dono;
    }

    public void setSaldo(float saldo){
        this.saldo = saldo;
    }

    public float getSaldo(){
        return this.saldo;
    }

    public void setStatus( boolean status){
        this.status = status;
    }

    public boolean getStatus(){
        return this.status;
    }

}
