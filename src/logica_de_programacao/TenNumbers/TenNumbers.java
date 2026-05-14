package logica_de_programacao.TenNumbers;

import java.util.Arrays;
import java.util.Scanner;

public class TenNumbers {
        static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int[] nums = new int[10];
            int op = -1;
            for (int i = 0; i < 10; i++) {
                System.out.printf("Digite o número da posição %d: ", i );
                nums[i] = sc.nextInt();
                System.out.println();
            }

            Arrays.sort(nums);

            while(op != 0){
                System.out.println("--- 10 nums ---");
                System.out.println("Selecione uma opção: ");
                System.out.println("1- Maior num\n2-Menor num\n3-Média\n4-Pares\n5-Mostrar nums\n0-Sair.");
                op = sc.nextInt();
                System.out.println();

                switch(op){
                    case 1:
                        System.out.println(nums[9]);
                        break;
                    case 2:
                        System.out.println(nums[0]);
                        break;
                    case 3:
                        media(nums);
                        break;
                    case 4:
                        pares(nums);
                        break;
                    case 5:
                        for (int i = 0; i < nums.length; i++) {
                            System.out.print(nums[i]+ " | ");
                        };
                        System.out.println();
                        System.out.println();
                        System.out.println();

                    case 0:
                        break;
                    default:
                        System.out.println("Operação inválida");

                }
            }
        }
        static void media(int[] nums){
            int sum = 0;
            int media = 0;
            for (int i = 0; i < nums.length; i++) {
                sum += nums[i];

            }
            media = sum/ nums.length;
            System.out.println(media);
        }

        static void pares(int[] nums){
            int count = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] % 2 == 0){
                    count++;
                }
            }
            System.out.println(count);
        }
    }


