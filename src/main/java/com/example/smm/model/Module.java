package com.example.smm.model;

public class Module {
    private Integer id;
    private String code;
    private String title;

    public Module() {}
    public Module(Integer id, String code, String title) {
        this.id = id; this.code = code; this.title = title;
    }
    public Module(String code, String title) {
        this(null, code, title);
    }

    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}

    public String getCode() {return code;}
    public void setCode(String code) {this.code = code;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    @Override public String toString() {
        return "Module{id=" + id + ", code='" + code + "', title='" + title + "'}";
    }
}
