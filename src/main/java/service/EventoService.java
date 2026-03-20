package service;

import java.util.Scanner;
import java.time.LocalDate;
import java.io.File;
import java.time.LocalDateTime;
import java.util.List;
import dao.EventoDAO;
import model.Evento;
import spark.Request;
import spark.Response;


public class EventoService {

	private EventoDAO eventoDAO = new EventoDAO();
	private String form;
	private final int FORM_INSERT = 1;
	private final int FORM_DETAIL = 2;
	private final int FORM_UPDATE = 3;
	private final int FORM_ORDERBY_ID = 1;
	private final int FORM_ORDERBY_NOME = 2;
	private final int FORM_ORDERBY_PRECO = 3;
	
	
	public EventoService() {
		makeForm();
	}

	
	public void makeForm() {
		makeForm(FORM_INSERT, new Evento(), FORM_ORDERBY_NOME);
	}
	
	public void makeForm(int orderBy) {
		makeForm(FORM_INSERT, new Evento(), orderBy);
	}
	
	public void makeForm(int tipo, Evento evento, int orderBy) {
		String nomeArquivo = "form2.html";
		form = "";
		try{
			Scanner entrada = new Scanner(new File(nomeArquivo));
		    while(entrada.hasNext()){
		    	form += (entrada.nextLine() + "\n");
		    }
		    entrada.close();
		}  catch (Exception e) { System.out.println(e.getMessage()); }
		
		String umEvento = "";
		if(tipo != FORM_INSERT) {
			umEvento += "\t<table width=\"80%\" bgcolor=\"#f3f3f3\" align=\"center\">";
			umEvento += "\t\t<tr>";
			umEvento += "\t\t\t<td align=\"left\"><font size=\"+2\"><b>&nbsp;&nbsp;&nbsp;<a href=\"/evento/list/1\">Novo Evento</a></b></font></td>";
			umEvento += "\t\t</tr>";
			umEvento += "\t</table>";
			umEvento += "\t<br>";			
		}
		
		if(tipo == FORM_INSERT || tipo == FORM_UPDATE) {
			String action = "/evento/";
			String name, nome, buttonLabel;
			if (tipo == FORM_INSERT){
				action += "insert";
				name = "Inserir Evento";
				nome = "Festival de Cinema";
				buttonLabel = "Inserir";
			} else {
				action += "update/" + evento.getID();
				name = "Atualizar Evento (ID " + evento.getID() + ")";
				nome = evento.getNome();
				buttonLabel = "Atualizar";
			}
			umEvento += "\t<form class=\"form--register\" action=\"" + action + "\" method=\"post\" id=\"form-add\">";
			umEvento += "\t<table width=\"80%\" bgcolor=\"#f3f3f3\" align=\"center\">";
			umEvento += "\t\t<tr>";
			umEvento += "\t\t\t<td colspan=\"3\" align=\"left\"><font size=\"+2\"><b>&nbsp;&nbsp;&nbsp;" + name + "</b></font></td>";
			umEvento += "\t\t</tr>";
			umEvento += "\t\t<tr>";
			umEvento += "\t\t\t<td colspan=\"3\" align=\"left\">&nbsp;</td>";
			umEvento += "\t\t</tr>";
			umEvento += "\t\t<tr>";
			umEvento += "\t\t\t<td>&nbsp;Nome: <input class=\"input--register\" type=\"text\" name=\"nome\" value=\""+ nome +"\"></td>";
			umEvento += "\t\t\t<td>Preco: <input class=\"input--register\" type=\"text\" name=\"preco\" value=\""+ evento.getPreco() +"\"></td>";
			umEvento += "\t\t\t<td>Descrição: <input class=\"input--register\" type=\"text\" name=\"descricao\" value=\""+ evento.getDescricao() +"\"></td>";
			umEvento += "\t\t</tr>";
			umEvento += "\t\t<tr>";
			umEvento += "\t\t\t<td>&nbsp;Data de início: <input class=\"input--register\" type=\"text\" name=\"dataInicio\" value=\""+ evento.getDataInicio().toString() + "\"></td>";
			umEvento += "\t\t\t<td>Data de fim: <input class=\"input--register\" type=\"text\" name=\"dataFim\" value=\""+ evento.getDataFim().toString() + "\"></td>";
			umEvento += "\t\t\t<td align=\"center\"><input type=\"submit\" value=\""+ buttonLabel +"\" class=\"input--main__style input--button\"></td>";
			umEvento += "\t\t</tr>";
			umEvento += "\t</table>";
			umEvento += "\t</form>";		
		} else if (tipo == FORM_DETAIL){
			umEvento += "\t<table width=\"80%\" bgcolor=\"#f3f3f3\" align=\"center\">";
			umEvento += "\t\t<tr>";
			umEvento += "\t\t\t<td colspan=\"3\" align=\"left\"><font size=\"+2\"><b>&nbsp;&nbsp;&nbsp;Detalhar Evento (ID " + evento.getID() + ")</b></font></td>";
			umEvento += "\t\t</tr>";
			umEvento += "\t\t<tr>";
			umEvento += "\t\t\t<td colspan=\"3\" align=\"left\">&nbsp;</td>";
			umEvento += "\t\t</tr>";
			umEvento += "\t\t<tr>";
			umEvento += "\t\t\t<td>&nbsp;Nome: "+ evento.getNome() +"</td>";
			umEvento += "\t\t\t<td>Preco: "+ evento.getPreco() +"</td>";
			umEvento += "\t\t\t<td>Descrição: "+ evento.getDescricao() +"</td>";
			umEvento += "\t\t</tr>";
			umEvento += "\t\t<tr>";
			umEvento += "\t\t\t<td>&nbsp;Data de início: "+ evento.getDataInicio().toString() + "</td>";
			umEvento += "\t\t\t<td>Data de fim: "+ evento.getDataFim().toString() + "</td>";
			umEvento += "\t\t\t<td>&nbsp;</td>";
			umEvento += "\t\t</tr>";
			umEvento += "\t</table>";		
		} else {
			System.out.println("ERRO! Tipo não identificado " + tipo);
		}
		form = form.replaceFirst("<UM-EVENTO>", umEvento);
		
		String list = new String("<table width=\"80%\" align=\"center\" bgcolor=\"#f3f3f3\">");
		list += "\n<tr><td colspan=\"6\" align=\"left\"><font size=\"+2\"><b>&nbsp;&nbsp;&nbsp;Relação de Eventos</b></font></td></tr>\n" +
				"\n<tr><td colspan=\"6\">&nbsp;</td></tr>\n" +
    			"\n<tr>\n" + 
        		"\t<td><a href=\"/evento/list/" + FORM_ORDERBY_ID + "\"><b>ID</b></a></td>\n" +
        		"\t<td><a href=\"/evento/list/" + FORM_ORDERBY_NOME + "\"><b>Nome</b></a></td>\n" +
        		"\t<td><a href=\"/evento/list/" + FORM_ORDERBY_PRECO + "\"><b>Preço</b></a></td>\n" +
        		"\t<td width=\"100\" align=\"center\"><b>Detalhar</b></td>\n" +
        		"\t<td width=\"100\" align=\"center\"><b>Atualizar</b></td>\n" +
        		"\t<td width=\"100\" align=\"center\"><b>Excluir</b></td>\n" +
        		"</tr>\n";
		
		List<Evento> eventos;
		if (orderBy == FORM_ORDERBY_ID) {                 	eventos = eventoDAO.getOrderByID();
		} else if (orderBy == FORM_ORDERBY_NOME) {		eventos = eventoDAO.getOrderByNome();
		} else if (orderBy == FORM_ORDERBY_PRECO) {			eventos = eventoDAO.getOrderByPreco();
		} else {											eventos = eventoDAO.get();
		}

		int i = 0;
		String bgcolor = "";
		for (Evento e : eventos) {
			bgcolor = (i++ % 2 == 0) ? "#fff5dd" : "#dddddd";
			list += "\n<tr bgcolor=\""+ bgcolor +"\">\n" + 
            		  "\t<td>" + e.getID() + "</td>\n" +
            		  "\t<td>" + e.getNome() + "</td>\n" +
            		  "\t<td>" + e.getPreco() + "</td>\n" +
            		  "\t<td align=\"center\" valign=\"middle\"><a href=\"/evento/" + e.getID() + "\"><img src=\"/image/detail.png\" width=\"20\" height=\"20\"/></a></td>\n" +
            		  "\t<td align=\"center\" valign=\"middle\"><a href=\"/evento/update/" + e.getID() + "\"><img src=\"/image/update.png\" width=\"20\" height=\"20\"/></a></td>\n" +
            		  "\t<td align=\"center\" valign=\"middle\"><a href=\"javascript:confirmarDeleteEvento('" + e.getID() + "', '" + e.getNome() + "', '" + e.getPreco() + "');\"><img src=\"/image/delete.png\" width=\"20\" height=\"20\"/></a></td>\n" +
            		  "</tr>\n";
		}
		list += "</table>";		
		form = form.replaceFirst("<LISTAR-EVENTO>", list);				
	}
	
	
	public Object insert(Request request, Response response) {
		String nome = request.queryParams("nome");
		float preco = Float.parseFloat(request.queryParams("preco"));
		String descricao = request.queryParams("descricao");
		LocalDateTime dataInicio = LocalDateTime.parse(request.queryParams("dataInicio"));
		LocalDate dataFim = LocalDate.parse(request.queryParams("dataFim"));
		
		String resp = "";
		
		Evento evento = new Evento(-1, nome, preco, descricao, dataInicio, dataFim);
		
		if(eventoDAO.insert(evento) == true) {
            resp = "Evento (" + nome + ") inserido!";
            response.status(201); // 201 Created
		} else {
			resp = "Evento (" + nome + ") não inserido!";
			response.status(500); // 404 Not found
		}
			
		makeForm();
		return form.replaceFirst("<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\"\">", "<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\""+ resp +"\">");
	}

	
	public Object get(Request request, Response response) {
		int id = Integer.parseInt(request.params(":id"));		
		Evento evento = (Evento) eventoDAO.get(id);
		
		if (evento != null) {
			response.status(200); // success
			makeForm(FORM_DETAIL, evento, FORM_ORDERBY_NOME);
        } else {
            response.status(404); // 404 Not found
            String resp = "Evento " + id + " não encontrado.";
    		makeForm();
    		form.replaceFirst("<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\"\">", "<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\""+ resp +"\">");     
        }

		return form;
	}

	
	public Object getToUpdate(Request request, Response response) {
		int id = Integer.parseInt(request.params(":id"));		
		Evento evento = (Evento) eventoDAO.get(id);
		
		if (evento != null) {
			response.status(200); // success
			makeForm(FORM_UPDATE, evento, FORM_ORDERBY_NOME);
        } else {
            response.status(404); // 404 Not found
            String resp = "Evento " + id + " não encontrado.";
    		makeForm();
    		form.replaceFirst("<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\"\">", "<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\""+ resp +"\">");     
        }

		return form;
	}
	
	
	public Object getAll(Request request, Response response) {
		int orderBy = Integer.parseInt(request.params(":orderby"));
		makeForm(orderBy);
	    response.header("Content-Type", "text/html");
	    response.header("Content-Encoding", "UTF-8");
		return form;
	}			
	
	public Object update(Request request, Response response) {
        int id = Integer.parseInt(request.params(":id"));
		Evento evento = eventoDAO.get(id);
        String resp = "";       

        if (evento != null) {
        	evento.setNome(request.queryParams("nome"));
        	evento.setPreco(Float.parseFloat(request.queryParams("preco")));
        	evento.setDescricao(request.queryParams("descricao"));
        	evento.setDataInicio(LocalDateTime.parse(request.queryParams("dataInicio")));
        	evento.setDataFim(LocalDate.parse(request.queryParams("dataFim")));
        	if(eventoDAO.update(evento)) {  // ← corrigido: usar DAO
                resp = "Evento (ID " + evento.getID() + ") atualizado!";
                response.status(200);
            } else {
                resp = "Erro ao atualizar evento!";
                response.status(500);
            }
        } else {
            response.status(404); // 404 Not found
            resp = "Evento (ID \" + evento.getId() + \") não encontrado!";
        }
		makeForm();
		return form.replaceFirst("<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\"\">", "<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\""+ resp +"\">");
	}

	
	public Object delete(Request request, Response response) {
        int id = Integer.parseInt(request.params(":id"));
        Evento evento = eventoDAO.get(id);
        String resp = "";       

        if (evento != null) {
            eventoDAO.delete(id);
            response.status(200); // success
            resp = "Evento (" + id + ") excluído!";
        } else {
            response.status(404); // 404 Not found
            resp = "Evento (" + id + ") não encontrado!";
        }
		makeForm();
		return form.replaceFirst("<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\"\">", "<input type=\"hidden\" id=\"msg\" name=\"msg\" value=\""+ resp +"\">");
	}
}