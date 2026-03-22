package com.bookstore.api;

import com.bookstore.ejb.CartBean;
import com.bookstore.entity.Book;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Map;

@Path("/cart")
@RequestScoped
public class CartResource {

    @Inject
    private CartBean cartBean;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCart() {
        return Response.ok(cartBean.getItems()).build();
    }

    @POST
    @Path("/add/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response addBook(@javax.ws.rs.PathParam("id") Long id) {
        Book book = new Book();
        book.setId(id);
        cartBean.addBook(book, 1);
        return Response.ok(cartBean.getItems()).build();
    }
    
    @POST
    @Path("/remove/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response removeBook(@javax.ws.rs.PathParam("id") Long id) {
        Book book = new Book();
        book.setId(id);
        cartBean.removeBook(book);
        return Response.ok(cartBean.getItems()).build();
    }

    @javax.ws.rs.DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response clearCart() {
        cartBean.clearCart();
        return Response.ok(cartBean.getItems()).build();
    }
}
