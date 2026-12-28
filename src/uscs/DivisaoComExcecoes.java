package material.excecao;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisaoComExcecoes {
   
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);        
        try{
            
            System.out.print("Digite o numerador: ");
            int numerador = s.nextInt();
            
            System.out.print("Digite o denominador: ");
            int denominador = s.nextInt();
            
            int resultado = numerador / denominador;            
            System.out.println("Resultado da divisão: " + resultado);
            
        } catch (ArithmeticException e) {
            System.out.println("Erro não é possível dividir por zero.");
            
        } catch (InputMismatchException e) {
            System.out.println("Erro: você deve digitar apenas números inteiros.");
            
        } finally {
            s.close();
        }
    }    
}
