import java.math.BigInteger;
import java.text.DecimalFormat;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        //BigInteger - большие целые числа
        //BigDecimal - большая точность дробных чисел
        //float f=12.9F;
        //double d = 12.9D;
        //char let = 'c';
        //int code =let;
        //sout - укороченный System.out
        //System.out.println(code);
        //int code = 1040;
        //char ch = (char) code;
        //System.out.println(ch);

        //double - двойная точность
        //double d = 100.5;
        //double t = 2.0;
        //double speed = d/t;
        //System.out.println(speed);
        //если хотя бы один из операндов double, то результат будет double

        //double d =0.3;
        //double t = 0.3;

        //double eps=0.000001;//всегда нужно сравнение с минимальным числом - пределом точности
        //if (Math.abs(d-t)<eps){
        //System.out.println("Почти равны");
        //}
        //double speed = d+t;
        //System.out.println(speed==0.3);

        //double d = 1.0 / 0.0;
        //double d = Math.sqrt(-1);
        //System.out.println(d);

        //округление
        //double d=10.0/3.0;
        //System.out.println(Math.round(d));//округление до целого

        //double d=3.14827943818238723;
        //System.out.println(Math.round(d*100.0)/100.0);//округление до долей

        //DecimalFormat df = new DecimalFormat("0.00");//спец класс до 2 знаков
        //System.out.println(String.format("%.2f", d));

        //округление - не форматирование


        //Приведение типов
        //int a = 5;
        //double d = a;

        //char let='c';
        //int code = let;
        //System.out.println(code);//99

        /*int code = 66;
        char let = (char) code;
        System.out.println(let);//B*/

        //double score = 8.75;
        //int round = (int) score;
        //System.out.println(round);

        //char let='A';
        //int code = 2;
        //char next=(char)(let+code);
        //System.out.println(next);

        //Double.isInfinite() - спец метод
        //Double.isNan() - спец метод
        //сравнение через == не работает


        //МАССИВЫ - спец объект, в котором можно хранить данные
        //int[] array = new int[100];
        //double[] arraty = new double[100];

        //int[] array = new int[10];
        //array[2] = 4;
        //array[7] = 9;
        //array[9] = array[2] + array[5];

        /*int[]array;
        if(a<10){
            array=new int[10];
        } else {
            array=new int[20];
        }
        array.length;//длина массива*/

        /*int [] array = new int[10];
        for (int i=0;i<array.length;i++){
            System.out.println(array[i]);
        }*/

        //массив статичен в java

        //int []array=new int[10];
        //String[]arraystr=new String[10];
        //for (int i=0; i<10; i++){
        //    arraystr[i]=console.nexttLine();
        //}
        //int []numbers = new int[10];

        //User[]users = new User[10];
        //не для каждого типа есть дефолтные значения, есть null - пустая ссылка или отсутствие ссылки

        /*String name;
        name = "vova";
        name = null;
        System.out.println(Arrays.toString(arraystr));

        for (String item:arraystr){ //спец цикл foreach для циклов
            System.out.println(item);
        }*/

        /*int[] month = {31, 28};

        //через foreach нельзя изменять элементы массива, тк в нем копия значений, а не ссылка

        //двумерный массив

        int[][] matrix = new int[3][4];
        //int[][] num = {
        //{1, 2, 3},
        //{4, 5, 6},
        //{7, 8, 9}
        //};
        int value = 1;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 4; col++) {
                matrix[row][col] = value;
                value++;
            }
        }
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 4; col++) {
                System.out.printf("%3d", matrix[row][col]);
            }
            System.out.println();
        }
    }

    //Зубчатый массив
    int[][] matrix =
            {
                    {1, 2},
                    {3, 4, 5, 6},
                    {7, 8, 9}
            };*/


        //Класс - коробка с интрументами, содержит переменные и функции

        //MathUtils.circleArea(3.14);

        helloPrint("Nanik", 65);
    }
    static void helloPrint (String name, int age) {
        System.out.println(name + age);
    }

    int sum (int a, int b){
        return a+b;
    }

    //все пути должны возвращать значение, на все варианты должен быть return
    // исключение return как прерывание

    //важно различать передачу по ссылке для ссылочных типов и по значению для примитивных типов


    //SWITCH

    switch(){
        case 1:
            //
            break;
        case 2:
            //
            break;
        case 3:
            //
            break;
        default:
            //
            break;
    }


}
