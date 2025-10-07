package com.demo.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "Clients")
@AttributeOverride(name = "id", column = @Column(name = "ClientID"))
public class Client  extends BaseEntity<Integer> {
 
 

    @Column(name = "ClientName" , length = 200  )
    private String clientName;

    @Column(name = "EIN", length = 10 )
    private String ein;

    @Column(name = "Status" )
    private Byte status;

    
    public String getClientName() {
        return clientName;
    }   
    public String getEin() {
        return ein;
    }
    public Byte getStatus() {
        return status;
    }
}
