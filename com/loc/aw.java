package com.loc;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes41.dex */
public final class aw extends at implements Thread.UncaughtExceptionHandler {
    public static ExecutorService e;
    public static WeakReference<Context> g;
    public Context d;
    public static Set<Integer> f = Collections.synchronizedSet(new HashSet());
    public static final ThreadFactory h = new ThreadFactory() { // from class: com.loc.aw.2
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new TransmitThread(runnable, "pama#" + this.a.getAndIncrement()) { // from class: com.loc.aw.2.1
                public CallbackRunnable _d_p;

                public final void com_loc_aw$2$1_fork_by_async_run() {
                    try {
                        super.run();
                    } catch (Throwable unused) {
                    }
                }

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_loc_aw$2$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }
            };
        }
    };

    public aw(Context context) {
        this.d = context;
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.b = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
                return;
            }
            String string = defaultUncaughtExceptionHandler.toString();
            if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                this.c = false;
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static synchronized aw a(Context context, x xVar) {
        if (xVar == null) {
            throw new l("sdk info is null");
        }
        if (xVar.a() == null || "".equals(xVar.a())) {
            throw new l("sdk name is invalid");
        }
        try {
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!f.add(Integer.valueOf(xVar.hashCode()))) {
            return (aw) at.a;
        }
        at atVar = at.a;
        if (atVar == null) {
            at.a = new aw(context);
        } else {
            atVar.c = false;
        }
        at atVar2 = at.a;
        atVar2.a(xVar, atVar2.c);
        return (aw) at.a;
    }

    public static void a(x xVar, String str, l lVar) {
        if (lVar != null) {
            a(xVar, str, lVar.c(), lVar.d(), lVar.e(), lVar.b());
        }
    }

    public static void a(x xVar, String str, String str2, String str3, String str4) {
        a(xVar, str, str2, str3, "", str4);
    }

    public static void a(x xVar, String str, String str2, String str3, String str4, String str5) {
        try {
            if (at.a != null) {
                at.a.a(xVar, O.C("path:", str, ",type:", str2, ",gsid:", str3, ",csid:", str4, ",code:", str5), "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:10:0x0012, B:12:0x0016, B:14:0x001e, B:16:0x0022, B:17:0x0025), top: B:28:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void b() {
        /*
            java.lang.Class<com.loc.aw> r2 = com.loc.aw.class
            monitor-enter(r2)
            java.util.concurrent.ExecutorService r0 = com.loc.aw.e     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto La
            r0.shutdown()     // Catch: java.lang.Throwable -> Le
        La:
            com.loc.bm.a()     // Catch: java.lang.Throwable -> Le
            goto L12
        Le:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L30
        L12:
            com.loc.at r0 = com.loc.at.a     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L25
            java.lang.Thread$UncaughtExceptionHandler r1 = java.lang.Thread.getDefaultUncaughtExceptionHandler()     // Catch: java.lang.Throwable -> L2a
            com.loc.at r0 = com.loc.at.a     // Catch: java.lang.Throwable -> L2a
            if (r1 != r0) goto L25
            java.lang.Thread$UncaughtExceptionHandler r0 = r0.b     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L25
            java.lang.Thread.setDefaultUncaughtExceptionHandler(r0)     // Catch: java.lang.Throwable -> L2a
        L25:
            r0 = 0
            com.loc.at.a = r0     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r2)
            return
        L2a:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L30
            monitor-exit(r2)
            return
        L30:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.aw.b():void");
    }

    public static void b(x xVar, String str, String str2) {
        try {
            at atVar = at.a;
            if (atVar != null) {
                atVar.a(xVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(Throwable th, String str, String str2) {
        try {
            at atVar = at.a;
            if (atVar != null) {
                atVar.a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void c() {
        WeakReference<Context> weakReference = g;
        if (weakReference != null && weakReference.get() != null) {
            au.a(g.get());
            return;
        }
        at atVar = at.a;
        if (atVar != null) {
            atVar.a();
        }
    }

    @Override // com.loc.at
    public final void a() {
        au.a(this.d);
    }

    @Override // com.loc.at
    public final void a(x xVar, String str, String str2) {
        ax.a(xVar, this.d, str2, str);
    }

    @Override // com.loc.at
    public final void a(final x xVar, final boolean z) {
        try {
            ct.a().b(new cu() { // from class: com.loc.aw.1
                public CallbackRunnable _d_p;

                @Override // com.loc.cu
                public final void a() {
                    try {
                        synchronized (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                            au.a(xVar);
                        }
                        if (z) {
                            ax.a(aw.this.d);
                        }
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.loc.at
    public final void a(Throwable th, int i, String str, String str2) {
        ax.a(this.d, th, i, str, str2);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        a(th, 0, null, null);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.b.uncaughtException(thread, th);
        }
    }
}
