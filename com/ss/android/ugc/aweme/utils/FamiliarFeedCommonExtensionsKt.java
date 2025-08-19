package com.ss.android.ugc.aweme.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FamiliarFeedCommonExtensionsKt {
    public static SoftReference<Handler> LIZ;

    public static final Handler LIZ() {
        Handler handler;
        SoftReference<Handler> softReference = LIZ;
        if (softReference != null && (handler = softReference.get()) != null) {
            return handler;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FamiliarFeedCommonExtensionsKt_getMainHandler_handler");
        LIZ = new SoftReference<>(transmitHandler);
        return transmitHandler;
    }

    public static final void LIZIZ(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            LIZ().post(action);
        } else {
            action.run();
        }
    }

    public static final void LIZJ(Runnable action, long j) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (j > 0) {
            LIZ().postDelayed(action, j);
        } else {
            LIZIZ(action);
        }
    }
}
