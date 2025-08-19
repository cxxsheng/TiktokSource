package com.ss.android.ugc.aweme.pad_impl.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("pad_bottom_tab_mutli_screen_opt")
/* loaded from: classes37.dex */
public final class PadBottomTabMultiScreenOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(550));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
