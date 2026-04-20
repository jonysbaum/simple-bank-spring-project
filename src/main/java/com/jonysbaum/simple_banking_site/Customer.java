package com.jonysbaum.simple_banking_site;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Customer {
    private @Id @GeneratedValue int id;
    private String name;
    private String username;
    private String password;
    private int accountId;
    private boolean authenticated;


    public Customer(int id, String name, String username, String password, int accountId, boolean authenticated) {
        setId(id);
        setName(name);
        setUsername(username);
        setPassword(password);
        setAccountId(accountId);
        setAuthenticated(false);
    }

    public Customer(int id, String name, String username, String password, int accountId) {
        setId(id);
        setName(name);
        setUsername(username);
        setPassword(password);
        setAccountId(accountId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(this.id, customer.id) && Objects.equals(this.name, customer.name) && Objects.equals(this.username, customer.username) && Objects.equals(this.password, customer.password) && Objects.equals(this.accountId, customer.accountId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.name, this.username, this.password, this.accountId);
    }

    @Override
    public String toString() {
        return "Customer{" + "id=" + this.id + ", name=" + this.name + ", username=" + this.username + ", password=";
    }

}
