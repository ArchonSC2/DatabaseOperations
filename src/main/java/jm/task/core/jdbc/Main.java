package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDao;
import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;

import java.util.List;

public class Main {
    public static void main(String[] args) {




        UserDao userDao = new UserDaoJDBCImpl();

        userDao.createUsersTable();

        userDao.saveUser("Alice", "Smith", (byte)23);
        userDao.saveUser("Bob", "Johnson", (byte) 30);
        userDao.saveUser("Charlie", "Brown", (byte) 29);
        userDao.saveUser("Diana", "Lee", (byte) 26);

        System.out.println(userDao.getAllUsers());

        printAllUsers(userDao);


      //  userDao.cleanUsersTable();
       // userDao.dropUsersTable();
    }
    private static void printAllUsers(UserDao userDao) {
        List<User> users = userDao.getAllUsers();
        System.out.println("\n--- Users in Database ---");
        for (User user : users) {
            System.out.println(user);
        }
        System.out.println("-------------------------\n");
    }
}
