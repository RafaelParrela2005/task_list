package com.main;

public class Main {

    public static void main(String[] args) {
        Task task = new Task();
        while(task.proceed) {
            task.userTaskInput();
        }
        task.taskList();
    }
}
