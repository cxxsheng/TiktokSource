package com.ta.a.b;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class a {
    public int a = -1;

    /* renamed from: a, reason: collision with other field name */
    public String f82a = "";
    public long b;
    public byte[] data;
    public long timestamp;

    public static boolean a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                com.ta.a.c.g.b("", "result", str, "signature", str2);
                if (str2.equals(com.ta.utdid2.a.a.a.encodeToString(com.ta.a.c.c.d(str).getBytes(), 2))) {
                    com.ta.a.c.g.m1044a("", "signature is ok");
                    return true;
                }
                com.ta.a.c.g.m1044a("", "signature is error");
                return false;
            }
        } catch (Exception e) {
            com.ta.a.c.g.m1044a("", e);
        }
        return false;
    }
}
