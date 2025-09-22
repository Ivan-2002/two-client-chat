module com.ivan.chat.twoclientchat {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.ivan.chat.twoclientchat to javafx.fxml;
    exports com.ivan.chat.twoclientchat;
}