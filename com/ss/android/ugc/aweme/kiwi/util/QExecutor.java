package com.ss.android.ugc.aweme.kiwi.util;

import X.C1672760tWR;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class QExecutor {
    public static final QExecutor INSTANCE = new QExecutor();
    public static volatile Handler LIZ;
    public static final TransmitHandler LIZIZ;

    public final Handler main() {
        return LIZIZ;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QExecutor_<clinit>_mainHandler");
        LIZIZ = transmitHandler;
    }

    public static Handler LIZ() {
        Handler handlerLIZIZ;
        if (LIZ == null) {
            QConfig qConfigLIZ = C1672760tWR.LIZ();
            if (qConfigLIZ != null) {
                handlerLIZIZ = qConfigLIZ.LIZIZ();
            } else {
                handlerLIZIZ = null;
            }
            LIZ = handlerLIZIZ;
        }
        return LIZ;
    }

    public final Handler LIZIZ() {
        if (LIZ() == null) {
            synchronized (this) {
                INSTANCE.getClass();
                if (LIZ() == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("QWorkThread");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "QExecutor_work_workHandler");
                    LIZ = transmitHandler;
                }
            }
        }
        Handler handlerLIZ = LIZ();
        Intrinsics.checkNotNull(handlerLIZ);
        return handlerLIZ;
    }
}
