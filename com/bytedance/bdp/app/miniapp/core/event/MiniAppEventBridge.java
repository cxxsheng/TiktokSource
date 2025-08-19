package com.bytedance.bdp.app.miniapp.core.event;

import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppEventBridge implements MiniAppEventListenerIpc {
    public static final MiniAppEventBridge INSTANCE = new MiniAppEventBridge();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(83));

    @Override // com.bytedance.bdp.app.miniapp.core.event.MiniAppEventListenerIpc
    public Bundle dispatchEvent(String appId, String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(event, "event");
        Bundle bundleDispatchEvent = null;
        try {
            MiniAppEventListenerIpc miniAppEventListenerIpc = (MiniAppEventListenerIpc) LIZ.getValue();
            if (miniAppEventListenerIpc != null) {
                bundleDispatchEvent = miniAppEventListenerIpc.dispatchEvent(appId, event, bundle);
                return bundleDispatchEvent;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.co.ev.min125", "dis2e", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppEventBridge", e);
        }
        return bundleDispatchEvent;
    }

    public final void dispatchEventAsync(final String appId, final String event, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(event, "event");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(new Runnable() { // from class: X.0Isr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppEventBridge.INSTANCE.dispatchEvent(appId, event, bundle);
            }
        });
        builder.start();
    }
}
