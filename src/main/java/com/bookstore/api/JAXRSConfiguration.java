package com.bookstore.api;

import javax.annotation.sql.DataSourceDefinition;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@DataSourceDefinition(
    name = "java:app/jdbc/BookstoreDB",
    className = "org.h2.jdbcx.JdbcDataSource",
    url = "jdbc:h2:mem:bookstoreDB;DB_CLOSE_DELAY=-1",
    user = "sa",
    password = ""
)
@ApplicationPath("/api")
public class JAXRSConfiguration extends Application {
}
