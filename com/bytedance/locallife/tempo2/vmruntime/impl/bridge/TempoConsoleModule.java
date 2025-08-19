package com.bytedance.locallife.tempo2.vmruntime.impl.bridge;

import X.C1869250ydM;
import X.C1869280ydP;
import X.InterfaceC1511650pKa;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.locallife.tempo2.debug.module.log.Level;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoConsoleModule extends TempoBaseModule {
    public static final C1869280ydP Companion = new Object() { // from class: X.0ydP
    };

    @JSMethod
    public final long time() {
        return SystemClock.elapsedRealtime();
    }

    @JSMethod
    public final void error(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1869250ydM devToolHelper = getDevToolHelper();
        if (devToolHelper != null) {
            Level level = Level.Error;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String name = ThreadMethodProxy.currentThread().getName();
            Intrinsics.checkNotNullExpressionValue(name, "currentThread().name");
            devToolHelper.LIZIZ(jCurrentTimeMillis, level, "vm-console", msg, name, String.valueOf(ThreadMethodProxy.currentThread().getId()));
        }
    }

    @JSMethod
    public final void info(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1869250ydM devToolHelper = getDevToolHelper();
        if (devToolHelper != null) {
            Level level = Level.Info;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String name = ThreadMethodProxy.currentThread().getName();
            Intrinsics.checkNotNullExpressionValue(name, "currentThread().name");
            devToolHelper.LIZIZ(jCurrentTimeMillis, level, "vm-console", msg, name, String.valueOf(ThreadMethodProxy.currentThread().getId()));
        }
    }

    @JSMethod
    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1869250ydM devToolHelper = getDevToolHelper();
        if (devToolHelper != null) {
            Level level = Level.Debug;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String name = ThreadMethodProxy.currentThread().getName();
            Intrinsics.checkNotNullExpressionValue(name, "currentThread().name");
            devToolHelper.LIZIZ(jCurrentTimeMillis, level, "vm-console", msg, name, String.valueOf(ThreadMethodProxy.currentThread().getId()));
        }
    }

    @JSMethod
    public final void warn(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1869250ydM devToolHelper = getDevToolHelper();
        if (devToolHelper != null) {
            Level level = Level.Warn;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String name = ThreadMethodProxy.currentThread().getName();
            Intrinsics.checkNotNullExpressionValue(name, "currentThread().name");
            devToolHelper.LIZIZ(jCurrentTimeMillis, level, "vm-console", msg, name, String.valueOf(ThreadMethodProxy.currentThread().getId()));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TempoConsoleModule(Context context, Object obj) {
        InterfaceC1511650pKa interfaceC1511650pKa;
        Intrinsics.checkNotNullParameter(context, "context");
        if (obj instanceof InterfaceC1511650pKa) {
            interfaceC1511650pKa = (InterfaceC1511650pKa) obj;
        } else {
            interfaceC1511650pKa = null;
        }
        super(interfaceC1511650pKa, context);
    }
}
