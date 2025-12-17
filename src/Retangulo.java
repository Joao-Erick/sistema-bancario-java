public class Retangulo {

    private double largura = 1.0;
    private double altura = 1.0;

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }
    public double getLargura() {
        return largura;
    }
    public void setLargura(double largura) {
        if(largura>0.0 && largura<20.0){
            this.largura = largura;
        }
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        if(altura>0.0 && altura<20.0){
            this.altura = altura;
        }
    }
    public double getArea(){
        return largura*altura;
    }
    public double getPerimetro(){
        return (largura+altura)*2;
    }

}
