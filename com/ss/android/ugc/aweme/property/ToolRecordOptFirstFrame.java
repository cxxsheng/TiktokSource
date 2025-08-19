package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("tool_record_beauty_opti_first_frame")
/* loaded from: classes9.dex */
public final class ToolRecordOptFirstFrame {
    public static boolean LIZ = true;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(396));

    @JvmStatic
    public static final boolean LIZ() {
        Lazy lazy = LIZIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            if (LIZ) {
                LIZ = false;
            } else {
                return true;
            }
        } else if (((Number) lazy.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
