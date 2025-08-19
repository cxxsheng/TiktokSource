package com.ss.android.ugc.awemepushapi.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("push_landing_result_monitor")
/* loaded from: classes21.dex */
public final class PushLandingMonitorExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1420));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
