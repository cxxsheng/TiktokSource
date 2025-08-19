package com.xiaomi.push;

import android.content.Context;

/* loaded from: classes3.dex */
public class al {
    public static int a;

    public static ah a(Context context) {
        if (j.m1702a()) {
            a = 1;
            return new ak(context);
        }
        if (ag.a(context)) {
            a = 2;
            return new ag(context);
        }
        if (an.a(context)) {
            a = 4;
            return new an(context);
        }
        if (ap.a(context)) {
            a = 5;
            return new ap(context);
        }
        if (aj.a(context)) {
            a = 3;
            return new ai(context);
        }
        a = 0;
        return new ao();
    }
}
