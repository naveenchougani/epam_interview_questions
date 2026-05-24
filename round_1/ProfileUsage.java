application.properties 
spring.application.name=ProfilesDemo
username=username
password=password

=========================================
application-dev.properties 
username=devusername
password=devpassword

=========================================
application-qa.properties 
username=qausername
password=qapassword

===============================================

@Component
public class DBConnection{
  
    @Value("${username}")
    private String username;
  
    @Value("${password}")
    private String password;
    
    @PostConstruct
    public void init()"{
    System.out.println(username+" - "+password);
    }
    // op: username - password 
    //  (picked up from application.properites file)
}

// Now if spring.profiles.active=dev is added in the spring.properties file...
// Now the above output woudl becom devusername and devpassword

@Component
@Profile("dev")
public class DB2Connection{
  
    @Value("${username}")
    private String username;
  
    @Value("${password}")
    private String password;
    
    @PostConstruct
    public void init()"{
    System.out.println(username+" - "+password);
    }
    // op: devusername - devpassword 
    //  (picked up from application-dev.properties file as profiles is active)
}

// if spring.profiles.active=qa
// then DBconnection will pickup the values as it always looks into parent properties file

// But the DB2Connnection Bean will not be created as it is created only if profile is of "dev"
// if it is of Profile("qa")
// Then the bean could have created

// If you do not specify any profile.. springboot sets is profile as "default" active
// Means the default application.properties file is what  having "default" profile

// So if no such profile is created then the above Classes are ignored and wont be created.
