package com.example.url;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.net.URI;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UrlResource {

    private final UrlService service;

    public UrlResource(UrlService service) {
        this.service = service;
    }

    @POST
    @Path("/shorten")
    public Response shorten(UrlRequest request, @Context UriInfo uriInfo) {
        Url url = service.shorten(request.url);

        URI shortUri = uriInfo.getBaseUriBuilder()
                .path(url.code)
                .build();

        return Response.ok(shortUri.toString()).build();
    }

    @GET
    @Path("/{code}")
    public Response redirect(@PathParam("code") String code) {
        Url url = service.resolve(code);
        return Response.seeOther(URI.create(url.targetUrl)).build();
    }
}
