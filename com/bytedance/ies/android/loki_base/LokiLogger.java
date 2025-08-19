package com.bytedance.ies.android.loki_base;

import X.C1544500qBZ;
import X.C5739025m;
import X.InterfaceC1519220pWn;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.ies.android.loki_base.dev.model.Level;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LokiLogger {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(47));

    public static void LIZLLL(C5739025m c5739025m) {
        Iterator it = ((CopyOnWriteArrayList) LIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1519220pWn) it.next()).LIZJ();
        }
    }

    public static void LIZ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        String name = threadCurrentThread.getName();
        Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
        LIZLLL(new C5739025m(jCurrentTimeMillis, name, tag, Level.DEBUG, message));
    }

    public static void LJ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        String name = threadCurrentThread.getName();
        Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
        LIZLLL(new C5739025m(jCurrentTimeMillis, name, tag, Level.WARN, message));
    }

    public static void LIZJ(String str, Throwable th, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
        if (iMonitorDepend != null) {
            if (th == null) {
                th = new Exception("Loki: ensureNotReachHere");
            }
            iMonitorDepend.ensureNotReachHere(th, str, null);
        }
    }

    public static void LIZIZ(String tag, String str, Throwable th) {
        String message = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        String name = threadCurrentThread.getName();
        Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
        Level level = Level.ERROR;
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(message);
            sb.append(", error msg: ");
            sb.append(th.getMessage());
            message = StringBuilderCache.release(sb);
        }
        LIZLLL(new C5739025m(jCurrentTimeMillis, name, tag, level, message));
    }
}
