package com.ss.android.ugc.aweme.search.visualsearch.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_vision_ai_style_enable")
/* loaded from: classes20.dex */
public final class VisualSearchUpgrade {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(936));

    public static boolean LIZ(String str) {
        if (((Boolean) LIZ.getValue()).booleanValue() && ArraysKt___ArraysKt.contains((String[]) VisualSearchAIStyleWhiteList.LIZIZ.getValue(), str)) {
            return true;
        }
        return false;
    }
}
