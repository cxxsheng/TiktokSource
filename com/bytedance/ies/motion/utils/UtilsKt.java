package com.bytedance.ies.motion.utils;

import X.C14T9;
import X.C783550Uhi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UtilsKt {
    public static final void LIZ(Lifecycle addObserverSafely, C14T9 observer) {
        Intrinsics.checkNotNullParameter(addObserverSafely, "$this$addObserverSafely");
        Intrinsics.checkNotNullParameter(observer, "observer");
        TransmitHandler transmitHandler = C783550Uhi.LIZ;
        C783550Uhi.LIZ(new ALambdaS566S0200000_41(addObserverSafely, observer, 24));
    }

    public static final void LIZIZ(Lifecycle removeObserverSafely, LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(removeObserverSafely, "$this$removeObserverSafely");
        Intrinsics.checkNotNullParameter(observer, "observer");
        TransmitHandler transmitHandler = C783550Uhi.LIZ;
        C783550Uhi.LIZ(new ALambdaS566S0200000_41(removeObserverSafely, observer, 25));
    }
}
