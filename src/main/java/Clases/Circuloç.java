package Clases;

import java.awt.Color;

public class Circuloç extends Forma{
    double radio;

    public Circuloç(double radio, Color color) {
        super(color);
        this.radio = radio;
    }
    public double area(){
        return Math.PI*Math.pow(radio, 2);
    }
    public double périmetro(){
        return (Math.PI*2)*radio;
    }

    public double getradio() {
        return radio;
    }

    public Color getColor() {
        return color;
    }
    
}
