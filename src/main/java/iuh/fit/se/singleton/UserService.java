package iuh.fit.se.singleton;

public class UserService {

    public void createUser() {

        Logger logger = Logger.getInstance();
        logger.log("User created");
    }

}