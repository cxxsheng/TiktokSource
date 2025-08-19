package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("AWETrendDetailTitleTagEnable")
/* loaded from: classes22.dex */
public final class TrendsHotspotLabelExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(284));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
