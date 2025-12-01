package br.com.fiap.resource;


import br.com.fiap.bo.MegafarmaBO;
import br.com.fiap.to.MegafarmaTO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/megafarma")
public class MegafarmaResource {

    private MegafarmaBO megafarmaBO = new MegafarmaBO();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll(){
        ArrayList<MegafarmaTO> resultado = megafarmaBO.findAll();
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.ok();

        } else{
            response = Response.status(404);

        }
        response.entity(resultado);
        return response.build();

    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response save (MegafarmaTO megafarma){


        MegafarmaTO resultado = megafarmaBO.save(megafarma);
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.created(null);

        } else{
            response = Response.status(400);

        }
        response.entity(resultado);
        return response.build();
    }


    @GET
    @Path("/{id}")
    @Produces (MediaType.APPLICATION_JSON)
    public Response acharPorId(@PathParam("id") int id){
        MegafarmaTO resultado = megafarmaBO.acharPorId(id);
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.ok();

        } else{
            response = Response.status(404);

        }
        response.entity(resultado);
        return response.build();



    }
    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") int id){
        Response.ResponseBuilder response = null;
        if(megafarmaBO.deletar(id)){
            response = Response.status(204);

        } else{
            response = Response.status(404);

        }
        return response.build();

    }

    @PUT
    @Path("/{id}")
    @Consumes (MediaType.APPLICATION_JSON)
    public Response atualizar(MegafarmaTO megafarma, @PathParam("id") int id){
        megafarma.setId(id);
        MegafarmaTO resultado = megafarmaBO.atualizar(megafarma);
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.created(null);

        } else{
            response = Response.status(400);

        }
        response.entity(resultado);
        return response.build();

    }



}
