package com.xiaomi.push.service;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes3.dex */
public class n {
    public static long a;
    public static long b;
    public static long c;

    /* renamed from: a, reason: collision with other field name */
    public final a f1091a;

    /* renamed from: a, reason: collision with other field name */
    public final c f1092a;

    public n() {
        this(false);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1810a() {
        return this.f1092a.m1814a();
    }

    public static final class c extends TransmitThread {
        public CallbackRunnable _d_p;
        public volatile long a;

        /* renamed from: a, reason: collision with other field name */
        public volatile boolean f1094a;

        /* renamed from: b, reason: collision with other field name */
        public boolean f1095b;
        public boolean c;
        public long b = 50;

        /* renamed from: a, reason: collision with other field name */
        public a f1093a = new a();

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_xiaomi_push_service_n$c_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public static final class a {
            public int a;

            /* renamed from: a, reason: collision with other field name */
            public d[] f1096a;
            public int b;
            public int c;

            public a() {
                this.a = 256;
                this.f1096a = new d[256];
            }

            public void b() {
                int i = 0;
                while (i < this.b) {
                    if (this.f1096a[i].f1100a) {
                        this.c++;
                        b(i);
                        i--;
                    }
                    i++;
                }
            }

            private void c() {
                int i = this.b - 1;
                int i2 = (i - 1) / 2;
                while (true) {
                    d[] dVarArr = this.f1096a;
                    d dVar = dVarArr[i];
                    long j = dVar.f1097a;
                    d dVar2 = dVarArr[i2];
                    if (j < dVar2.f1097a) {
                        dVarArr[i] = dVar2;
                        dVarArr[i2] = dVar;
                        i = i2;
                        i2 = (i2 - 1) / 2;
                    } else {
                        return;
                    }
                }
            }

            /* renamed from: a, reason: collision with other method in class */
            public boolean m1817a() {
                if (this.b == 0) {
                    return true;
                }
                return false;
            }

            /* renamed from: a, reason: collision with other method in class */
            public void m1815a() {
                this.f1096a = new d[this.a];
                this.b = 0;
            }

            public d a() {
                return this.f1096a[0];
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int a(d dVar) {
                int i = 0;
                while (true) {
                    d[] dVarArr = this.f1096a;
                    if (i < dVarArr.length) {
                        if (dVarArr[i] == dVar) {
                            return i;
                        }
                        i++;
                    } else {
                        return -1;
                    }
                }
            }

            /* renamed from: a, reason: collision with other method in class */
            public void m1816a(d dVar) {
                d[] dVarArr = this.f1096a;
                int length = dVarArr.length;
                int i = this.b;
                if (length == i) {
                    d[] dVarArr2 = new d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f1096a = dVarArr2;
                }
                d[] dVarArr3 = this.f1096a;
                int i2 = this.b;
                this.b = i2 + 1;
                dVarArr3[i2] = dVar;
                c();
            }

            private void c(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.b;
                    if (i2 < i3 && i3 > 0) {
                        int i4 = i2 + 1;
                        if (i4 < i3) {
                            d[] dVarArr = this.f1096a;
                            if (dVarArr[i4].f1097a < dVarArr[i2].f1097a) {
                                i2 = i4;
                            }
                        }
                        d[] dVarArr2 = this.f1096a;
                        d dVar = dVarArr2[i];
                        long j = dVar.f1097a;
                        d dVar2 = dVarArr2[i2];
                        if (j >= dVar2.f1097a) {
                            dVarArr2[i] = dVar2;
                            dVarArr2[i2] = dVar;
                            i = i2;
                            i2 = (i2 * 2) + 1;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }

            /* renamed from: a, reason: collision with other method in class */
            public boolean m1818a(int i) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    if (this.f1096a[i2].a == i) {
                        return true;
                    }
                }
                return false;
            }

            public void b(int i) {
                int i2;
                if (i >= 0 && i < (i2 = this.b)) {
                    d[] dVarArr = this.f1096a;
                    int i3 = i2 - 1;
                    this.b = i3;
                    dVarArr[i] = dVarArr[i3];
                    dVarArr[i3] = null;
                    c(i);
                }
            }

            public void a(int i) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    d dVar = this.f1096a[i2];
                    if (dVar.a == i) {
                        dVar.a();
                    }
                }
                b();
            }

            public void a(int i, b bVar) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    d dVar = this.f1096a[i2];
                    if (dVar.f1098a == bVar) {
                        dVar.a();
                    }
                }
                b();
            }
        }

        public synchronized void a() {
            this.f1095b = true;
            this.f1093a.m1815a();
            notify();
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1814a() {
            if (this.f1094a && SystemClock.uptimeMillis() - this.a > 600000) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:54:0x0095, code lost:
        
            r10.a = android.os.SystemClock.uptimeMillis();
            r10.f1094a = true;
            r7.f1098a.run();
            r10.f1094a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00a8, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00a9, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00aa, code lost:
        
            r10.f1095b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00ad, code lost:
        
            throw r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void com_xiaomi_push_service_n$c_fork_by_async_run() {
            /*
                Method dump skipped, instructions count: 186
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.n.c.com_xiaomi_push_service_n$c_fork_by_async_run():void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(d dVar) {
            this.f1093a.m1816a(dVar);
            notify();
        }

        public c(String str, boolean z) {
            ThreadMethodProxy.setName(this, str);
            setDaemon(z);
            ThreadMethodProxy.start(this);
        }
    }

    public static synchronized long b() {
        long j;
        j = c;
        c = 1 + j;
        return j;
    }

    public static final class a {
        public final c a;

        public void finalize() throws Throwable {
            try {
                synchronized (this.a) {
                    this.a.c = true;
                    this.a.notify();
                }
            } finally {
                super.finalize();
            }
        }

        public a(c cVar) {
            this.a = cVar;
        }
    }

    public static class d {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public long f1097a;

        /* renamed from: a, reason: collision with other field name */
        public b f1098a;

        /* renamed from: a, reason: collision with other field name */
        public final Object f1099a = new Object();

        /* renamed from: a, reason: collision with other field name */
        public boolean f1100a;
        public long b;

        public boolean a() {
            boolean z;
            synchronized (this.f1099a) {
                if (!this.f1100a && this.f1097a > 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.f1100a = true;
            }
            return z;
        }

        public void a(long j) {
            synchronized (this.f1099a) {
                this.b = j;
            }
        }
    }

    static {
        long jElapsedRealtime = 0;
        if (SystemClock.elapsedRealtime() > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        a = jElapsedRealtime;
        b = jElapsedRealtime;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1812b() {
        synchronized (this.f1092a) {
            this.f1092a.f1093a.m1815a();
        }
    }

    public static synchronized long a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = b;
        if (jElapsedRealtime > j) {
            a += jElapsedRealtime - j;
        }
        b = jElapsedRealtime;
        return a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1809a() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quit. finalizer:");
        sb.append(this.f1091a);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        this.f1092a.a();
    }

    public static abstract class b implements Runnable {
        public CallbackRunnable _d_p;
        public int a;

        public b(int i) {
            this.a = i;
        }
    }

    public n(String str) {
        this(str, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timer-");
        sb.append(b());
        this(StringBuilderCache.release(sb), z);
    }

    public void a(int i) {
        synchronized (this.f1092a) {
            this.f1092a.f1093a.a(i);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1811a(int i) {
        boolean zM1818a;
        synchronized (this.f1092a) {
            zM1818a = this.f1092a.f1093a.m1818a(i);
        }
        return zM1818a;
    }

    public void a(b bVar) {
        if (com.xiaomi.channel.commonutils.logger.b.a() < 1 && ThreadMethodProxy.currentThread() != this.f1092a) {
            com.xiaomi.channel.commonutils.logger.b.d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
        bVar.run();
    }

    public n(String str, boolean z) {
        if (str != null) {
            c cVar = new c(str, z);
            this.f1092a = cVar;
            this.f1091a = new a(cVar);
            return;
        }
        throw new NullPointerException("name == null");
    }

    public void a(int i, b bVar) {
        synchronized (this.f1092a) {
            this.f1092a.f1093a.a(i, bVar);
        }
    }

    private void b(b bVar, long j) {
        synchronized (this.f1092a) {
            if (!this.f1092a.f1095b) {
                long jA = j + a();
                if (jA >= 0) {
                    d dVar = new d();
                    dVar.a = bVar.a;
                    dVar.f1098a = bVar;
                    dVar.f1097a = jA;
                    this.f1092a.a(dVar);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Illegal delay to start the TimerTask: ");
                    sb.append(jA);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                throw new IllegalStateException("Timer was canceled");
            }
        }
    }

    public void a(b bVar, long j) {
        if (j >= 0) {
            b(bVar, j);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delay < 0: ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
