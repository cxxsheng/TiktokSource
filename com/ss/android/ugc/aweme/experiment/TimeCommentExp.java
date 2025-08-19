package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("time_comment_exp")
/* loaded from: classes18.dex */
public final class TimeCommentExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(353));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }
}
