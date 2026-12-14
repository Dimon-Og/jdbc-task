package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import jm.task.core.jdbc.util.Util;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();
        userService.createUsersTable();
        userService.saveUser("D", "O", (byte) 5);
        userService.saveUser("Di", "Og", (byte) 10);
        userService.saveUser("Dim", "Ogo", (byte) 15);
        userService.saveUser("Dima", "Ogor", (byte) 20);
        List<User> userList = userService.getAllUsers();
        for (User i : userList) {
            System.out.println(i.toString());
        }
        userService.cleanUsersTable();
        userService.dropUsersTable();
    }
}
