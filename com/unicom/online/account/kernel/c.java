package com.unicom.online.account.kernel;

import com.unicom.online.account.shield.ResultListener;
import com.unicom.online.account.shield.UniAccountHelper;

/* loaded from: classes3.dex */
public final class c {
    public static String a = "";
    public static UniAccountHelper.Language b = UniAccountHelper.Language.SIMPLECHINESE;
    public static ResultListener c = null;
    public static String d = "";
    public static String e = "";
    public static String f = "";
    public static long g = 0;
    public static long h = 0;
    public static String i = "CU";

    public static String a() {
        return i;
    }

    public static void a(long j) {
        h = j;
    }

    public static void a(String str) {
        i = str;
    }

    public static void b() {
        d = "";
        e = "";
        h = 0L;
        g = 0L;
    }

    public static void b(long j) {
        g = j;
    }

    public static void b(String str) {
        e = str;
    }

    public static void c(String str) {
        d = str;
    }

    public static void d(String str) {
        f = str;
    }
}
