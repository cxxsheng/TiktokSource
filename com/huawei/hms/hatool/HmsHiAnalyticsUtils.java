package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public class HmsHiAnalyticsUtils {
    public static void enableLog() {
        n1.a();
    }

    public static void onReport() {
        l1.c();
    }

    public static boolean getInitFlag() {
        return l1.b();
    }

    public static void onEvent(Context context, String str, String str2) {
        l1.a(context, str, str2);
    }

    public static void onEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        l1.a(i, str, linkedHashMap);
    }

    public static void init(Context context, boolean z, boolean z2, boolean z3, String str, String str2) {
        m1 m1Var = new m1(context);
        m1Var.a(z);
        m1Var.c(z2);
        m1Var.b(z3);
        m1Var.a(0, str);
        m1Var.a(1, str);
        m1Var.a(str2);
        m1Var.a();
    }
}
