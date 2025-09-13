package ru.pixik.compiler.sdk.classes;

import lombok.Getter;
import lombok.experimental.UtilityClass;

@UtilityClass
public class Profile {
    @Getter
    public String username = System.getenv("username");
    @Getter
    public int uid = 1;
    @Getter
    public String expire = "2042-07-07";
    @Getter
    public String role = "Разработчик";
}