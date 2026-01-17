package org.example;
import java.util.*;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {

    public static ListNode ReverseList(ListNode head){
        ListNode headNew = null, p1 = head, p2 = head;
        if(head == null){
            return null;
        }
        for(; p2.next != null; p2 = p2.next);
        headNew = p2;
        for(; p2 != head; p2 = p1){
            for(p1 = head; p1.next != p2; p1 = p1.next);
            p1.next = p2.next;
            p2.next = p1;
        }
        return headNew;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(3);
        head.next = null;
        node1.next = null;
        node2.next = null;
        head = ReverseList(null);
        for(ListNode node = head; node != null; node = node.next){
            System.out.println(node.val);
        }
    }
}