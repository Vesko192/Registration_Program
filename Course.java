public class Course {
    
    private String name = "NAME_BLANK";
    private String ID = "ID_BLANK";
    private String capacityStatus = "#/#";
    private String preReq = ""; // We need to create an array for pre requizites, so that we can compere them. Needs further discusion

    public Course(String ID,String Name, String capStat, String preReq){
        //Change through the accessors and mutators, not dirrectly. 
        setID(ID); 
        setName(Name);     
        setCapacityStatus(capStat);
        setPreReq(preReq);
    }

    public String toString(){ // Simple toString to print out the course details
        String print = "";
        print = " " + this.ID + "~~"  + this.name + "~~" +  this.capacityStatus + "~~" + this.preReq;
        return print;
    }

    //Accessors and mutators...
    
    private void setName(String newName){
        if( newName != null){
           this.name = newName;
        }else{
            this.name = "NAME_BLANK";
        }
    }

    public String getName(){
        return this.name;
    }

    private void setID(String newID){
        if(newID != null){
        this.ID = newID;
        }else{
            this.ID = "ID_BLANK"; 
        }
    }

    public String getID(){
        return this.ID;
    }

    public void setCapacityStatus(String newStat){
        if(newStat != null){
            this.capacityStatus = newStat;
        }else{
            this.capacityStatus = "#/#";
        }
    }

    public String getCapacityStatus(){
        return this.capacityStatus;
    }

    public void setPreReq(String newReq){
        if(newReq != null){
        this.preReq = newReq;
        }else{
            this.preReq = " ";
        }
    }

    public String getPreReq(){
        return this.preReq;
    }

    public boolean registerForClass(){
        //Here we will run a code to register the user by changing the capacity status 
        String[] cap = this.capacityStatus.split("/");
        int fulfilled = Integer.parseInt(cap[0]); //Here we convert string to int so that it can be easier to change it
        int max = Integer.parseInt(cap[1]);

        if(fulfilled<max){
            fulfilled++;
            this.capacityStatus = fulfilled + "/" + max;
            return true;
        }
        System.out.println("Sorry the class is full");
        return false;

    }
    public void classRemove(){
        //Here I just removed the code and instead of incrementing I decresed the number by 1
        String[] cap = this.capacityStatus.split("/");
        int fulfilled = Integer.parseInt(cap[0]); //Here we convert string to int so that it can be easier to change it
        int max = Integer.parseInt(cap[1]);

        if(fulfilled<=max){
            fulfilled--;
            this.capacityStatus = fulfilled + "/" + max;
        }
    }


}
