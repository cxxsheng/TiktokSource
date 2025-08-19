package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public abstract class ez {
    public static final AtomicInteger a = new AtomicInteger(0);

    /* renamed from: a, reason: collision with other field name */
    public static boolean f527a;

    /* renamed from: a, reason: collision with other field name */
    public int f528a;

    /* renamed from: a, reason: collision with other field name */
    public fa f530a;

    /* renamed from: a, reason: collision with other field name */
    public XMPushService f532a;

    /* renamed from: b, reason: collision with other field name */
    public volatile long f537b;

    /* renamed from: c, reason: collision with other field name */
    public volatile long f540c;

    /* renamed from: a, reason: collision with other field name */
    public long f529a = -1;

    /* renamed from: a, reason: collision with other field name */
    public LinkedList<Pair<Integer, Long>> f535a = new LinkedList<>();

    /* renamed from: a, reason: collision with other field name */
    public final Collection<fc> f534a = new CopyOnWriteArrayList();

    /* renamed from: a, reason: collision with other field name */
    public final Map<fe, a> f536a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with other field name */
    public final Map<fe, a> f539b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with other field name */
    public fi f531a = null;

    /* renamed from: a, reason: collision with other field name */
    public String f533a = "";

    /* renamed from: b, reason: collision with other field name */
    public String f538b = "";
    public int c = 2;
    public final int b = a.getAndIncrement();
    public long e = 0;
    public long d = 0;

    private String a(int i) {
        return i == 1 ? "connected" : i == 0 ? "connecting" : i == 2 ? "disconnected" : "unknown";
    }

    public abstract void a(fn fnVar);

    public abstract void a(am.b bVar);

    public abstract void a(String str, String str2);

    public abstract void a(eq[] eqVarArr);

    /* renamed from: a */
    public boolean mo1481a() {
        return false;
    }

    public abstract void b(int i, Exception exc);

    public abstract void b(eq eqVar);

    public abstract void b(boolean z);

    public int b() {
        return this.c;
    }

    public void a(int i, int i2, Exception exc) {
        int i3 = this.c;
        if (i != i3) {
            com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("update the connection status. %1$s -> %2$s : %3$s ", a(i3), a(i), com.xiaomi.push.service.an.a(i2)));
        }
        if (at.m1225a((Context) this.f532a)) {
            m1485a(i);
        }
        if (i == 1) {
            this.f532a.a(10);
            if (this.c != 0) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("try set connected while not connecting.");
            }
            this.c = i;
            Iterator<fc> it = this.f534a.iterator();
            while (it.hasNext()) {
                it.next().b(this);
            }
            return;
        }
        if (i == 0) {
            if (this.c != 2) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("try set connecting while not disconnected.");
            }
            this.c = i;
            Iterator<fc> it2 = this.f534a.iterator();
            while (it2.hasNext()) {
                it2.next().a(this);
            }
            return;
        }
        if (i == 2) {
            this.f532a.a(10);
            int i4 = this.c;
            if (i4 == 0) {
                Iterator<fc> it3 = this.f534a.iterator();
                while (it3.hasNext()) {
                    it3.next().a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                Iterator<fc> it4 = this.f534a.iterator();
                while (it4.hasNext()) {
                    it4.next().a(this, i2, exc);
                }
            }
            this.c = i;
        }
    }

    public synchronized void a(String str) {
        if (this.c == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setChallenge hash = ");
            sb.append(az.a(str).substring(0, 8));
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            this.f533a = str;
            a(1, 0, null);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m1119a("ignore setChallenge because connection was disconnected");
        }
    }

    public synchronized boolean a(long j) {
        return this.e >= j;
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m1485a(int i) {
        synchronized (this.f535a) {
            if (i == 1) {
                this.f535a.clear();
            } else {
                this.f535a.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                if (this.f535a.size() > 6) {
                    this.f535a.remove(0);
                }
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public fa m1487a() {
        return this.f530a;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1493c() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<fe, a> m1489a() {
        return this.f536a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public String m1490b() {
        return this.f530a.b();
    }

    public synchronized void c() {
        this.e = SystemClock.elapsedRealtime();
    }

    public void d() {
        synchronized (this.f535a) {
            this.f535a.clear();
        }
    }

    static {
        f527a = false;
        try {
            f527a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        ff.m1497a();
    }

    public int a() {
        return this.f528a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1486a() {
        return this.f540c;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1492b() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String mo1488a() {
        return this.f530a.c();
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1491b() {
        if (this.f530a.m1495a() && this.f531a == null) {
            try {
                String property = System.getProperty("smack.debuggerClass");
                if (property != null) {
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(property);
                        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                            try {
                                this.f531a = (fi) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(ez.class, Writer.class, Reader.class).newInstance(this);
                                return;
                            } catch (Exception e) {
                                throw new IllegalArgumentException("Can't initialize the configured debugger!", e);
                            }
                        }
                    } catch (Exception e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            } catch (Throwable unused) {
            }
            this.f531a = new ey(this);
        }
    }

    public static class a {
        public fe a;

        /* renamed from: a, reason: collision with other field name */
        public fj f541a;

        public void a(eq eqVar) {
            this.a.a(eqVar);
        }

        public void a(fn fnVar) {
            fj fjVar = this.f541a;
            if (fjVar == null || fjVar.mo1314a(fnVar)) {
                this.a.a(fnVar);
            }
        }

        public a(fe feVar, fj fjVar) {
            this.a = feVar;
            this.f541a = fjVar;
        }
    }

    public void b(fe feVar) {
        this.f539b.remove(feVar);
    }

    public void a(fe feVar) {
        this.f536a.remove(feVar);
    }

    public void b(fc fcVar) {
        this.f534a.remove(fcVar);
    }

    public void a(fc fcVar) {
        if (fcVar != null && !this.f534a.contains(fcVar)) {
            this.f534a.add(fcVar);
        }
    }

    public void b(fe feVar, fj fjVar) {
        if (feVar != null) {
            this.f539b.put(feVar, new a(feVar, fjVar));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }

    public ez(XMPushService xMPushService, fa faVar) {
        this.f530a = faVar;
        this.f532a = xMPushService;
        m1491b();
    }

    public void a(fe feVar, fj fjVar) {
        if (feVar != null) {
            this.f536a.put(feVar, new a(feVar, fjVar));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }
}
