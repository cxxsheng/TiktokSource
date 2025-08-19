package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* loaded from: classes3.dex */
public class y {
    public static Object a = new Object();

    /* renamed from: a, reason: collision with other field name */
    public static Map<String, Queue<String>> f1133a = new HashMap();

    public static boolean a(XMPushService xMPushService, String str, String str2) {
        synchronized (a) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(xMPushService, "push_message_ids", 0);
            Queue<String> queue = f1133a.get(str);
            Queue<String> queue2 = queue;
            if (queue == null) {
                String[] strArrSplit = sharedPreferences.getString(str, "").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                LinkedList linkedList = new LinkedList();
                for (String str3 : strArrSplit) {
                    linkedList.add(str3);
                }
                f1133a.put(str, linkedList);
                queue2 = linkedList;
            }
            if (queue2.contains(str2)) {
                return true;
            }
            queue2.add(str2);
            if (queue2.size() > 25) {
                queue2.poll();
            }
            String strA = com.xiaomi.push.ba.a(queue2, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(str, strA);
            editorEdit.commit();
            return false;
        }
    }
}
