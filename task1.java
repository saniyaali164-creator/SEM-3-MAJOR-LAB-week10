class Person{
    String name;
    int phone;
  Person(String name,int phone) {
        this.name = name;
        this.phone=phone;
    }
    class Address{
        int house_no;
        String street;
        String city,state;

        public Address(int house_no,String city,String street,String state) {
            this.house_no = house_no;
            this.city=city;
            this.street=street;
            this.state=state;
        }
        void displayAddr() {
            System.out.println("Address: " + house_no + ", " + street + ", " + city + ", " + state);
        }
    }
    class DateOfBirth {
        int day, month, year;
        DateOfBirth(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }
        void displayDOB() {
            System.out.println("Date of Birth: " + day + "/" + month + "/" + year);
        }
    }  void display(Address addr,DateOfBirth dob){
        System.out.println("name = " + name);
        System.out.println("phone = " + phone);
        addr.displayAddr();
        dob.displayDOB();}
     public static void main(String[] args) {
        Person p=new Person("XYZ",750006000);
        Person.Address obj1=p.new Address(12,"ABC","abc","UK");
        Person.DateOfBirth obj2=p.new DateOfBirth(30,10,2004);
        p.display(obj1,obj2);
    }
}
