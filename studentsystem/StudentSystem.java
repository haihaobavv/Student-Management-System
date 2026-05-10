package com.itqinzhao.studentsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    public static void start() {
        ArrayList<Student> list = new ArrayList<>();
        loop:
        while (true) {
            System.out.println("--------欢迎来到学生管理系统----------");
            System.out.println("1:添加学生");
            System.out.println("2:删除学生");
            System.out.println("3:修改学生");
            System.out.println("4:查询学生");
            System.out.println("5:退出");
            System.out.println("请输入你的选择");
            Scanner sc = new Scanner(System.in);
            String choose = sc.next();
            switch (choose) {
                case "1":
                    addStudent(list);
                    break;
                case "2":
                    deleteStudent(list);
                    break;
                case "3":
                    updateStudent(list);
                    break;
                case "4":
                    queryStudent(list);
                    break;
                case "5":
                    System.out.println("退出");
                    //方法一  return;
                    //方法二  System.exit(0);
                    //方法三
                    break loop;
                default:
                    System.out.println("没有这个选项");
                    break;
            }
        }
    }

    //添加学生
    public static void addStudent(ArrayList<Student> list) {
        //先用空参创建学生对象
        Student st = new Student();
        //键盘录入
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入id");
        String id = sc.next();
        //判断id是否存在
        boolean judge = contains(list, id);
        if (judge == true) {
            System.out.println("id已经存在,请重新输入");
            return;
        } else {
            st.setId(id);
            System.out.println("请输入姓名");
            String name = sc.next();
            st.setName(name);
            System.out.println("请输入年龄");
            int age = sc.nextInt();
            st.setAge(age);
            System.out.println("请输入家庭住址");
            String address = sc.next();
            st.setAddress(address);
            //把学生放入集合
            list.add(st);
            System.out.println("学生信息添加成功");
        }
    }

    //删除学生
    public static void deleteStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要删除的id");
        String id = sc.next();
        //判断id是否存在
        boolean judge = contains(list, id);
        //存在删除
        if (judge) {
            //根据id查找索引
            int index = getIndex(list, id);
            //根据索引删除
            if (index != -1) {
                list.remove(index);
                System.out.println("id为" + id + "学生已删除");
            }
        }
        //不存在
        else {
            System.out.println("你输入的id不存在");
        }
    }

    //修改学生
    public static void updateStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要修改学生的id");
        String id = sc.next();
        //判断id是否存在
        boolean judge = contains(list, id);
        //存在修改
        if (judge) {
            //根据id查找索引
            int index = getIndex(list, id);
            //根据索引获得学生信息
            Student st = list.get(index);
            System.out.println("请输入要修改学生的姓名");
            String newName = sc.next();
            st.setName(newName);
            System.out.println("请输入要修改学生的年龄");
            int newAge = sc.nextInt();
            st.setAge(newAge);
            System.out.println("请输入要修改学生的家庭住址");
            String newAddress = sc.next();
            st.setAddress(newAddress);
            System.out.println("学生信息修改成功");
        } else {
            System.out.println("你输入的id不存在");
        }
    }

    //查询学生
    public static void queryStudent(ArrayList<Student> list) {
        //如果没有信息
        if (list.size() == 0) {
            System.out.println("没有学生信息,请添加学生信息");
            return;
        } else {
            //如果有,先打印表头
            System.out.println("id\t\t姓名\t\t年龄\t\t家庭住址");
            for (int i = 0; i < list.size(); i++) {
                Student st = list.get(i);
                System.out.println(st.getId() + "\t\t" + st.getName() + "\t" + st.getAge() + "\t"
                        + st.getAddress());
            }
        }

    }

    //判断id唯一
    public static boolean contains(ArrayList<Student> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            Student st = list.get(i);
            String sid = st.getId();
            if (sid.equals(id)) {
                return true;
            }
        }
        return false;
    }

    //根据id找索引
    public static int getIndex(ArrayList<Student> list, String id) {
        int index = -1;
        for (int i = 0; i < list.size(); i++) {
            Student st = list.get(i);
            String sid = st.getId();
            if (sid.equals(id)) {
                index = i;
                return index;
            }
        }
        return -1;
    }
}

