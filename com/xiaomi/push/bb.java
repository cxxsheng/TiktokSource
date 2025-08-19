package com.xiaomi.push;

import com.GlobalProxyLancet;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class bb<T> {
    public final long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public final long i;

    public long a() {
        return this.c;
    }

    public long b() {
        return this.d;
    }

    public long d() {
        long j = this.h;
        long j2 = this.g;
        if (j > j2) {
            return j - j2;
        }
        return 0L;
    }

    public long c() {
        long j = this.f;
        if (j > 0) {
            long j2 = this.e;
            if (j2 > 0) {
                return j / j2;
            }
        }
        return 0L;
    }

    public T a(Callable<T> callable) throws Exception {
        T tCall;
        long j = this.b;
        long j2 = this.i;
        if (j > j2) {
            long j3 = (j / j2) * this.a;
            this.b = 0L;
            if (j3 > 0) {
                try {
                    Thread.sleep(j3);
                } catch (Exception unused) {
                }
            }
        }
        long jNanoTime = System.nanoTime();
        if (this.g <= 0) {
            this.g = jNanoTime;
        }
        try {
            tCall = callable.call();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            tCall = null;
        }
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        this.h = System.nanoTime();
        this.e++;
        if (this.c < jNanoTime2) {
            this.c = jNanoTime2;
        }
        if (jNanoTime2 > 0) {
            this.f += jNanoTime2;
            long j4 = this.d;
            if (j4 == 0 || j4 > jNanoTime2) {
                this.d = jNanoTime2;
            }
        }
        this.b += Math.max(jNanoTime2, 0L);
        return tCall;
    }

    public bb(long j, long j2) {
        this.i = j * 1000000;
        this.a = j2;
    }
}
