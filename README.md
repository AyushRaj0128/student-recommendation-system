# Personalised Student Education Recommendation System

A menu-driven Java application that helps school and college students
explore possible academic paths, degree options, specializations,
entrance examinations, preparation resources, postgraduate studies, and
government examination opportunities.

The application collects a student's education details, displays options
based on the selected stream or degree, summarizes the choices, and
attempts to save the student's information in a MySQL database.

## Project Overview

This project is a **rule-based educational guidance system**. It uses
predefined options and Java conditional logic (`if-else` and `switch`)
to display possible educational pathways. It is not an AI/ML
recommendation system.

### Features

-   Collects student details such as name, age, education level, class,
    and semester.
-   Provides school-stream options: PCM, PCB, Arts, and Commerce.
-   Displays degree choices including B.Tech, B.Sc, BA, BBA, B.Com, and
    MBBS.
-   Lists branches and specializations for supported degrees.
-   Displays entrance examinations and suggested preparation materials.
-   Provides postgraduate study options.
-   Lists selected government examination opportunities.
-   Displays a summary of the student's selected path.
-   Uses JDBC and a MySQL `student` table to store student information.

## Technology Stack

-   **Language:** Java
-   **Database:** MySQL
-   **Database connectivity:** JDBC
-   **Java APIs:** `java.util.Scanner`, `java.sql.Connection`,
    `DriverManager`, `PreparedStatement`, and `SQLException`

## Project Structure

``` text
.
├── dbms.java
└── README.md
```

The Java source file contains the console interface, education-path
logic, result display, and database insertion code.

## Requirements

-   JDK installed (JDK 8 or later is suitable for the language features
    used).
-   MySQL Server running locally or at a configured database host.
-   MySQL Connector/J JDBC driver available on the classpath.
-   A database named `DBMS`.
-   A table named `student` with the columns used by the application.

## Database Setup

Create the database and table in MySQL:

``` sql
CREATE DATABASE DBMS;

USE DBMS;

CREATE TABLE student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    stream VARCHAR(50),
    degree VARCHAR(50),
    branch VARCHAR(100),
    specialization VARCHAR(150),
    higher_study VARCHAR(100)
);
```

The table definition above is a suggested schema based on the `INSERT`
statement in the source code. Adjust column types or constraints if your
implementation requires them.

## Configuration

The current source code contains database connection settings directly
inside `main()`:

``` java
String url = "jdbc:mysql://localhost:3306/DBMS";
String user = "root";
String password = "YOUR_MYSQL_PASSWORD";
```

Update these settings to match your local MySQL configuration. **Do not
commit real database passwords to GitHub.** Prefer environment variables
or a separate configuration file that is excluded from version control.

## Compile and Run

Make sure the MySQL Connector/J JAR is available.

### Windows

``` bash
javac -cp ".;mysql-connector-j-<version>.jar" dbms.java
java -cp ".;mysql-connector-j-<version>.jar" dbms
```

### macOS / Linux

``` bash
javac -cp ".:mysql-connector-j-<version>.jar" dbms.java
java -cp ".:mysql-connector-j-<version>.jar" dbms
```

Replace `<version>` with the version of the Connector/J JAR you
downloaded. Run the commands from the directory containing `dbms.java`
and the JAR, or provide their correct paths.

## How to Use

1.  Start the program.
2.  Enter the student's name and age.
3.  Choose whether the student is currently in school or college.
4.  Follow the prompts to enter the stream, degree, branch, or semester
    as applicable.
5.  Explore the displayed specializations, entrance examinations, study
    materials, and future-study options.
6.  Review the final summary.
7.  If the database connection and table are configured correctly, the
    program attempts to insert the student record into MySQL.

## Database Fields Saved

The current SQL insertion stores these fields:

  Column             Description
  ------------------ -----------------------------------------
  `name`             Student's name
  `age`              Student's age
  `stream`           Selected school stream, where collected
  `degree`           Selected degree
  `branch`           Selected branch
  `specialization`   Selected specialization
  `higher_study`     Selected higher-study option

Although the program collects other values, such as class and semester,
the current `INSERT` statement does not save them.

## Current Limitations and Recommended Improvements

The following are observations from the supplied source code, not claims
that these issues have already been fixed:

-   **Scanner lifecycle:** Several methods create separate `Scanner`
    objects for `System.in` and close them. Closing one scanner also
    closes the underlying input stream, which can prevent later input
    operations. Use one shared scanner and close it only when the
    application exits.
-   **Database credentials:** The password is hard-coded in the source.
    Move credentials to environment variables or protected
    configuration.
-   **Input validation:** Validate menu selections, age, class,
    semester, and text inputs; handle invalid input gracefully.
-   **College flow:** The college branch-selection flow should be
    checked. Some degree choices are displayed, but the branch and
    degree handling is not fully consistent.
-   **Database completeness:** The current insert statement does not
    store class or semester, and `stream` may be unset for college
    students.
-   **Resource management:** Use try-with-resources for JDBC connections
    and prepared statements.
-   **Recommendation quality:** The options are predefined. They should
    be reviewed and updated against current university admission rules,
    eligibility criteria, and examination information.
-   **Error handling:** Display clear database-connection and insertion
    errors instead of relying only on stack traces.

## Scope for Future Enhancements

-   Add a graphical user interface or web interface.
-   Add student login and profile management.
-   Store class, semester, marks, interests, and other relevant details.
-   Maintain degree, eligibility, entrance-exam, and specialization
    information in database tables instead of hard-coding it.
-   Provide verified links to official admission and examination
    resources.
-   Add filtering based on eligibility, interests, location, and budget.
-   Introduce a recommendation algorithm after collecting reliable
    student and course data.

## Project Contributors

The source file credits the following contributors:

-   Ayush Raj
-   Priyanshu Bisht
-   Sarthak Jain

## Disclaimer

This project is an educational guidance prototype. Its displayed options
and eligibility information should not be treated as official admission
advice. Students should verify current requirements with the relevant
universities and examination authorities.
