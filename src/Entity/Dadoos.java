package Entity;
public class Dadoos {

    public String Retangule = "";
    public double height, width;

    public double Area(){
        return height * width;
    }
    public double Perimeter(){
        return 2 * (height + width);
    }
    public double Diagonal(){
        return Math.sqrt(Math.pow(height, 2)+(Math.pow(width, 2)));
    }
    public String toString(){
        return Retangule
                + "Area: "
                + String.format("%.2f%n",Area())
                + "Perimeter: "
                + String.format("%.2f%n", Perimeter())
                + "Diagonal: "
                + String.format("%.2f", Diagonal());
    }

}

