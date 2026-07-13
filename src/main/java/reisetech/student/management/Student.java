package reisetech.student.management.data;

public class Student {

    private Integer id;
    private String name;
    private String kanaName;
    private String nickname;
    private String email;
    private String area;
    private Integer age;
    private String sex;

    // Getter
    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getKanaName() {
        return kanaName;
    }

    public String getNickname() {
        return nickname;
    }

    public String getEmail() {
        return email;
    }

    public String getArea() {
        return area;
    }

    public Integer getAge() {
        return age;
    }

    public String getSex() {return sex;}
    // Setter
    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setKanaName(String kanaName) {
        this.kanaName = kanaName;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setSex(String sex) {this.sex = sex;}
}