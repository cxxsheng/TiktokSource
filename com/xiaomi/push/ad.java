package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class ad {
    public static volatile ad a;

    /* renamed from: a, reason: collision with other field name */
    public SharedPreferences f186a;

    /* renamed from: a, reason: collision with other field name */
    public ScheduledThreadPoolExecutor f189a = new TransmitScheduledThreadPoolExecutor(1);

    /* renamed from: a, reason: collision with other field name */
    public Map<String, ScheduledFuture> f188a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    public Object f187a = new Object();

    public static abstract class a implements Runnable {
        public CallbackRunnable _d_p;

        /* renamed from: a */
        public abstract String mo1257a();
    }

    private ScheduledFuture a(a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f187a) {
            scheduledFuture = this.f188a.get(aVar.mo1257a());
        }
        return scheduledFuture;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1205a(String str) {
        synchronized (this.f187a) {
            ScheduledFuture scheduledFuture = this.f188a.get(str);
            if (scheduledFuture == null) {
                return false;
            }
            this.f188a.remove(str);
            return scheduledFuture.cancel(false);
        }
    }

    public static String a(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_job_time");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static class b implements Runnable {
        public CallbackRunnable _d_p;
        public a a;

        public void a() {
        }

        public void b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
            this.a.run();
            b();
        }

        public b(a aVar) {
            this.a = aVar;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1204a(a aVar) {
        return b(aVar, 0);
    }

    public ad(Context context) {
        this.f186a = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
    }

    public void a(Runnable runnable) {
        a(runnable, 0);
    }

    public static ad a(Context context) {
        if (a == null) {
            synchronized (ad.class) {
                if (a == null) {
                    a = new ad(context);
                }
            }
        }
        return a;
    }

    public boolean b(a aVar, int i) {
        if (aVar != null && a(aVar) == null) {
            ScheduledFuture<?> scheduledFutureSchedule = this.f189a.schedule(new b(aVar) { // from class: com.xiaomi.push.ad.2
                public CallbackRunnable _d_p;

                @Override // com.xiaomi.push.ad.b
                public void b() {
                    synchronized (ad.this.f187a) {
                        ad.this.f188a.remove(super.a.mo1257a());
                    }
                }
            }, i, TimeUnit.SECONDS);
            synchronized (this.f187a) {
                this.f188a.put(aVar.mo1257a(), scheduledFutureSchedule);
            }
            return true;
        }
        return false;
    }

    public boolean a(a aVar, int i) {
        return a(aVar, i, 0);
    }

    public void a(Runnable runnable, int i) {
        this.f189a.schedule(runnable, i, TimeUnit.SECONDS);
    }

    public boolean a(a aVar, int i, int i2) {
        return a(aVar, i, i2, false);
    }

    public boolean a(a aVar, int i, int i2, final boolean z) {
        if (aVar != null && a(aVar) == null) {
            final String strA = a(aVar.mo1257a());
            b bVar = new b(aVar) { // from class: com.xiaomi.push.ad.1
                public CallbackRunnable _d_p;

                @Override // com.xiaomi.push.ad.b
                public void a() {
                    super.a();
                }

                @Override // com.xiaomi.push.ad.b
                public void b() {
                    if (!z) {
                        ad.this.f186a.edit().putLong(strA, System.currentTimeMillis()).commit();
                    }
                }
            };
            if (!z) {
                long jAbs = Math.abs(System.currentTimeMillis() - this.f186a.getLong(strA, 0L)) / 1000;
                if (jAbs < i - i2) {
                    i2 = (int) (i - jAbs);
                }
            }
            try {
                ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = this.f189a.scheduleAtFixedRate(bVar, i2, i, TimeUnit.SECONDS);
                synchronized (this.f187a) {
                    this.f188a.put(aVar.mo1257a(), scheduledFutureScheduleAtFixedRate);
                }
                return true;
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                return true;
            }
        }
        return false;
    }
}
