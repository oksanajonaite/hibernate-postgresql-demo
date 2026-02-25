# Hibernate ORM Demo with PostgreSQL

A beginner-friendly demo project exploring **Hibernate ORM 6** with **PostgreSQL**. Demonstrates entity mapping, CRUD operations, and a generic repository pattern using Java and Maven.

## Tech Stack

- Java 17
- Hibernate ORM 6.4
- PostgreSQL
- Maven
- Lombok
- Jakarta Persistence API

## Project Structure

```
src/main/java/
├── Main.java                        # Entry point
├── model/
│   ├── Employee.java                # Employee entity (@Table: darbuotojai)
│   ├── Gift.java                    # Gift entity
│   └── Persistable.java             # Marker interface for entities
├── repository/
│   ├── GenericRepository.java       # Generic save/findById for any entity
│   ├── EmployeeRepository.java      # Employee-specific queries
│   └── GiftRepository.java          # Gift-specific queries
└── util/
    └── HibernateUtil.java           # SessionFactory singleton
```

## Setup

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/hibernate-postgresql-demo.git
cd hibernate-postgresql-demo
```

### 2. Create a PostgreSQL database

```sql
CREATE DATABASE your_db_name;
```

### 3. Configure Hibernate

Copy the example config and fill in your credentials:

```bash
cp src/main/resources/hibernate.cfg.xml.example src/main/resources/hibernate.cfg.xml
```

Then edit `hibernate.cfg.xml`:

```xml
<property name="hibernate.connection.url">jdbc:postgresql://localhost:5432/your_db_name</property>
<property name="hibernate.connection.username">your_username</property>
<property name="hibernate.connection.password">your_password</property>
```

### 4. Run the project

```bash
mvn compile exec:java -Dexec.mainClass="Main"
```

Or run `Main.java` directly from IntelliJ IDEA.

## What It Demonstrates

- `@Entity`, `@Table`, `@Column`, `@Id`, `@GeneratedValue` annotations
- Hibernate `SessionFactory` and `Session` lifecycle
- Transaction management with rollback on error
- Generic repository pattern using a `Persistable` marker interface
- Lombok for reducing boilerplate (`@Data`, `@AllArgsConstructor`, `@NoArgsConstructor`)
