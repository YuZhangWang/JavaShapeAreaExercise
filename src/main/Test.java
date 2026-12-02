/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package main;

public class Test
{
    public static void main(String[] args)
    {
        // 测试圆
        Circle CircleValue = new Circle(3);
        CircleValue.Zhouchang();
        CircleValue.Area();
        // 测试矩形
        Rect RectValue = new Rect(10, 5);
        RectValue.Zhouchang();
        RectValue.Area();
        RectValue.Cha();
        // 测试正方形
        Squ SquValue = new Squ(5);
        SquValue.Zhouchang();
        SquValue.Area();
        SquValue.Cha();
    }
}
