package com.bytedance.ies.fluent2.util;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class FluentExecutors {
    public static final TransmitHandler LIZ;
    public static final Lazy LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final Lazy LJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FluentExecutors_<clinit>_handler");
        LIZ = transmitHandler;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(70));
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        LIZJ = iAvailableProcessors + 1;
        LIZLLL = (iAvailableProcessors * 2) + 1;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(69));
    }

    public static void LIZ(Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            command.run();
        } else {
            LIZ.post(command);
        }
    }
}
