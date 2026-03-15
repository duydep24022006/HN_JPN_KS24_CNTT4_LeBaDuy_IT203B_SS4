public class UserService {
    public boolean  checkRegistrationAge(int age){
        if (age<0){
            throw  new IllegalArgumentException("Kiểm tra dữ liệu không hợp lệ");
        }
        return age>=18;
    }
}
