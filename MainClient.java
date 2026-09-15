import java.util.*;
import java.io.*;

public class MainClient {
    // This is where everything will run from
    public static void main(String[] args) throws FileNotFoundException, InputMismatchException, IOException{

        String courseFileName = "CS-26F.txt";
        Scanner scan1 = new Scanner(System.in);
        //Fallowing will ask the user for file inputs 
        String userFile = userFile(scan1);

        //The fallowing creates the array of courses and the student
        Course[] courseArr = initializeCourses(courseFileName); // We could handle error checking for file not found here
        Student student = completeStudent(userFile); // I have changed the sources for testing 


        //The fallowing runs the main menu
        int userChoice = 1;
        while(userChoice != 7){

            mainMenu();
            boolean flag = false;
            while(!flag){
                try{
                        System.out.println("What do you need help with? \nplease enter the corresponding number");
                        userChoice = scan1.nextInt();
                        flag = true;
                    }catch(InputMismatchException ime){
                        scan1.nextLine(); // consume the newline
                        System.out.println("\nInvalid input, please try again");
                    }
            }
            scan1.nextLine(); // consume the newline

            switch (userChoice){
                case 1: 
                    //Calls a method to execute case 1/choice 1
                    for(int i = 0; i<courseArr.length; i++){
                        System.out.println((i+1) + ")" + courseArr[i]); // Here we print all the offered courses                       
                    }
                break;
                case 2:
                    //Calls a method to execute case 2/choice 2
                    printExClasses(courseArr,student);
                break;
                case 3:
                    //Calls a method to execute case 3/choice 3
                    courseSearch(scan1, courseArr);
                break;
                case 4:
                    //Calls a method to execute case 4/choice 4
                    for(int i = 0; i<courseArr.length; i++){
                        System.out.println((i+1) + ")" + courseArr[i]); // Here we print all the offered courses                       
                    }
                    register(scan1, courseArr ,student);
                break;
                case 5:
                    System.out.println(student);
                break;
                case 6:
                    removeCourse(courseArr,scan1,student);
                break;
                case 7:                             // I have changed the sources for testing 
                    scan1.close();
                    saveFiles(courseArr,student,userFile,courseFileName); // Here we will have to replace things with actuall files when we are done
                    System.out.println("Thank you for using our program.");
                break;
                default:
                    //Most likely we will not have any code here
                    break;
            }
        }

        scan1.close();

    }

   //The fallowing is the main menu screan
    public static void mainMenu(){
        System.out.println("\n1) Print in the console all the courses that are provided in the following semester \n" +
                           "2) Print in the console all the courses that this user has taken before.\n" +
                           "3) Search courses by course ID \n" + 
                           "4) Register for a course for the next semester. \n" + 
                           "5) Print my profile \n" + 
                           "6) Remove a class from your register \n" +
                           "7) Exit the programm \n");
    }
//~~~~~~~~~~~~~~~~~~~~~~~~~~
   //The fallowing method creates an array of courses, each course is its own object 
    public static Course [] initializeCourses(String fileName) throws FileNotFoundException{
        Course [] outputArr;
        File file = new File(fileName);
        Scanner scan = new Scanner(file); // I did not add error checking if the file is not found. 
        int rows = 0;

        while(scan.hasNextLine()){ // This will count the ammount of rows present in the file
            scan.nextLine();
            rows++;
        }
        scan.close();

        Scanner scan1 = new Scanner(file); // I did not add error checking if the file is not found. 
        outputArr = new Course[rows]; 

        for(int i = 0; i<outputArr.length; i++){ // This loop will create an object for each course
           
            String[] lineArr = scan1.nextLine().split("\t"); 
            if(lineArr.length == 4){ // Here we take care of index out of bounds. 
              outputArr[i] = new Course(lineArr[0],lineArr[1],lineArr[2],lineArr[3]);
            }else{
                outputArr[i] = new Course(lineArr[0],lineArr[1],lineArr[2]," ");
            }

        }
        scan1.close();


        //The fallowing code will sort the objects in chronological order. 
        for(int i = 1; i<outputArr.length; i++){
            for(int j = 1; j<outputArr.length;j++){
                String ii = outputArr[i].getID().replace("CS","");
                String jj = outputArr[j].getID().replace("CS","");
                
                // System.out.println(jj); //For testing 
                // System.out.println(ii); //For Testing 

                int j1 = Integer.parseInt(jj);
                int i1 = Integer.parseInt(ii);

                if(j1 > i1){
                    Course temp = outputArr[i];
                    outputArr[i] = outputArr[j];
                    outputArr[j] = temp;
                }

            }
        }


        return outputArr;
    }
//~~~~~~~~~~~~~~~~~~~~~~~~~~
    //Here we are promting and checking if the user file exists
    public static String userFile(Scanner scan)throws FileNotFoundException{
        boolean flag = false;
        String userFile = "";
        while(!flag){
            try{
                System.out.println("Please enter your A#, with the A");
                userFile = scan.nextLine() + ".txt";
                File tempF = new File(userFile); 
                Scanner tempScan = new Scanner(tempF);
                flag = true;
                tempScan.close();
            }catch(FileNotFoundException IOE){
                System.out.println("That file does not exist");
            }
        }

        return userFile;
    }
//~~~~~~~~~~~~~~~~~~~~~~~~~~
    //The fallowing completed the search for a course
    public static void courseSearch(Scanner scan, Course [] arr){
        String userSearch = "";
        System.out.println("Please enter the course ID in a format of \"CS###\" \n(to return to main menu enter 0)");
        userSearch = scan.nextLine();
        boolean found = false; 
        if(userSearch.equals("0")){
            return;
        }
        for(int i = 0; i<arr.length; i++){
            if(arr[i].getID().equals(userSearch)){
                System.out.println(arr[i]);
                found = true;
                break;
            }
            
        }
        if(!found){
            System.out.println("We could not find the course");
        }


    }
//~~~~~~~~~~~~~~~~~~~~~~~~~~
    //The fallowing creates a student object 
    public static Student completeStudent(String fileName) throws FileNotFoundException{
        File f1 = new File(fileName);
        Scanner sc= new Scanner(f1);
        int arrLength = 0;
        while(sc.hasNextLine()){
            arrLength++;
            sc.nextLine();
        }
        sc.close();
        //The above determines the size of the array

        //Bellow makes the student object
        Scanner sc1= new Scanner(f1);
        String[] arr = new String [arrLength];
        Student st;
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc1.nextLine();
        }
        sc1.close();
        //The bellow initializes the student object
        if(arr.length<4){
            st = new Student(arr[0],arr[1],arr[2],""); // This is when the programm is first run, since there is no next classes
        }else{
            st = new Student(arr[0],arr[1],arr[2],arr[3]); // When the programm is run later, there will be future classses, so this reads the new line
        }

        return st; 
    }
//~~~~~~~~~~~~~~~~~~~~~~~~~~    
    //The fallowing will help register the user for a course
    public static void register(Scanner scan, Course[] arr, Student user) throws InputMismatchException{
        int choice = 0;

        boolean flag = false;
        while(!flag){
            try{
            System.out.println("\nPlease select a coresponding order number, not ID number, of a course that you want to register for \n(to exit enter 1)");
            choice = scan.nextInt() - 1;
            flag = true;
            }catch(InputMismatchException ime){
                scan.nextLine();
                System.out.println("\nSorry invalid input, please try again)");

            }
        }
      

        if(choice < 1 || choice > arr.length){ // Error checking for choice out of bounds, and for flow of the program
            System.out.println("\nSorry invalid input, please try again. Or you exited the option");
            return;
        }

            String[] reqs = arr[choice].getPreReq().replace("\"","").split(",");//Classes student took before
            //The above line gets ride of " at the start and end of the course pre req
            // System.out.println(arr[choice].getPreReq()); // for Testing
            // System.out.println(reqs[0] + " " + reqs[1]); // for Testing
            String[] studentComp = user.getCompClasses().split(",");
            // System.out.println(studentComp[0] + " " + studentComp[1]); // for Testing
            // The above sets things up so we can check whether the requirments match so that we can register the user, the fallowing is the checkign

            int reqCounter = 0;
            for(String s : reqs){
                for(String g : studentComp){
                    if(s.equals(g)){
                        reqCounter++;
                    }
                }
            }

            // System.out.println(user.getNextClasses()); // For testing
            //The fallowing block completes the registration
            System.out.println("\n" + arr[choice].getCapacityStatus());
            if(reqCounter == reqs.length || arr[choice].getPreReq().equals(" ")){ //This checks whether all req are met or if there are no req
                
                if(arr[choice].registerForClass() && user.register(arr[choice].getID())){ // This calls for Object methods to complete the registration 
                    System.out.println("Your registration is successfull.");
                    System.out.println(arr[choice].getCapacityStatus());
                    // System.out.println("True"); // For testing
                }
                

            }else{
                System.out.println("\nSorry you do not meet the prerequisites so you can not register for class.");
            }
        
    }
//~~~~~~~~~~~~~~~~~~~~~~~~~
    //The fallowing will remove a student from registered course
    public static void removeCourse(Course[] arr, Scanner scan, Student user){
        System.out.println("Registered course: " + user.getNextClasses());
        System.out.println("Please type in what course you want to remove, by ID:\n(to exit enter 1)");
        String removeClass = scan.nextLine();

        if(removeClass.equals("1")){
            return;
        }
        String [] compClassArr = user.getNextClasses().split(",");

        for(String s : compClassArr){
            if(s.equals(removeClass)){
                user.removeClass(removeClass);
                for(Course c: arr){
                    if(c.getID().equals(removeClass)){
                        c.classRemove();
                        System.out.println("Your class has been removed");
                        return;
                    }
                }
            }
        }
        System.out.println("Sorry we could not find that class or you are not taking it");


    }
//~~~~~~~~~~~~~~~~~~~~~~~~~
    //The fallowing will print the classes taken by the student previously
    public static void printExClasses(Course[] arr, Student user){
        String[] tempArr = user.getCompClasses().split(",");

        for(Course c: arr){
            for(int i = 0; i<tempArr.length; i++){
                if(c.getID().equals(tempArr[i])){
                    System.out.println(c);
                }
            }
        }
    }
//~~~~~~~~~~~~~~~~~~~~~~~~~
    //The fallowing will write into the files
    public static void saveFiles(Course [] arr, Student user, String userFile, String courseFile) throws IOException{
        File file1 = new File(courseFile);
        File file2 = new File(userFile);

        FileWriter fw1 = new FileWriter(file1);
        FileWriter fw2 = new FileWriter(file2);

        BufferedWriter bw1 = new  BufferedWriter(fw1);
        BufferedWriter bw2 = new  BufferedWriter(fw2);

        for(int i = 0; i<arr.length; i++){ // This will print the new stuff into the file, like new capacity and such
            if(i != arr.length-1){
                bw1.write(arr[i].getID() + "\t" + arr[i].getName() + "\t" + arr[i].getCapacityStatus() + "\t" + arr[i].getPreReq() + "\n");
            }else{
                bw1.write(arr[i].getID() + "\t" + arr[i].getName() + "\t" + arr[i].getCapacityStatus() + "\t" + arr[i].getPreReq()); // This so that at the end we do not get an extra random line
            }
        }

        //The fallowing will update the user
        bw2.write(user.getName() + "\n" + user.getID() + "\n" + user.getCompClasses() + "\n" + user.getNextClasses());

        bw1.close();
        bw2.close();
    }
}
