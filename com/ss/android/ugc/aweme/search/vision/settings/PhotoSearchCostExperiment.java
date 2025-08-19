package com.ss.android.ugc.aweme.search.vision.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("enable_ecom_photo_select_entity_cost")
/* loaded from: classes20.dex */
public final class PhotoSearchCostExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(877));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
