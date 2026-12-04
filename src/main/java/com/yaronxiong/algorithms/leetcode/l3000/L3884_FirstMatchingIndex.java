package com.yaronxiong.algorithms.leetcode.l3000;

/**
 * 3884. 双端字符匹配
 * 简单
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个长度为 n 的字符串 s，其中只包含小写英文字母。
 * <p>
 * 返回最小的下标 i，使得 s[i] == s[n - i - 1]。
 * <p>
 * 如果不存在这样的下标，返回 -1。
 * <p>
 * 示例 1：
 * <p>
 * 输入： s = "abcacbd"
 * <p>
 * 输出： 1
 * <p>
 * 解释：
 * <p>
 * 在下标 i = 1 处，s[1] 和 s[5] 的值均为 'b'。
 * <p>
 * 没有更小的下标满足条件，因此答案是 1。
 * <p>
 * 示例 2：
 * <p>
 * 输入： s = "abc"
 * <p>
 * 输出： 1
 * <p>
 * 解释：
 * <p>
 * ​​​​​​​在下标 i = 1 处，左右对应位置重合，因此字符均为 'b'。
 * <p>
 * 没有更小的下标满足条件，因此答案是 1。
 * <p>
 * 示例 3：
 * <p>
 * 输入： s = "abcdab"
 * <p>
 * 输出： -1
 * <p>
 * 解释：
 * <p>
 * ​​​​​​​对于每个下标 i，位置 i 和 n - i - 1 的字符均不相同。
 * <p>
 * 因此，不存在有效下标，答案是 -1。
 * <p>
 * 提示：
 * <p>
 * 1 <= n == s.length <= 100
 * s 仅包含小写英文字母。
 * <p>
 * 来源：力扣（LeetCode）
 * 链接：<a href="https://leetcode.cn/problems/first-matching-character-from-both-ends/description/?envType=daily-question&envId=2026-12-04">...</a>
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class L3884_FirstMatchingIndex {
    public int firstMatchingIndex(String s) {
        char[] charArray = s.toCharArray();
        for (int i = 0; i <= charArray.length - i - 1; i++) {
            if (charArray[i] == charArray[charArray.length - i - 1]) {
                return i;
            }
        }
        return -1;
    }
}
