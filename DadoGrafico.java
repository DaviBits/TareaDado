import java.util.Random;

/**
 * Write a description of class DadoView here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class DadoGrafico{
       private Square Dado;
       private Circle pointOne, pointTwo,pointThree;
       private Circle pointFour, pointFive,pointSix, pointSeven;
       private int caraActual;
       private int tamaño=200;
       private int tamañoPunto=tamaño/8;
       private int DadoX=tamaño/8;
       private int DadoY=tamaño/8;
public DadoGrafico(){
    Dado= new Square();
    pointOne= new Circle();
    pointTwo= new Circle();
    pointThree= new Circle();
    pointFour= new Circle();
    pointFive= new Circle();
    pointSix= new Circle();
    Dado.duplicate(DadoX, DadoY, tamaño);
    Dado.changeColor("cream");pointSeven= new Circle();
    this.caraActual=0;

}

public void setX(int xPosition){this.DadoX=xPosition;}
public void setY(int yPosition){this.DadoY=yPosition;}
public int getTamaño(){return tamaño;}
public String toString(){return "numero de caras: "+ caraActual;}


    public void mostrarValor(int i) {
       Dado.duplicate(DadoX, DadoY, tamaño);
    Dado.changeColor("cream");

    switch(i) {
        case 1:
            pointFour.duplicate(DadoX+tamañoPunto*3+tamañoPunto/2, DadoY+tamañoPunto*3+tamañoPunto/2, tamañoPunto);
        pointFour.changeColor("wine");
        this.caraActual=1;
            break;
        case 2:
            pointOne.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto, tamañoPunto);
            pointOne.changeColor("wine");
            pointSeven.duplicate(DadoX + tamañoPunto*6, DadoY+tamañoPunto*6, tamañoPunto);
            pointSeven.changeColor("wine");
            this.caraActual=2;
            break;
        case 3:
            pointOne.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto, tamañoPunto);
            pointOne.changeColor("wine");
            pointFour.duplicate(DadoX+tamañoPunto*3+tamañoPunto/2, DadoY+tamañoPunto*3+tamañoPunto/2, tamañoPunto);
            pointFour.changeColor("wine");
            pointSeven.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto*6, tamañoPunto);
            pointSeven.changeColor("wine");
            this.caraActual=3;
            break;
        case 4:
            pointOne.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto, tamañoPunto);
            pointOne.changeColor("wine");
            pointTwo.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto*6, tamañoPunto);
            pointTwo.changeColor("wine");
            pointSix.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto*6, tamañoPunto);
            pointSix.changeColor("wine");
            pointSeven.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto, tamañoPunto);
            pointSeven.changeColor("wine");
            this.caraActual=4;
            break;
        case 5:
            pointOne.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto, tamañoPunto);
            pointOne.changeColor("wine");
            pointTwo.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto*6, tamañoPunto);
            pointTwo.changeColor("wine");
            pointFour.duplicate(DadoX+tamañoPunto*3+tamañoPunto/2, DadoY+tamañoPunto*3+tamañoPunto/2, tamañoPunto);
            pointFour.changeColor("wine");
            pointSix.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto*6, tamañoPunto);
            pointSix.changeColor("wine");
            pointSeven.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto, tamañoPunto);
            pointSeven.changeColor("wine");
            this.caraActual=5;
            
            break;
        case 6:
            Dado.duplicate(DadoX, DadoY, tamaño);
    Dado.changeColor("cream");
        pointOne.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto, tamañoPunto);
        pointOne.changeColor("wine");
        
        pointTwo.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto, tamañoPunto);
        pointTwo.changeColor("wine");

        pointThree.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto*3+tamañoPunto/2, tamañoPunto);
        pointThree.changeColor("wine");
        
        pointFive.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto*3+tamañoPunto/2, tamañoPunto);
        pointFive.changeColor("wine");

        pointSix.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto*6, tamañoPunto);
        pointSix.changeColor("wine");
        pointSeven.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto*6, tamañoPunto);
        pointSeven.changeColor("wine");
        this.caraActual=6;
            break;
        case 7:
            acomodar();
            break;
    }
}

    public void lanzar(){
        Random rnd =new Random();
        caraActual=rnd.nextInt(7);
    if (caraActual==0||caraActual==7){
        lanzar();
    }
    mostrarValor(caraActual);
    }
    
    public int getCaraActual(){
        return caraActual;
    }

   
   public void acomodar(){
        Dado.duplicate(DadoX, DadoY, tamaño);
    Dado.changeColor("cream");
        pointOne.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto, tamañoPunto);
        pointOne.changeColor("wine");
        
        pointTwo.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto, tamañoPunto);
        pointTwo.changeColor("wine");

        pointThree.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto*3+tamañoPunto/2, tamañoPunto);
        pointThree.changeColor("wine");
        
        pointFour.duplicate(DadoX+tamañoPunto*3+tamañoPunto/2, DadoY+tamañoPunto*3+tamañoPunto/2, tamañoPunto);
        pointFour.changeColor("wine");
        
        pointFive.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto*3+tamañoPunto/2, tamañoPunto);
        pointFive.changeColor("wine");

        pointSix.duplicate(DadoX+tamañoPunto, DadoY+tamañoPunto*6, tamañoPunto);
        pointSix.changeColor("wine");
        pointSeven.duplicate(DadoX+tamañoPunto*6, DadoY+tamañoPunto*6, tamañoPunto);
        pointSeven.changeColor("wine");
   
   }
   
   
}
