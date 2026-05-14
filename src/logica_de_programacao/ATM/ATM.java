package logica_de_programacao.ATM;

import javax.sound.midi.SysexMessage;
import java.util.Scanner;

public class ATM {
    static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int op = -1;
        double saldo = 0;
        double valor = 0;
        while (op != 0){
            System.out.println("=== ATM ===\n");
            System.out.println("Selecione a operação: ");
            System.out.println("1-Ver Saldo\n2-Depositar\n3-Sacar\n0-Sair\n");
            op = sc.nextInt();
            switch (op){
                case 1:
                    System.out.printf("Saldo: %.2f\n", saldo);
                    break;
                case 2:
                    System.out.println("Valor de Deposito: ");
                    valor = sc.nextDouble();
                    if(valor>0) {
                        saldo += valor;
                    }else {
                        System.out.println("Valor Inválido! Operação cancelada.");
                    }
                    System.out.printf("Saldo: %.2f\n", saldo);
                    break;
                case 3:
                    System.out.println("Valor de Saque: ");
                    valor = sc.nextDouble();
                    if (valor>saldo){
                        System.out.println("Saldo indisponível. Operação cancelada.");
                        break;
                    }
                    saldo -= valor;
                case 0:
                    break;

                default:
                    System.out.println("Operação inválida. Tente novamente.");



            }
        }
    }
}
