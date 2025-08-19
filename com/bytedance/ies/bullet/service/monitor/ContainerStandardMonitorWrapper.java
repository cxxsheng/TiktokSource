package com.bytedance.ies.bullet.service.monitor;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.monitor.standard.ContainerStandardMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ContainerStandardMonitorWrapper {
    public static final ContainerStandardMonitorWrapper INSTANCE = new ContainerStandardMonitorWrapper();
    public static final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public static void LIZ(final String monitorId, final String key, final String value) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ.execute(new Runnable() { // from class: X.0qFO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ContainerStandardMonitor.INSTANCE.addContext(monitorId, key, value);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.ContainerStandardMonitorWrapper$addContext$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void LIZIZ(final String sessionId, final View view, final String type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        LIZ.execute(new Runnable() { // from class: X.0qFP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ContainerStandardMonitor.INSTANCE.attach(sessionId, view, type);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.ContainerStandardMonitorWrapper$attach$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void LIZJ(View view, String sessionId, String errorMsg) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ContainerStandardMonitor.INSTANCE.reportError(view, sessionId, 100, errorMsg, "88888", "");
    }

    public final void collect(final String sessionId, final String field, final Object data) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(data, "data");
        LIZ.execute(new Runnable() { // from class: X.0qFQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ContainerStandardMonitor.INSTANCE.collect(sessionId, field, data);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.ContainerStandardMonitorWrapper$collect$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }
}
