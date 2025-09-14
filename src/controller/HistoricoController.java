package controller;

import br.com.fatec.ed.pilhasString.Pilha;

public class HistoricoController {

	public HistoricoController() {
		super();
	}
	
	public void inserirHistorico(Pilha p, String site) {
		if(site.contains("https://")) {
			if(site.contains("www.")) {
				p.push(site);
			}
		}else {
			System.err.println("Endereço web inválido");
		}
	}
	
	public void removerHistorico(Pilha p) throws Exception {
		if(p.isEmpty()) {
			System.err.println("Historico vazio.");
		}else {
			String site = p.pop();
			System.out.println("Endereço '"+site+"' removido.");
			if(p.isEmpty()) {
				System.out.println("Não há mais histórico.");
			}
		}
	}
	
	public void consultarHistorico(Pilha p) throws Exception {
		if(p.isEmpty()) {
			System.err.println("Historico vazio.");
		}else {
			System.out.println(p.top());
		}
	}

}
