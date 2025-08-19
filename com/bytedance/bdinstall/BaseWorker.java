package com.bytedance.bdinstall;

import X.C0I9Q;
import X.C0I9R;
import X.C0IBE;
import X.C435470Gve;
import X.C466050I9g;
import X.C466190I9u;
import X.InterfaceC438240H0h;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public abstract class BaseWorker {
    public final Context LIZ;
    public final C466050I9g LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public final C466190I9u LJ;
    public boolean LJFF;
    public InterfaceC438240H0h LJI;

    public abstract void LIZ();

    public abstract boolean LIZIZ();

    public abstract String LIZJ();

    public abstract long[] LIZLLL();

    public abstract void LJ();

    public abstract void LJFF();

    public abstract long LJI();

    public abstract void LJII(boolean z);

    public abstract void LJIIIIZZ(int i);

    public final C0IBE LJIIIZ() {
        boolean z;
        boolean zLIZIZ;
        long jLJI;
        LJFF();
        int i = 1;
        boolean z2 = false;
        if (C435470Gve.LIZ(this.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        C0IBE c0ibe = new C0IBE();
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network not ready. delay ");
            jLJI = 60000;
            sb.append(60000L);
            sb.append(" ms do ");
            sb.append(LIZJ());
            C0I9Q.LIZIZ(StringBuilderCache.release(sb));
        } else {
            long jLJI2 = this.LIZLLL + LJI();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jLJI2 <= 1000 + jCurrentTimeMillis) {
                try {
                    zLIZIZ = LIZIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdinstall.BaseWorker", "work", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C0I9Q.LJ(e);
                    zLIZIZ = false;
                }
                if (!zLIZIZ) {
                    long[] jArrLIZLLL = LIZLLL();
                    int i2 = this.LIZJ;
                    int i3 = i2 + 1;
                    this.LIZJ = i3;
                    int length = i2 % jArrLIZLLL.length;
                    jLJI = jArrLIZLLL[length];
                    if (length == jArrLIZLLL.length - 1) {
                        c0ibe.LIZLLL = i3;
                        i = 4;
                    } else {
                        i = 3;
                    }
                } else {
                    c0ibe.LIZLLL = this.LIZJ;
                    this.LIZJ = 0;
                    this.LIZLLL = System.currentTimeMillis();
                    jLJI = LJI();
                    z2 = true;
                    i = 0;
                }
                String str = LIZJ() + " worked:" + zLIZIZ + " " + jLJI;
                C0I9R c0i9r = C0I9Q.LIZIZ;
                if (c0i9r != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bdinstall# ");
                    sb2.append(str);
                    c0i9r.LIZIZ(StringBuilderCache.release(sb2), null);
                }
            } else {
                jLJI = jLJI2 - jCurrentTimeMillis;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(LIZJ());
                sb3.append("time not ready. need ");
                sb3.append(jLJI);
                C0I9Q.LIZ(StringBuilderCache.release(sb3));
                i = 2;
            }
        }
        c0ibe.LIZIZ = i;
        c0ibe.LIZ = z2;
        c0ibe.LIZJ = jLJI;
        return c0ibe;
    }

    public BaseWorker(Context context, C466050I9g c466050I9g) {
        this.LIZ = context;
        this.LIZIZ = c466050I9g;
        this.LJ = C466190I9u.LJI(String.valueOf(c466050I9g.LIZ));
    }

    public BaseWorker(Context context, C466050I9g c466050I9g, long j) {
        this.LIZ = context;
        this.LIZIZ = c466050I9g;
        this.LIZLLL = j;
        this.LJ = C466190I9u.LJI(String.valueOf(c466050I9g.LIZ));
    }
}
