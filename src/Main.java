public class Main {
    public static void main(String[] args) {
        // Начальные условия
        double x0 = 2.0;// начальное приближение
        double epsilon = 0.0001;// точность
        int maxIterations = 100;// максимальное число итераций

        // Вызов функции метода Ньютона
        double root = newtonMethod(x0, epsilon, maxIterations);

        // Проверка, найден ли корень
        if (!Double.isNaN(root)) {
            System.out.println("\nРезультат");
            System.out.printf("Корень уравнения: x = %.4f\n", root);
            System.out.printf("f(%.4f) = %.5f\n", root, f(root));
        }
    }
    //Метод Ньютона для решения уравнения f(x) = 0
    public static double newtonMethod(double x0, double epsilon, int maxIterations) {
        double x = x0;// текущее приближение
        int iteration = 0;// счётчик итераций

        System.out.println("Метод Ньютона для уравнения x³ - 2x - 5 = 0");
        System.out.println("Начальное приближение: x0 = " + x0);
        System.out.println("Точность: " + epsilon);

        while (iteration < maxIterations) {
            double fx = f(x);// значение функции в точке x
            double dfx = df(x);// значение производной в точке x

            // Проверка деления на ноль (производная не должна быть равна нулю)
            if (Math.abs(dfx) < 1e-10) {
                System.out.println("ОШИБКА: Производная близка к нулю. Метод не сходится.");
                return Double.NaN;   // возвращаем NaN (Not a Number)
            }

            // Формула метода Ньютона: x_{n+1} = x_n - f(x_n)/f'(x_n)
            double xNext = x - fx / dfx;

            // Проверка достижения точности
            if (Math.abs(xNext - x) < epsilon) {
                System.out.printf("\nКорень найден после %d итераций!\n", iteration + 1);
                return xNext;// возвращаем найденный корень
            }

            // Подготовка к следующей итерации
            x = xNext;
            iteration++;
        }

        // Если дошли до максимального числа итераций
        System.out.println("Достигнуто максимальное число итераций: " + maxIterations);
        return Double.NaN;// возвращаем NaN
    }

    //Функция f(x) = x³ - 2x - 5
    public static double f(double x) {
        return x * x * x - 2 * x - 5;
    }

    //Производная f'(x) = 3x² - 2
    public static double df(double x) {
        return 3 * x * x - 2;
    }
}