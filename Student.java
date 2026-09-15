public class Student {
    private String ID = "12345";
    private String name = "FIRST_LAST";
    private String compClasses = "X,X,X"; // Completed classes
    private String nextClasses = ""; // Fiture classes

    public Student(String name, String ID, String compClasses, String nextClasses){
        setID(ID);
        setName(name);
        setCompClasses(compClasses);
        setNextClasses(nextClasses);
    }

    private void setID(String newID){
        if(newID != null){
        this.ID = newID;
        }else{
            this.ID = "12345";
        }
    }

    private void setName(String newName){
        if(newName != null){
        this.name = newName;
        }else{
            this.name = "FIRST_LAST";
        }
    }

    private void setCompClasses(String newCS){
        if(newCS != null){
        this.compClasses = newCS;
        }else{
            this.compClasses = "X,X,X";
        }
    }

    private void setNextClasses(String newNC){
        if(newNC != null){
        this.nextClasses = newNC;
        }else{
            this.nextClasses = "#,#,#";
        }
    }

    public String getID(){
        return this.ID;
    }

    public String getName(){
        return this.name;
    }

    public String getCompClasses(){
        return this.compClasses;
    }

    public String getNextClasses(){
        return this.nextClasses;
    }

    public String toString(){
        return "\nNAME: " + this.name + "\nID: " + this.ID + "\nCURRENT CLASSES: " + this.compClasses + "\nREGISTERED CLASSES: " + this.nextClasses;
    }

    public boolean register(String CID){
        //This will run the code to register the user for the class by changing nextClasses
        String[] nextClassArr = this.nextClasses.split(",");
        if(classAmmount() && tookBefore(CID) && alreadyTaking(CID)){
            if(nextClassArr.length == 4){
                this.nextClasses += CID;
                return true;
            }
            this.nextClasses += CID + ",";
            return true;
        }
        return false;
    }
    //The fallowing method checks whetehr the student took this class before
    public boolean tookBefore(String CID){
        String[] compClassArr = this.compClasses.split(",");
        for(String s: compClassArr){
            if(s.equals(CID)){
                System.out.println("Sorry you have taken this class before, registration failed");
                return false;
            }
        }

        return true;
    }
    //The fallowing method checks whether the student is already taking this class
    public boolean alreadyTaking(String CID){
        String[] nextClassArr = this.nextClasses.split(",");
        for(String s: nextClassArr){
            if(s.equals(CID)){
                System.out.println("Sorry you are already taking this class, registration failed");
                return false;
            }
        }

        return true;
    }
    //The fallowing method checks wheter the student is already taking 5 clases.
    public boolean classAmmount(){
        String[] nextClassArr = this.nextClasses.split(",");
        if(nextClassArr.length >= 5){
            System.out.println("Sorry you are already taking 5 classes, registration failed");
            return false;
        }

        return true;
    }

    public void removeClass(String removeClass){
        String[] nc = nextClasses.split(",");
        this.nextClasses = "";
        for(int i = 0; i<nc.length; i++){
            if(!nc[i].equals(removeClass)){

                this.nextClasses += nc[i] + ",";

            }
            // else if(i == nc.length-1 && !nc[i].equals(removeClass)){

            //     this.nextClasses += nc[i] + ",";

            // }
        }

    }

}
