package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_tickle_open")
/* loaded from: classes29.dex */
public final class IMTickleExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(356));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
