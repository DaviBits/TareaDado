
/**
 * Write a description of class JuegoDados here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class JuegoDados
{
   DadoGrafico dado1;
   DadoGrafico dado2;
   DadoGrafico dado3;
   
   public JuegoDados(){
       dado1=new DadoGrafico();
       dado2=new DadoGrafico();
       dado2.setX(dado2.getTamaño()+dado2.getTamaño()/2);
       dado2.mostrarValor(dado2.getCaraActual());
       dado3=new DadoGrafico();
       dado3.setX(dado3.getTamaño()*3);
       dado3.mostrarValor(dado3.getCaraActual());
   }
   
   public void lanzarDados(){
       dado1.lanzar();
       dado2.lanzar();
       dado3.lanzar();
       mostrarInfo();
   }
   
   public boolean sonIguales(){
    return dado1.getCaraActual()==dado2.getCaraActual()&&dado2.getCaraActual()==dado3.getCaraActual();
    }
    
    public int sumarTodasLasCaras(){
    return dado1.getCaraActual()+dado2.getCaraActual()+dado3.getCaraActual();
    }
    
    public void mostrarInfo(){
        System.out.println("Info dado1: "+dado1);
        System.out.println("Info dado2: "+dado2);
        System.out.println("Info dado3: "+dado3);
        System.out.println("La suma de todos los dados son: "+ sumarTodasLasCaras());
        if(sonIguales()||sumarTodasLasCaras()>14){
            System.out.println("GANASTE!!");
        }else{
            System.out.println("PERDISTE!!");
        }
    }
}
