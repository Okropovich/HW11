public class Main {
    public static void main(String[] args) {

        // Задача 1: Формирование Ф.И.О.

        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";

        String fullName = lastName + " " + firstName + " " + middleName;

        System.out.println("Ф. И. О. сотрудника — " + fullName);

        System.out.println("----------------------------------------------------------");


        // Задача 2: Преобразование в верхний регистр

        String fullNameUpperCase = fullName.toUpperCase();

        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullNameUpperCase);

        System.out.println("----------------------------------------------------------");


        // Задача 3: Замена "ё" на "е"

        String fullNameWithYo = "Иванов Семён Семёнович";

        String fullNameNoYo = fullNameWithYo.replace("ё", "е");

        System.out.println("Данные Ф. И. О. сотрудника — " + fullNameNoYo);
    }
}