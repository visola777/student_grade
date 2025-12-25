class Student {
  private String name;
  Private int score;

  Student(String name,int score) {
    this.name = name;
    this.score = score;
 }

  String getResult() {
    return score >= 60 ? "PASS" : "FAIL";
  }

  string getName() {
    return name;
  }
}