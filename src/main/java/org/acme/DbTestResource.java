package org.acme;

import javax.sql.DataSource;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/dbtest")
public class DbTestResource {

    @Inject
    DataSource dataSource;

    @GET
    public String test() throws Exception {

        try (var conn = dataSource.getConnection();
             var stmt = conn.createStatement();
             var rs = stmt.executeQuery("select 1 from dual")) {

            rs.next();
            return "Oracle OK: " + rs.getInt(1);
        }
    }
}