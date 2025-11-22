public class student  extends person{



  double gpa;

  student(String first, String last, double gpa){
    super(first, last);
    this.first = first;
    this.last = last;
    this.gpa = gpa;

  }


  void showGPA(){
    System.out.println(this.first + "'s gpa is" + this.gpa);
  }
}
