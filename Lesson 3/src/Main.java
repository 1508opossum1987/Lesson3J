import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //1. Палиндром
        //Пользователь вводит строку. Проверить, читается ли она одинаково слева направо и справа налево.

        /*Scanner console = new Scanner(System.in);

        System.out.println("Введите строку");
        String phrase = console.nextLine();

        String cleanedPhrase = phrase.replaceAll("[\\s\\p{Punct}]", "").toLowerCase();

        boolean isPalindrome = true;

        for (int i = 0; i < cleanedPhrase.length() / 2; i++) {
            if (cleanedPhrase.charAt(i) != cleanedPhrase.charAt(cleanedPhrase.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("Палиндром");
        } else {
            System.out.println("Не палиндром");
        }

        console.close();*/

        //2. Самое длинное слово
        //Пользователь вводит предложение. Найти самое длинное слово.

        /*Scanner console = new Scanner(System.in);

        System.out.println("Введите строку");
        String phrase = console.nextLine();
        System.out.println();
        String cleanedPhrase = phrase.replaceAll("\\p{Punct}", "");

        String[] words = cleanedPhrase.split(" ");

        String longestWord = words[0];

        for (int i = 0; i < words.length - 1; i++) {
            if (words[i+1].length() > longestWord.length()) {
                longestWord = words[i+1];
            }
        }

        System.out.println("Самое длинное слово: " + longestWord);
        System.out.println("Длина: " + longestWord.length());

        console.close();*/

        //3. Второй максимум массива
        //Создай массив из 15 случайных чисел от 1 до 100. Найди второе по величине число без сортировки.

        /*Random rand = new Random();

        int size = 15;
        int[] array = new int[size];

        for (int i = 0; i < 15; i++) {
            array[i] = rand.nextInt(100) + 1;
            System.out.print(array[i] + " ");
        }

        System.out.println();

        int max = array[0];
        int secondMax = 0;

        for (int i = 1; i< array.length; i++){
            if (array[i]>max){
                secondMax=max;
                max=array[i];
            }else if (array[i] > secondMax && array[i] != max) {
                secondMax = array[i];
            }
        }

        System.out.println("Максимум: " + max);
        System.out.println("Второй максимум: " + secondMax);*/

        //4. Подсчёт букв
        //Ввести строку.
        //Посчитать:
        //количество букв
        //количество цифр
        //количество пробелов

        /*Scanner console = new Scanner(System.in);

        System.out.println("Введите строку ");
        String phrase = console.nextLine();

        char[] symbols = phrase.toCharArray();

        int countOfletters = 0;
        int countOfNumbers = 0;
        int countOfSpaces = 0;

        for (int i = 0; i < symbols.length; i++) {
            if ((symbols[i] >= 'a' && symbols[i] <= 'z') || (symbols[i] >= 'A' && symbols[i] <= 'Z')
                    || (symbols[i] >= 'а' && symbols[i] <= 'я') || (symbols[i] >= 'А' && symbols[i] <= 'Я')) {
                countOfletters++;
            }
            if (symbols[i] >= '0' && symbols[i] <= '9') {
                countOfNumbers++;
            }
            if (symbols[i] == ' ') {
                countOfSpaces++;
            }
        }

        System.out.println("Букв: " + countOfletters);
        System.out.println("Цифр: " + countOfNumbers);
        System.out.println("Пробелов: " + countOfSpaces);*/


        //5. Калькулятор через switch
        //
        //Ввести:
        //+
        //5
        //8
        //Поддержать операции:
        //
        //+
        //-
        //*
        //
        //%
        /*Scanner console = new Scanner(System.in);

        while (true) {
            System.out.println("Введите символ операции: ");
            char symbol = console.next().charAt(0);
            System.out.println("Введите первое число: ");
            int a = console.nextInt();
            System.out.println("Введите второе число: ");
            int b = console.nextInt();
            Calc(symbol, a, b);
        }*/

        //6. Таблица умножения
        //
        //Напечатать таблицу умножения от 1 до 10

        /*for (int i=1; i<=10; i++){
            for (int j=1; j<=10; j++){
                System.out.print(i*j+"\t");
            }
            System.out.println();
        }*/

        //7. Удаление дубликатов
        //
        //Есть массив:
        //int[] arr = {1, 2, 3, 2, 4, 1, 5};
        //Вывести только уникальные элементы.
        /*Random rand = new Random();

        int size = rand.nextInt(20-10+1)+10;
        int[] arr = new int [size];

        System.out.println("Первоначальный массив: ");

        for (int i = 0; i< arr.length; i++){
            arr[i] = rand.nextInt(100-1+1)+1;
            System.out.print(arr[i]+" ");
        }

        System.out.println();

        int[] arrW = new int [size];
        int uniqueCount = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;

            for (int j = 0; j < uniqueCount; j++) {
                if (arr[i] == arrW[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                arrW[uniqueCount] = arr[i];
                uniqueCount++;
            }
        }

        int[] result = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            result[i] = arrW[i];
        }

        System.out.println("Массив без дубликатов: ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }*/

        //8. Шифровка
        //Ввести строку и число сдвига.
        // Для каждой буквы сделать сдвиг вправо.

        /*Scanner console = new Scanner(System.in);
        System.out.println("Введите строку: ");

        String stroka = console.nextLine();
        System.out.println("Введите ключ сдвига: ");

        int key = console.nextInt();

        System.out.println("Ваша строка: "+stroka);

        String encrypted = "";

        for (int i = 0; i < stroka.length(); i++) {
            char ch = stroka.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                char newChar = (char) ((ch - 'A' + key) % 26 + 'A');
                encrypted += newChar;
            } else if (ch >= 'a' && ch <= 'z') {
                char newChar = (char) ((ch - 'a' + key) % 26 + 'a');
                encrypted += newChar;
            } else if (ch >= 'А' && ch <= 'Я') {
                char newChar = (char) ((ch - 'А' + key) % 32 + 'А');
                encrypted += newChar;
            } else if (ch >= 'а' && ch <= 'я') {
                char newChar = (char) ((ch - 'а' + key) % 32 + 'а');
                encrypted += newChar;
            }
            else if (ch == 'Ё') {
                encrypted += 'Ё';
            } else if (ch == 'ё') {
                encrypted += 'ё';
            }
            else {
                encrypted += ch;
            }
        }

        System.out.println("Зашифрованная строка: " + encrypted);
        console.close();*/

        //9. Частота символов
        //Ввести строку.
        //Для каждого символа вывести количество его появлений.

        /*Scanner console = new Scanner(System.in);
        System.out.println("Введите строку: ");

        String stroka = console.nextLine();

        boolean[] counted = new boolean[stroka.length()];

        System.out.println("Частота символов: ");

        for (int i = 0; i < stroka.length(); i++) {
            if (counted[i]) {
                continue;
            }

            char currentChar = stroka.charAt(i);
            int count = 0;

            for (int j = 0; j < stroka.length(); j++) {
                if (stroka.charAt(j) == currentChar) {
                    count++;
                    counted[j] = true;
                }
            }

            if (currentChar == ' ') {
                System.out.println("' ' (пробел): " + count);
            } else {
                System.out.println("'" + currentChar + "': " + count);
            }
        }*/

        //10. Игра "Угадай число"
        //
        //Компьютер загадывает число от 1 до 100.
        //Игрок вводит варианты.
        //После каждой попытки:
        //Больше
        //Меньше
        //Пока не угадает.

        /*Random rand = new Random();
        int answer = rand.nextInt(100-1+1)+1;
        System.out.println("Я загадал число от 1 до 100, попробуй угадать! ");

        boolean flag = true;
        Scanner console = new Scanner(System.in);
        int count=0;

        while (flag){
            count++;
            System.out.println("Введите число: ");
            int number = console.nextInt();
            if (number==answer) {
                System.out.println("Верно! Число попыток: "+count);
                flag=false;
            }
            else if (number>answer){
                System.out.println("Больше");
            }
            else {
                System.out.println("Меньше");
            }
        }*/

        //11. Проверка скобок
        //
        //Ввести строку
        //Проверить правильность круглых скобок.

        /*Scanner console = new Scanner(System.in);

        System.out.println("Введите строку: ");
        String stroka = console.nextLine();

        int balance = 0;
        boolean isValid = true;

        for (int i = 0; i < stroka.length(); i++) {
            char ch = stroka.charAt(i);

            if (ch == '(') {
                balance++;
            } else if (ch == ')') {
                balance--;
            }
        }

        if (balance != 0) {
            isValid = false;
        }

        if (isValid) {
            System.out.println("Правильно");
        } else {
            System.out.println("Неправильно");
        }*/

        //12. Сортировка пузырьком
        //
        //Создать массив из 20 случайных чисел.
        //Отсортировать его пузырьком.
        //Вывести массив до и после сортировки.
        /*Random rand = new Random();

        int[] array = new int [20];

        System.out.println("Первоначальный массив: ");

        for (int i = 0; i< array.length; i++){
            array[i] = rand.nextInt(100-1+1)+1;
            System.out.print(array[i]+" ");
        }

        System.out.println();

        System.out.println("Отсортированный массив: ");

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();*/

        //13. Статистика оценок
        //Создать enum: GRADE со значениями: EXCELLENT GOOD SATISFACTORY BAD
        //Метод должен принимать оценку и через switch возвращать текст:
        //Отлично
        //Хорошо
        //Удовлетворительно
        //Плохо
        /*gradeText(GRADE.GOOD);
        gradeText(GRADE.SATISFACTORY);*/

        //14. Сжатие строки
        //
        //Ввести строку
        //Преобразовать: aaabbcccc в a3b2c4

        /*Scanner console = new Scanner(System.in);

        System.out.println("Введите строку: ");
        String stroka = console.nextLine();

        String compressed = "";
        int count = 1;

        for (int i = 0; i < stroka.length() - 1; i++) {
            if (stroka.charAt(i) == stroka.charAt(i + 1)) {
                count++;
            } else {
                compressed += stroka.charAt(i);
                if (count > 1) {
                    compressed += count;
                }
                count = 1;
            }
        }

        compressed += stroka.charAt(stroka.length() - 1);
        if (count > 1) {
            compressed += count;
        }

        System.out.println("Сжатая строка: " + compressed);*/

        //15. Мини-анализ текста
        //
        //Ввести абзац текста.
        //Определить:
        //количество слов
        //количество предложений
        //среднюю длину слова
        //самое длинное слово

        Scanner console = new Scanner(System.in);

        System.out.println("Введите текст: ");
        String text = console.nextLine();

        int words=0;
        int sentences=0;
        double length=0.0;
        String longestWord="";

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '.' || c == '?' || c == '!') {
                sentences++;
            }
        }

        String currentWord = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                currentWord += c;
            } else {
                if (!currentWord.isEmpty()) {
                    words++;
                    length += currentWord.length();

                    if (currentWord.length() > longestWord.length()) {
                        longestWord = currentWord;
                    }
                    currentWord = "";
                }
            }
        }

        if (!currentWord.isEmpty()) {
            words++;
            length += currentWord.length();
            if (currentWord.length() > longestWord.length()) {
                longestWord = currentWord;
            }
        }

        double averageLength = words > 0 ? length / words : 0.0;

        System.out.println("Количество слов: " + words);
        System.out.println("Количество предложений: " + sentences);
        System.out.println("Средняя длина слова: " + averageLength);
        System.out.println("Самое длинное слово: " + longestWord);

    }


    public static void Calc(char c, int a, int b) {
        switch (c) {
            case '+':
                System.out.println(a + " + " + b + " = " + (a + b));
                break;
            case '-':
                System.out.println(a + " - " + b + " = " + (a - b));
                break;
            case '*':
                System.out.println(a + " * " + b + " = " + (a * b));
                break;
            case '/':
                if (b == 0) {
                    System.out.println("На ноль делить нельзя!");
                    break;
                } else {
                    System.out.println(a + " / " + b + " = " + (float) (a / b));
                    break;
                }
            case '%':
                System.out.println(a + " % " + b + " = " + (a % b));
                break;
            default:
                System.out.println("Неизвестный символ!");
                break;
        }
    }

    /*enum GRADE {
        EXCELLENT,
        GOOD,
        SATISFACTORY,
        BAD
    }*/

    /*public static void gradeText(GRADE grade) {
        switch (grade) {
            case EXCELLENT:
                System.out.println("Отлично");
                break;
            case GOOD:
                System.out.println("Хорошо");
                break;
            case SATISFACTORY:
                System.out.println("Удовлетворительно");
                break;
            case BAD:
                System.out.println("Плохо");
                break;
            default:
                System.out.println("Неизвестная оценка");
        }
    }*/
}








