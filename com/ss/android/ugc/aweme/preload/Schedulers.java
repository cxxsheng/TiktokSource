package com.ss.android.ugc.aweme.preload;

import X.C927920a95;
import X.C927930a96;
import X.InterfaceC20345714cW;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.preload.Schedulers;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class Schedulers {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(968));
    public static final C927930a96 LIZIZ = new InterfaceC20345714cW() { // from class: X.0a96
        public final TransmitHandler LIZ;

        {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "Schedulers$MAIN$1_<init>_mHandler");
            this.LIZ = transmitHandler;
        }

        @Override // X.InterfaceC20345714cW
        public final void LIZ(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (Intrinsics.areEqual(Schedulers.LIZ.getValue(), ThreadMethodProxy.currentThread())) {
                ((RunnableC20346014cZ) runnable).run();
            } else {
                this.LIZ.post(runnable);
            }
        }
    };
    public static final C927920a95 LIZJ = new C927920a95();
}
