package com.xiaomi.push;

import android.content.Context;

/* loaded from: classes3.dex */
public class cs {
    public static ck a;

    /* renamed from: a, reason: collision with other field name */
    public static cl f318a;

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1326a(Context context) {
        return i.m1696b(context);
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m1327b(Context context) {
        return cj.a(context);
    }

    public static void a(String str) {
        cj.a("Push-PowerStats", str);
    }

    public static void a(Context context) {
        a("onSendMsg");
        if (!m1327b(context)) {
            return;
        }
        cv.a(context, System.currentTimeMillis(), m1326a(context));
    }

    public static void b(Context context) {
        a("onReceiveMsg");
        if (!m1327b(context)) {
            return;
        }
        cv.b(context, System.currentTimeMillis(), m1326a(context));
    }

    public static void c(Context context) {
        a("onPing");
        if (!m1327b(context)) {
            return;
        }
        cv.c(context, System.currentTimeMillis(), m1326a(context));
    }

    public static void d(Context context) {
        a("onPong");
        if (!m1327b(context)) {
            return;
        }
        cv.d(context, System.currentTimeMillis(), m1326a(context));
    }

    public static void a(Context context, ez ezVar) {
        if (m1327b(context)) {
            if (a == null) {
                a = new ck(context);
            }
            if (f318a == null) {
                f318a = new cl(context);
            }
            ck ckVar = a;
            ezVar.a(ckVar, ckVar);
            cl clVar = f318a;
            ezVar.b(clVar, clVar);
            a("startStats");
        }
    }

    public static void b(Context context, ez ezVar) {
        ck ckVar = a;
        if (ckVar != null) {
            ezVar.a(ckVar);
            a = null;
        }
        cl clVar = f318a;
        if (clVar != null) {
            ezVar.b(clVar);
            f318a = null;
        }
        a("stopStats");
    }
}
