package com.ss.android.ugc.aweme.feed.panel.digg;

import X.RunnableC1967507gU;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public final class DiggRecorder {
    public Runnable LIZ = RunnableC1967507gU.a;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((DiggRecorder$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.panel.digg.DiggRecorder$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DiggRecorder$handler$2_invoke");
            return transmitHandler;
        }
    });
    public int LIZJ = 1;
}
