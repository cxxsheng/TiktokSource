package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

@ABKey("looper_monitor_opt_v4")
/* loaded from: classes4.dex */
public final class HFreqLooperOpt4AB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(401));

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if ((LIZ() & 3) == 3) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZJ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        int intValue = ABManager.getInstance().getIntValue(true, "looper_monitor_opt_v4", 31744, 0);
        System.out.println((Object) ("HFreqLooperOpt4AB keva value " + intValue));
        keva.storeInt("looper_monitor_opt_v4", intValue);
    }
}
