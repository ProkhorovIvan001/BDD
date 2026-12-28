package ru.netology.data;

import com.github.javafaker.Faker;
import lombok.Value;

import java.util.Locale;

public class DataGenerator {
    private DataGenerator() {
    }

    @Value
    public static class UserInfo {
        String login;
        String password;
    }

    public static class Registration {
        private Registration() {
        }

        public static UserInfo generateUser() {
            Faker faker = new Faker(new Locale("ru"));
            return new UserInfo(faker.name().username(), faker.internet().password());
        }
        public static String getSecondCardNumber() {
            return "5559 0000 0000 0002";
        }
    }
}