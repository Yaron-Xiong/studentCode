package com.yaronxiong.algorithms.leetcode.l3000;

/**
 * 3360. 移除石头游戏
 * 简单
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * Alice 和 Bob 在玩一个游戏，他们俩轮流从一堆石头中移除石头，Alice 先进行操作。
 * <p>
 * Alice 在第一次操作中移除 恰好 10 个石头。
 * 接下来的每次操作中，每位玩家移除的石头数 恰好 为另一位玩家上一次操作的石头数减 1 。
 * 第一位没法进行操作的玩家输掉这个游戏。
 * <p>
 * 给你一个正整数 n 表示一开始石头的数目，如果 Alice 赢下这个游戏，请你返回 true ，否则返回 false 。
 * <p>
 * 示例 1：
 * <p>
 * 输入：n = 12
 * <p>
 * 输出：true
 * <p>
 * 解释：
 * <p>
 * Alice 第一次操作中移除 10 个石头，剩下 2 个石头给 Bob 。
 * Bob 无法移除 9 个石头，所以 Alice 赢下游戏。
 * 示例 2：
 * <p>
 * 输入：n = 1
 * <p>
 * 输出：false
 * <p>
 * 解释：
 * <p>
 * Alice 无法移除 10 个石头，所以 Alice 输掉游戏。
 * <p>
 * 提示：
 * <p>
 * 1 <= n <= 50
 * <p>
 * 来源：力扣（LeetCode）
 * 链接：<a href="https://leetcode.cn/problems/stone-removal-game/description/?envType=daily-question&envId=2026-11-26">...</a>
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class L3360_CanAliceWin {
    public static void main(String[] args) {
        L3360_CanAliceWin l3360CanAliceWin = new L3360_CanAliceWin();
        System.out.println(l3360CanAliceWin.canAliceWin(11));
    }

    public boolean canAliceWin(int n) {
        //10 9 8 7 6 5 4 3 2 1 = 55
        //10 19 27 34 40
        int[] preSum = new int[10];
        preSum[0] = 10;
        for (int i = 1, v = 9; i < preSum.length; i++, v--) {
            preSum[i] = preSum[i - 1] + v;
        }
        for (int i = 0; i < preSum.length; i++) {
            if (preSum[i] > n) {
                return i % 2 != 0;
            }
        }
        return false;
    }

    private boolean canDo(int n, int m, int index) {
        if (m > n) {
            if (index == 0) {
                return false;
            }
            return true;
        }
        return canDo(n - m, m - 1, (index + 1) % 2);
    }
}
