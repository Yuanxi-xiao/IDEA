package com.yuanxi.StudentSys;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class StudentManagement_System {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
//        初始菜单：
        Scanner sc = new Scanner(System.in);
        while (true) {
            showMenu();
            int choice = sc.nextInt();

            if (choice == 1){
                addStudent(list);
            } else if (choice == 2) {
                deleteStudent(list);
            } else if (choice == 3) {
                updateStudent(list);
            } else if (choice == 4) {
                queryStudent(list);
            } else if (choice == 5) {
                System.out.println("谢谢使用，欢迎下次再来");
                break;
            } else {
                System.out.println("输入有误，请重新选择！");
            }
        }

    }

    public static void showMenu(){
        System.out.println("-------------欢迎来到黑马学生管理系统----------------");
        System.out.println("1：添加学生");
        System.out.println("2：删除学生");
        System.out.println("3：修改学生");
        System.out.println("4：查询学生");
        System.out.println("5：退出");
        System.out.println("请输入您的选择:");
    }

    //添加功能
    public static void addStudent(ArrayList<Student> list){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入添加学生个数：");
        int count = sc.nextInt();
        Student s = new Student();
        for (int i = 0; i < count; i++) {
            System.out.println("请输入学生id：");
            int id = sc.nextInt();
            //判断id是否存在
            boolean flag = list.contains(id);
            if(flag){
                System.out.println("id已存在，请重新输入");
            }else{
                s.setId( id);
            }
            System.out.println("请输入学生姓名：");
            String name = sc.next();
            s.setName(name);
            System.out.println("请输入学生年龄：");
            int age = sc.nextInt();
            s.setAge(age);
            System.out.println("请输入学生家庭住址：");
            String address = sc.next();
            s.setAddress(address);
            list.add(s);
        }
        System.out.println("添加成功！");
    }



    //        删除功能：键盘录入要删除的学生id，
    //        需要满足以下要求：1.id存在删除
    //        2.id不存在，需要提示不存在，并回到初始菜单
    public static void deleteStudent(ArrayList<Student> list){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要删除的学号：");
        int id = sc.nextInt();
        int index = getIndex(list, id);
        if(index >= 0){
            list.remove(index);
        }else {
            System.out.println("id不存在");
        }
    }



    //        修改功能：
//​ 键盘录入要修改的学生id，需要满足以下要求
//        id存在，继续录入其他信息
//        id不存在，需要提示不存在，并回到初始菜单
    public static void updateStudent(ArrayList<Student> list){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要修改的id：");
        int id = sc.nextInt();
        int index = getIndex(list, id);
        boolean flag = contains(list, id);
        if(flag){
            Student s = list.get(index);
            System.out.println("请输入学生id：");
            s.setId(sc.nextInt());
            System.out.println("请输入学生姓名：");
            s.setName(sc.next());
            System.out.println("请输入学生年龄：");
            s.setAge(sc.nextInt());
            System.out.println("请输入学生家庭住址：");
            s.setAddress(sc.next());
            System.out.println("修改成功！");
        }else {
            System.out.println("id不存在");
            return;
        }
    }




    //        查询功能：
//​ 打印所有的学生信息，需要满足以下要求
//        如果没有学生信息，提示：当前无学生信息，请添加后再查询
//        如果有学生信息，需要按照以下格式输出。
    public static void queryStudent(ArrayList<Student> list){
        if(list.size() == 0){
            System.out.println("当前无学生信息，请添加后再查询");
        }else{
            System.out.println("id\t\t姓名\t\t年龄\t\t家庭住址");
            for (int i = 0; i < list.size(); i++) {
                Student s = list.get(i);
                System.out.println(s.getId() + "\t\t" + s.getName() + "\t\t" + s.getAge() + "\t\t" + s.getAddress());
            }
        }
    }

    //判断id在集合中是否存在
    public static boolean contains(ArrayList<Student> list, int id) {
        //循环遍历集合得到里面的每一个学生对象
        /*for (int i = 0; i < list.size(); i++) {
            //拿到学生对象后，获取id并进行判断
            Student stu = list.get(i);
            int sid = stu.getId();
            if(sid == id){
                //存在，true
                return true;
            }
        }
        // 不存在false
        return false;*/
        return getIndex(list,id) >= 0;
    }


    //通过id获取索引的方法
    public static int getIndex(ArrayList<Student> list, int id){
        //遍历集合
        for (int i = 0; i < list.size(); i++) {
            //得到每一个学生对象
            Student stu = list.get(i);
            //得到每一个学生对象的id
            int sid = stu.getId();
            //拿着集合中的学生id跟要查询的id进行比较
            if(sid == id){
                //如果一样，那么就返回索引
                return i;
            }
        }
        //当循环结束之后还没有找到，就表示不存在，返回-1.
        return -1;
    }
}
