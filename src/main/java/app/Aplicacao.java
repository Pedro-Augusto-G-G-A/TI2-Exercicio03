package app;

import static spark.Spark.*;
import service.ProdutoService;
import service.EventoService;

public class Aplicacao {
	
	private static ProdutoService produtoService = new ProdutoService();
	private static EventoService eventoService = new EventoService();
	
    public static void main(String[] args) {
        port(6789);
        
        staticFiles.location("/public");
        
        post("/produto/insert", (request, response) -> produtoService.insert(request, response));

        get("/produto/:id", (request, response) -> produtoService.get(request, response));
        
        get("/produto/list/:orderby", (request, response) -> produtoService.getAll(request, response));

        get("/produto/update/:id", (request, response) -> produtoService.getToUpdate(request, response));
        
        post("/produto/update/:id", (request, response) -> produtoService.update(request, response));
           
        get("/produto/delete/:id", (request, response) -> produtoService.delete(request, response));

        post("/evento/insert", (request, response) -> eventoService.insert(request, response));

        get("/evento/:id", (request, response) -> eventoService.get(request, response));
        
        get("/evento/list/:orderby", (request, response) -> eventoService.getAll(request, response));

        get("/evento/update/:id", (request, response) -> eventoService.getToUpdate(request, response));
        
        post("/evento/update/:id", (request, response) -> eventoService.update(request, response));
           
        get("/evento/delete/:id", (request, response) -> eventoService.delete(request, response));

    }
}