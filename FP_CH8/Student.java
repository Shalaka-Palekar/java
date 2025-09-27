class  Student
{
	private String sname;
	private int sroll;
	private String course;

	public Student(){
	}

	public Student(String sname, int sroll, String course){
		this.sname=sname;
		this.sroll=sroll;
		this.course=course;
	}

	public String getSname(){
		return this.sname;
	}

	public void setSname(String sname){
		this.sname = sname;
	}

	public String getCourse(){
		return this.course;
	}

	public void setCourse(String course){
		this.course = course;
	}

	public int getSroll(){
		return this.sroll;
	}

	public void setSroll(int sroll){
		this.sroll = sroll;
	}

	
	@Override
	public String toString(){
		return "\nStrudent("+sname+" "+sroll +" "+course+")";
	}

}
