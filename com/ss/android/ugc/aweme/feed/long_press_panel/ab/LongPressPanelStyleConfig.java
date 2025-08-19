package com.ss.android.ugc.aweme.feed.long_press_panel.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("lpp_style_mode")
/* loaded from: classes18.dex */
public final class LongPressPanelStyleConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(401));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 0) {
            return true;
        }
        return false;
    }
}
