package com.itqinzhao.studentsystem;

public class Username {
    private String name;
    private String pwd;
    private String mpn;
    private String idno;

    public Username() {

    }

    public Username(String name, String pwd, String mpn, String idno) {
        this.name = name;
        this.pwd = pwd;
        this.mpn = mpn;
        this.idno = idno;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public void setMpn(String mpn) {
        this.mpn = mpn;
    }

    public void setIdno(String idno) {
        this.idno = idno;
    }

    public String getName() {
        return name;
    }

    //密码
    public String getPwd() {
        return pwd;
    }

    //手机号码
    public String getMpn() {
        return mpn;
    }

    //身份证号
    public String getIdno() {
        return idno;
    }
}

