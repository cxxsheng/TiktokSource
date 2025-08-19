package com.ss.android.ugc.aweme.search.vision.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("ecom_image_search_delay_time")
/* loaded from: classes20.dex */
public final class PhotoSearchDelayExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(878));

    public static boolean LIZ(String str) {
        if (str != null) {
            PhotoSearchDisableDelayEntranceExperiment.LIZ.getClass();
            Object[] objArr = (Object[]) PhotoSearchDisableDelayEntranceExperiment.LIZJ.getValue();
            if (objArr != null && !ArraysKt___ArraysKt.contains((String[]) objArr, str)) {
                return true;
            }
        }
        return false;
    }
}
