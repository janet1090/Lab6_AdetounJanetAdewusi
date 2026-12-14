\# Lotto Studio — JavaFX Lotto Number Generator



\*\*Developer:\*\* Adetoun Janet Adewusi  

\*\*Institution:\*\* Centennial College  

\*\*Course:\*\* COMP228 — Java Programming  

\*\*Assignment:\*\* Lab 6



\## Project Overview



Lotto Studio is a JavaFX desktop application that generates secure, unique and sorted lottery numbers based on user-defined parameters. The application maintains session history and permanently stores successful draws in a MySQL database.



\## Features



\- Modern JavaFX interface with custom CSS styling.

\- Secure random number generation using SecureRandom.

\- Unique numbers sorted in ascending order.

\- Input validation for numbers between 0 and 100.

\- Maximum of five successful draws per session.

\- Hashtable-based session history.

\- Background processing using Runnable and Thread.

\- Thread-safe interface updates using Platform.runLater().

\- MySQL database integration using JDBC and PreparedStatement.

\- Exception handling and application status messages.



\## Technologies Used



\- Java JDK 25

\- JavaFX 25

\- Apache NetBeans

\- Apache Ant

\- MySQL

\- MySQL Connector/J 9.7.0

\- JavaFX CSS



\## Project Structure



| File | Responsibility |

|---|---|

| Launcher.java | Application entry point |

| LottoApp.java | JavaFX interface and event handling |

| RandomNos.java | Secure random number generation |

| LottoTask.java | Background thread processing |

| LottoDAO.java | Database insertion |

| DBConnection.java | JDBC database connection |

| style.css | Application styling |

| lotto\_db.sql | Database and table creation |



\## Setup Instructions



1\. Install JDK 25, JavaFX 25, NetBeans and MySQL.

2\. Clone this repository.

3\. Open the project in NetBeans.

4\. Configure the JavaFX and MySQL Connector/J libraries using their local installation paths.

5\. Execute lotto\_db.sql in MySQL Workbench.

6\. Configure the LOTTO\_DB\_PASSWORD environment variable with your MySQL password.

7\. Restart NetBeans after configuring the environment variable.

8\. Set lotto.Launcher as the main class.

9\. Clean and Build the project.

10\. Run the application.



The current database configuration uses localhost, port 3306 and the root username. Adjust DBConnection.java if your database configuration differs.



\## Application Workflow



User Input → Validation → Background Thread → SecureRandom Generation → JDBC Database Insertion → JavaFX Interface Update → Hashtable History



\## Security and Reliability



The application uses SecureRandom for number generation, PreparedStatement for parameterized database operations and an environment variable for database credentials.



Only successfully saved draws count toward the five-run session limit.



\## Author



Adetoun Janet Adewusi  

Software Engineering Technology — Artificial Intelligence  

Centennial College



GitHub: https://github.com/janet1090

