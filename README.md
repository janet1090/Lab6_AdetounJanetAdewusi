

\# 🎲 Lotto Studio



\### Secure Random Number Generator



!\[Java](https://img.shields.io/badge/Java-25-orange)

!\[JavaFX](https://img.shields.io/badge/JavaFX-25-blue)

!\[MySQL](https://img.shields.io/badge/MySQL-Database-4479A1)

!\[Status](https://img.shields.io/badge/Status-Completed-success)



\## 📖 Project Overview



Lotto Studio is a JavaFX desktop application that generates

unique, securely randomized lottery numbers based on user-defined

parameters.



The application combines a modern graphical interface,

multithreading, Java collections and MySQL database integration

to provide an interactive number generation experience.



\## 👩‍💻 Developer Information



| Information | Details |

|---|---|

| Developer | Adetoun Janet Adewusi |

| Institution | Centennial College |

| Program | Software Engineering Technology - Artificial Intelligence |

| Course | COMP228 - Java Programming |

| Assignment | Lab 6 |



\## ✨ Key Features



\- Modern dark-themed interface with custom JavaFX CSS.

\- Secure number generation using SecureRandom.

\- Unique numbers sorted in ascending order.

\- Input validation within the inclusive range of 0–100.

\- Maximum of five successful draws per session.

\- Session history stored using Hashtable.

\- Background processing using Runnable and Thread.

\- Thread-safe UI updates using Platform.runLater().

\- Persistent MySQL database storage.

\- JDBC PreparedStatement and exception handling.



\## 🛠️ Technologies Used



| Technology | Purpose |

|---|---|

| Java 25 | Application development |

| JavaFX 25 | Graphical user interface |

| CSS | Interface styling |

| MySQL | Persistent data storage |

| JDBC | Database connectivity |

| Hashtable | Session history management |

| SecureRandom | Random number generation |

| Apache Ant | Build management |

| NetBeans | Development environment |



\## 📂 Project Structure



| File | Responsibility |

|---|---|

| Launcher.java | Application entry point |

| LottoApp.java | Interface, validation and event handling |

| RandomNos.java | Secure random number generation |

| LottoTask.java | Background thread processing |

| LottoDAO.java | Database insertion |

| DBConnection.java | MySQL database connection |

| style.css | Custom application styling |

| lotto\_db.sql | Database setup script |



\## ⚙️ Application Workflow



1\. The user enters the minimum, maximum and quantity.

2\. The application validates the input.

3\. A background thread generates unique random numbers.

4\. The generated numbers are sorted in ascending order.

5\. JDBC saves the result to MySQL.

6\. The result is stored in a Hashtable.

7\. The JavaFX interface displays the result and run history.

8\. Further draws are prevented after five successful runs.



\## 🗄️ Database Design



\*\*Database:\*\* lotto\_db



\*\*Table:\*\* lotto\_results



| Column | Data Type |

|---|---|

| run\_id | INT, Primary Key, Auto Increment |

| minimum\_number | INT |

| maximum\_number | INT |

| quantity | INT |

| generated\_numbers | VARCHAR(500) |

| created\_at | TIMESTAMP |



Each successful draw is permanently stored in the database.

The five-run limit applies to the current application session,

not the total number of database records.



\## 🚀 Installation and Setup



\### Prerequisites



\- JDK 25

\- JavaFX SDK 25

\- Apache NetBeans

\- MySQL Server

\- MySQL Workbench

\- MySQL Connector/J 9.7.0



\### Running the Application



1\. Clone or download this repository.

2\. Open the project in NetBeans.

3\. Configure the JavaFX and MySQL Connector libraries.

4\. Execute `lotto\_db.sql` in MySQL Workbench.

5\. Create the `LOTTO\_DB\_PASSWORD` environment variable

&#x20;  containing your MySQL password.

6\. Restart NetBeans.

7\. Set `lotto.Launcher` as the main class.

8\. Select Clean and Build.

9\. Run the application.



The default database connection uses localhost, port 3306

and the root username. Update DBConnection.java if necessary.



The Launcher class supports the current JavaFX classpath setup.

JavaFX may display nonfatal classpath warnings during startup.



\## 🧪 Input Validation



| Test Case | Expected Behaviour |

|---|---|

| Valid input | Generate and save numbers |

| Negative minimum | Reject input |

| Maximum above 100 | Reject input |

| Minimum greater than maximum | Reject input |

| Quantity equal to zero | Reject input |

| Quantity exceeds available numbers | Reject input |

| Non-numeric input | Display validation message |

| Sixth draw attempt | Display maximum run limit |



\## 🔐 Security and Reliability



The application uses SecureRandom for number generation

and PreparedStatement for parameterized SQL operations.



Database credentials are stored outside the source code

using an environment variable.



Only successfully saved draws count toward the session limit.



\## 🎓 Learning Outcomes



This project demonstrates practical knowledge of:



\- JavaFX application development

\- Object-oriented programming

\- Multithreading and concurrency

\- Java collections and Hashtable

\- JDBC database integration

\- Input validation and exception handling

\- Custom CSS interface design



\---



\### Developed by Adetoun Janet Adewusi



Centennial College | COMP228



\[GitHub Profile](https://github.com/janet1090)



