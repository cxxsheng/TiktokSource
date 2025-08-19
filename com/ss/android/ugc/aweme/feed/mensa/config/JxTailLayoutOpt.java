package com.ss.android.ugc.aweme.feed.mensa.config;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("jx_mensa_tail_layout_opt")
/* loaded from: classes37.dex */
public final class JxTailLayoutOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(291));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
