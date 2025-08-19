package com.loc;

import android.content.Context;

/* loaded from: classes41.dex */
public class ai {
    public static ai a;
    public final Context b;
    public final String c = ap.a(y.c("RYW1hcF9kZXZpY2VfYWRpdQ"));

    public ai(Context context) {
        this.b = context.getApplicationContext();
    }

    public static ai a(Context context) {
        if (a == null) {
            synchronized (ai.class) {
                if (a == null) {
                    a = new ai(context);
                }
            }
        }
        return a;
    }

    public final synchronized void a() {
        try {
            if (p.c() == null) {
                p.a(am.a());
            }
        } catch (Throwable unused) {
        }
    }

    public final void a(String str) {
        aj.a(this.b).a(this.c);
        aj.a(this.b).b(str);
    }
}
