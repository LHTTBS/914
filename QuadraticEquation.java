import java.util.Scanner;

public class QuadraticEquation {

    // 求根方法：把三个系数传进来，直接打印结果
    public static void solve(double a, double b, double c) {
        // 打印方程，看着直观
        System.out.println("方程：" + a + "x² + " + b + "x + " + c + " = 0");

        // 如果 a == 0，就不是二次方程，直接提示并返回
        if (a == 0) {
            System.out.println("a 为 0，不是二次方程！");
            return;
        }

        double delta = b * b - 4 * a * c;   // 计算判别式 Δ

        if (delta > 0) {                    // Δ > 0：两个不等实根
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("两个实根：x1 = " + x1 + " , x2 = " + x2);
        } else if (delta == 0) {            // Δ = 0：两个相等实根
            double x = -b / (2 * a);
            System.out.println("重根：x1 = x2 = " + x);
        } else {                            // Δ < 0：一对共轭复根
            double real = -b / (2 * a);                 // 实部
            double imag = Math.sqrt(-delta) / (2 * a);  // 虚部
            System.out.println("复根：x1 = " + real + " + " + imag + "i , x2 = " + real + " - " + imag + "i");
        }
        System.out.println();   // 空一行，好看
    }

    // 主函数：放几组现成数据，直接调用上面方法
    public static void main(String[] args) {
        System.out.println("----- 测试一元二次方程 -----");

        // 测试1：两个实根
        solve(1, -3, 2);   // x² - 3x + 2 = 0  根应为 1 和 2

        // 测试2：重根
        solve(1, -4, 4);   // x² - 4x + 4 = 0  根应为 2（重根）

        // 测试3：复根
        solve(1, 2, 5);    // x² + 2x + 5 = 0  无实根，有复根
            // Scanner sc = new Scanner(System.in);
            // System.out.print("输入 a b c：");
            // double a = sc.nextDouble();
            // double b = sc.nextDouble();
            // double c = sc.nextDouble();
            // solve(a, b, c);
            // sc.close();
    }
}