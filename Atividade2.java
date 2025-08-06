import java.util.Scanner;
public class Atividade2 {
    public static void main(String[] args){
        Scanner scanner=new Scanner (System.in);
        System.out.println("Digite a temperatura em celsius");
        double celsius= scanner.nextDouble();
        double fahreit= ((celsius*9/5)+ 32);
        double kelvin= (celsius+273.15);
        System.out.println("temperatura em celsius:"+celsius);
        System.out.println("temperatura em fahreit:"+fahreit);
        System.out.println("temperatura em kelvin:"+kelvin);
    }
}
