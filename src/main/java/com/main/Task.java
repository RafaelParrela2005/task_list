package com.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task {
    private String title, desc, author, status;
    public Scanner scanner = new Scanner(System.in);
    boolean proceed = true;
    List<Task> tasks = new ArrayList<>();

    public Task(String title, String desc, String author, String status) {
        this.title = title; this.desc = desc;
        this.author = author; this.status = status;
    }
    public Task() {}

    public void setTitle(String title) {this.title = title;}
    public String getTitle() {return title;}
    public void setDesc(String desc) {this.desc = desc;}
    public String getDesc() {return desc;}
    public void setAuthor(String author) {this.author = author;}
    public String getAuthor() {return author;}
    public void setStatus(String status) {this.status = status;}
    public String getStatus() {return status;}

    public void setTask(String title, String desc, String author, String status) {
        this.title = title; this.desc = desc;
        this.author = author; this.status = status;
    }

    public void getTask(int i) {
        System.out.println("Tarefa Nº " + i + ") " + getTitle());
        System.out.println("Descrição:\n" + getDesc());
        System.out.println("Autor:\n" + getAuthor());
        System.out.println("Status:\n" + getStatus());
    }

    public void userTaskInput() {
        System.out.print("Digite o nome da tarefa: ");		String title = scanner.nextLine();
        System.out.print("Digite a descrição da tarefa: ");	String desc = scanner.nextLine();
        System.out.print("Digite o autor da tarefa: ");		String author = scanner.nextLine();
        System.out.print("Digite o status da tarefa: ");	String status = scanner.nextLine();

        Task newTask = new Task(title, desc, author, status);
        tasks.add(newTask);

        System.out.println("Deseja adicionar uma nova tarefa? (s/n)");
        String answer = scanner.nextLine();
        proceed = answer.equalsIgnoreCase("s");
    }

    public void taskList() {
        System.out.println("\nLista de tarefas criadas: ");
        int i = 1;
        for (Task task : tasks) {
            task.getTask(i);
            i++;
            System.out.println();
        }
    }
}
