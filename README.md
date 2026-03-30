# DreamHome Case Study - Java Hibernate Example

This project is a simple Java example that uses **Hibernate ORM** to retrieve data from the DreamHome database. Hibernate is an object-relational mapping (ORM) framework: instead of writing JDBC code to map rows manually, you work with Java entity classes and Hibernate translates those operations into SQL. In this example, the database engine is **MySQL**, as shown by the JDBC driver class `com.mysql.cj.jdbc.Driver`, the MySQL connection URL, and the MySQL dialect in `hibernate.cfg.xml`.

## Main Files

### `TestHibernate.java`

`TestHibernate.java` is the main entry point for the example. It:

- opens a Hibernate `Session`
- begins a transaction
- executes the HQL query `FROM Staff`
- retrieves all `Staff` entities
- prints selected staff details to the console
- commits the transaction
- closes the session
- shuts down Hibernate cleanly by closing the `SessionFactory`

In other words, this class demonstrates the basic Hibernate workflow of opening a session, running a query, working with mapped entities, and then closing resources.

### `HibernateUtil.java`

`HibernateUtil.java` is a small utility class that bootstraps Hibernate and provides access to a shared `SessionFactory`. It uses Hibernate’s `Configuration` API to:

- load settings from `hibernate.cfg.xml`
- register the annotated entity classes
- build the `SessionFactory`

The `SessionFactory` is then reused throughout the application, while individual `Session` objects are opened as needed.

### `hibernate.cfg.xml`

`hibernate.cfg.xml` is the main Hibernate configuration file. In this project it defines:

- the JDBC driver class
- the JDBC connection URL
- the database username and password
- the Hibernate SQL dialect
- optional SQL logging settings such as `hibernate.show_sql`
- the `hibernate.hbm2ddl.auto` setting
- the mapped entity classes

This file tells Hibernate how to connect to the database and which Java classes should be treated as persistent entities.

## Entity Mapping and Branch Data

The `Staff` entity includes a mapping to `Branch`:

`@ManyToOne(optional = false)`  
`@JoinColumn(name = "branchNo", referencedColumnName = "branchNo")`  
`private Branch branch;`

This means each `Staff` object is associated with a `Branch` object. Because of that mapping, branch data is available through the staff entity, for example by calling:

`staff.getBranch().getBranchNo()`  
`staff.getBranch().getCity()`

## Loading of `Branch` Data

When the query `FROM Staff` is executed, Hibernate retrieves `Staff` entities rather than just raw table rows. Because the `Staff` entity is mapped to `Branch`, Hibernate can also load the associated branch data.

A point to note is that `@ManyToOne` associations are **eager by default** in JPA. That means that unless `fetch = FetchType.LAZY` is specified explicitly, the associated `Branch` entity is fetched eagerly. This is why additional `SELECT` statements on the `Branch` table may appear in the console output even though the query is written only against `Staff`.

If you want true lazy loading behaviour for this association, the mapping should be changed to:

`@ManyToOne(fetch = FetchType.LAZY, optional = false)`  
`@JoinColumn(name = "branchNo", referencedColumnName = "branchNo")`  
`private Branch branch;`

With that change, Hibernate will usually defer loading the associated `Branch` until it is actually accessed.

## How to Run the Project

Before running the project, make sure:

- MySQL is installed and running
- the `dreamhome` database exists
- the required tables and data are present

### Database Credentials

The project can be run in either of two ways.

### Option 1: Use environment variables

A safer approach is to set the database credentials as environment variables and read them in `HibernateUtil.java`, for example using:

`String username = System.getenv("DB_USER");`  
`String password = System.getenv("DB_PASSWORD");`

You can then inject these values into Hibernate programmatically by overriding the Hibernate properties in `Configuration` before building the `SessionFactory`.

If you use this approach, set the following environment variables before running the project:

- `DB_USER`
- `DB_PASSWORD`

In Eclipse, these can be set in the run configuration under the **Environment** tab.

### Option 2: Store credentials in `hibernate.cfg.xml`

Alternatively, you can uncomment these lines in `hibernate.cfg.xml` and enter your database username and password directly:

`<property name="hibernate.connection.username">your_username</property>`  
`<property name="hibernate.connection.password">your_password</property>`

If you are planning to push the project to a public Git repository, the environment variable approach is preferable because it avoids storing credentials in source control.

### Running the Example

Once the database connection has been configured:

1. Open the project in Eclipse
2. Run `TestHibernate.java` as a Java application
3. Check the console output

Hibernate will execute the SQL required to retrieve the `Staff` entities (and their corresponding `Branch` fields), and the results will be written to the console.