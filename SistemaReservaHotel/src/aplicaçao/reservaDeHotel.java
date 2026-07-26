package aplicaçao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entidade.Quarto;

public class reservaDeHotel {

	public static void main(String[] args) {
		Scanner entrada=new Scanner(System.in);
		List<Quarto> quarto=new ArrayList<>();
		int opçao;
		boolean encontrar;
		int reservar;
		do {
			System.out.println("==========MENU==========");
			System.out.println(" 1-CADASTRAR QUARTO\n 2-RESERVA QUARTO\n 3-LIBERAR QUARTO\n 4-LISTAR QUARTO DISPONIVEL\n 5-LISTAR TODOS OS QUARTOS\n 6-SAIR");
			System.out.println("Ecolhe opção:");
			opçao=entrada.nextInt();
			entrada.nextLine();
			switch(opçao){
			case 1:
			System.out.print("Numero do quarto:");
			int numero=entrada.nextInt();
			entrada.nextLine();
			System.out.print("Tipo de quarto\nLUXO\nCASAL\nSOLTEIRO\n:");
			String quartos=entrada.nextLine();
			
			quarto.add(new Quarto(numero,quartos) );
			System.out.println("Quarto cadastrado com sucesso!");
			System.out.println();
		    break;
			case 2:
				System.out.print("Informe o numero dequarto que desejas reservar:");
				 reservar=entrada.nextInt();
				entrada.nextLine();
				 encontrar=false;
				for(Quarto quart:quarto) {
					if(quart.getNumero()==reservar) {
						encontrar=true;
						if(quart.isDisponivel()) {
							quart.reservar();
							System.out.println("Quarto reservado com sucesso!");
						}
						
						else {
							System.out.println("Quarto ocupado!");
					}
					}
					}
				
				break;
			case 3:
				System.out.print("Informe o numero dequarto que desejas liberar:");
				 reservar=entrada.nextInt();
				entrada.nextLine();
				encontrar=false;
				for(Quarto quart:quarto) {
					if(quart.getNumero()==reservar) {
						encontrar=true;
						if(!quart.isDisponivel()) {
							quart.liberar();
							System.out.println("Quarto liberado");
						}
						
						else {
							System.out.println("Quarto nao encontrado!");
					}
					}
					}
				
				break;
			case 4:
				System.out.println("==========QUARTOS DISPONIVEL==========");
				for(Quarto quart:quarto) {
					if(quart.isDisponivel()) {
						System.out.println(quart);
					}
				}
				break;
			case 5:
				System.out.println("=====QUARTOS CADASTRADOS=====");
				for(Quarto quart:quarto) {
					System.out.println(quart);
					System.out.println();
				}
				break;
		
			}
		}while(opçao!=6);
		entrada.close();
	}

}
