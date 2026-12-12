// PrOjEcT dBmS
/*It is a program by which a user can take information about his future education scope .*/

//*** PERSONALISED STUDENT EDUCATION RECOMMENDATION SYSTEM ***/

/*  ******

    2nd Year , CSE-D
    Project Made By :
    1.Ayush Raj         (RA2311003050162)
    2.Priyanshu Bisht   (RA2311003050089)
    3.Sarthak Jain      (RA2311003050174)
   
    ******
*/

import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class dbms {
    static String name;
    static int age;
    static int study;
    static int sem;
    static String stream;
    static String additionalSubject;
    static String degree;
    static String branch;
    static String specialization;
    static String higher_study=" ";
    static String info;
   
    public static void School(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Streams :");
        System.out.println("# PCM");
        System.out.println("# PCB");
        System.out.println("# Arts");
        System.out.println("# Commerce");
        System.out.println("Additional Subjects :");
        System.out.println("# Computer Science");
        System.out.println("# Physical Education");
        System.out.println("# Economics");
        System.out.println("# Maths");
        if(study >10){
            System.out.println("Enter your Stream :");
            stream=sc.nextLine();
            System.out.println("Enter additional subject :");
            additionalSubject=sc.nextLine();
        }else{
            System.out.println("Enter your intrested Stream :");
            stream=sc.nextLine();
            System.out.println("Enter your intrested additional subject :");
            additionalSubject=sc.nextLine();
        }
        if(stream.equalsIgnoreCase("PCM")){
            System.out.println("Degrees you can pursue :");
            System.out.println("# BTECH");
            System.out.println("# BA");
            System.out.println("# BBA");
            System.out.println("# BSC");
            System.out.println("Select Degree :");
            degree=sc.nextLine();
        }else if(stream.equalsIgnoreCase("PCB")){
            System.out.println("Degrees you can pursue :");
            System.out.println("# MBBS");
            System.out.println("# BSC");
            System.out.println("# BA");
            System.out.println("# BBA");
            System.out.println("Select Degree :");
            degree=sc.nextLine();
        }else if(stream.equalsIgnoreCase("Arts")){
            System.out.println("Degrees you can pursue :");
            System.out.println("# BA");
            System.out.println("# BBA");
            System.out.println("Select Degree :");
            degree=sc.nextLine();
        }else if(stream.equalsIgnoreCase("Commerce")){
            System.out.println("Degrees you can pursue :");
            System.out.println("# BCOM");
            System.out.println("# BBA");
            System.out.println("# CA");
            System.out.println("Select Degree :");
            degree=sc.nextLine();
        }else{
            System.out.println("Wrong choice...!!");
        }

        if(degree.equalsIgnoreCase("BTECH")){
           BTECH();
        }else if(degree.equalsIgnoreCase("BSC")){
            BSC();
        }else if(degree.equalsIgnoreCase("BA")){
            BA();              
        }else if(degree.equalsIgnoreCase("BBA")){
            BBA();
        }else if(degree.equalsIgnoreCase("BCOM")){
            BCOM();
        }else if(degree.equalsIgnoreCase("MBBS")){
            MBBS();
        }

        sc.close();

    }
   
    public static void College(){
        Scanner sc =new Scanner(System.in);
        if(degree.equalsIgnoreCase("BTECH")){
            System.out.println("After Graduation Students can also apply for higher studies, also their path");
            System.out.println("for Government exams and civil services gets open up");
            System.out.println("Select any one option :");
            System.out.println("1.Higher Studies");
            System.out.println("2.Government Exams");
            System.out.println("3.None of the above");
            int option=sc.nextInt();
            sc.nextLine();
            if(option==1){
                System.out.println("For PG Degree Choices are :");
                System.out.println("# MTECH");
                System.out.println("# MBA");
                System.out.println("# MSC");
                System.out.println("# MA");
                System.out.println("Select Degree you want to pursue :");
                higher_study=sc.nextLine();

               
            }else if(option==2){
                System.out.println("The following are the government exam domains :");
                System.out.println("UPSC SCS");
                System.out.println("IAF");
                System.out.println("IFS");
                System.out.println("RBI");
                System.out.println("SSC CGL");
                System.out.println("CAPF");
                System.out.println("SSP");
                System.out.println("CDS");
                System.out.println("AFCAT");
            }else{

            }
        }else if(degree.equalsIgnoreCase("BSC")){
            System.out.println("After Graduation Students can apply for higher studies, also their path");
            System.out.println("for Government exams and civil services gets open up");
            System.out.println("Select any one option :");
            System.out.println("1.Higher Studies");
            System.out.println("2.Government Exams");
            System.out.println("3.None of the above");
            int option=sc.nextInt();
            sc.nextLine();
            if(option==1){
                System.out.println("For PG Degree Choices are :");
                System.out.println("# MSC");
                System.out.println("# MBA");
                System.out.println("# MCA");
                System.out.println("# PhD");
                System.out.println("Select Degree you want to pursue :");
                higher_study=sc.nextLine();

               
            }else if(option==2){
                System.out.println("The following are the government exam domains :");
                System.out.println("UPSC SCS");
                System.out.println("IAF");
                System.out.println("IFS");
                System.out.println("RBI");
                System.out.println("SSC CGL");
                System.out.println("CAPF");
                System.out.println("SSP");
                System.out.println("CDS");
                System.out.println("AFCAT");
            }else{

            }
        }else if(degree.equalsIgnoreCase("BA")){
            System.out.println("After Graduation Students can apply for higher studies, also their path");
            System.out.println("for Government exams and civil services gets open up");
            System.out.println("Select any one option :");
            System.out.println("1.Higher Studies");
            System.out.println("2.Government Exams");
            System.out.println("3.None of the above");
            int option=sc.nextInt();
            sc.nextLine();
            if(option==1){
                System.out.println("For PG Degree Choices are :");
                System.out.println("# MA");
                System.out.println("# MBA");
                System.out.println("# MEd");
                System.out.println("# MS");
                System.out.println("Select Degree you want to pursue :");
                higher_study=sc.nextLine();

               
            }else if(option==2){
                System.out.println("The following are the government exam domains :");
                System.out.println("UPSC SCS");
                System.out.println("IAF");
                System.out.println("IFS");
                System.out.println("RBI");
                System.out.println("SSC CGL");
                System.out.println("CAPF");
                System.out.println("SSP");
                System.out.println("CDS");
                System.out.println("AFCAT");
            }                
            else{

            }  
        }else if(degree.equalsIgnoreCase("BBA")){
            System.out.println("After Graduation Students can apply for higher studies, also their path");
            System.out.println("for Government exams and civil services gets open up");
            System.out.println("Select any one option :");
            System.out.println("1.Higher Studies");
            System.out.println("2.Government Exams");
            System.out.println("3.None of the above");
            int option=sc.nextInt();
            sc.nextLine();
            if(option==1){
                System.out.println("For PG Degree Choices are :");
                System.out.println("# PGDM");
                System.out.println("# MBA");
                System.out.println("# MMM");
                System.out.println("# MIB");
                System.out.println("# MPA");
                System.out.println("# LLB");
                System.out.println("# CA");
                System.out.println("Select Degree you want to pursue :");
                higher_study=sc.nextLine();

               
            }else if(option==2){
                System.out.println("The following are the government exam domains :");
                System.out.println("UPSC SCS");
                System.out.println("IAF");
                System.out.println("IFS");
                System.out.println("RBI");
                System.out.println("SSC CGL");
                System.out.println("CAPF");
                System.out.println("SSP");
                System.out.println("CDS");
                System.out.println("AFCAT");
            }else{

            }
        }else if(degree.equalsIgnoreCase("BCOM")){
            System.out.println("After Graduation Students can apply for higher studies, also their path");
            System.out.println("for Government exams and civil services gets open up");
            System.out.println("Select any one option :");
            System.out.println("1.Higher Studies");
            System.out.println("2.Government Exams");
            System.out.println("3.None of the above");
            int option=sc.nextInt();
            sc.nextLine();
            if(option==1){
                System.out.println("For PG Degree Choices are :");
                System.out.println("# MCOM");
                System.out.println("# MBA");
                System.out.println("# MSC");
                System.out.println("# LLB");
                System.out.println("Select Degree you want to pursue :");
                higher_study=sc.nextLine();

               
            }else if(option==2){
                System.out.println("The following are the government exam domains :");
                System.out.println("UPSC SCS");
                System.out.println("IAF");
                System.out.println("IFS");
                System.out.println("RBI");
                System.out.println("SSC CGL");
                System.out.println("CAPF");
                System.out.println("SSP");
                System.out.println("CDS");
                System.out.println("AFCAT");
            }else{

            }
        }else if(degree.equalsIgnoreCase("MBBS")){
            System.out.println("The MD degree is a higher research-based degree that students pursue after obtaining the MBBS qualification");
            System.out.println("Students select specialization while doing MD.");
            System.out.println("After MBBS also students can give government exams.");
            System.out.println("The following are the government exam domains :");
            System.out.println("UPSC SCS");
            System.out.println("IAF");
            System.out.println("IFS");
            System.out.println("RBI");
            System.out.println("SSC CGL");
            System.out.println("CAPF");
            System.out.println("SSP");
            System.out.println("CDS");
            System.out.println("AFCAT");
        }
        sc.close();

    }
   
    public static void display(){
        System.out.println("-----------------------------------------------");
        System.out.println("               DISPLAYING RESULT               ");
        System.out.println("-----------------------------------------------");
        System.out.println("Your selcted future study scope from starting :");
        System.out.println("NAME               |"+name);
        System.out.println("AGE                |"+age);
        if(info.equalsIgnoreCase("school")){
            System.out.println("Class              |"+study);
            System.out.println("Stream             |"+stream);
        }
        System.out.println("Degree             |"+degree);
        System.out.println("Branch             |"+branch);
        System.out.println("Specialization     |"+specialization);
        System.out.println("Higher Studies     |"+higher_study);
        System.out.println("-----------------------------------------------");
    }

    public static void BTECH(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Eligibility Criteria :");
        System.out.println("Minimum 60% scored in class 12th");
        System.out.println("Select any one option:");
        System.out.println("1.Further Branch Details");
        System.out.println("2.Information about exams and materials");
        System.out.println("***Only enter the number of option***");
        int choice=sc.nextInt();
        sc.nextLine();
        if(choice==1){
            System.out.println("Available Branch -> ");
            System.out.println("# CSE");
            System.out.println("# EEE");
            System.out.println("# ECE");
            System.out.println("# IT");
            System.out.println("# Chemical");
            System.out.println("# Civil");
            System.out.println("# Mechanical");
            System.out.println("# Aeronautics");
            branch=sc.nextLine();
            switch (branch) {
                case "CSE":
                System.out.println("Selected Branch :Computer Science and Engineering");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Airtificial Intelligence and Machine Learning");
                System.out.println("2.Data Science");
                System.out.println("3.Big Data Analytics");
                System.out.println("4.Cyber Secutrity");
                System.out.println("5.Cloud Computing");
                System.out.println("6.Android Application Developement");
                break;

                case "EEE":
                System.out.println("Selected Branch :Electrical and Electronics Engineering");
               System.out.println("Also Has many Specializations:");
               System.out.println("1.Computer and Information Technology");
                System.out.println("2.Management Information Systems");
                System.out.println("3.Environmental Engineering");
                System.out.println("4.Systems Engineering");
                System.out.println("5.Electrophysics");
                System.out.println("6.Microelectronics");
                System.out.println("7.Power Engineering");
                System.out.println("8.Biomedical Engineering");
                System.out.println("9.Digital Signal Processing");
                System.out.println("10.Communication Networks");
                break;

                case "ECE":
                System.out.println("Selected Branch : ELectrical and Communication Engineering");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.VLSI Design");
                System.out.println("2.Embedded Systems");
                System.out.println("3.Communication Networks");
                System.out.println("4.Microwave Engineering");
                System.out.println("5.Signal Processing");
                System.out.println("6.Control Systems");
                System.out.println("7.Electromagnetics");
                System.out.println("8.Computer Engineering");
                System.out.println("9.Biomedical Engineering");
                break;

                case "IT":
                System.out.println("Selected Branch : Information Technology");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Software Development");
                System.out.println("2.Cybersecurity");
                System.out.println("3.Web Development");
                System.out.println("4.Database Administration");
                System.out.println("5.Network and Computer Systems Administration");
                System.out.println("6.Information Systems Management");
                System.out.println("7.Digital Forensics");
                System.out.println("8.Healthcare Informatics");
                System.out.println("9.Systems Administration");
                System.out.println("10.Database Design");
                System.out.println("11.Information Security");
                break;

                case "Chemical":
                System.out.println("Selected Branch : Chemical Engineering");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Biochemical Engineering");
                System.out.println("2.Biomedical Engineering");
                System.out.println("3.Environmental Chemical Engineering");
                System.out.println("4.Materials and Polymer Sciences");
                System.out.println("5.Process Systems Engineering");
                System.out.println("6.Pulp and Paper Engineering");
                System.out.println("7.Water-Energy Technologies");
                System.out.println("8.Polymer Materials and Manufacturing");
                break;

                case "Civil":
                System.out.println("Selected Branch : Civil Engineering");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Structural Engineering");
                System.out.println("2.Construction Engineering and Management");
                System.out.println("3.Materials Engineering");
                System.out.println("4.Geotechnical Engineering");
                System.out.println("5.Environmental Engineering");
                System.out.println("6.Transportation Engineering");
                System.out.println("7.Water Resources Engineering");
                break;
           
                case "Mechanical":
                System.out.println("Selected Branch : Mechanical Engineering");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Controls and Robotics");
                System.out.println("2.Fluid Mechanics and Thermal Systems");
                System.out.println("3.Mechanics of Materials");
                System.out.println("4.Materials Science and Engineering");
                System.out.println("5.Computational Engineering");
                System.out.println("6.Mechanics/Dynamics");
                System.out.println("7.Combustion and the Environment");
                System.out.println("8.Biomedical Engineering");
                System.out.println("9.Aerospace Science and Engineering");
                System.out.println("10.Manufacturing");
                break;

                case "Aeronautics":
                System.out.println("Selected Branch : Aeronautical Engineering");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Aerodynamics");
                System.out.println("2.Structural Design");
                System.out.println("3.Robotics");
                System.out.println("4.Material Analysis");
                System.out.println("5.Operations Management");
                System.out.println("6.Maintenance Engineering");
                System.out.println("7.Structural Dynamics and Aeroelasticity");
                System.out.println("8.Composite Materials");
                System.out.println("9.Astrodynamics and Space Applications");
                System.out.println("10.Aerothermodynamics");
                System.out.println("11.Flight Dynamics and Controls");
                break;
                default:
                System.out.println("Wrong Choice...!!!");
                break;
            }
            System.out.println("Select Specialization If Intrested else type 'NO' :");
            specialization=sc.nextLine();
        }else{
            System.out.println("Entrance Exam details:");
            System.out.println("1.JEE Mains & Advance");
            System.out.println("2.CUET");
            System.out.println("3.BITSAT");
            System.out.println("4.VITEE");
            System.out.println("5.SRMJEE");
            System.out.println("Materials to prepare for these entrance exams :");
            System.out.println("1.Physics -");
            System.out.println("# H.C. Verma and Irodov");
            System.out.println("2.Chemistry -");
            System.out.println("# Physical Chemistry- Narendra Awasthi");
            System.out.println("# Inorganic Chemistry- V.K. Jaiswal");
            System.out.println("# Organic Chemistry- M. S. Chouhan");
            System.out.println("3.Maths -");
            System.out.println("# Blackbook");
            sc.close();
        }

        System.out.println("After Graduation Students can apply for higher studies, also their path");
        System.out.println("for Government exams and civil services gets open up");
        System.out.println("Select any one option :");
        System.out.println("1.Higher Studies");
        System.out.println("2.Government Exams");
        System.out.println("3.None Of the above");
        int option=sc.nextInt();
        sc.nextLine();
        if(option==1){
            System.out.println("For PG Degree Choices are :");
            System.out.println("# MTECH");
            System.out.println("# MBA");
            System.out.println("# MSC");
            System.out.println("# MA");
            System.out.println("Select Degree you want to pursue :");
            higher_study=sc.nextLine();

        }else if(option==2){
            System.out.println("The following are the government exam domains :");
            System.out.println("UPSC SCS");
            System.out.println("IAF");
            System.out.println("IFS");
            System.out.println("RBI");
            System.out.println("SSC CGL");
            System.out.println("CAPF");
            System.out.println("SSP");
            System.out.println("CDS");
            System.out.println("AFCAT");
        }else{
           
        }
    }
   
    public static void BSC(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Eligibility Criteria :");
        System.out.println("Minimum 60% scored in class 12th");
        System.out.println("Select any one option:");
        System.out.println("1.Further Branch Details");
        System.out.println("2.Information about exams and materials");
        System.out.println("***Only enter the number of option***");
        int choice=sc.nextInt();
        sc.nextLine();
        if(choice==1){
            System.out.println("Available Branch -> ");
            System.out.println("# Biotechnology");
            System.out.println("# Agriculture");
            System.out.println("# Chemistry");
            System.out.println("# Microbiology");
            System.out.println("# Computer Science");
            System.out.println("# Psychology");
            System.out.println("# Forensic Science");
            branch=sc.nextLine();
            switch (branch) {
                case "IT":
                System.out.println("Selected Branch : Information Technology");
                System.out.println("This course offers different Specializations:");
                System.out.println("1.Software Development");
                System.out.println("2.Cybersecurity");
                System.out.println("3.Data Science");
                System.out.println("4.Network Administration");
                System.out.println("5.Artificial Intelligence");
                System.out.println("6.");
                System.out.println("7.");
                System.out.println("8.");
                System.out.println("9.");
                System.out.println("10.");
                System.out.println("11.");
                break;

                case "Biotechnology":
                System.out.println("Selected Branch : Biotechnology");
                System.out.println("This course offers different Specializations:");
                System.out.println("1.Genetic Engineering");
                System.out.println("2.Bioinformatics");
                System.out.println("3.Environmental Biotechnology");
                System.out.println("4.Bioprocessing");
                System.out.println("5.Plant/Animal Biotechnology");
                System.out.println("6.Pharmaceutical Biotechnology");
                System.out.println("7.Medical Biotechnology");
                System.out.println("8.Industrial Biotechnology");
                System.out.println("9.Food Biotechnology");
                System.out.println("10.Nanobiotechnology");
                break;

                case "Agriculture":
                System.out.println("Selected Branch : Agriculture");
                System.out.println("This course offers different Specializations:");
                System.out.println("1.Agronomy");
                System.out.println("2.Horticulture");
                System.out.println("3.Plant Breeding and Genetics");
                System.out.println("4.Entomology");
                System.out.println("5.Organic Farming and Sustainable Agriculture");
                System.out.println("6.Agricultural Economics and Farm Management");
                System.out.println("7.Crop Protection and Plant Pathology");
                System.out.println("8.Agricultural Engineering");
                break;

                case "Chemistry":
                System.out.println("Selected Branch : Chemistry");
                System.out.println("This course offers different Specializations:");
                System.out.println("1.Modern Spectroscopy");
                System.out.println("2.Advanced Lab in Biochemistry");
                System.out.println("3.Nanotechnology");
                System.out.println("4.Chemo-informatics");
                System.out.println("5.Polymer Chemistry");
                System.out.println("6.Theoretical Chemistry");
                System.out.println("7.Sustainable Materials Synthesis");
                System.out.println("8.Molecular Complex Design");
                System.out.println("9.Organic Synthesis for Pharmaceuticals");
                System.out.println("10.Industrial Catalysis");
                break;

                case "Microbiology":
                System.out.println("Selected Branch : Microbiology");
                System.out.println("This course offers different Specializations:");
                System.out.println("1.Environmental Microbiology");
                System.out.println("2.Microbial Physiology");
                System.out.println("3.Molecular Genetics");
                System.out.println("4.Virology");
                System.out.println("5.Bioinformatics");
                break;

                case "Computer Science":
                System.out.println("Selected Branch : Computer Science");
                System.out.println("This course offers different Specializations:");
                System.out.println("1.Artificial Intelligence");
                System.out.println("2.Computer-Human Interface");
                System.out.println("3.Game Design");
                System.out.println("4.Network Management");
                System.out.println("5.Computer Graphics");
                System.out.println("6.Information Security");
                System.out.println("7.Data Science");
                System.out.println("8.Programming Languages");
                System.out.println("9.Software Engineering");
                System.out.println("10.Systems Management");
                break;

                case "Psychology":
                System.out.println("Selected Branch : Psychology");
                System.out.println("There are no specializations offered in a BSc Psychology program,students can develop various skills that can lead");
                System.out.println("to different career paths such as counseling, human resources, research, and mental health advocacy.For those seeking");
                System.out.println("further specialization, pursuing an M.Sc or Ph.D. in psychology after completing a BSc degree opens up more opportunities.");
                break;

                case "Forensic Science":
                System.out.println("Selected Branch : Forensic Science");
                System.out.println("This course offers different Specializations:");
                System.out.println("1.Biology");
                System.out.println("2.Psychology");
                System.out.println("3.Entomology");
                System.out.println("4.Chemistry");
                System.out.println("5.Ballistics");
                System.out.println("6.Toxicology");
                System.out.println("7.Serology");
                System.out.println("8.Botany");
                break;
               
                default:
                System.out.println("Wrong Choice...!!!");
                break;
            }
            System.out.println("Select Specialization If Intrested else type 'NO' :");
            specialization=sc.nextLine();
        }else{
            System.out.println("Entrance Exam details:");
            System.out.println("1.ICAR AIEEA");
            System.out.println("2.CUET");
            System.out.println("3.NEST ");
            System.out.println("4.AP EAMCET");
            System.out.println("5.UPCATET");
            System.out.println("Materials to prepare for these entrance exams :");
            System.out.println("1.English -");
            System.out.println("# Comprehensive English");
            System.out.println("2.Logical Reasoning -");
            System.out.println("# R.S. Aggarwal");
            System.out.println("3.Science Subjects");
            System.out.println("# NCERT of study 11th and 12th");
            System.out.println("4.Quantitative Aptitude -");
            System.out.println("# Arun Sharma");
            sc.close();
        }

        System.out.println("After Graduation Students can apply for higher studies, also their path");
        System.out.println("for Government exams and civil services gets open up");
        System.out.println("Select any one option :");
        System.out.println("1.Higher Studies");
        System.out.println("2.Government Exams");
        System.out.println("3.None Of the above");
        int option=sc.nextInt();
        sc.nextLine();
        if(option==1){
            System.out.println("For PG Degree Choices are :");
            System.out.println("# MSC");
            System.out.println("# MBA");
            System.out.println("# MCA");
            System.out.println("# PhD");
            System.out.println("Select Degree you want to pursue :");
            higher_study=sc.nextLine();

        }else if(option==2){
            System.out.println("The following are the government exam domains :");
            System.out.println("UPSC SCS");
            System.out.println("IAF");
            System.out.println("IFS");
            System.out.println("RBI");
            System.out.println("SSC CGL");
            System.out.println("CAPF");
            System.out.println("SSP");
            System.out.println("CDS");
            System.out.println("AFCAT");
        }else{
           
        }
    }
   
    public static void BA(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Eligibility Criteria :");
        System.out.println("Minimum 60% scored in class 12th");
        System.out.println("Select any one option:");
        System.out.println("1.Further Branch Details");
        System.out.println("2.Information about exams and materials");
        System.out.println("***Only enter the number of option***");
        int choice=sc.nextInt();
        sc.nextLine();
        if(choice==1){
            System.out.println("Available Branch ->");
            System.out.println("# Interdisciplinary Studies");
            System.out.println("# Humanities");
            System.out.println("# Social Science");
            System.out.println("# Fine arts");
            System.out.println("# Communication and Media" );
            branch=sc.nextLine();
            switch (branch) {
                case "Humanities":
                System.out.println("Selected Branch : Humanities");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Language Studies");
                System.out.println("2.Political Science");
                System.out.println("3.Psychology");
                System.out.println("4.Philosophy");
                System.out.println("5.Sociology");
                System.out.println("6.Economics");
                System.out.println("7.Geography");
                System.out.println("8.History");
                System.out.println("9.Communication Studies");
                System.out.println("10.Archaeology");
                System.out.println("11.Religious Studies");
                break;

                case "Social Science":
                System.out.println("Selected Branch : Social Science");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Anthropology");
                System.out.println("2.Career and Life Planning");
                System.out.println("3.Child Development");
                System.out.println("4.Community Organizing for Social Change");
                System.out.println("5.Environmental Planning");
                System.out.println("6.Family Relations");
                System.out.println("7.Gerontology");
                break;

                case "Fine Arts":
                System.out.println("Selected Branch : Fine Arts");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Pottery");
                System.out.println("2.Ceramics");
                System.out.println("3.Graphic Design");
                System.out.println("4.Screenwriting");
                System.out.println("5.Textile Design");
                System.out.println("6.Applied Arts");
                System.out.println("7.Animation");
                System.out.println("8.Theater");
                System.out.println("9.Dance");
                System.out.println("10.Music");
                System.out.println("11.Sculpture");
                break;

                case "Communication and Media":
                System.out.println("Selected Branch : Communication and Media");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Advertising/Public Relations");
                System.out.println("2.Digital Media");
                System.out.println("3.Journalism");
                System.out.println("4.Multimedia Journalism");
                System.out.println("5.Strategic Communications");
                System.out.println("6.Film Studies");
                System.out.println("7.Media Studies");
                break;

                case "Interdisciplinary Studies":
                System.out.println("Selected Branch : Interdisciplinary Studies");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.architecture");
                System.out.println("2.digital design");
                System.out.println("3.sciences");
                System.out.println("4.business and marketing");
                System.out.println("5.math and physics");
                System.out.println("6.English and humanities");
                System.out.println("7.health sciences");
                System.out.println("8.information technology");
                System.out.println("9.accounting and finance");
                System.out.println("10.computer information systems");
                System.out.println("11.history and political science");
                System.out.println("12.communications");
                System.out.println("13.diversity issues");
                System.out.println("14.environmental studies");
                System.out.println("15.International Relations");
                break;

                default:
                System.out.println("Wrong Choice...!!!");
                break;
            }
            System.out.println("Select Specialization If Intrested else type 'NO' :");
            specialization=sc.nextLine();
        }else{
            System.out.println("Entrance Exam details:");
            System.out.println("1.SAT India");
            System.out.println("2.CUET");
            System.out.println("3.IPU CET");
            System.out.println("4.LPU NEST");
            System.out.println("5.JMI Entrance");
            System.out.println("Materials to prepare for these entrance exams :");
            System.out.println("1.Logical Reasoning -");
            System.out.println("# R.S. Aggarwal");
            System.out.println("2.General Awareness");
            System.out.println("# Manorama Yearbook");
            System.out.println("3.English -");
            System.out.println("# Comprehensive English");
            System.out.println("4.Current Affairs -");
            System.out.println("# Drishti Publications");
            sc.close();
        }

        System.out.println("After Graduation Students can apply for higher studies, also their path");
        System.out.println("for Government exams and civil services gets open up");
        System.out.println("Select any one option :");
        System.out.println("1.Higher Studies");
        System.out.println("2.Government Exams");
        System.out.println("3.None Of the above");
        int option=sc.nextInt();
        sc.nextLine();
        if(option==1){
            System.out.println("For PG Degree Choices are :");
            System.out.println("# MA");
            System.out.println("# MBA");
            System.out.println("# MEd");
            System.out.println("# MS");
            System.out.println("Select Degree you want to pursue :");
            higher_study=sc.nextLine();

        }else if(option==2){
            System.out.println("The following are the government exam domains :");
            System.out.println("UPSC SCS");
            System.out.println("IAF");
            System.out.println("IFS");
            System.out.println("RBI");
            System.out.println("SSC CGL");
            System.out.println("CAPF");
            System.out.println("SSP");
            System.out.println("CDS");
            System.out.println("AFCAT");
        }else{
           
        }
    }
   
    public static void BBA(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Eligibility Criteria :");
        System.out.println("Minimum 60% scored in class 12th");
        System.out.println("Select any one option:");
        System.out.println("1.Further Branch Details");
        System.out.println("2.Information about exams and materials");
        System.out.println("***Only enter the number of option***");
        int choice=sc.nextInt();
        sc.nextLine();
        if(choice==1){
            System.out.println("Available Branch ->");
            System.out.println("# Entrepreneurship");
            System.out.println("# Hospitality");
            System.out.println("# Human Resources");
            System.out.println("# Information Systems");
            System.out.println("# Sports Management");
            System.out.println("# Hospital & Healthcare Management");
            branch=sc.nextLine();
            switch (branch) {
                case "Entrepreneurship":
                System.out.println("Selected Branch : Entrepreneurship");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Foundations of Entrepreneurship");
                System.out.println("2.Commercialisation Strategy");
                System.out.println("3.Fundraising");
                System.out.println("4.Entrepreneurial Finance");
                System.out.println("5.Deal Structuring");
                System.out.println("6.Social Entrepreneurship");
                System.out.println("7.Digital Advertising");
                System.out.println("8.SEO");
                System.out.println("9.Finance");
                System.out.println("10.Financial Reporting");
                System.out.println("11.Investment Theory");
                System.out.println("12.Technology of Computer-Based Business Systems");
                System.out.println("13.Marketing Research");
                System.out.println("14.Service Operations Management");
                System.out.println("15.Reading and Research-Management");
                break;

                case "Hospitality":
                System.out.println("Selected Branch : Hospitality");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Hospitality Management");
                System.out.println("2.Tourism Development");
                System.out.println("3.Luxury Industry Marketing");
                System.out.println("4.Human Resources");
                System.out.println("5.International Business");
                break;

                case "Human Resources":
                System.out.println("Selected Branch : Human Resources");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.human resource planning");
                System.out.println("2.remuneration");
                System.out.println("3.recruitment");
                System.out.println("4.training and development");
                System.out.println("5.career planning");
                System.out.println("6.organizational effectiveness");
                System.out.println("7.employee relations");
                System.out.println("8.collective bargaining");
                System.out.println("9.Strategic Management");
                System.out.println("10.Compensation Theory and Administration");
                System.out.println("11.Strategic Talent Management");
                System.out.println("12.Human Resource Management");
                break;

                case "Information Systems":
                System.out.println("Selected Branch : Information Systems");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Systems Analysts");
                System.out.println("2.Software Engineers");
                System.out.println("3.Computer Network Support Specialists");
                System.out.println("4.Information Technology Specialists");
                System.out.println("5.Database Management");
                System.out.println("6.Systems Analysis");
                System.out.println("7.Project Management");
                System.out.println("8.Web Development");
                System.out.println("9.Infrastructure Skills");
                System.out.println("10.Business Intelligence Analysts");
                System.out.println("11.Computer User Support Specialists");
                System.out.println("12.Computer Network Architects");
                System.out.println("13.Data Warehousing Specialists");
                System.out.println("14.Information Security Analysts");
                System.out.println("15.Network and Computer Systems Administrators");
                break;

                case "Sports Management":
                System.out.println("Selected Branch : Sports Management");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.finance");
                System.out.println("2.management");
                System.out.println("3.marketing and promotion");
                System.out.println("4.leadership");
                System.out.println("5.communication");
                System.out.println("6.technology");
                System.out.println("7.ethics ");
                System.out.println("8.law ");
                break;

                case "Hospital & Healthcare Management":
                System.out.println("Selected Branch : Hospital & Healthcare Management");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Hospital Administration");
                System.out.println("2.Healthcare Finance");
                System.out.println("3.Health Information Management");
                System.out.println("4.Medical Services Management");
                System.out.println("5.Healthcare Quality Management");
                System.out.println("6.Management Accounting");
                System.out.println("7.Hospitals Hazards & Disaster Management");
                System.out.println("8.Hospital Quality Management");
                System.out.println("9.Hospital Operations Management");
                System.out.println("10.Group Dynamics & Team Building");
                break;
           
                default:
                System.out.println("Wrong Choice...!!!");
                break;
            }
            System.out.println("Select Specialization If Intrested else type 'NO' :");
            specialization=sc.nextLine();
        }else{
            System.out.println("Entrance Exam details:");
            System.out.println("1.SET");
            System.out.println("2.CUET");
            System.out.println("3.IPMAT");
            System.out.println("4.JIPMAT");
            System.out.println("5.NPAT");
            System.out.println("6.MAH BBA CET");
            System.out.println("Materials to prepare for these entrance exams :");
            System.out.println("1.English -");
            System.out.println("# Comprehensive English");
            System.out.println("2.Logical Reasoning -");
            System.out.println("# R.S. Aggarwal");
            System.out.println("3.General Awareness");
            System.out.println("# Manorama Yearbook");
            System.out.println("4.Management Aptitude and Communication Skills");
            System.out.println("# C.B. Gupta");
            sc.close();
        }

        System.out.println("After Graduation Students can apply for higher studies, also their path");
        System.out.println("for Government exams and civil services gets open up");
        System.out.println("Select any one option :");
        System.out.println("1.Higher Studies");
        System.out.println("2.Government Exams");
        System.out.println("3.None Of the above");
        int option=sc.nextInt();
        sc.nextLine();
        if(option==1){
            System.out.println("For PG Degree Choices are :");
            System.out.println("# PGDM");
            System.out.println("# MBA");
            System.out.println("# MMM");
            System.out.println("# MIB");
            System.out.println("# MPA");
            System.out.println("# LLB");
            System.out.println("# CA");
            System.out.println("Select Degree you want to pursue :");
            higher_study=sc.nextLine();

        }else if(option==2){
            System.out.println("The following are the government exam domains :");
            System.out.println("UPSC SCS");
            System.out.println("IAF");
            System.out.println("IFS");
            System.out.println("RBI");
            System.out.println("SSC CGL");
            System.out.println("CAPF");
            System.out.println("SSP");
            System.out.println("CDS");
            System.out.println("AFCAT");
        }else{
           
        }
    }
   
    public static void BCOM(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Eligibility Criteria :");
        System.out.println("Minimum 60% scored in class 12th in commerece stream");
        System.out.println("Select any one option:");
        System.out.println("1.Further Branch Details");
        System.out.println("2.Information about exams and materials");
        System.out.println("***Only enter the number of option***");
        int choice=sc.nextInt();
        sc.nextLine();
        if(choice==1){
            System.out.println("Available Branch ->");
            System.out.println("# Accounts & Finance");
            System.out.println("# Computer Applications");
            System.out.println("# Banking & Insurance");
            System.out.println("# Economics");
            System.out.println("# Law");
            System.out.println("# Entrepreneurship");
            System.out.println("# Marketing");
            branch=sc.nextLine();
            switch (branch) {
                case "Accounts & Finance":
                System.out.println("Selected Branch : Accounts & Finance");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Financial Accounting");
                System.out.println("2.Advanced Financial Accounting");
                System.out.println("3.Elements of Operations Research");
                System.out.println("4.International Finance");
                System.out.println("5.Financial Analysis");
                System.out.println("6.Accounts Management");
                System.out.println("7.Tax Consultancy");
                System.out.println("8.Risk Management");
                System.out.println("9.Compliance Officer");
                System.out.println("10.Treasury Management");
                System.out.println("11.Credit Analysis");
                System.out.println("12.Financial Advisory");
                System.out.println("13.Economy management");
                System.out.println("14.Trade Finance");
                System.out.println("15.Tax Auditor");
                System.out.println("16.Chartered Accountant");
                System.out.println("17.Indirect Tax Specialisation");
                System.out.println("18.Tax Research Analysis");
                System.out.println("19.Tax Policy Analysis");
                break;

                case "Computer Applications":
                System.out.println("Selected Branch : Computer Applications");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Investment Management");
                System.out.println("2.Financial Market");
                System.out.println("3.Statistics");
                System.out.println("4.Tourism and Travel Management");
                System.out.println("5.Banking and Finance");
                System.out.println("6.Banking and Insurance");
                System.out.println("7.E-Commerce");
                System.out.println("8.Computer Applications");
                System.out.println("9.Database Management");
                break;

                case "Banking & Insurance":
                System.out.println("Selected Branch : Banking & Insurance");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Banking Operations");
                System.out.println("2.Insurance Management");
                System.out.println("3.Financial Markets");
                System.out.println("4.Risk Management");
                System.out.println("5.Commercial Banking");
                System.out.println("6.Investment Banking");
                break;

                case "Economics":
                System.out.println("Selected Branch : Economics");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Financial Market");
                System.out.println("2.International Business");
                System.out.println("3.Business Economics");
                System.out.println("4.Foreign Trade Management");
                System.out.println("5.Information Technology");
                System.out.println("6.Statistics");
                System.out.println("7.Tourism and Travel Management");
                System.out.println("8.E-Commerce");
                break;

                case "Law":
                System.out.println("Selected Branch : Law");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.tax");
                System.out.println("2.accounting");
                System.out.println("3.governance");
                System.out.println("4.compliance");
                break;

                case "Entrepreneurship":
                System.out.println("Selected Branch : Entrepreneurship");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Entrepreneur");
                System.out.println("2.Business Consultant");
                System.out.println("3.Venture Capitalist");
                System.out.println("4.Startup Consultant");
                System.out.println("5.Freelance Business Consultant");
                System.out.println("6.Incubator or Accelerator Manager");
                System.out.println("7.Social Entrepreneur");
                System.out.println("8.Franchise Owner");
                break;

                case "Marketing":
                System.out.println("Selected Branch : Marketing");
                System.out.println("Also Has many Specializations:");
                System.out.println("1.Digital Marketing");
                System.out.println("2.International Business");
                System.out.println("3.Entrepreneurship");
                System.out.println("4.Taxation");
                System.out.println("5.Financial Management");
                System.out.println("6.Accounting");
                System.out.println("7.Human Resources");
                System.out.println("8.Economics");
                System.out.println("9.Law");
                System.out.println("10.Tourism and Travel Management");
                System.out.println("11.Sales Management");
                System.out.println("12.Consumer Behavior");
                System.out.println("13.Brand Management");
                System.out.println("14.Public Relations");
                System.out.println("15.Advertising");
                System.out.println("16.Retail Management");
                System.out.println("17.Product Management");
                break;
           
                default:
                System.out.println("Wrong Choice...!!!");
                break;
               
            }
            System.out.println("Select Specialization If Intrested else type 'NO' :");
            specialization=sc.nextLine();
        }else{
            System.out.println("Entrance Exam details:");
            System.out.println("1.CUET");
            System.out.println("2.IPU CET");
            System.out.println("3.CMA");
            System.out.println("4.CFA");
            System.out.println("5.CS");
            System.out.println("Materials to prepare for these entrance exams :");
            System.out.println("1.GK -");
            System.out.println("# Newspaper and Articles and Dr. Manohar Pandey");
            System.out.println("2.Accounting -");
            System.out.println("# D.G. Sharma");
            System.out.println("3.Statistics ");
            System.out.println("# Dr. S.C. Gupta");
            System.out.println("4.Business Law-");
            System.out.println("# M.C. Kuchhal");
            sc.close();

        }

        System.out.println("After Graduation Students can apply for higher studies, also their path");
        System.out.println("for Government exams and civil services gets open up");
        System.out.println("Select any one option :");
        System.out.println("1.Higher Studies");
        System.out.println("2.Government Exams");
        System.out.println("3.None Of the above");
        int option=sc.nextInt();
        sc.nextLine();
        if(option==1){
            System.out.println("For PG Degree Choices are :");
            System.out.println("# MCOM");
            System.out.println("# MBA");
            System.out.println("# MSC");
            System.out.println("# LLB");
            System.out.println("Select Degree you want to pursue :");
            higher_study=sc.nextLine();

        }else if(option==2){
            System.out.println("The following are the government exam domains :");
            System.out.println("UPSC SCS");
            System.out.println("IAF");
            System.out.println("IFS");
            System.out.println("RBI");
            System.out.println("SSC CGL");
            System.out.println("CAPF");
            System.out.println("SSP");
            System.out.println("CDS");
            System.out.println("AFCAT");
        }else{
           
        }
    }

    public static void MBBS(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Eligibility Criteria :");
        System.out.println("Minimum 60% scored in class 12th");
        System.out.println("Select any one option:");
        System.out.println("1.Further Branch Details");
        System.out.println("2.Information about exams and materials");
        System.out.println("***Only enter the number of option***");
        int choice=sc.nextInt();
        sc.nextLine();
        if(choice==1){
            System.out.println("Degree - Medicinae Baccalaureus, Baccalaureus Chirurgiae");
            System.out.println("There is no branch in MBBS. This program typically lasts 4.5 years, followed by a mandatory one-year ");
            System.out.println("internship, totaling 5.5 years.A mandatory one-year internship where students rotate through different");
            System.out.println("medical departments, gaining practical clinical experience and applying theoretical knowledge in real-world settings.");
            System.out.println("After completing the internship, students can apply for MD programs. The MD program is often pursued for further ");
            System.out.println("research into a specific medical field, combining research findings with clinical practice.");
            System.out.println("The MD degree is a higher research-based degree that students pursue after obtaining the MBBS qualification");
            System.out.println("Students select specialization while doing MD.");
            System.out.println("There are total 135  medical specialties, some among them are :");
            System.out.println("1.Allergy and Immunology");
            System.out.println("2.Anesthesiology");
            System.out.println("3.Dermatology");
            System.out.println("4.Neurology");
            System.out.println("5.Obstetrics and Gynecology");
            System.out.println("6.Ophthalmology");
            System.out.println("7.Pathology");
            System.out.println("8.Medical Genetics");
            System.out.println("9.General Physician");
            System.out.println("10.Surgeon");
            System.out.println("11.ENT");
            System.out.println("12.Orthopedics");
            System.out.println("13.Urology");
            System.out.println("14.Pediatrics");
            System.out.println("15.Radiation oncology");
        }else{
            System.out.println("Entrance Exam details:");
            System.out.println("1.NEET");
            System.out.println("2.MCAT");
            System.out.println("3.UCAT");
            System.out.println("4.ISAT");
            System.out.println("5.IMAT");
            System.out.println("Materials to prepare for these entrance exams :");
            System.out.println("1.Physics -");
            System.out.println("# H.C. Verma and NCERT");
            System.out.println("2.Chemistry -");
            System.out.println("# Physical Chemistry- Narendra Awasthi");
            System.out.println("# Inorganic Chemistry- V.K. Jaiswal");
            System.out.println("# Organic Chemistry- M. S. Chouhan");
            System.out.println("3.Biology -");
            System.out.println("# Trueman's Biology Books");

            sc.close();
        }
       
    }

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/DBMS";
        String user = "root";
        String password = "Ayush@2005";

        Connection conn = null;

        Scanner sc=new Scanner(System.in);

            // Taking students details
            System.out.println("Enter Student's Name :");
            name=sc.nextLine();
            System.out.println("Enter Student's age :");
            age =sc.nextInt();
            sc.nextLine();
            System.out.println("Enter whether you are in school or college");
            info=sc.nextLine();
            if(info.equalsIgnoreCase("school")){
                System.out.println("Enter class :");
                study =sc.nextInt();
                sc.nextLine();
                School();
            }else if (info.equalsIgnoreCase("college")){
                System.out.println("Select your Degree : ");
                System.out.println("# BTECH");
                System.out.println("# BSC");
                System.out.println("# BBA");
                System.out.println("# BA");
                System.out.println("# BCOM");
                System.out.println("# MBBS");
                System.out.println("Enter Degree :");
                degree=sc.nextLine();
                if(degree.equalsIgnoreCase("BTECH")){
                    System.out.println("Select your Branch :");
                    System.out.println("# CSE");
                    System.out.println("# EEE");
                    System.out.println("# ECE");
                    System.out.println("# IT");
                    System.out.println("# Chemical");
                    System.out.println("# Civil");
                    System.out.println("# Mechanical");
                    System.out.println("# Aeronautics");
                }else if(degree.equalsIgnoreCase("BSC")){
                    System.out.println("Select your Branch :");
                    System.out.println("# Biotechnology");
                    System.out.println("# Agriculture");
                    System.out.println("# Chemistry");
                    System.out.println("# Microbiology");
                    System.out.println("# Computer Science");
                    System.out.println("# Psychology");
                    System.out.println("# Forensic Science");
                }else if(degree.equalsIgnoreCase("BA")){
                    System.out.println("Select your Branch :");
                    System.out.println("# Interdisciplinary Studies");
                    System.out.println("# Humanities");
                    System.out.println("# Social Science");
                    System.out.println("# Fine arts");
                    System.out.println("# Communication and Media" );
                }else if(degree.equalsIgnoreCase("BBA")){
                    System.out.println("Select your Branch :");
                    System.out.println("# Entrepreneurship");
                    System.out.println("# Hospitality");
                    System.out.println("# Human Resources");
                    System.out.println("# Information Systems");
                    System.out.println("# Sports Management");
                    System.out.println("# Hospital & Healthcare Management");
                }else if(degree.equalsIgnoreCase("BCOM")){
                    System.out.println("Select your Branch :");
                    System.out.println("# Accounts & Finance");
                    System.out.println("# Computer Applications");
                    System.out.println("# Banking & Insurance");
                    System.out.println("# Economics");
                    System.out.println("# Law");
                    System.out.println("# Entrepreneurship");
                    System.out.println("# Marketing");
                }
                System.out.println("Enter Branch :");
                branch=sc.nextLine();
                System.out.println("Enter semester :");
                sem=sc.nextInt();
                sc.nextLine();
                College();
            }else {
                System.out.println("Wrong Info....!!!!");
            }

            display();

            try {
                // Establish connection to the database
                conn = DriverManager.getConnection(url, user, password);
   
                // SQL query to insert data
                String sql = "INSERT INTO student (name, age, stream, degree, branch, specialization, higher_study) VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement statement = conn.prepareStatement(sql);
                statement.setString(1, name);
                statement.setInt(2, age);
                statement.setString(3, stream);
                statement.setString(4, degree);
                statement.setString(5, branch);
                statement.setString(6, specialization);
                statement.setString(7, higher_study);
   
                // Execute the query
                int rowsInserted = statement.executeUpdate();
                if (rowsInserted > 0) {
                    System.out.println("Student data inserted successfully!");
                }
   
            } catch (SQLException ex) {
                ex.printStackTrace();
            } finally {
                try {
                    if (conn != null && !conn.isClosed()) {
                        conn.close();
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
       
        sc.close();


    }
   
}