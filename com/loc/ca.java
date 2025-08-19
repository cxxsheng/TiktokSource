package com.loc;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes41.dex */
public class ca {
    public static int a = 1000;
    public static boolean b = false;
    public static int c = 20;
    public static int d = 0;
    public static WeakReference<bx> e = null;
    public static int f = 10;

    public static class a extends cu {
        public CallbackRunnable _d_p;
        public int a;
        public Context b;
        public bz c;

        public a(Context context, int i) {
            this.b = context;
            this.a = i;
        }

        public a(Context context, bz bzVar) {
            this(context, 1);
            this.c = bzVar;
        }

        @Override // com.loc.cu
        public final void a() {
            int i = this.a;
            if (i == 1) {
                try {
                    synchronized (ca.class) {
                        String string = Long.toString(System.currentTimeMillis());
                        bx bxVarA = cd.a(ca.e);
                        cd.a(this.b, bxVarA, au.i, ca.a, 2097152, "6");
                        if (bxVarA.e == null) {
                            bxVarA.e = new bh(new bj(new bk(new bj())));
                        }
                        by.a(string, this.c.a(), bxVarA);
                    }
                    return;
                } catch (Throwable th) {
                    aw.b(th, "ofm", "aple");
                    return;
                }
            }
            if (i == 2) {
                try {
                    bx bxVarA2 = cd.a(ca.e);
                    cd.a(this.b, bxVarA2, au.i, ca.a, 2097152, "6");
                    bxVarA2.h = 14400000;
                    if (bxVarA2.g == null) {
                        bxVarA2.g = new ch(new cg(this.b, new cl(), new bh(new bj(new bk())), new String(ah.a()), m.f(this.b), p.k(), p.h(), p.f(this.b), p.a(), Build.MANUFACTURER, Build.DEVICE, p.n(), m.c(this.b), Build.MODEL, m.d(this.b), m.b(this.b), p.e(this.b), p.a(this.b), String.valueOf(Build.VERSION.SDK_INT), ad.a(this.b).a()));
                    }
                    if (TextUtils.isEmpty(bxVarA2.i)) {
                        bxVarA2.i = "fKey";
                    }
                    Context context = this.b;
                    bxVarA2.f = new cp(context, bxVarA2.h, bxVarA2.i, new cn(context, ca.b, ca.f * 1024, ca.c * 1024, "offLocKey", ca.d * 1024));
                    by.a(bxVarA2);
                } catch (Throwable th2) {
                    aw.b(th2, "ofm", "uold");
                }
            }
        }
    }

    public static synchronized void a(int i, boolean z, int i2, int i3) {
        a = i;
        b = z;
        if (i2 < 10 || i2 > 100) {
            i2 = 20;
        }
        c = i2;
        if (i2 / 5 > f) {
            f = i2 / 5;
        }
        d = i3;
    }

    public static void a(Context context) {
        ct.a().b(new a(context, 2));
    }

    public static synchronized void a(bz bzVar, Context context) {
        ct.a().b(new a(context, bzVar));
    }
}
