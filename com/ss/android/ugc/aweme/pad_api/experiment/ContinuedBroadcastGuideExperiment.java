package com.ss.android.ugc.aweme.pad_api.experiment;

import X.C15XZ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@ABKey("continued_broadcast_guide_strategy")
/* loaded from: classes38.dex */
public final class ContinuedBroadcastGuideExperiment {
    public static final ContinuedBroadcastGuideExperiment LIZ = new ContinuedBroadcastGuideExperiment();

    @Group(isDefault = true)
    public static final C15XZ LIZIZ = new C15XZ(0, 10, 10, 3, 1, 1);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(229));

    public static final C15XZ LIZ() {
        return (C15XZ) LIZJ.getValue();
    }

    public static int LIZIZ() {
        C15XZ c15xzLIZ = LIZ();
        if (c15xzLIZ != null) {
            return c15xzLIZ.LIZ();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        C15XZ c15xzLIZ;
        C15XZ c15xzLIZ2 = LIZ();
        if (((c15xzLIZ2 != null && c15xzLIZ2.LIZ() == 1) || ((c15xzLIZ = LIZ()) != null && c15xzLIZ.LIZ() == 2)) && !((Boolean) DisableContinuedBroadcastSettings.LIZ.getValue()).booleanValue() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return true;
        }
        return false;
    }
}
