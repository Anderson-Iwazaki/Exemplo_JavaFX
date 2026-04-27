module br.edu.ifpr.exemplo_ifpr {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;


    opens br.edu.ifpr.exemplo_ifpr.controller to javafx.fxml;
    opens br.edu.ifpr.exemplo_ifpr.model to jakarta.persistence, org.hibernate.orm.core, javafx.base;

    exports br.edu.ifpr.exemplo_ifpr;
    exports br.edu.ifpr.exemplo_ifpr.controller;
}