package com.bytedance.android.livesdk.performance.degrade;

import X.C2370461Hk1;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class LiveDegradeConfigHelper {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    public static C2370461Hk1 LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C2370461Hk1) value;
    }

    static {
        boolean z = false;
        float score = DeviceScoreHelper.getScore(false);
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(171));
        if (LIZ().LIZ && ((score > LIZ().LIZJ && score <= LIZ().LIZIZ) || LIZ().LIZLLL)) {
            z = true;
        }
        LIZIZ = z;
    }
}
