// ...existing code...
package Enrollment;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class Enrol_withAuth {

        private static final Path USERS_FILE = Paths.get("users.txt");

        public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);

                System.out.println(
                                "||===============================================================================||");
                System.out.println(
                                "||                       Welcome to Student Enrollment System                    ||");
                System.out.println(
                                "||===============================================================================||");
                System.out.println(
                                "||                        Submitted to Ma'am Catleen Madayag                     ||");
                System.out.println(
                                "||                        Submitted by: Czedrich Torno                           ||");
                System.out.println(
                                "||===============================================================================||");

                // This is load users
                Map<String, String> users = loadUsers();

                boolean exitProgram = false;

                while (!exitProgram) {
                        boolean loggedIn = false;
                        String currentUser = null;

                        while (!loggedIn) {
                                System.out.println(
                                                "|                                                                                 |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|------------------------------- Authentication Menu -----------------------------|");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|---------------------------------------------------------------------------------|");
                                System.out.println(
                                                "|Choose an option-----------------------------------------------------------------|");
                                System.out.println(
                                                "|---------------------------------------------------------------------------------|");
                                System.out.println(
                                                "|1. Sign Up-----------------------------------------------------------------------|");
                                System.out.println(
                                                "|2. Log In------------------------------------------------------------------------|");
                                System.out.println(
                                                "|3. Exit--------------------------------------------------------------------------|");
                                System.out.println(
                                                "|---------------------------------------------------------------------------------|");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.print("|Selection:");
                                String sel = sc.nextLine().trim();

                                if ("1".equals(sel)) {
                                        signUp(sc, users);
                                        // reload users map (in case file was edited externally)
                                        // users.putAll(loadUsers()); // not necessary since signUp updates map
                                } else if ("2".equals(sel)) {
                                        // Prevent attempting login when there are no registered users
                                        if (users.isEmpty()) {
                                                System.out.println(
                                                                "|                                                                                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|=============== No registered users found. Please sign up first =================|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                continue;
                                        }
                                        String user = login(sc, users);
                                        if (user != null) {
                                                loggedIn = true;
                                                currentUser = user;
                                        } else {
                                                // login failed or user chose to go back; show menu again
                                        }
                                } else if ("3".equals(sel)) {
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|==================================== Goodbye ====================================|");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        exitProgram = true;
                                        break;
                                } else {
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|================================= Invalid choice ================================|");
                                        System.out.println(
                                                        "|=================================================================================|");
                                }
                        }

                        if (exitProgram)
                                break;

                        System.out.println("|Logged in as: " + currentUser);
                        // --- enrollment flow ---

                        String[] courses = {
                                        "1. Bachelor of Science in Computer Science                                     ",
                                        "2. Bachelor of Science in Information Technology                               ",
                                        "3. Bachelor of Science in Data Science and Analytics                           ",
                                        "4. Bachelor of Science in Information Systems                                  ",
                                        ". Bachelor of Science in Library and Information Science                       ",
                                        "6. Management Information Systems                                              ",
                        };
                        System.out.println(
                                        "||===============================================================================||");
                        System.out.println(
                                        "||    ||    || ||===== ||      ||        ======                  |----WELCOME----||");
                        System.out.println(
                                        "||    ||____|| ||===   ||      ||      ===    ===                |------TO-------||");
                        System.out.println(
                                        "||    ||----|| ||      ||_____ ||_____ ===    ===                |--ENROLLMENT---||");
                        System.out.println(
                                        "||    ||    || ||===== ||===== ||=====   ======                  |----SYSTEM-----||");
                        System.out.println(
                                        "||===============================================================================||");
                        System.out.println(
                                        "||----------------------------- Available courses -------------------------------||");
                        System.out.println(
                                        "||===============================================================================||");
                        System.out.println(
                                        "||1. Bachelor of Science in Computer Science                                     ||");
                        System.out.println(
                                        "||2. Bachelor of Science in Information Technology                               ||");
                        System.out.println(
                                        "||3. Bachelor of Science in Data Science and Analytics                           || ");
                        System.out.println(
                                        "||4. Bachelor of Science in Information Systems                                  || ");
                        System.out.println(
                                        "||5. Bachelor of Science in Library and Information Science                      ||");
                        System.out.println(
                                        "||6. Management Information Systems                                              ||");

                        int choice;
                        while (true) {
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.print("| Please choose course (1-" + courses.length + "):");
                                if (!sc.hasNextInt()) {
                                        sc.next();
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.print("| Enter a number: ");
                                        continue;
                                }
                                choice = sc.nextInt();
                                if (choice >= 1 && choice <= courses.length)
                                        break;
                                System.out.println(
                                                "|                                                                                 |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|============================= Invalid course selection ==========================|");
                                System.out.println(
                                                "|=================================================================================|");
                        }

                        int year = -1;
                        while (true) {
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|                         Choose year level (1-4) or Midyear                      |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.print("| Enter year level: ");
                                try {
                                        String yearInput = sc.next().trim();
                                        if (yearInput.equalsIgnoreCase("midyear")) {
                                                if (choice == 2 || choice == 6) {
                                                        year = 0;
                                                        break;
                                                } else {
                                                        System.out.println(
                                                                        "|                                                                                 |");
                                                        System.out.println(
                                                                        "|=================================================================================|");
                                                        System.out.println(
                                                                        "| The selected course does not offer a Midyear term. Please enter 1-4 instead.    |");
                                                        System.out.println(
                                                                        "|=================================================================================|");
                                                        continue;
                                                }
                                        }
                                        year = Integer.parseInt(yearInput);
                                        if (year >= 1 && year <= 4) {
                                                break;
                                        } else {
                                                System.out.println(
                                                                "|                                                                                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|                   Invalid year level! Enter 1-4 or type Midyear                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                        }
                                } catch (NumberFormatException e) {
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|                Invalid input! Enter a number 1-4 or type Midyear               |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                }
                        }

                        int sem;
                        while (true) {
                                System.out.println(
                                                "|                                                                                 |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|                              Choose semester (1-3)                              |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.print("|Selection:");
                                if (!sc.hasNextInt()) {
                                        sc.next();
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println("|Enter a number:");
                                        continue;
                                }
                                sem = sc.nextInt();
                                if (sem >= 1 && sem <= 3)
                                        break;
                                System.out.println(
                                                "|                                                                                 |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|======================= Invalid semester. Please enter 1-3 ======================|");
                                System.out.println(
                                                "|=================================================================================|");
                        }
                        double unit1 = 0;
                        double unit2 = 0;
                        double lab = 0;
                        System.out.println("");
                        System.out.println("");
                        System.out.println("");
                        System.out.println("");
                        System.out.println("");
                        System.out.println("");
                        if (choice == 1) {
                                if (year == 1) {
                                        if (sem == 1) {
                                                unit1 = 22;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                   BACHELOR OF SCIENCE IN COMPUTER SCIENCE (BSCS)                |");
                                                System.out.println(
                                                                "|                     With specialization Track in DATA MINING                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|--------------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 4         |Purposive Communication  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 5         |Art Appreciation         |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|ISS 111       |Introduction to Computing|   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|ISS 112       |Computer Programming 1   |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GEC Elec 1 |Health & Wellness Science|   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 2  |Multicultural Education  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 1          |Physical Activity Towards|   3   |       |      |      None       |");
                                                System.out.println(
                                                                "|              |Health Fitness 1         |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP 1        |CWTS/LTS/MS 1            |   3   |       |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__25___|__18___|__2___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 20;
                                                unit2 = 3;
                                                lab = 1;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                   BACHELOR OF SCIENCE IN COMPUTER SCIENCE (BSCS)                |");
                                                System.out.println(
                                                                "|                     With specialization Track in DATA MINING                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 1         |Understanding the Self   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 2         |Readings in Philippine   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |History                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 3         |Mathematics in           |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Modern World             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GEC Elec 2 |Gender and Society       |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS INST 1     |Climate Change and       |   2   |   2   |      |      None       |");
                                                System.out.println(
                                                                "|              |Disaster Risk Management |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 121        |Fundamentals of          |   3   |   3   |      |     IS 111      |");
                                                System.out.println(
                                                                "|              |Information Systems      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 122        |Computer Programming 2   |   3   |   2   |  1   |     IS 112      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 2          |Physical Activity Towards|   2   |   2   |      |      PE 1       |");
                                                System.out.println(
                                                                "|              |Health Fitness II        |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP 2        |CWTS/LTS/MS 2            |  (3)  |       |      |      NSTP 1     |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|              |                         |       |       |      |                 |");
                                                System.out.println(
                                                                "|______________|_____________Total Units_|__23.0_|__21___|__1___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 2) {
                                        if (sem == 1) {
                                                unit1 = 22;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                   BACHELOR OF SCIENCE IN COMPUTER SCIENCE (BSCS)                |");
                                                System.out.println(
                                                                "|                     With specialization Track in DATA MINING                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|_________________________________SECOND YEAR_____________________________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 6         |Science Technology, and  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Society                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 8         |The Contemporary World   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Inst 2     |Creative and Critical    |   2   |   1   |  1   |      None       |");
                                                System.out.println(
                                                                "|              |Thinking                 |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 211        |Data Structures and Algo |   3   |   2   |  1   |     IS 122      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 212        |Professional Issues in   |   3   |   3   |      | IS 111, IS 121  |");
                                                System.out.println(
                                                                "|              |Information Systems      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 213        |IT Infrastructure and    |   3   |   2   |  1   | IS 111, IS 121  |");
                                                System.out.println(
                                                                "|              |Network Technologies     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 214        |Organization and         |   3   |   3   |      |     IS 111      |");
                                                System.out.println(
                                                                "|              |Management Concepts      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 3          |Physical Activity Towards|   2   |   2   |      |   PE 1, PE II   |");
                                                System.out.println(
                                                                "|              |Health Fitness III       |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |(Dance, Sports, Group    |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Exercise, Outdoor        |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Adventure Activities     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 211    |Bussiness Communication  |   3   |   3   |      |      GEC 4      |");
                                                System.out.println(
                                                                "|              |for BPO                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__25___|__22___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 20;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                   BACHELOR OF SCIENCE IN COMPUTER SCIENCE (BSCS)                |");
                                                System.out.println(
                                                                "|                     With specialization Track in DATA MINING                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|_________________________________SECOND YEAR_____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 7         |Ethics                   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 9         |Life and Works of Rizal  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 1  |Entrepreneurial Mind     |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 211        |System Analysis & Design |   3   |   2   |  1   |2nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 222        |Financial Management     |   3   |   3   |      |     IS 214      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 1     |IT Audit and Controls    |   3   |   2   |  1   |2nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 4          |Physical Activity Towards|   2   |   2   |      |      PE 1,      |");
                                                System.out.println(
                                                                "|              |Health Fitness IV        |       |       |      |      PE 2,      |");
                                                System.out.println(
                                                                "|              |(Dance, Sports, Group    |       |       |      |      PE 3       |");
                                                System.out.println(
                                                                "|              |Exercise, Outdoor        |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Adventure Activities     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 221    |Service Culture          |   3   |   2   |  1   |    IS BPO 211   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|              |                         |       |       |      |                 |");
                                                System.out.println(
                                                                "|____________________________Total Units_|__23.0_|__20___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 3) {
                                        if (sem == 1) {
                                                unit1 = 8;
                                                unit2 = 3;
                                                lab = 4;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                   BACHELOR OF SCIENCE IN COMPUTER SCIENCE (BSCS)                |");
                                                System.out.println(
                                                                "|                     With specialization Track in DATA MINING                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________THIRD YEAR_____________________________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 311        |Information Management   |   3   |   2   |  1   |     IS 211      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 312        |Enterprise Architecture  |   3   |   2   |  1   |     IS 213      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 313        |Business Process         |   3   |   3   |      |     IS 222      |");
                                                System.out.println(
                                                                "|              |Management               |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 314        |Quantitive Methods       |   3   |   3   |      |3rd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 2     |Data Mining              |   3   |   2   |  1   |3rd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 311    |Fundamentals of Business |   3   |   2   |  1   |   IS BPO 211    |");
                                                System.out.println(
                                                                "|              |Process Outsourcing 101  |       |       |      |   Is BPO 221    |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 312    |Principles of Systems    |   3   |   3   |      |   Is BPO 221,   |");
                                                System.out.println(
                                                                "|              |Thinking                 |       |       |      |   Is BPO 221    |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__21___|__17___|__4___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 8;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                   BACHELOR OF SCIENCE IN COMPUTER SCIENCE (BSCS)                |");
                                                System.out.println(
                                                                "|                     With specialization Track in DATA MINING                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________THIRD YEAR_____________________________________|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GEC Elec 3 |Foreign Language 1       |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 9         |IS Project Management 1  |   3   |   3   |      |     IS 221      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 1  |Evaluation of Business   |   3   |   3   |      |     IS 313      |");
                                                System.out.println(
                                                                "|              |Performance              |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 211        |Capstone Project 1       |   3   |   2   |  1   |3nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 1     |IT Security and Risks    |   3   |   2   |  1   |3nd Year Standing|");
                                                System.out.println(
                                                                "|              |Management               |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 3  |Leadership and Management|   3   |   3   |      |      PE 1,      |");
                                                System.out.println(
                                                                "|              |in the Profession        |       |       |      |      PE 2,      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 221    |Fundamentals of Business |   3   |   2   |  1   |IS BPO 211, 221, |");
                                                System.out.println(
                                                                "|              |Process Outsourcing 102  |       |       |      |   Is BPO 311    |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__21___|__18___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 4) {
                                        if (sem == 1) {
                                                unit1 = 12;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                   BACHELOR OF SCIENCE IN COMPUTER SCIENCE (BSCS)                |");
                                                System.out.println(
                                                                "|                     With specialization Track in DATA MINING                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|_________________________________FOURTH YEAR_____________________________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 411        |IS Strategy, Management, |   3   |   3   |      |4th Year Standing|");
                                                System.out.println(
                                                                "|              |and Acquisition          |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 412        |Application Development  |   3   |   2   |  1   |4th Year Standing|");
                                                System.out.println(
                                                                "|              |and Emerging Technologies|       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 413        |Capstone Project 2       |   3   |   2   |  1   |     IS 323      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 4     |IS Innovations and New   |   3   |   2   |  1   |4th Year Standing|");
                                                System.out.println(
                                                                "|              |Technologies             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS FOR 411    |Foreign Language         |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__15___|__12___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 5;
                                                unit2 = 3;
                                                lab = 0;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                   BACHELOR OF SCIENCE IN COMPUTER SCIENCE (BSCS)                |");
                                                System.out.println(
                                                                "|                     With specialization Track in DATA MINING                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|_________________________________FOURTH YEAR_____________________________________|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|CS 421        |Practicum (486 hours)    |   9   |       |      |4th Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|                                        |       |       |      |                 |");
                                                System.out.println(
                                                                "|____________________________Total Units_|___9___|_______|______|_________________|");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                }
                        } else if (choice == 2) {
                                if (year == 1) {
                                        if (sem == 1) {
                                                unit1 = 22;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                                    CURRICULUM                                   |");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION TECHNOLOGY (BSIT)            |");
                                                System.out.println(
                                                                "|                           With specialization Track in                          |");
                                                System.out.println(
                                                                "|                       Web and Mobile Application Development                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|--------------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 4         |Purposive Communication  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 5         |Art Appreciation         |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|ISS 111       |Introduction to Computing|   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|ISS 112       |Computer Programming 1   |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IT GEC Elec 1 |Health & Wellness Science|   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IT GE Elec 2  |Multicultural Education  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 1          |Physical Activity Towards|   3   |       |      |      None       |");
                                                System.out.println(
                                                                "|              |Health Fitness 1         |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP 1        |CWTS/LTS/MS 1            |   3   |       |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__25___|__23___|__2 __|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 21;
                                                unit2 = 3;
                                                lab = 1;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                                    CURRICULUM                                   |");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION TECHNOLOGY (BSIT)            |");
                                                System.out.println(
                                                                "|                           With specialization Track in                          |");
                                                System.out.println(
                                                                "|                       Web and Mobile Application Development                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 1         |Understanding the Self   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 2         |Readings in Philippine   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |History                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 3         |Mathematics in           |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Modern World             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GEC Elec 2 |Gender and Society       |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS INST 1     |Climate Change and       |   2   |   2   |      |      None       |");
                                                System.out.println(
                                                                "|              |Disaster Risk Management |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 121        |Fundamentals of          |   3   |   3   |      |     IS 111      |");
                                                System.out.println(
                                                                "|              |Information Systems      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 122        |Computer Programming 2   |   3   |   2   |  1   |     IS 112      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 2          |Physical Activity Towards|   2   |   2   |      |      PE 1       |");
                                                System.out.println(
                                                                "|              |Health Fitness II        |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP 2        |CWTS/LTS/MS 2            |  (3)  |       |      |      NSTP 1     |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|                                        |       |       |      |                 |");
                                                System.out.println(
                                                                "|____________________________Total Units_|__26.0_|__24___|__1___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 2) {
                                        if (sem == 1) {
                                                unit1 = 22;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                                    CURRICULUM                                   |");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION TECHNOLOGY (BSIT)            |");
                                                System.out.println(
                                                                "|                           With specialization Track in                          |");
                                                System.out.println(
                                                                "|                       Web and Mobile Application Development                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|_________________________________SECOND YEAR_____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|FIRST SEMESTER|                                                                  |");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 6         |Science Technology, and  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Society                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 8         |The Contemporary World   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Inst 2     |Creative and Critical    |   2   |   1   |  1   |      None       |");
                                                System.out.println(
                                                                "|              |Thinking                 |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 211        |Data Structures and Algo |   3   |   2   |  1   |     IS 122      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 212        |Professional Issues in   |   3   |   3   |      | IS 111, IS 121  |");
                                                System.out.println(
                                                                "|              |Information Systems      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 213        |IT Infrastructure and    |   3   |   2   |  1   | IS 111, IS 121  |");
                                                System.out.println(
                                                                "|              |Network Technologies     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 214        |Organization and         |   3   |   3   |      |     IS 111      |");
                                                System.out.println(
                                                                "|              |Management Concepts      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 3          |Physical Activity Towards|   2   |   2   |      |   PE 1, PE II   |");
                                                System.out.println(
                                                                "|              |Health Fitness III       |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |(Dance, Sports, Group    |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Exercise, Outdoor        |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Adventure Activities     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 211    |Business Communication   |   3   |   3   |      |      GEC 4      |");
                                                System.out.println(
                                                                "|              |for BPO                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__25___|__22___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 20;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                                    CURRICULUM                                   |");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION TECHNOLOGY (BSIT)            |");
                                                System.out.println(
                                                                "|                           With specialization Track in                          |");
                                                System.out.println(
                                                                "|                       Web and Mobile Application Development                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|_________________________________SECOND YEAR_____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 7         |Ethics                   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 9         |Life and Works of Rizal  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 1  |Entrepreneurial Mind     |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 211        |System Analysis & Design |   3   |   2   |  1   |2nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 222        |Financial Management     |   3   |   3   |      |     IS 214      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 1     |IT Audit and Controls    |   3   |   2   |  1   |2nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 4          |Physical Activity Towards|   2   |   2   |      |      PE 1,      |");
                                                System.out.println(
                                                                "|              |Health Fitness IV        |       |       |      |      PE 2,      |");
                                                System.out.println(
                                                                "|              |(Dance, Sports, Group    |       |       |      |      PE 3       |");
                                                System.out.println(
                                                                "|              |Exercise, Outdoor        |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Adventure Activities     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 221    |Service Culture          |   3   |   2   |  1   |    IS BPO 211   |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|                                        |       |       |      |                 |");
                                                System.out.println(
                                                                "|____________________________Total Units_|__23.0_|__20___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 3) {
                                        if (sem == 1) {
                                                unit1 = 18;
                                                unit2 = 3;
                                                lab = 4;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                                    CURRICULUM                                   |");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION TECHNOLOGY (BSIT)            |");
                                                System.out.println(
                                                                "|                           With specialization Track in                          |");
                                                System.out.println(
                                                                "|                       Web and Mobile Application Development                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________THIRD YEAR_____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 311        |Information Management   |   3   |   2   |  1   |     IS 211      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 312        |Enterprise Architecture  |   3   |   2   |  1   |     IS 213      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 313        |Business Process         |   3   |   3   |      |     IS 222      |");
                                                System.out.println(
                                                                "|              |Management               |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 314        |Quantitive Methods       |   3   |   3   |      |3rd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 2     |Data Mining              |   3   |   2   |  1   |3rd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 311    |Fundamentals of Business |   3   |   2   |  1   |   IS BPO 211    |");
                                                System.out.println(
                                                                "|              |Process Outsourcing 101  |       |       |      |   Is BPO 221    |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 312    |Principles of Systems    |   3   |   3   |      |   Is BPO 221,   |");
                                                System.out.println(
                                                                "|              |Thinking                 |       |       |      |   Is BPO 221    |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__21___|__17___|__4___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 18;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                                    CURRICULUM                                   |");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION TECHNOLOGY (BSIT)            |");
                                                System.out.println(
                                                                "|                           With specialization Track in                          |");
                                                System.out.println(
                                                                "|                       Web and Mobile Application Development                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________THIRD YEAR_____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GEC Elec 3 |Foreign Language 1       |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 9         |IS Project Management 1  |   3   |   3   |      |     IS 221      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 1  |Evaluation of Business   |   3   |   3   |      |     IS 313      |");
                                                System.out.println(
                                                                "|              |Performance              |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 211        |Capstone Project 1       |   3   |   2   |  1   |3nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 1     |IT Security and Risks    |   3   |   2   |  1   |3nd Year Standing|");
                                                System.out.println(
                                                                "|              |Management               |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 3  |Leadership and Management|   3   |   3   |      |      PE 1,      |");
                                                System.out.println(
                                                                "|              |in the Profession        |       |       |      |      PE 2,      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 221    |Fundamentals of Business |   3   |   2   |  1   |IS BPO 211, 221, |");
                                                System.out.println(
                                                                "|              |Process Outsourcing 102  |       |       |      |   Is BPO 311    |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__21.0_|__18___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 4) {
                                        if (sem == 1) {
                                                unit1 = 12;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                                    CURRICULUM                                   |");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION TECHNOLOGY (BSIT)            |");
                                                System.out.println(
                                                                "|                           With specialization Track in                          |");
                                                System.out.println(
                                                                "|                       Web and Mobile Application Development                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|_________________________________FOURTH YEAR_____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IT 411        |IS Strategy, Management, |   3   |   3   |      |4th Year Standing|");
                                                System.out.println(
                                                                "|              |and Acquisition          |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IT 412        |Application Development  |   3   |   2   |  1   |4th Year Standing|");
                                                System.out.println(
                                                                "|              |and Emerging Technologies|       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IT 413        |Capstone Project 2       |   3   |   2   |  1   |     IS 323      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IT Elec 4     |IS Innovations and New   |   3   |   2   |  1   |4th Year Standing|");
                                                System.out.println(
                                                                "|              |Technologies             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IT FOR 411    |Foreign Language         |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__15___|__12___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 9;
                                                unit2 = 0;
                                                lab = 0;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION TECHNOLOGY (BSIT)            |");
                                                System.out.println(
                                                                "|                           With specialization Track in                          |");
                                                System.out.println(
                                                                "|                       Web and Mobile Application Development                    |");
                                                System.out.println(
                                                                "|_________________________________FOURTH YEAR_____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IT 421        |Internship/OJT/Practicum |   9   |       |      |4th Year Standing|");
                                                System.out.println(
                                                                "|              |(486 Hours)              |       |       |      |                 |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|___9___|_______|______|_________________|");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                        }
                                } else if (year == 0) {
                                        unit1 = 3;
                                        unit2 = 3;
                                        lab = 2;
                                        System.out.println(
                                                        "|---------------------------------------------------------------------------------|");
                                        System.out.println(
                                                        "|                 BACHELOR OF SCIENCE IN INFORMATION TECHNOLOGY (BSIT)            |");
                                        System.out.println(
                                                        "|                           With specialization Track in                          |");
                                        System.out.println(
                                                        "|                       Web and Mobile Application Development                    |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|____________________________________MID-YEAR_____________________________________|");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|---------------------------------------------------------------------------------|");
                                        System.out.println(
                                                        "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                        System.out.println(
                                                        "|--------------|-------------------------|-------|-------|------|-----------------|");
                                        System.out.println(
                                                        "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                        System.out.println(
                                                        "|--------------|-------------------------|-------|-------|------|-----------------|");
                                        System.out.println(
                                                        "|IT 226        |Application Development  |   3   |   2   |  1   |     IT 221      |");
                                        System.out.println(
                                                        "|              |and Emerging Technologies|       |       |      |                 |");
                                        System.out.println(
                                                        "|--------------|-------------------------|-------|-------|------|-----------------|");
                                        System.out.println(
                                                        "|IS 312        |Web Systems and          |   3   |   2   |  1   |      None       |");
                                        System.out.println(
                                                        "|              |Technologies             |       |       |      |                 |");
                                        System.out.println(
                                                        "|----------------------------------------|-------|-------|------|-----------------|");
                                        System.out.println(
                                                        "|____________________________Total Units_|___6___|___4___|__2___|_________________|");
                                        System.out.println(
                                                        "|---------------------------------------------------------------------------------|");
                                        System.out.println(
                                                        "|---------------------------------------------------------------------------------|");
                                }
                        } else if (choice == 3) {
                                if (year == 1) {
                                        if (sem == 1) {
                                                unit1 = 20;
                                                unit2 = 3;
                                                lab = 1;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|             BACHELOR OF SCIENCE IN DATA SCIENCE AND ANALYTICS (BSDSA)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|--------------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 111       |Fundamentals of          |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|              |Programming              |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 112       |Discrete Structures      |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 113       |Calculus                 |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 1         |Understanding the Self   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 2         |Reading in Philippine    |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |History                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 3         |Mathematics in the       |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Modern World             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 1          |Physical Activity Towards|   2   |   2   |      |      None       |");
                                                System.out.println(
                                                                "|              |Health Fitness 1         |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP/ROTC  1  |NSTP/ROTC 1              |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__23___|__21___|__2___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 20;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|             BACHELOR OF SCIENCE IN DATA SCIENCE AND ANALYTICS (BSDSA)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER                                                                  |");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 121       |Intermediate Programming |   3   |   2   |  1   |     DSA 111     |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 122       |Calculus 2               |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 123       |Introduction to Statistic|   3   |   2   |  1   |     DSA 113     |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 124       |Introduction to          |   3   |   3   |  1   |      None       |");
                                                System.out.println(
                                                                "|              |Data Science             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 4         |Purposive Communication  |   2   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 5         |Art Appreciation         |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 2          |Physical Activity Towards|   2   |   2   |      |      PE 1       |");
                                                System.out.println(
                                                                "|              |Health Fitness II        |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP/ROTC  2  |NSTP/ROTC 2              |  (3)  |   3   |      |   NSTP/ROTC 1   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__23.0_|__20___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 2) {
                                        if (sem == 1) {
                                                unit1 = 19;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|             BACHELOR OF SCIENCE IN DATA SCIENCE AND ANALYTICS (BSDSA)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________SECOND YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 211       |Data Structures and Algo |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 212       |Linear Algebra for Data  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Science                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 213       |Computer-Aided           |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|              |Statistical Inference    |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 214       |Programming for Data     |   3   |   2   |  1   |     IS 122      |");
                                                System.out.println(
                                                                "|              |                         |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 6         |Science, Technology,     |   3   |   3   |      | IS 111, IS 121  |");
                                                System.out.println(
                                                                "|              |SOciety                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 7         |Ethics                   |   3   |   3   |      | IS 111, IS 121  |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA Inst 1    |Climate Change and       |   3   |   3   |      |     IS 111      |");
                                                System.out.println(
                                                                "|              |Disaster Risk Management |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 3          |Physical Activity Towards|   2   |   2   |      |   PE 1, PE II   |");
                                                System.out.println(
                                                                "|              |Health Fitness III       |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |(PATH-Fit)               |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 211    |Business Communication   |   2   |   2   |      |      GEC 4      |");
                                                System.out.println(
                                                                "|              |for BPO                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__22___|__19___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 19;
                                                unit2 = 3;
                                                lab = 4;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|             BACHELOR OF SCIENCE IN DATA SCIENCE AND ANALYTICS (BSDSA)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________SECOND YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 221       |Information Management   |   3   |   2   |  1   |  DSA 124, 211   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 222       |Algorithm and Complexity |   3   |   2   |  1   |     DSA 211     |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 223       |Artificial Intelligence  |   3   |   2   |  1   |     DSA 211     |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 224       |Information Presentation |   3   |   2   |  1   |DSA 123, 212, 211|");
                                                System.out.println(
                                                                "|              |and Visualization        |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 8         |The Contemporary World   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 9         |Life and Works of Rizal  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA Inst 2    |Entrepreneurial          |   2   |   2   |      |      None       |");
                                                System.out.println(
                                                                "|              |Management               |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 4          |Physical Activity Towards|       |       |      |      PE 3       |");
                                                System.out.println(
                                                                "|              |Health and Fitness 4     |   2   |   2   |      |                 |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__22.0_|__18___|__4___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        }
                                } else if (year == 3) {
                                        if (sem == 1) {
                                                unit1 = 17;
                                                unit2 = 3;
                                                lab = 5;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|             BACHELOR OF SCIENCE IN DATA SCIENCE AND ANALYTICS (BSDSA)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________THIRD YEAR____________________________________|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|--------------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 311       |Computational Statistics |   3   |   3   |      |DSA 121, 213, 212|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 312       |Exploratory Data Analysis|   3   |   2   |  1   |     DSA 123     |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 313       |Business Intelligence    |   3   |   2   |  1   |     DSA 224     |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 314       |Machine Learning & Data  |   3   |   2   |  1   |  DSA 213, 233   |");
                                                System.out.println(
                                                                "|              |Mining I                 |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 315       |Data Management and      |   3   |   2   |  1   |     DSA 221     |");
                                                System.out.println(
                                                                "|              |Warehousing              |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 316       |Elective 1               |   3   |   2   |  1   |       None      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA Inst 3    |Creative Critical        |   2   |   2   |      |       None      |");
                                                System.out.println(
                                                                "|              |Thinking Skills          |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__20___|__15___|__5___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 15;
                                                unit2 = 3;
                                                lab = 5;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|             BACHELOR OF SCIENCE IN DATA SCIENCE AND ANALYTICS (BSDSA)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________THIRD YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|--------------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 321       |Principle of Big Data    |   3   |   2   |  1   |    DSA 315      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 322       |Information Security and |   3   |   2   |  1   |3rd Year Standing|");
                                                System.out.println(
                                                                "|              |Data Privacy             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 323       |Special Topics in Data   |   3   |   2   |  1   |3rd Year Standing|");
                                                System.out.println(
                                                                "|              |Science                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 324       |Research Methods         |   3   |   2   |  1   |3nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA Elec 1    |Environmental Science    |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 325       |Elective 2               |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__18.0_|__13___|__5___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 4) {
                                        if (sem == 1) {
                                                unit1 = 15;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|             BACHELOR OF SCIENCE IN DATA SCIENCE AND ANALYTICS (BSDSA)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________FOURTH YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|--------------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 411       |Social Issues and        |   3   |   3   |      |4th Year Standing|");
                                                System.out.println(
                                                                "|              |Professional Practice 1  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 412       |Capstone Project         |   3   |   2   |  1   |4th Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 413       |Elective 3               |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 413       |Elective 4               |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA Elec 2    |Gender and Society       |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IT FOR 411    |Foreign Language         |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__18___|__15___|__3___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 6;
                                                unit2 = 0;
                                                lab = 0;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|             BACHELOR OF SCIENCE IN DATA SCIENCE AND ANALYTICS (BSDSA)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________FOURTH YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|DSA 421       |On the job training      |   6   |       |      |4th Year Standing|");
                                                System.out.println(
                                                                "|              |(320 Hours)              |       |   6   |      |                 |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|___6___|___6___|______|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                }
                        } else if (choice == 4) {
                                if (year == 1) {
                                        if (sem == 1) {
                                                unit1 = 17;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION SYSTEM (BSIS)                |");
                                                System.out.println(
                                                                "|                          With specialization Track in                           |");
                                                System.out.println(
                                                                "|             Service Management for Business Process Outsourcing (BPO)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|--------------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 4         |Purposive Communication  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 5         |Art Appreciation         |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|ISS 111       |Introduction to Computing|   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|ISS 112       |Computer Programming 1   |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GEC Elec 1 |Health & Wellness Science|   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 2  |Multicultural Education  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 1          |Physical Activity Towards|   3   |       |      |      None       |");
                                                System.out.println(
                                                                "|              |Health Fitness 1         |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP 1        |CWTS/LTS/MS 1            |   3   |       |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__20___|__18___|__2 __|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 19;
                                                unit2 = 3;
                                                lab = 1;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION SYSTEM (BSIS)                |");
                                                System.out.println(
                                                                "|                          With specialization Track in                           |");
                                                System.out.println(
                                                                "|             Service Management for Business Process Outsourcing (BPO)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 1         |Understanding the Self   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 2         |Readings in Philippine   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |History                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 3         |Mathematics in           |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Modern World             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GEC Elec 2 |Gender and Society       |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS INST 1     |Climate Change and       |   2   |   2   |      |      None       |");
                                                System.out.println(
                                                                "|              |Disaster Risk Management |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 121        |Fundamentals of          |   3   |   3   |      |     IS 111      |");
                                                System.out.println(
                                                                "|              |Information Systems      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 122        |Computer Programming 2   |   3   |   2   |  1   |     IS 112      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 2          |Physical Activity Towards|   2   |   2   |      |      PE 1       |");
                                                System.out.println(
                                                                "|              |Health Fitness II        |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP 2        |CWTS/LTS/MS 2            |  (3)  |       |      |      NSTP 1     |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|              |                         |       |       |      |                 |");
                                                System.out.println(
                                                                "|______________|_____________Total Units_|__22.0_|__21___|__1___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 2) {
                                        if (sem == 1) {
                                                unit1 = 22;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION SYSTEM (BSIS)                |");
                                                System.out.println(
                                                                "|                          With specialization Track in                           |");
                                                System.out.println(
                                                                "|             Service Management for Business Process Outsourcing (BPO)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________SECOND YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 6         |Science Technology, and  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Society                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 8         |The Contemporary World   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Inst 2     |Creative and Critical    |   2   |   1   |  1   |      None       |");
                                                System.out.println(
                                                                "|              |Thinking                 |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 211        |Data Structures and Algo |   3   |   2   |  1   |     IS 122      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 212        |Professional Issues in   |   3   |   3   |      | IS 111, IS 121  |");
                                                System.out.println(
                                                                "|              |Information Systems      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 213        |IT Infrastructure and    |   3   |   2   |  1   | IS 111, IS 121  |");
                                                System.out.println(
                                                                "|              |Network Technologies     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 214        |Organization and         |   3   |   3   |      |     IS 111      |");
                                                System.out.println(
                                                                "|              |Management Concepts      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 3          |Physical Activity Towards|   2   |   2   |      |   PE 1, PE II   |");
                                                System.out.println(
                                                                "|              |Health Fitness III       |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |(Dance, Sports, Group    |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Exercise, Outdoor        |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Adventure Activities     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 211    |Bussiness Communication  |   3   |   3   |      |      GEC 4      |");
                                                System.out.println(
                                                                "|              |for BPO                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__25___|__22___|__3___|_________________|");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 20;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION SYSTEM (BSIS)                |");
                                                System.out.println(
                                                                "|                          With specialization Track in                           |");
                                                System.out.println(
                                                                "|             Service Management for Business Process Outsourcing (BPO)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________SECOND YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 7         |Ethics                   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 9         |Life and Works of Rizal  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 1  |Entrepreneurial Mind     |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 211        |System Analysis & Design |   3   |   2   |  1   |2nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 222        |Financial Management     |   3   |   3   |      |     IS 214      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 1     |IT Audit and Controls    |   3   |   2   |  1   |2nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 4          |Physical Activity Towards|   2   |   2   |      |      PE 1,      |");
                                                System.out.println(
                                                                "|              |Health Fitness IV        |       |       |      |      PE 2,      |");
                                                System.out.println(
                                                                "|              |(Dance, Sports, Group    |       |       |      |      PE 3       |");
                                                System.out.println(
                                                                "|              |Exercise, Outdoor        |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Adventure Activities     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 221    |Service Culture          |   3   |   2   |  1   |    IS BPO 211   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|              |                         |       |       |      |                 |");
                                                System.out.println(
                                                                "|______________|_____________Total Units_|__23.0_|__20___|__3___|_________________|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                        }
                                } else if (year == 3) {
                                        if (sem == 1) {
                                                unit1 = 18;
                                                unit2 = 3;
                                                lab = 4;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION SYSTEM (BSIS)                |");
                                                System.out.println(
                                                                "|                          With specialization Track in                           |");
                                                System.out.println(
                                                                "|             Service Management for Business Process Outsourcing (BPO)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________THIRD YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 311        |Information Management   |   3   |   2   |  1   |     IS 211      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 312        |Enterprise Architecture  |   3   |   2   |  1   |     IS 213      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 313        |Business Process         |   3   |   3   |      |     IS 222      |");
                                                System.out.println(
                                                                "|              |Management               |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 314        |Quantitive Methods       |   3   |   3   |      |3rd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 2     |Data Mining              |   3   |   2   |  1   |3rd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 311    |Fundamentals of Business |   3   |   2   |  1   |   IS BPO 211    |");
                                                System.out.println(
                                                                "|              |Process Outsourcing 101  |       |       |      |   Is BPO 221    |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 312    |Principles of Systems    |   3   |   3   |      |   Is BPO 221,   |");
                                                System.out.println(
                                                                "|              |Thinking                 |       |       |      |   Is BPO 221    |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__21___|__17___|__4___|_________________|");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 18;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION SYSTEM (BSIS)                |");
                                                System.out.println(
                                                                "|                          With specialization Track in                           |");
                                                System.out.println(
                                                                "|             Service Management for Business Process Outsourcing (BPO)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________THIRD YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GEC Elec 3 |Foreign Language 1       |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 9         |IS Project Management 1  |   3   |   3   |      |     IS 221      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 1  |Evaluation of Business   |   3   |   3   |      |     IS 313      |");
                                                System.out.println(
                                                                "|              |Performance              |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 211        |Capstone Project 1       |   3   |   2   |  1   |3nd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 1     |IT Security and Risks    |   3   |   2   |  1   |3nd Year Standing|");
                                                System.out.println(
                                                                "|              |Management               |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS GE Elec 3  |Leadership and Management|   3   |   3   |      |      PE 1,      |");
                                                System.out.println(
                                                                "|              |in the Profession        |       |       |      |      PE 2,      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS BPO 221    |Fundamentals of Business |   3   |   2   |  1   |IS BPO 211, 221, |");
                                                System.out.println(
                                                                "|              |Process Outsourcing 102  |       |       |      |   Is BPO 311    |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|              |                         |       |       |      |                 |");
                                                System.out.println(
                                                                "|____________________________Total Units_|__21.0_|__18___|__3___|_________________|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        }
                                } else if (year == 4) {
                                        if (sem == 1) {
                                                unit1 = 12;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION SYSTEM (BSIS)                |");
                                                System.out.println(
                                                                "|                          With specialization Track in                           |");
                                                System.out.println(
                                                                "|             Service Management for Business Process Outsourcing (BPO)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________FOURTH YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 411        |IS Strategy, Management, |   3   |   3   |      |4th Year Standing|");
                                                System.out.println(
                                                                "|              |and Acquisition          |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 412        |Application Development  |   3   |   2   |  1   |4th Year Standing|");
                                                System.out.println(
                                                                "|              |and Emerging Technologies|       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 413        |Capstone Project 2       |   3   |   2   |  1   |     IS 323      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Elec 4     |IS Innovations and New   |   3   |   2   |  1   |4th Year Standing|");
                                                System.out.println(
                                                                "|              |Technologies             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS FOR 411    |Foreign Language         |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__15___|__12___|__3___|_________________|");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 9;
                                                unit2 = 0;
                                                lab = 0;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF SCIENCE IN INFORMATION SYSTEM (BSIS)                |");
                                                System.out.println(
                                                                "|                          With specialization Track in                           |");
                                                System.out.println(
                                                                "|             Service Management for Business Process Outsourcing (BPO)           |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________FOURTH YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER                                                                  |");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 421        |Practicum for Information|   9   |   9   |      |4th Year Standing|");
                                                System.out.println(
                                                                "|              |Systems/Internship       |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Program (486 hours)      |       |       |      |                 |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|___9___|___9___|______|_________________|");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                        }
                                }
                        } else if (choice == 5) {
                                if (year == 1) {
                                        if (sem == 1) {
                                                unit1 = 20;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF LIBRARY AND INFORMATION SCIENCE (BLIS)              |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|--------------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 4         |Purposive Communication  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 5         |Art Appreciation         |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 111       |Introduction to Library  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |and Information Science  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS spt 1     |School/Academid Lidership|   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 111   |Information Processing   |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|              |and Handling in Libraries|       |       |      |                 |");
                                                System.out.println(
                                                                "|              |and Information          |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Centers                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 112   |Office Productivity      |   3   |   2   |  1   |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS Inst 1    |Climate Change and       |   2   |   2   |      |      None       |");
                                                System.out.println(
                                                                "|              |Disaster Risk Management |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 1          |Physical Activity Towards|   2   |   2   |      |      None       |");
                                                System.out.println(
                                                                "|              |Health and Fitness 1     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP 1        |CWTS/LTS/MS 1            |  (3)  |   3   |      |      None       |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__23___|__21___|__2___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 20;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF LIBRARY AND INFORMATION SCIENCE (BLIS)              |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 1         |Understanding the Self   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 2         |Readings in Philippine   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |History                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 3         |Mathematics in           |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Modern World             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 121       |Collection Management of |   3   |   3   |      |      LIS 111    |");
                                                System.out.println(
                                                                "|              |Information Resources    |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS Spt 2     |Special/Public           |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Librarianship            |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 1     |Web Technologies in      |   3   |   2   |  1   |   LIS ICT 111   |");
                                                System.out.println(
                                                                "|              |Libraries and Information|       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 122   |Programming              |   3   |   2   |  1   |   LIS ICT 111   |");
                                                System.out.println(
                                                                "|              |Fundamentals 1           |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 2          |Physical Activity Towards|   2   |   2   |      |      PE 1       |");
                                                System.out.println(
                                                                "|              |Health Fitness II        |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|NSTP 2        |CWTS/LTS/MS 2            |  (3)  |  3    |      |      NSTP 1     |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|              |                         |       |       |      |                 |");
                                                System.out.println(
                                                                "|______________|_____________Total Units_|__23.0_|__21___|__2___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        }
                                } else if (year == 2) {
                                        if (sem == 1) {
                                                unit1 = 23;
                                                unit2 = 3;
                                                lab = 1;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF LIBRARY AND INFORMATION SCIENCE (BLIS)              |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________SECOND YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 6         |Science Technology, and  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |Society                  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 8         |The Contemporary World   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS Inst 2     |Creative and Critical    |   2   |   1   |  1   |      None       |");
                                                System.out.println(
                                                                "|              |Thinking                 |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS GE Elec 1 |The Entrepreneurial Mind |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 211       |Information Resources    |   3   |   3   |      |LIS 111, LIS 121 |");
                                                System.out.println(
                                                                "|              |and Services 1           |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 213        |Organization of          |   3   |   3   |      |LIS 111, LIS 121 |");
                                                System.out.println(
                                                                "|              |Information Resources 1  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS Spt 3     |Preservation of Infor-   |   3   |   3   |      |2nd Year Standing|");
                                                System.out.println(
                                                                "|              |mation Fundamentals 2    |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 221   |Programming              |   3   |   2   |  1   |   LIS ICT 221   |");
                                                System.out.println(
                                                                "|              |Fundamentals 2           |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 3          |Physical Activity Towards|   2   |   2   |      |   PE 1, PE II   |");
                                                System.out.println(
                                                                "|              |Health Fitness III       |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |(PATH-Fit)               |       |       |      |                 |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__26___|__25___|__1___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 23;
                                                unit2 = 3;
                                                lab = 1;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF LIBRARY AND INFORMATION SCIENCE (BLIS)              |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________SECOND YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 7         |Ethics                   |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|GEC 9         |Life and Works of Rizal  |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS GE Elec 2 |Leadership and Management|   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|              |in the Profession        |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 211       |Information Resources    |   3   |   3   |      |     LIS 211     |");
                                                System.out.println(
                                                                "|              |and Services II          |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 222       |Organization of Infor-   |   3   |   3   |      |     LIS 212     |");
                                                System.out.println(
                                                                "|              |mation Resources II      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 223       |Library Materials for    |   3   |   3   |      |    LIS  121     |");
                                                System.out.println(
                                                                "|              |Young Adults             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 211   |Digital Libraries and    |   3   |   2   |  1   |   LIS ICT 121   |");
                                                System.out.println(
                                                                "|              |Resources                |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS Spt 4     |Philosophies and         |   3   |   3   |      |2nd year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|PE 4          |Physical Activity Towards|   2   |   2   |      |      PE 1,      |");
                                                System.out.println(
                                                                "|              |Health Fitness IV        |       |       |      |      PE 2,      |");
                                                System.out.println(
                                                                "|              |(PATH-Fit)               |       |       |      |      PE 3       |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__26.0_|__25___|__1___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        }
                                } else if (year == 3) {
                                        if (sem == 1) {
                                                unit1 = 18;
                                                unit2 = 3;
                                                lab = 1;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF LIBRARY AND INFORMATION SCIENCE (BLIS)              |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________THIRD YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 311       |Indexing and Abstracting |   3   |   3   |      |LIS 212, LIS  222|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 312       |Introduction to Records  |   3   |   3   |      |       None      |");
                                                System.out.println(
                                                                "|              |Management and Archives  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 313       |Library and Information  |   3   |   3   |      |LIS 221, LIS 222 |");
                                                System.out.println(
                                                                "|              |Management in Academic   |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Libraries                |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 313   |Systems Analysis and     |   3   |   2   |  1   |3rd Year Standing|");
                                                System.out.println(
                                                                "|              |Design in Libraries and  |       |       |      |                 |");
                                                System.out.println(
                                                                "|              |Information Centers      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS GE Elec 3 |Environmental Science    |   3   |   3   |      |      None       |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS Spt 5     |Educational Technogy     |   3   |   3   |      |3rd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS Spt 6     |Indigenous Knowledge and |   3   |   3   |      |3rd Year Standing|");
                                                System.out.println(
                                                                "|              |Multi-Culturalism        |       |       |      |                 |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__21___|__20___|__1___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 21;
                                                unit2 = 3;
                                                lab = 2;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF LIBRARY AND INFORMATION SCIENCE (BLIS)              |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________THIRD YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 321       |Management of Libraries  |   3   |   3   |      | LIS 111-LIS 311 |");
                                                System.out.println(
                                                                "|              |and Information Centers  |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 322       |Information Literacy     |   3   |   3   |      | LIS 111-LIS 311 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 323       |Information Sources and  |   3   |   3   |      |     IS 313      |");
                                                System.out.println(
                                                                "|              |Academic Librarianship   |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 321   |Database Design for      |   3   |   2   |  1   |   LIS ICT 311   |");
                                                System.out.println(
                                                                "|              |Libraries                |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 322   |Introductoin to          |   3   |   2   |  1   |   LIS ICT 311   |");
                                                System.out.println(
                                                                "|              |Data Science             |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS Spt 7     |Seminar in Library and   |   3   |   3   |      |3rd Year Standing|");
                                                System.out.println(
                                                                "|              |Information Science      |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS Spt 8     |Foreign Language         |   3   |   3   |      |3rd Year Standing|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__24___|__22___|__2___|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        }
                                } else if (year == 4) {
                                        if (sem == 1) {
                                                unit1 = 9;
                                                unit2 = 3;
                                                lab = 3;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF LIBRARY AND INFORMATION SCIENCE (BLIS)              |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________FOURTH YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 411       |Research Methods in      |   3   |   2   |  1   | LIS 111-LIS 312 |");
                                                System.out.println(
                                                                "|              |Library and Information  |       |       |      |LIS ICT 111- LIS |");
                                                System.out.println(
                                                                "|              |Science                  |       |       |      |     ICT 322     |");
                                                System.out.println(
                                                                "|              |                         |       |       |      |LIS Elec 1 - LIS |");
                                                System.out.println(
                                                                "|              |                         |       |       |      |     Elec 7      |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 412       |Library Practice I       |   3   |       |  3   |                 |");
                                                System.out.println(
                                                                "|              |(200 Hours)              |       |       |      |LIS 111 - LIS 323|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|IS 413        |Internet Technologies and|   3   |   2   |  1   |4th Year Standing|");
                                                System.out.println(
                                                                "|              |Information Services     |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 412   |Data Science 2           |   3   |   2   |  1   |   LIS ICT 322   |");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|____________________________Total Units_|__12___|__6___|__3____|_________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");

                                        } else if (sem == 2) {
                                                unit1 = 6;
                                                unit2 = 3;
                                                lab = 1;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                 BACHELOR OF LIBRARY AND INFORMATION SCIENCE (BLIS)              |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|__________________________________FOURTH YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|SECOND SEMESTER------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.    |Course Title             |  Unit | No. of Units | Pre-requisite   |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|Lecture| Lab. |-----------------|");
                                                System.out.println(
                                                                "|LIS 421       |Thesis/Research Writing  |   3   |   2   |  1   |      LIS 411    |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS 422       |Library Practice II      |   3   |       |  3   |      LIS 412    |");
                                                System.out.println(
                                                                "|              |                         |       |       |      |                 |");
                                                System.out.println(
                                                                "|--------------|-------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|LIS ICT 421   |Project Management       |   3   |   3   |      |4th Year Standing|");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                                System.out.println(
                                                                "|                                        |       |       |      |                 |");
                                                System.out.println(
                                                                "|____________________________Total Units_|___9___|___5___|__1___|_________________|");
                                                System.out.println(
                                                                "|----------------------------------------|-------|-------|------|-----------------|");
                                        }
                                }
                        } else if (choice == 6) {
                                if (year == 1) {
                                        if (sem == 1) {
                                                unit1 = 9;
                                                unit2 = 3;
                                                lab = 0;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                       MASTER IN INFORMATION TECHNOLOGY (MIT)                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|FIRST SEMESTER-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|Course No.     |             Course Title                |Units |  Pre-Requisite |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|IT 101         |Structured Programming Language          |  3   |      None      |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|IT 102         |Database Management Systems              |  3   |      None      |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|IT 103         |Operating Systems                        |  3   |      None      |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|IT 104         |Data Communications and Computer Networks|  3   |      None      |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|______________________________________________Total Units|_12___|________________|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                        } else if (sem == 2) {
                                                unit1 = 9;
                                                unit2 = 3;
                                                lab = 0;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                       MASTER IN INFORMATION TECHNOLOGY (MIT)                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________FIRST YEAR____________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|Second Semester------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.     |             Course Title                |Units |  Pre-Requisite |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|IT 101         |Advanced Data Structure and Algorithm    |  3   |      None      |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|IT 102         |Data Warehousing and Data Mining         |  3   |      None      |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|IT 103         |Advanced Database Systems                |  3   |      None      |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|IT 104         |Advanced System Design and Implementation|  3   |      None      |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|---------------|------------------------------Total Units| 12   |                |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------------------------------|");
                                        }
                                } else if (year == 2) {
                                        if (sem == 1) {
                                                unit1 = 3;
                                                unit2 = 3;
                                                lab = 0;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                       MASTER IN INFORMATION TECHNOLOGY (MIT)                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________SECOND YEAR___________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|First Semester-------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|Course No.     |             Course Title                |Units |  Pre-Requisite |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|MIT Ins. 1     |Climate Change and Disaster Risk         |  3   |      None      |");
                                                System.out.println(
                                                                "|               |Management                               |      |                |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|MIT 301        |Capstone in Information Technology  1    |  3   |     2nd Year   |");
                                                System.out.println(
                                                                "|               |                                         |      |     Standing   |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|-------------- |------------------------------Total Units|  6   |                |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");

                                        } else if (sem == 2) {
                                                unit1 = 0;
                                                unit2 = 3;
                                                lab = 0;
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                       MASTER IN INFORMATION TECHNOLOGY (MIT)                    |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|___________________________________SECOND YEAR___________________________________|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|Second Semester|                                                                 |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|Course No.     |             Course Title                |Units |  Pre-Requisite |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|MIT 302        |Capstone in Information Technology  2    |  3   |     MIT 301    |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|______________________________________________Total Units|__3___|________________|");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                                System.out.println(
                                                                "|               |                    TOTAL NUMBER OF UNITS|  39  |                |");
                                                System.out.println(
                                                                "|---------------|-----------------------------------------|------|----------------|");
                                        }
                                } else if (year == 0) {
                                        unit1 = 0;
                                        unit2 = 3;
                                        lab = 0;
                                        System.out.println(
                                                        "|---------------------------------------------------------------------------------|");
                                        System.out.println(
                                                        "|                       MASTER IN INFORMATION TECHNOLOGY (MIT)                    |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|Midyear        |                                                                 |");
                                        System.out.println(
                                                        "|---------------|-----------------------------------------------------------------|");
                                        System.out.println(
                                                        "|Course No.     |             Course Title                |Units |  Pre-Requisite |");
                                        System.out.println(
                                                        "|---------------|-----------------------------------------|------|----------------|");
                                        System.out.println(
                                                        "|MIT 215        |Cloud Computing                          |  3   |      None      |");
                                        System.out.println(
                                                        "|---------------|-----------------------------------------|------|----------------|");
                                        System.out.println(
                                                        "|MIT 216        |Applied Machine Learning                 |  3   |    MIT 202     |");
                                        System.out.println(
                                                        "|---------------|-----------------------------------------|------|----------------|");
                                        System.out.println(
                                                        "|______________________________________________Total Units|_12___|________________|");
                                        System.out.println(
                                                        "|---------------------------------------------------------------------------------|");
                                        System.out.println(
                                                        "|---------------------------------------------------------------------------------|");
                                }
                        }

                        if (sem == 1) {
                                // After showing the course table(s) ask confirmation to proceed
                                boolean courseConfirmed = false;
                                // Keep current choice/year/sem but allow re-selection if user declines
                                while (!courseConfirmed) {
                                        System.out.println(
                                                        "|---------------------------------------------------------------------------------|");
                                        System.out.println(
                                                        "|---------------------------------------------------------------------------------|");
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|                                                                                 |");

                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|                Confirm selection and proceed to Personal Information?           |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|                       Type Y to proceed or N to reselect course                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.print("|Selection: ");
                                        String conf = sc.next().trim();
                                        if (conf.equalsIgnoreCase("Y")) {
                                                courseConfirmed = true;
                                                break;
                                        } else if (conf.equalsIgnoreCase("N")) {
                                                // Reselect course/year/sem (simple re-prompt)
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|---------------------------------------------------------------------------------|");
                                                System.out.println(
                                                                "|                                                                                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|--------------------------------Available courses--------------------------------|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.print("|Selection: ");
                                                for (int i = 0; i < courses.length; i++) {
                                                        System.out.println(courses[i]);
                                                }

                                                // choose course
                                                int newChoice = -1;
                                                while (true) {
                                                        System.out.print("Choose course (1-" + courses.length + "): ");
                                                        String token = sc.next().trim();
                                                        try {
                                                                newChoice = Integer.parseInt(token);
                                                                if (newChoice >= 1 && newChoice <= courses.length)
                                                                        break;
                                                        } catch (NumberFormatException e) {
                                                        }
                                                        System.out.println(
                                                                        "Enter a valid number 1-" + courses.length);
                                                }
                                                choice = newChoice;

                                                // choose year
                                                int newYear = -1;
                                                while (true) {
                                                        System.out.print("Choose year level (1-4) or type Midyear: ");
                                                        String ytok = sc.next().trim();
                                                        if (ytok.equalsIgnoreCase("midyear")) {
                                                                newYear = 0;
                                                                break;
                                                        }
                                                        try {
                                                                newYear = Integer.parseInt(ytok);
                                                                if (newYear >= 1 && newYear <= 4)
                                                                        break;
                                                        } catch (NumberFormatException e) {
                                                        }
                                                        System.out.println("Invalid year. Enter 1-4 or Midyear.");
                                                }
                                                year = newYear;

                                                // choose semester
                                                int newSem = -1;
                                                while (true) {
                                                        System.out.print("Choose semester (1-3): ");
                                                        String stok = sc.next().trim();
                                                        try {
                                                                newSem = Integer.parseInt(stok);
                                                                if (newSem >= 1 && newSem <= 3)
                                                                        break;
                                                        } catch (NumberFormatException e) {
                                                        }
                                                        System.out.println("Enter a valid semester number 1-3.");
                                                }
                                                sem = newSem;

                                                // Show short summary of selection and loop back to confirm
                                                String courseName = courses[choice - 1];
                                                String yearStr = (year == 0) ? "Midyear" : ("Year " + year);
                                                System.out.println(
                                                                "|                                                                                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "| Current selection===============================================================|");
                                                System.out.println("| Course: " + courseName);
                                                System.out.println("| Level:  " + yearStr + "    Semester: " + sem);
                                                System.out.println(
                                                                "|=================================================================================|");
                                                // loop will ask confirmation again
                                        } else {
                                                System.out.println(
                                                                "|                                                                                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|                        Invalid input. Please type Y or N.                       |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                        }
                                }
                        }

                        // Personal Information flow (fill up, confirm to proceed or re-enter)
                        boolean personalConfirmed = false;
                        String firstName = "", middleName = "", lastName = "";
                        String birthdate = "", gender = "", contactNo = "", email = "", address = "", gwa = "";
                        while (!personalConfirmed) {
                                System.out.println(
                                                "|                                                                                 |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|============================== Personal Information =============================|");
                                System.out.println(
                                                "|=================================================================================|");

                                System.out.print("|First Name: ");
                                firstName = sc.next().trim();

                                System.out.print("|Middle Name / Initial: ");
                                middleName = sc.next().trim();

                                System.out.print("|Last Name: ");
                                lastName = sc.next().trim();

                                System.out.print("|Birthdate (e.g. MM/DD/YYYY): ");
                                birthdate = sc.next().trim();

                                System.out.print("|Gender: ");
                                gender = sc.next().trim();

                                System.out.print("|GWA: ");
                                gwa = sc.next().trim();

                                System.out.print("|Contact Number: ");
                                contactNo = sc.next().trim();

                                System.out.print("|Email Address: ");
                                email = sc.next().trim();
                                sc.nextLine();

                                System.out.print("|Address: ");
                                address = sc.nextLine().trim();
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|                   Please confirm the entered Personal Information               |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println("| Name: " + firstName + " " + middleName + " " + lastName);
                                System.out.println("| GWA: " + gwa);
                                System.out.println("| Birthdate: " + birthdate);
                                System.out.println("| Gender: " + gender + "  Contact: " + contactNo);
                                System.out.println("| Email: " + email);
                                System.out.println("| Address: " + address);
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|     Type Y to proceed to Academic Details, N to re-enter Personal Information   |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.print("|Selection: ");
                                String pconf = sc.next().trim();
                                if (pconf.equalsIgnoreCase("Y")) {
                                        personalConfirmed = true;
                                        break;
                                } else if (pconf.equalsIgnoreCase("N")) {
                                        // loop again to re-enter personal info
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|========================= Re-enter Personal Information =========================|");
                                } else {
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|                       Invalid input. Please type Y or N                         |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                }
                        }

                        // Academic Details flow (fill up, final confirmation)
                        boolean acadConfirmed = false;
                        String schoolName = "", lastYearAttended = "", lrn = "", previousStrand = "",
                                        honors = "";
                        while (!acadConfirmed) {

                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|============================== Academic / Background ============================|");
                                System.out.println(
                                                "|=================================================================================|");
                                sc.nextLine();
                                System.out.print("|Name of Last School Attended: ");
                                schoolName = sc.nextLine().trim();

                                System.out.print("|Last Year Attended / Graduated: ");
                                lastYearAttended = sc.nextLine().trim();

                                System.out.print("|Learner Reference No. (LRN) (or N/A): ");
                                lrn = sc.nextLine().trim();

                                System.out.print("|Previous Strand / Track (if any): ");
                                previousStrand = sc.nextLine().trim();

                                System.out.print("|Honors / Awards (if any): ");
                                honors = sc.nextLine().trim();

                                System.out.println(
                                                "|                                                                                 |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|                   Please confirm the entered Academic Details                   |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println("| School: " + schoolName);
                                System.out.println("| Last Year Attended: " + lastYearAttended);
                                System.out.println("| LRN: " + lrn);
                                System.out.println("| Previous Strand: " + previousStrand);
                                System.out.println("| Honors/Awards: " + honors);
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|         Type Y to finalize Academic Details, N to re-enter Academic Details     |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.print("|Selection: ");
                                String aconf = sc.next().trim();
                                if (aconf.equalsIgnoreCase("Y")) {
                                        acadConfirmed = true;
                                        break;
                                } else if (aconf.equalsIgnoreCase("N")) {
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|                           Re-enter Academic Details                             |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                } else {
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|                        Invalid input. Please type Y or N                        |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                }

                                // Finalize enrollment summary
                                System.out.println(
                                                "|                                                                                 |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|=============================== Enrollment Summary ==============================|");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println("| Student: " + firstName + " " + middleName + " " + lastName);
                                System.out.println("| Course: " + courses[choice - 1]);
                                System.out.println("| Level/Sem: " + ((year == 0) ? "Midyear" : "Year " + year)
                                                + " / Sem " + sem);
                                System.out.println("| School: " + schoolName + "  LRN: " + lrn);
                                System.out.println("| Contact: " + contactNo + "  Email: " + email);
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|            If you want to change Personal Information, you may do so            |");
                                System.out.println(
                                                "|              by selecting the appropriate option after this summary.            |");
                                System.out.println(
                                                "|=================================================================================|");
                        }
                        boolean tuitionFee = false;
                        String courseName = courses[choice - 1];
                        String yearStr = (year == 0) ? "Midyear" : ("Year " + year);
                        Double totalAss = (double) ((unit1 * 100) + (unit2 * 50) + (lab * 450) + 60 + 50 + 100 + 25 + 40
                                        + 50 + 40 + 500 + 100
                                        + 50 + +20 + 100 + 50 + 50);
                        while (!tuitionFee) {
                                System.out.println(
                                                "|                                                                                 |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "| Current selected:                                                               |");
                                System.out.println("| Course: " + courseName);
                                System.out.println("| Level:  " + yearStr + "    Semester: " + sem);
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "| Tuition Fee Breakdown:                                                           ");
                                System.out.println("| Tuition Fee: " + unit1 + "x 100/unit =" + unit1 * 100 + "");
                                System.out.println("| Tuition Fee: " + unit2 + "x 50/unit =" + unit2 * 50 + "");
                                System.out.println(
                                                "| Laboratory Fees:                                                                  ");
                                System.out.println(
                                                "| Computer Laboratory: " + lab + "x 450/subject =" + lab * 450 + "");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|Tuition Fee Information:                                                         |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println("| Tuition Fee: " + unit1 + "x 100/unit = P" + unit1 * 100 + "");
                                System.out.println("| Tuition Fee: " + unit2 + "x 50/unit = P" + unit2 * 50 + "");
                                System.out.println(
                                                "| Laboratory Fees:                                                                  ");
                                System.out.println(
                                                "| Computer Laboratory: " + lab + "x 450/subject = P" + lab * 450 + "");
                                System.out.println(
                                                "|                                                                                  ");
                                System.out.println(
                                                "| Miscellaneous Fees:                                                             ");
                                System.out.println("| SBO/SSC/SSCF 60.00   ");
                                System.out.println(
                                                "| School Paper/University Organ Fee 50.00                                         ");
                                System.out.println(
                                                "| ID Fee 100.00                                                                   ");
                                System.out.println(
                                                "| Socio Cultural Fee 25.00                                                        ");
                                System.out.println(
                                                "| Insurance 40.00                                                                 ");
                                System.out.println(
                                                "| Journal Fee 50.00                                                               ");
                                System.out.println(
                                                "| Internet Fee 40.00                                                              ");
                                System.out.println(
                                                "| Student Development Fee 500.00                                                  ");
                                System.out.println(
                                                "| Entrance Fee 100.00                                                             ");
                                System.out.println(
                                                "| Athletics Fee 50.00                                                             ");
                                System.out.println(
                                                "| Guidance Fee 20.00                                                              ");
                                System.out.println(
                                                "| Library Fee 100.00                                                              ");
                                System.out.println(
                                                "| Medical and Dental Fee 50.00                                                    ");
                                System.out.println(
                                                "| Registration Fee 50.00  1,234.00                                                ");
                                System.out.println("| Total Asssessment: " + totalAss);
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "| Proceed to Payment? (Y/N)                                                       |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.print("| Selection: ");
                                String proceed = sc.next();

                                if (proceed.equalsIgnoreCase("Y")) {
                                        tuitionFee = true;
                                } else if (proceed.equalsIgnoreCase("N")) {
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|                           Re-check Enrollment Summary                            |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        return;
                                } else {
                                        System.out.println(
                                                        "|                                                                                 |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|                        Invalid input. Please type Y or N                        |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                }
                                boolean payArea = false;
                                while (!payArea) {
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "|============================== Choose Payment Method=============================|");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "| [1] Full Payment                                                                |");
                                        System.out.println(
                                                        "| [2] Installment Payment                                                         |");
                                        System.out.println(
                                                        "|=================================================================================|");
                                        System.out.println(
                                                        "| Select Payment Method:                                                          |");
                                        System.out.print("| Selection: ");
                                        int payChoice = sc.nextInt();

                                        if (payChoice == 1) {
                                                double cash = 0;
                                                while (true) {
                                                        System.out.println(
                                                                        "\n|=================================================================================|");
                                                        System.out.println(
                                                                        "|============================== FULL PAYMENT RECEIPT =============================|");
                                                        System.out.println(
                                                                        "|=================================================================================|");
                                                        System.out.printf("| Total Tuition: Php %.2f\n", totalAss);
                                                        System.out.println(
                                                                        "|=================================================================================|");
                                                        System.out.print("| Enter cash amount: Php ");
                                                        cash = sc.nextDouble();

                                                        if (cash >= totalAss) {
                                                                break;
                                                        } else {
                                                                System.out.println(
                                                                                "|=================================================================================|");
                                                                System.out.println(
                                                                                "| Insufficient amount. Please enter enough cash.                                  |");
                                                                System.out.println(
                                                                                "|=================================================================================|");
                                                        }
                                                }
                                                double change = cash - totalAss;

                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|                                                                                  |");
                                                System.out.println("| Student: " + firstName + " " + middleName + " "
                                                                + lastName);
                                                System.out.println("| Course: " + courses[choice - 1]);
                                                System.out.println("| Level/Sem: "
                                                                + ((year == 0) ? "Midyear" : "Year " + year) + " / Sem "
                                                                + sem);
                                                System.out.println("| School: " + schoolName + "  LRN: " + lrn);
                                                System.out.println("| Contact: " + contactNo + "  Email: " + email);
                                                System.out.println(
                                                                "|                                                                                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|=============================== FULL PAYMENT RECEIPT ============================|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "| Current selected:                                                               |");
                                                System.out.println("| Course: " + courseName);
                                                System.out.println("| Level:  " + yearStr + "    Semester: " + sem);
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "| Tuition Fee Breakdown:                                                           ");
                                                System.out.println("| Tuition Fee: " + unit1 + "x 100/unit ="
                                                                + unit1 * 100 + "");
                                                System.out.println("| Tuition Fee: " + unit2 + "x 50/unit ="
                                                                + unit2 * 50 + "");
                                                System.out.println(
                                                                "| Laboratory Fees:                                                                  ");
                                                System.out.println("| Computer Laboratory: " + lab + "x 450/subject ="
                                                                + lab * 450 + "");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|Tuition Fee Information:                                                         |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println("| Tuition Fee: " + unit1 + "x 100/unit = P"
                                                                + unit1 * 100 + "");
                                                System.out.println("| Tuition Fee: " + unit2 + "x 50/unit = P"
                                                                + unit2 * 50 + "");
                                                System.out.println(
                                                                "| Laboratory Fees:                                                                  ");
                                                System.out.println(
                                                                "| Computer Laboratory: " + lab + "x 450/subject = P"
                                                                                + lab * 450 + "");
                                                System.out.println(
                                                                "|                                                                                  ");
                                                System.out.println(
                                                                "| Miscellaneous Fees:                                                             ");
                                                System.out.println("| SBO/SSC/SSCF 60.00   ");
                                                System.out.println(
                                                                "| School Paper/University Organ Fee 50.00                                         ");
                                                System.out.println(
                                                                "| ID Fee 100.00                                                                   ");
                                                System.out.println(
                                                                "| Socio Cultural Fee 25.00                                                        ");
                                                System.out.println(
                                                                "| Insurance 40.00                                                                 ");
                                                System.out.println(
                                                                "| Journal Fee 50.00                                                               ");
                                                System.out.println(
                                                                "| Internet Fee 40.00                                                              ");
                                                System.out.println(
                                                                "| Student Development Fee 500.00                                                  ");
                                                System.out.println(
                                                                "| Entrance Fee 100.00                                                             ");
                                                System.out.println(
                                                                "| Athletics Fee 50.00                                                             ");
                                                System.out.println(
                                                                "| Guidance Fee 20.00                                                              ");
                                                System.out.println(
                                                                "| Library Fee 100.00                                                              ");
                                                System.out.println(
                                                                "| Medical and Dental Fee 50.00                                                    ");
                                                System.out.println(
                                                                "| Registration Fee 50.00  1,234.00                                                ");
                                                System.out.println("| Total Asssessment: " + totalAss);
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.printf("| Total Assesment: Php %,.2f\n", totalAss);
                                                System.out.printf("| Cash  Received : Php %,.2f\n", cash);
                                                System.out.printf("| Change: Php %,.2f\n", change);
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "| Status: PAID IN FULL                                                            |");
                                                System.out.println(
                                                                "| Thank you for your payment! Enrollment Complete                                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println("");
                                                System.out.println("");
                                                System.out.println("");
                                                System.out.println("");
                                                System.out.println("");
                                                System.out.println("");

                                                payArea = true;

                                        } else if (payChoice == 2) {
                                                int plan;

                                                while (true) {
                                                        System.out.println(
                                                                        "\n|=================================================================================|");
                                                        System.out.println(
                                                                        "|========================== INSTALLMENT PAYMENT PLAN =============================|");
                                                        System.out.println(
                                                                        "|=================================================================================|");
                                                        System.out.println(
                                                                        "| Choose Installment Plan:                                                        |");
                                                        System.out.println(
                                                                        "| [2] 2 Payments                                                                  |");
                                                        System.out.println(
                                                                        "| [3] 3 Payments                                                                  |");
                                                        System.out.println(
                                                                        "| [4] 4 Payments                                                                  |");
                                                        System.out.println(
                                                                        "| [5] 5 Payments                                                                  |");
                                                        System.out.println(
                                                                        "|=================================================================================|");
                                                        System.out.print("| Enter number of payments: ");

                                                        plan = sc.nextInt();

                                                        if (plan >= 2 && plan <= 5)
                                                                break;

                                                        System.out.println(
                                                                        "| Invalid selection! Please choose 2, 3, 4, or 5.                                 |");
                                                }

                                                double installmentAmount = totalAss / plan;

                                                double cash = 0;
                                                while (true) {
                                                        System.out.println(
                                                                        "\n|=================================================================================|");
                                                        System.out.printf("| Installment Plan Selected: %d payments\n",
                                                                        plan);
                                                        System.out.printf("| Amount per payment: Php %,.2f\n",
                                                                        installmentAmount);
                                                        System.out.println(
                                                                        "|=================================================================================|");
                                                        System.out.print("| Enter payment for installment #1: Php ");

                                                        cash = sc.nextDouble();

                                                        if (cash >= installmentAmount)
                                                                break;

                                                        System.out.println(
                                                                        "| Insufficient payment. Please enter at least the installment amount.            |");
                                                }

                                                double change = cash - installmentAmount;
                                                double remainingBalance = totalAss - installmentAmount;

                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|                                                                                 |");
                                                System.out.println("| Student: " + firstName + " " + middleName + " "
                                                                + lastName);
                                                System.out.println("| Course: " + courses[choice - 1]);
                                                System.out.println("| Level/Sem: "
                                                                + ((year == 0) ? "Midyear" : "Year " + year) + " / Sem "
                                                                + sem);
                                                System.out.println("| School: " + schoolName + "  LRN: " + lrn);
                                                System.out.println("| Contact: " + contactNo + "  Email: " + email);
                                                System.out.println(
                                                                "|                                                                                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|=========================== INSTALLMENT PAYMENT RECEIPT =========================|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "| Current selected:                                                               |");
                                                System.out.println("| Course: " + courseName);
                                                System.out.println("| Level:  " + yearStr + "    Semester: " + sem);
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "| Tuition Fee Breakdown:                                                           ");
                                                System.out.println("| Tuition Fee: " + unit1 + "x 100/unit ="
                                                                + unit1 * 100 + "");
                                                System.out.println("| Tuition Fee: " + unit2 + "x 50/unit ="
                                                                + unit2 * 50 + "");
                                                System.out.println(
                                                                "| Laboratory Fees:                                                                  ");
                                                System.out.println("| Computer Laboratory: " + lab + "x 450/subject ="
                                                                + lab * 450 + "");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "|Tuition Fee Information:                                                         |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println("| Tuition Fee: " + unit1 + "x 100/unit = P"
                                                                + unit1 * 100 + "");
                                                System.out.println("| Tuition Fee: " + unit2 + "x 50/unit = P"
                                                                + unit2 * 50 + "");
                                                System.out.println(
                                                                "| Laboratory Fees:                                                                  ");
                                                System.out.println(
                                                                "| Computer Laboratory: " + lab + "x 450/subject = P"
                                                                                + lab * 450 + "");
                                                System.out.println(
                                                                "|                                                                                  ");
                                                System.out.println(
                                                                "| Miscellaneous Fees:                                                             ");
                                                System.out.println("| SBO/SSC/SSCF 60.00   ");
                                                System.out.println(
                                                                "| School Paper/University Organ Fee 50.00                                         ");
                                                System.out.println(
                                                                "| ID Fee 100.00                                                                   ");
                                                System.out.println(
                                                                "| Socio Cultural Fee 25.00                                                        ");
                                                System.out.println(
                                                                "| Insurance 40.00                                                                 ");
                                                System.out.println(
                                                                "| Journal Fee 50.00                                                               ");
                                                System.out.println(
                                                                "| Internet Fee 40.00                                                              ");
                                                System.out.println(
                                                                "| Student Development Fee 500.00                                                  ");
                                                System.out.println(
                                                                "| Entrance Fee 100.00                                                             ");
                                                System.out.println(
                                                                "| Athletics Fee 50.00                                                             ");
                                                System.out.println(
                                                                "| Guidance Fee 20.00                                                              ");
                                                System.out.println(
                                                                "| Library Fee 100.00                                                              ");
                                                System.out.println(
                                                                "| Medical and Dental Fee 50.00                                                    ");
                                                System.out.println(
                                                                "| Registration Fee 50.00  1,234.00                                                ");
                                                System.out.println("| Total Asssessment: " + totalAss);
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.printf("| Total Assesment: Php %,.2f\n", totalAss);
                                                System.out.printf("| Assessment Plan: Php %,d\n", plan);
                                                System.out.printf("| Amount per Payment: Php %,.2f\n",
                                                                installmentAmount);
                                                System.out.printf("| Payment  Received : Php %,.2f\n", cash);
                                                System.out.printf("| Change: Php %,.2f\n", change);
                                                System.out.println(
                                                                "|----------------------------------------------------------------------------------|");
                                                System.out.printf("| Remaining Balance: Php %,.2f\n",
                                                                remainingBalance);
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "| Status: 1st Installment Paid                                                    |");
                                                System.out.println(
                                                                "| Note: Please pay the remaining installments on or before due dates.             |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "| Thank you for your payment! Enrollment Complete                                 |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println("");
                                                System.out.println("");
                                                System.out.println("");
                                                System.out.println("");
                                                System.out.println("");
                                                System.out.println("");

                                        } else {
                                                System.out.println(
                                                                "|=================================================================================|");
                                                System.out.println(
                                                                "| Invalid payment method. Returning...                                            |");
                                                System.out.println(
                                                                "|=================================================================================|");
                                        }
                                        payArea = true;
                                }
                        }

                }
                // Ask whether to register another student / repeat / exit
                sc.nextLine(); // consume leftover newline}

                boolean validResp = false;
                while (!validResp) {
                        System.out.println(
                                        "|                                                                                 |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "| What would you like to do next?                                                 |");
                        System.out.println(
                                        "|---------------------------------------------------------------------------------|");
                        System.out.println(
                                        "| 1. Register another student                                                     |");
                        System.out.println(
                                        "| 2. Log in again                                                                 |");
                        System.out.println(
                                        "| 3. Exit                                                                         |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println("| Selection:");

                        String opt = sc.nextLine().trim();

                        if ("1".equals(opt)) {
                                validResp = true;
                                // Loop back — registration again (do nothing, outer loop continues)
                        } else if ("2".equals(opt)) {
                                validResp = true;
                                // Loop back — login again
                        } else if ("3".equals(opt)) {
                                exitProgram = true;
                                validResp = true;
                        } else {
                                System.out.println(
                                                "|                                                                                 |");
                                System.out.println(
                                                "|=================================================================================|");
                                System.out.println(
                                                "|                   Invalid selection. Please enter 1, 2, or 3.                   |");
                                System.out.println(
                                                "|=================================================================================|");
                        }
                }
                sc.close();
        }

        private static Map<String, String> loadUsers() {
                Map<String, String> m = new HashMap<>();
                if (Files.exists(USERS_FILE)) {
                        try {
                                List<String> lines = Files.readAllLines(USERS_FILE, StandardCharsets.UTF_8);
                                for (String line : lines) {
                                        String[] parts = line.split(":", 2);
                                        if (parts.length == 2)
                                                m.put(parts[0], parts[1]);
                                }
                        } catch (IOException e) {
                                System.out.println("Warning: cannot read users file: " + e.getMessage());
                        }
                }
                return m;
        }

        private static void signUp(Scanner sc, Map<String, String> users) {
                System.out.println(
                                "|                                                                                 |");
                System.out.println(
                                "|=================================================================================|");
                System.out.println(
                                "|===================================== Sign Up  ==================================|");
                System.out.println(
                                "|=================================================================================|");
                System.out.print("| Username: ");
                String username = sc.nextLine().trim();
                if (username.isEmpty()) {
                        System.out.println(
                                        "|                                                                                 |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "|============================ Username cannot be empty ==========================|");
                        System.out.println(
                                        "|=================================================================================|");
                        return;
                }
                if (users.containsKey(username)) {
                        System.out.println(
                                        "|                                                                                 |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "|============================ Username already exists ============================|");
                        System.out.println(
                                        "|=================== Try logging in or choose another username ===================|");
                        System.out.println(
                                        "|=================================================================================|");
                        return;
                }
                System.out.print("| Choose a password: ");
                String pw1 = sc.nextLine().trim();
                System.out.print("| Confirm password: ");
                String pw2 = sc.nextLine().trim();
                if (!pw1.equals(pw2)) {
                        System.out.println(
                                        "|                                                                                 |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "|                 Passwords do not match. Sign up cancelled                       |");
                        System.out.println(
                                        "|=================================================================================|");
                        return;
                }
                String hash = sha256(pw1);
                try {
                        String line = username + ":" + hash + System.lineSeparator();
                        Files.write(USERS_FILE, line.getBytes(StandardCharsets.UTF_8),
                                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                        users.put(username, hash);
                        System.out.println(
                                        "|                                                                                 |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "|                     Sign up successful. You can now log in                      |");
                        System.out.println(
                                        "|=================================================================================|");
                } catch (IOException e) {
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println("| Failed to save user: " + e.getMessage());
                        System.out.println(
                                        "|=================================================================================|");
                }
        }

        private static String login(Scanner sc, Map<String, String> users) {
                System.out.println(
                                "|                                                                                 |");
                System.out.println(
                                "|=================================================================================|");
                System.out.println(
                                "|================================ Logging In =====================================|");
                System.out.println(
                                "|=================================================================================|");
                System.out.print("| Username:  ");
                String user = sc.nextLine().trim();
                if (user.isEmpty()) {
                        System.out.println(
                                        "|                                                                                 |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "|============================= Username cannot be empty ==========================|");
                        System.out.println(
                                        "|=================================================================================|");
                        return null;
                }
                if (!users.containsKey(user)) {
                        System.out.println(
                                        "|                                                                                 |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "| User not found. Would you like to (1) \nSign Up or (2) Try again? Enter 1 or 2: |");
                        System.out.println(
                                        "|=================================================================================|");
                        String opt = sc.nextLine().trim();
                        if ("1".equals(opt)) {
                                // caller will show sign-up option on loop
                                return null;
                        }
                        return null;
                }
                System.out.print("| Password: ");
                String pw = sc.nextLine().trim();
                String hash = sha256(pw);
                if (hash.equals(users.get(user))) {
                        System.out.println(
                                        "|                                                                                 |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "|============================== Login successful =================================|");
                        System.out.println(
                                        "|=================================================================================|");
                        return user;
                } else {
                        System.out.println(
                                        "|                                                                                 |");
                        System.out.println(
                                        "|=================================================================================|");
                        System.out.println(
                                        "|====================== INVALID LOGIN. Try again or sign up ======================|");
                        System.out.println(
                                        "|=================================================================================|");
                        return null;
                }
        }

        private static String sha256(String input) {
                try {
                        MessageDigest md = MessageDigest.getInstance("SHA-256");
                        byte[] b = md.digest(input.getBytes(StandardCharsets.UTF_8));
                        StringBuilder sb = new StringBuilder();
                        for (byte x : b)
                                sb.append(String.format("%02x", x));
                        return sb.toString();
                } catch (NoSuchAlgorithmException e) {
                        throw new RuntimeException(e);
                }

        }

}

// ...existing code...