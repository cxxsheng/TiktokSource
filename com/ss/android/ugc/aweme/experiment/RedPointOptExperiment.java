package com.ss.android.ugc.aweme.experiment;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("red_point_opt_experiment")
/* loaded from: classes.dex */
public final class RedPointOptExperiment {
    public static final TransmitHandler LIZ;
    public static final Lazy LIZIZ;

    public static final boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RedPointOptExperiment_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = LazyKt__LazyJVMKt.lazy((RedPointOptExperiment$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.RedPointOptExperiment$isEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "red_point_opt_experiment", 31744, false));
            }
        });
    }

    @JvmStatic
    public static final void LIZIZ(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            action.run();
        } else {
            LIZ.post(action);
        }
    }
}
