# Java Programming & Business Applications

Abayomi Afolabi | B.S. Information Systems and Cyber Security, UTSA | Expected graduation August 2027

Three academic desktop applications developed using Java and Swing in Eclipse. These exercises demonstrate event-driven programming, object-oriented design and business-oriented data processing.

| Project | Entry point | What it demonstrates |
| --- | --- | --- |
| Employee Salary Calculator | PA1Tester.java | Swing forms, salary validation, exception handling, conditional calculations and console reporting |
| Student Enrollment System | PA2Tester.java | Classes, encapsulation, constructors, file parsing, arrays, enrollment state and simulated course assignment |
| Record Processing System | PA3Tester.java | File input/output, text transformations, selection sort and optional export |

## Running the programs

Use a Java Development Kit (JDK) with a desktop graphical environment. Import the source files into an Eclipse Java project or compile from this directory with `javac *.java`.

- Run `java PA1Tester` for the salary calculator. Enter a sample name and salary, validate the salary, then confirm the person to open the menu.
- Run `java PA2Tester` for the enrollment simulation. Enter a sample institution name and use `sample-students.txt` as the input filename. Confirm the file, then select an enrollment or reporting action. The sample contains fictional records.
- Run `java PA3Tester` for the record processing exercise. Use `sample-records.txt` as the input filename; confirm the file, select a print or sort action, and optionally choose to write output. The sample contains fictional records.

These are instructional simulations, not production HR or student information systems. PA3 uses simple character substitution and randomized age changes, not secure encryption. The original logic is preserved, including fixed array capacities and limited handling of malformed file input. No real employee or student information is included.

## Attribution and verification

I completed PA1 and PA3 as coursework, developing the application logic while using separately prepared entry-point scaffolding. Incorrect names in the original program credits were corrected to Abayomi Afolabi. The source has been reviewed but has not been compiled or runtime-tested for this portfolio. Synthetic example input files and this README were prepared for documentation.
