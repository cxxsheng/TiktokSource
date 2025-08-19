package com.loc;

import com.GlobalProxyLancet;
import com.loc.cs;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.lang.Thread;
import java.util.concurrent.TimeUnit;

/* loaded from: classes41.dex */
public final class ct extends cv {
    public static Thread.UncaughtExceptionHandler c = new Thread.UncaughtExceptionHandler() { // from class: com.loc.ct.1
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            aw.b(th, "TPool", "ThreadPool");
        }
    };
    public static ct d;

    static {
        cs.a aVar = new cs.a();
        aVar.a(c);
        aVar.a("amap-global-threadPool");
        d = new ct(aVar.a());
    }

    public ct(cs csVar) {
        try {
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(csVar.a(), csVar.b(), csVar.d(), TimeUnit.SECONDS, csVar.c(), csVar);
            this.a = transmitThreadPoolExecutor;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        } catch (Throwable th) {
            aw.b(th, "TPool", "ThreadPool");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static ct a() {
        return d;
    }
}
