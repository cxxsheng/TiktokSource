package com.bytedance.locallife.aweme.groupon.basic.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ThreadUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils$sHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ThreadUtils$sHandler$2_invoke");
            return transmitHandler;
        }
    });

    @JvmStatic
    public static final void LIZ(Runnable runnable) {
        ((Handler) LIZ.getValue()).post(runnable);
    }

    @JvmStatic
    public static final void LIZIZ(Runnable runnable, long j) {
        ((Handler) LIZ.getValue()).postDelayed(runnable, j);
    }
}
