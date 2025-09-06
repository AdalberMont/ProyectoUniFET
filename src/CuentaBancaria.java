
public class CuentaBancaria {
    private double saldo;

    public void depositar(double cantidadDepositada){
        this.saldo = this.saldo+cantidadDepositada;
    }

    public String retirar(int cantidadARetirar){
        String mensaje = new String();
        if (saldo>=cantidadARetirar){
             saldo = saldo-cantidadARetirar;
             mensaje = "Plata retirada";
        }else{
            mensaje = "Saldo insuficiente";
        }
        return mensaje;
    }

    public double getSaldo(){
        return this.saldo;
    }

}
