package com.ss.android.ugc.aweme.experiment;

import X.C1271980j61;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("aot_retry_config")
/* loaded from: classes21.dex */
public final class AOTRetryExperiment {

    @Group(isDefault = true, value = "不进行任何重试")
    public static final C1271980j61 LIZ = new C1271980j61("", "", "", "", 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(583));

    public static C1271980j61 LIZ() {
        return (C1271980j61) LIZIZ.getValue();
    }

    public static boolean LIZIZ(int i) {
        int iIntValue;
        if (LIZ() != null && LIZ().LJ() != null) {
            Integer numLJ = LIZ().LJ();
            Intrinsics.checkNotNull(numLJ);
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 0;
        }
        if ((iIntValue & i) != i) {
            return false;
        }
        return true;
    }
}
