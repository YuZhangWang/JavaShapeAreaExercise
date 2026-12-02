/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package main;

public class Squ extends Rect
{
    // 构造方法
    Squ(double Bianchang)
    {
        super(Bianchang, Bianchang);
    }

    // 输出正方形长等于宽
    @Override public void Cha()
    {
        System.out.println("长等于宽");
    }
}
