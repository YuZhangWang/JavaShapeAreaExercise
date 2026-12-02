/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package main;

public class Circle extends Shape
{
    static double Pi = 3.14;
    double Banjing;

    // 构造方法
    Circle(double Banjing)
    {
        this.Banjing = Banjing;
    }

    // 计算圆周长
    @Override public void Zhouchang()
    {
        System.out.println("圆的周长为:" + (2 * Banjing * Pi));
    }

    // 计算圆面积
    @Override public void Area()
    {
        System.out.println("圆的面积为:" + (Banjing * Banjing * Pi));
    }
}
