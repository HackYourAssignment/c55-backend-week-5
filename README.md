# Backend week 5 assignment
Full instructions for the assignment can be found in the learning platform: https://hub.hackyourfuture.nl/backend-week-5-assignment

## Implementation Instructions

### Task 1: library DDL
Write your DDL statements to create the tables for the database in the `task-1/schema.sql` file.  

### Task 2: Java CRUD
Write your Java code to perform CRUD in the `task-2` folder.

## Run demo (local)

1. Start Postgres and apply the schema (PowerShell):

```powershell
docker run -d --rm --name library_db -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=library_db -v "${PWD}\task-1:/schema" -p 5432:5432 postgres:16-alpine
while (-not (docker exec library_db pg_isready -U postgres -d postgres 2>$null)) { Start-Sleep -Milliseconds 100 }
docker exec library_db psql -U postgres -d library_db -v ON_ERROR_STOP=1 -f /schema/schema.sql
```

2. Compile and run the Java demo:

```powershell
mvn -f task-2\pom.xml compile
mvn -f task-2\pom.xml exec:java
```

3. When finished, stop the container:

```powershell
docker rm -f library_db
```

Expected output: two `BorrowingRecord[...]` lines printed to console from the demo.
