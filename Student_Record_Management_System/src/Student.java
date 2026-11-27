public class Student {
    private int id;
    private String Register_number;
    private String Roll_number;
    private String Name;
    private String Student_Class;
    private int Age;
    private String Gender;
    private String Father_Name;
    private String Mother_Name;
    private String Address;
    private String Email;
    private String Mobile_Phone;
    private String Alternate_Mobile_Phone;

    //constructor

    public Student(int id, String Register_Number, String Roll_Number, String Name, String Student_Class, int Age, String Gender, String Father_Name, String Mother_Name, String Address, String Email, String Mobile_Phone, String Alternate_Mobile_Phone) {
        this.id = id;
        this.Register_number = Register_Number;
        this.Roll_number = Roll_Number;
        this.Name = Name;
        this.Student_Class = Student_Class;
        this.Age = Age;
        this.Gender = Gender;
        this.Father_Name = Father_Name;
        this.Mother_Name = Mother_Name;
        this.Address = Address;
        this.Email = Email;
        this.Mobile_Phone = Mobile_Phone;
        this.Alternate_Mobile_Phone = Alternate_Mobile_Phone;
    }

        //getter is using view for safe if it is private

    public int getId() {
        return id;
    }

    public String getRegister_number() {
        return Register_number;
    }

    public String getRoll_number() {
        return Roll_number;
    }

    public String getName() {
        return Name;
    }

    public String getStudent_Class() {
        return Student_Class;
    }

    public int getAge() {
        return Age;
    }

    public String getGender() {
        return Gender;
    }

    public String getFather_Name() {
        return Father_Name;
    }

    public String getMother_Name() {
        return Mother_Name;
    }

    public String getAddress() {
        return Address;
    }

    public String getEmail() {
        return Email;
    }

    public String getMobile_Phone() {
        return Mobile_Phone;
    }

    public String getAlternate_Mobile_Phone() {return Alternate_Mobile_Phone;
    }


    // setter place?replace

    public void setId(int id) {
        this.id = id;
    }

    public void setRegister_number(String Register_number) {
        this.Register_number = Register_number;
    }

    public void setRoll_number(String Roll_number) {
        this.Roll_number = Roll_number;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public void setStudent_Class(String Student_Class) {
        this.Student_Class = Student_Class;
    }

    public void setAge(int Age) {
        this.Age = Age;
    }

    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    public void setFather_Name(String Father_Name) {
        this.Father_Name = Father_Name;
    }

    public void setMother_Name(String Mother_Name) {
        this.Mother_Name = Mother_Name;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }
    public void setEmail(String Email) {
        this.Email = Email;
    }

    public void setMobile_Phone(String Mobile_Phone) {
        this.Mobile_Phone = Mobile_Phone;
    }

    public void setAlternate_Mobile_Phone(String Alternate_Mobile_Phone) {
        this.Alternate_Mobile_Phone = Alternate_Mobile_Phone;
    }

    @Override
    public String toString() {
        return "Student " + "id = " + id + ", Register_Number = " + Register_number + ", Roll_Number = " + Roll_number + ", Name = " + Name + ", Student_Class = " + Student_Class + ", Age = " + Age + ", Gender = " + Gender + ", Father_Name = " + Father_Name + ", Mother_Name = " + Mother_Name + ", Address = " + Address + ", Email = " + Email + ", Mobile_Phone = " + Mobile_Phone + ", Alternate_Mobile_Phone = " + Alternate_Mobile_Phone;
    }
}