package com.umeng.ut.a.a;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class b {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(com.umeng.ut.b.a.a.a.b(com.umeng.ut.a.c.b.a(str.getBytes()), 2), "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }
}
