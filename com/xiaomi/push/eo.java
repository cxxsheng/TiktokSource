package com.xiaomi.push;

import android.os.SystemClock;
import com.xiaomi.push.el;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import java.util.Hashtable;

/* loaded from: classes3.dex */
public class eo {
    public static final int a = eh.PING_RTT.a();

    /* renamed from: a, reason: collision with other field name */
    public static long f493a = 0;

    public static class a {
        public static Hashtable<Integer, Long> a = new Hashtable<>();
    }

    public static void a(int i) {
        ei eiVarM1458a = en.m1456a().m1458a();
        eiVarM1458a.a(eh.CHANNEL_STATS_COUNTER.a());
        eiVarM1458a.c(i);
        en.m1456a().a(eiVarM1458a);
    }

    public static void b() {
        a(0, a, null, -1);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static byte[] m1462a() {
        ej ejVarM1459a = en.m1456a().m1459a();
        if (ejVarM1459a != null) {
            return ho.a(ejVarM1459a);
        }
        return null;
    }

    public static void a() {
        if (f493a == 0 || SystemClock.elapsedRealtime() - f493a > 7200000) {
            f493a = SystemClock.elapsedRealtime();
            a(0, a);
        }
    }

    public static void a(XMPushService xMPushService, am.b bVar) {
        new ek(xMPushService, bVar).a();
    }

    public static synchronized void a(int i, int i2) {
        if (i2 < 16777215) {
            a.a.put(Integer.valueOf((i << 24) | i2), Long.valueOf(System.currentTimeMillis()));
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("stats key should less than 16777215");
        }
    }

    public static void b(String str, Exception exc) {
        int i;
        try {
            el.a aVarD = el.d(exc);
            ei eiVarM1458a = en.m1456a().m1458a();
            eiVarM1458a.a(aVarD.a.a());
            eiVarM1458a.c(aVarD.f482a);
            eiVarM1458a.b(str);
            if (en.a() != null && en.a().f485a != null) {
                if (at.b(en.a().f485a)) {
                    i = 1;
                } else {
                    i = 0;
                }
                eiVarM1458a.c(i);
            }
            en.m1456a().a(eiVarM1458a);
        } catch (NullPointerException unused) {
        }
    }

    public static void a(String str, Exception exc) {
        int i;
        try {
            el.a aVarB = el.b(exc);
            ei eiVarM1458a = en.m1456a().m1458a();
            eiVarM1458a.a(aVarB.a.a());
            eiVarM1458a.c(aVarB.f482a);
            eiVarM1458a.b(str);
            if (en.a() != null && en.a().f485a != null) {
                if (at.b(en.a().f485a)) {
                    i = 1;
                } else {
                    i = 0;
                }
                eiVarM1458a.c(i);
            }
            en.m1456a().a(eiVarM1458a);
        } catch (NullPointerException unused) {
        }
    }

    public static void a(String str, int i, Exception exc) {
        ei eiVarM1458a = en.m1456a().m1458a();
        if (en.a() != null && en.a().f485a != null) {
            eiVarM1458a.c(at.b(en.a().f485a) ? 1 : 0);
        }
        if (i > 0) {
            eiVarM1458a.a(eh.GSLB_REQUEST_SUCCESS.a());
            eiVarM1458a.b(str);
            eiVarM1458a.b(i);
            en.m1456a().a(eiVarM1458a);
            return;
        }
        try {
            el.a aVarA = el.a(exc);
            eiVarM1458a.a(aVarA.a.a());
            eiVarM1458a.c(aVarA.f482a);
            eiVarM1458a.b(str);
            en.m1456a().a(eiVarM1458a);
        } catch (NullPointerException unused) {
        }
    }

    public static synchronized void a(int i, int i2, String str, int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i4 = (i << 24) | i2;
        if (a.a.containsKey(Integer.valueOf(i4))) {
            ei eiVarM1458a = en.m1456a().m1458a();
            eiVarM1458a.a(i2);
            eiVarM1458a.b((int) (jCurrentTimeMillis - a.a.get(Integer.valueOf(i4)).longValue()));
            eiVarM1458a.b(str);
            if (i3 > -1) {
                eiVarM1458a.c(i3);
            }
            en.m1456a().a(eiVarM1458a);
            a.a.remove(Integer.valueOf(i2));
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("stats key not found");
        }
    }

    public static void a(int i, int i2, int i3, String str, int i4) {
        ei eiVarM1458a = en.m1456a().m1458a();
        eiVarM1458a.a((byte) i);
        eiVarM1458a.a(i2);
        eiVarM1458a.b(i3);
        eiVarM1458a.b(str);
        eiVarM1458a.c(i4);
        en.m1456a().a(eiVarM1458a);
    }
}
