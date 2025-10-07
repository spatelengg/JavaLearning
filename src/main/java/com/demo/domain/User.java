package com.demo.domain;

import jakarta.persistence.*;
 

@Entity
@Table(name = "Users")
@AttributeOverride(name = "id", column = @Column(name = "UserID"))
public class User extends BaseEntity<Integer> {
    
    @Column(name = "UserName", nullable = false, length = 20)
    private String userName;

    @Column(name = "EmailAddress", nullable = false, length = 150)
    private String emailAddress;

    @Column(name = "Password", length = 100)
    private String password;

    @Column(name = "PasswordSalt", length = 100)
    private String passwordSalt;

    @Column(name = "AdminFlag")
    private Byte adminFlag; // tinyint → Byte

    @Column(name = "Isactive")
    private Boolean isActive; // bit → Boolean

    @Column(name = "TwoFactorAuthentication")
    private Boolean twoFactorAuthentication;

    @Column(name = "PasswordResetRequired")
    private Boolean passwordResetRequired;
     

    public String getUserName() {
        return userName;
    }   
    public String getEmailAddress() {
        return emailAddress;
    }
    public String getPassword() {
        return password;
    }
    public String getPasswordSalt() {
        return passwordSalt;
    }
    public Byte getAdminFlag() {
        return adminFlag;
    }
    public Boolean getIsActive() {
        return isActive;
    }
    public Boolean getTwoFactorAuthentication() {
        return twoFactorAuthentication;
    }
    public Boolean getPasswordResetRequired() {
        return passwordResetRequired;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public void setPasswordSalt(String passwordSalt) {
        this.passwordSalt = passwordSalt;
    }
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    public void setTwoFactorAuthentication(Boolean twoFactorAuthentication) {
        this.twoFactorAuthentication = twoFactorAuthentication;
    }
    public void setPasswordResetRequired(Boolean passwordResetRequired) {
        this.passwordResetRequired = passwordResetRequired;
    }
    public void setAdminFlag(Byte adminFlag) {
        this.adminFlag = adminFlag;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }
      

    
}
