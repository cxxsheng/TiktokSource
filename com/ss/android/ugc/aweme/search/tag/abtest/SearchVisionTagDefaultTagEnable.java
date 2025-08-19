package com.ss.android.ugc.aweme.search.tag.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_vision_tag_default_tag_enable")
/* loaded from: classes20.dex */
public final class SearchVisionTagDefaultTagEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(821));

    public static int LIZJ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && LIZJ() != 0) {
            return true;
        }
        return false;
    }
}
