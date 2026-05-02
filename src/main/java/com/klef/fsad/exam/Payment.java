package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;
@Entity
public class Payment {
	@Id
	int id;
	String name;
	String date;
	String status;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Payment [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
	}
}
