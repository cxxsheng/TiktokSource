package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_conversation_online_dot_opt_strategy")
/* loaded from: classes29.dex */
public final class ABTestTitleBarActiveLocationOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(141));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
