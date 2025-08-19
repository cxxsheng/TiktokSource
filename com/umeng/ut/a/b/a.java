package com.umeng.ut.a.b;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class a {
    public long b;
    public byte[] d;
    public long e;
    public int a = -1;
    public String c = "";

    public static boolean a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (str2.equals(com.umeng.ut.b.a.a.a.a(com.umeng.ut.a.c.a.a(str).getBytes(), 2))) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
