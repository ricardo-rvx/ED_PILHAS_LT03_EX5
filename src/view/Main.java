package view;

import java.util.Scanner;

import br.com.fatec.ed.pilhasString.Pilha;
import controller.HistoricoController;

public class Main {

	public static void main(String[] args) throws Exception {
		HistoricoController hc = new HistoricoController();
		Scanner sc = new Scanner(System.in);
		Pilha historico = new Pilha();
		String opc = "";
		int op = 0;
		while(!opc.equalsIgnoreCase("exit")) {
			System.out.print("Escolha uma opção: \n 1 - Pesquisar \n 2 - Remover ultimo \n 3 - Consultar histórico \n > ");
			try{
				opc = sc.nextLine();
				op = Integer.parseInt(opc);
			}catch(Exception e) {
				if(opc.equalsIgnoreCase("exit")) {
					break;
				}else {
					System.out.println("Opcao invalida.");
					continue;
				}
			}
			switch (op) {
			case 1: 
				System.out.print("Google: ");
				opc = sc.nextLine();
				if(opc.equalsIgnoreCase("exit")) {break;}
				hc.inserirHistorico(historico, opc);
				break;
			case 2: hc.removerHistorico(historico);
				break;
			case 3: hc.consultarHistorico(historico);
				break;
			default: System.out.println("Opção inválida.");
				break;
			}
		}
		System.out.println("Programa finalizado.");
		
	}

}
