package com.itqinzhao.studentsystem;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Username> list = new ArrayList<>();
        while (true) {
            System.out.println("欢迎来到学生管理系统");
            System.out.println("请选择操作");
            System.out.println("1.登录");
            System.out.println("2.注册");
            System.out.println("3.忘记密码");
            System.out.println("4.退出");
            int choose = Integer.parseInt(sc.next());
            switch (choose) {
                case 1:
                    login(list);
                    break;
                case 2:
                    register(list);
                    break;
                case 3:
                    forgetPassword(list);
                    break;
                case 4:
                    System.out.println("退出");
                    return;
                default:
                    System.out.println("没有这个选项,请重新输入");
            }
        }
    }

    //登录
    public static void login(ArrayList<Username> list) {
        //先判断用户名是否注册在判断验证码 最后判断用户名和密码,三次机会
        //键盘录入
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        String newName = sc.next();
        System.out.println("请输入密码");
        String newPwd = sc.next();
        //生成验证码
        String code = generateCode();
        System.out.println(code);
        System.out.println("请输入验证码");
        String newCode = sc.next();
        //判断
        boolean judge = contains(list, newName);
        if (judge) {
            //存在 判断验证码
            if (newCode.equals(code)) {
                //验证码正确 判断用户名和密码 三次机会
                for (int i = 0; i < 3; i++) {
                    boolean judge2 = authenticate( list, newName, newPwd);
                    if (judge2){
                        System.out.println("密码正确,登陆成功");
                        StudentSystem stu = new StudentSystem();
                        stu.start();
                    }
                    else {
                        if(i==2){
                            System.out.println("输入密码次数已用完,登录失败");
                            return;
                        }
                        //错误,还有两次机会
                        System.out.println("密码错误还有"+(2-i)+"次机会,请重新输入");
                        System.out.println("请输入密码");
                        newPwd = sc.next();
                        continue;
                    }
                }

            } else {
                //不正确 返回
                System.out.println("验证码错误,请重新输入");
                return;
            }
        } else {
            //不存在
            System.out.println("用户名未注册,请先注册");
            return;
        }
    }

    //注册
    public static void register(ArrayList<Username> list) {
        //先用空参创建用户对象
        Username us = new Username();
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你要注册的用户名");
        String name = sc.next();
        //判断用户名规矩 1.唯一 2.长度3--15 3.字母加数字,不能是纯数字
        if (name.length() >= 3 && name.length() <= 15) {
            //定义统计变量 number
            int number = 0;
            for (int i = 0; i < name.length(); i++) {
                char c = name.charAt(i);
                if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) {
                } else {
                    System.out.println("你输入的用户名含有特殊字符,请重新输入");
                    return;
                }
                if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                    number = number + 1;
                }
            }
            if (number == 0) {
                System.out.println("你输入的用户名全为数字,请重新输入");
                return;
            }

        } else {
            return;
        }
        //判断用户名是否存在
        boolean judge = contains(list, name);
        if (judge) {
            //存在
            System.out.println("您输入的用户名已存在,请重新输入");
            return;
        } else {
            //先录入用户名
            us.setName(name);
            System.out.println("用户名已录入");
            //不存在 录入密码,手机号码,身份证号
            while (true) {
                System.out.println("请输入你的密码");
                String pwd = sc.next();
                System.out.println("请再次输入你的密码");
                String newPwd = sc.next();
                if (pwd.equals(newPwd)) {
                    //录入密码
                    us.setPwd(pwd);
                    System.out.println("密码已录入");
                    break;
                } else {
                    System.out.println("密码输入不一致,请重新输入");
                    continue;
                }
            }
            //身份证号 18位 不以0开头 前17位为数字 最后一位为数字或x和X
            while (true) {
                System.out.println("请输入身份证号");
                String idno = sc.next();
                if (idno.length() != 18) {
                    System.out.println("你输入的身份证号长度错误,请重新输入");
                    continue;
                }
                //判断第一位
                if (idno.charAt(0) == '0') {
                    System.out.println("你输入的身份证号第一位错误,请重新输入");
                    continue;
                }
                //判断前17位 设置临时变量
                boolean isRight = true;
                for (int i = 0; i < idno.length() - 1; i++) {
                    char c = idno.charAt(i);
                    if (!(c >= '0' && c <= '9')) {
                        isRight = false;
                        System.out.println("你输入的身份证号错误,请重新输入");
                        break;
                    }
                }
                if (isRight) {
                    if (!((idno.charAt(idno.length() - 1) >= '0' && idno.charAt(idno.length() - 1) <= '9')
                            || (idno.charAt(idno.length() - 1) == 'x')
                            || (idno.charAt(idno.length() - 1) == 'X'))) {
                        isRight = false;
                        System.out.println("你输入的身份证号最后一位错误,请重新输入");
                        continue;
                    } else {
                        us.setIdno(idno);
                        System.out.println("身份证号已录入");
                        break;
                    }
                }
            }
            //手机号码  11位 不以0开头 全为数字
            while (true) {
                System.out.println("请输入手机号码");
                String mpn = sc.next();
                if (mpn.length() != 11) {
                    System.out.println("你输入的手机号码长度错误,请重新输入");
                    continue;
                }
                if (mpn.charAt(0) == '0') {
                    System.out.println("你输入的手机号码第一位为0,错误,请重新输入");
                    continue;
                }
                //设置临时变量
                boolean isRight1 = true;
                for (int i = 0; i < mpn.length(); i++) {
                    char c = mpn.charAt(i);
                    if (c >= '0' && c <= '9') {
                        isRight1 = isRight1;
                    } else {
                        isRight1 = false;
                        System.out.println("你输入的手机号码错误,请重新输入");
                        break;
                    }
                }
                if (isRight1) {
                    us.setMpn(mpn);
                    System.out.println("手机号码已录入");
                    //把对象录入集合
                    list.add(us);
                    System.out.println("注册成功");
                    return;
                }
            }
        }
    }


    //忘记密码
    public static void forgetPassword(ArrayList<Username> list) {
        //先判断用户名是否存在 录入手机号码和身份证号 输入正确,可以修改 不正确,修改失败
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        String newName = sc.next();
        boolean judge = contains(list, newName);
        if (judge) {
            //存在 录入手机号码和身份证号
            System.out.println("请输入手机号码");
            String newMpn = sc.next();
            System.out.println("请输入身份证号");
            String newIdno = sc.next();
            //根据用户名判断手机号码和身份证号
            boolean judge1 = isPhoneNumber(list,newName,newMpn);
            boolean judge2 = isIdCard( list, newName, newIdno);
            if (judge1 && judge2){
                //都正确
                System.out.println("手机号码和身份证号输入正确,请输入修改后的密码");
                String newPwd = sc.next();
                //根据用户名查找索引
               int next =  authenticate(list, newName);
                list.get(next).setPwd(newPwd);
                System.out.println("密码修改成功");
                return;
            }
            else{
                //不都正确
                System.out.println("手机号码或身份证号输入错误,请重新修改");
                return;
            }

        }
        else {
            //不存在
            System.out.println("用户名未注册,请先注册");
            return;
        }
    }

    //判断用户名是否存在
    public static boolean contains(ArrayList<Username> list, String name) {
        for (int i = 0; i < list.size(); i++) {
            Username us = list.get(i);
            String sname = us.getName();
            if (sname.equals(name)) {
                return true;
            }
        }
        return false;
    }

    //生成验证码
    public static String generateCode() {
        //定义验证码
        String code = "";
        //字符数组存入大小写字母
        char[] chs = new char[52];
        for (int i = 0; i < chs.length; i++) {
            if (i < 26) {
                //小写
                chs[i] = (char) (i + 97);
            } else {
                //大写
                chs[i] = (char) (i + 65 - 26);
            }
        }
        //随机抽取四位
        Random random = new Random();
        for (int i = 0; i < 4; i++) {
            int num = random.nextInt(52);
            code = code + chs[num];
        }
        return code;
    }
    //根据用户名查找索引
    public static int authenticate(ArrayList<Username> list, String newName){
        //根据用户名查找对象
        //设置变量记录对象的索引
        int next = 0;
        for (int i = 0; i < list.size(); i++) {
            Username us = list.get(i);
            String sname = us.getName();
            if (sname.equals(newName)) {
                next = i;
            }
        }
        return next;
    }
    //根据用户名判断密码
    public static boolean authenticate(ArrayList<Username> list, String newName, String newPwd) {
        //调用查找索引方法
       int next = authenticate(list,newName);
        //查找正确密码
        String pwd = list.get(next).getPwd();
        if (pwd.equals(newPwd)){
            return true;
        }
        return false;
    }
    //根据用户名判断手机号码
    public static boolean isPhoneNumber(ArrayList<Username> list, String newName, String newMpn) {
        //调用查找索引方法
        int next = authenticate(list,newName);
        //查找正确密码
        String mpn = list.get(next).getMpn();
        if (mpn.equals(newMpn)){
            return true;
        }
        return false;
    }
    //根据用户名判断身份证号
    public static boolean isIdCard(ArrayList<Username> list, String newName, String newIdno) {
        //调用查找索引方法
        int next = authenticate(list,newName);
        //查找正确密码
        String idno = list.get(next).getIdno();
        if (idno.equals(newIdno)){
            return true;
        }
        return false;
    }
}