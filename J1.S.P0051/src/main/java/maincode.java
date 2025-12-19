

import java.util.Scanner;

public class maincode {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String [] menu = {
                "1. Normal Calculator",
                "2. BMI Calculator",
                "3. Exit",
                "=======HÃY CHỌN 1 TRONG CÁC YÊU CẦU TRÊN======="
        };
        int choice;
        do{


            for(String s : menu){
                System.out.println(s);
            }
            choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1:{
                    double a,c;
                    Operator b;
                    do{
                        System.out.println("nhập số: ");
                        String tempa = scanner.nextLine();
                        Double check = checkin(tempa);
                        if(check == null){
                            continue;
                        }
                        a = check;
                        break;
                    }while(true);
                    do{
                        System.out.println("hãy nhập toán tử: ");
                        String tempo = scanner.nextLine();
                        Operator check = checkOperator(tempo);
                        if(check == null){
                            continue;
                        }
                        b = check;
                        break;
                    }while(true);
                    do{
                        System.out.println("nhập số: ");
                        String tempb = scanner.nextLine();
                        c = checkin(tempb);
                        if(checkin(tempb) == null){
                            continue;
                        }
                        if(c == 0 && b == Operator.BẰNG) {
                            throw new ArithmeticException("không thể chia cho 0");
                        }
                        break;
                    }while(true);
                    double result = normalcalculator(a,b,c);
                    System.out.println("memory: "+result);
                    do{
                        do{
                            System.out.println("hãy nhập toán tử hoặc kết thúc phép toán(=): ");
                            String tempo = scanner.nextLine();
                            b = checkOperator(tempo);
                            if(checkOperator(tempo) == null){
                                continue;
                            }
                            break;
                        }while(true);
                        if(b == Operator.CHIA){
                            System.out.println("result: " +result);
                            break;
                        }
                        do{
                            System.out.println("nhập số: ");
                            String tempb = scanner.nextLine();
                            c = checkin(tempb);
                            if(checkin(tempb) == null){
                                continue;
                            }
                            if(c == 0 && b == Operator.CHIA) {
                                throw new ArithmeticException("không thể chia cho 0");
                            }
                            break;
                        }while(true);
                        result = normalcalculator(result, b,c);
                        System.out.println("memory: "+result);
                    }while(true);

                }break;
                case 2:{ // ngắn gọn hơn case 1 sài while thay vì do while
                    double weight, height;
                    while(true){
                        System.out.println("hãy nhập cân nặng(kg): ");
                        String tempw = scanner.nextLine();
                        Double check = checkin(tempw);
                        if(check == null){
                            continue;
                        }
                        weight = check;
                        break;
                    }
                    while(true){
                        System.out.println("nhập chiều cao(cm): ");
                        String temph = scanner.nextLine();
                        Double check = checkin(temph);
                        if(check == null){
                            continue;
                        }
                        height = check;
                        height = height/100;
                        break;
                    }
                    BMI result = CalculatorBMI(weight,height);
                    System.out.println(result);

                }break;
                case 3:
                {
                    System.exit(0);
                }break;
                default:{
                    System.out.println("nhập sai yêu cầu nhâpj lai: ");
                }
            }


        }while(true);

    }
    enum BMI{
        Understandard,
        Standard,
        Overweight,
        Fatshouldloseweight,
        Veryfat;
    }
    enum Operator{
        CỘNG,
        TRỪ,
        NHÂN,
        CHIA,
        LUYTHUA,
        BẰNG;
    }
    public static Operator checkOperator(String operator){
        switch(operator){
            case "+":{
                return Operator.CỘNG;
            }
            case "-":{
                return Operator.TRỪ;
            }
            case "*":{
                return Operator.NHÂN;
            }
            case "/":{
                return Operator.CHIA;
            }
            case "^":{
                return Operator.LUYTHUA;
            }
            case "=":{
                return Operator.BẰNG;
            }
            default: System.out.println("hãy nhập(+,-,*,/,^): ");return null;
        }

    }
    public static Double checkin(String inputvalue){
        try{
            if(inputvalue == null || inputvalue.isEmpty()) {
                throw new NullPointerException("lỗi nhập");
            }
            return Double.parseDouble(inputvalue);
        }catch(NumberFormatException e){
            System.out.println(e.getMessage());
            return null;
        }
    }
    public static double normalcalculator(double a, Operator operator, double b){
        switch(operator){
            case CỘNG:{
                return a+b;
            }
            case TRỪ:{
                return a-b;
            }
            case NHÂN:{
                return a*b;
            }
            case CHIA:{
                return a/b;
            }
            case LUYTHUA:{
                return Math.pow(a,b);
            }
        }
        return 0;
    }
    public static BMI CalculatorBMI(double weight, double height){
        double result = weight /(height * height);
        if(result < 19){
            return BMI.Understandard;
        }
        else if(result <25 && result >= 19){
            return BMI.Standard;
        }
        else if(result < 30 && result >= 25){
            return BMI.Overweight;
        }
        else if(result <= 40 && result >= 30){
            return BMI.Fatshouldloseweight;
        }
        return BMI.Veryfat;
    }
}
