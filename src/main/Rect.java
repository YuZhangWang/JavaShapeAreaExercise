/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package main;

public class Rect extends Shape
{
    double Chang;
    double Kuan;

    // 构造方法
    Rect(double Chang, double Kuan)
    {
        this.Chang = Chang;
        this.Kuan = Kuan;
    }

    // 计算矩形周长
    @Override public void Zhouchang()
    {
        System.out.println("矩形的周长为:" + (2 * Chang + 2 * Kuan));
    }

    // 计算矩形面积
    @Override public void Area()
    {
        System.out.println("矩形的面积为:" + (Chang * Kuan));
    }

    // 判断矩形长宽哪个长
    public void Cha()
    {
        if (Chang > Kuan)
            System.out.println("长比宽大");
        if (Chang < Kuan)
            System.out.println("宽比长大");
    }
}
