package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("search_vision_question_enable")
/* loaded from: classes9.dex */
public final class ScanQuestionEnableExp {
    public static final Lazy LIZ;

    public static final boolean isOpen() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    static {
        new ScanQuestionEnableExp();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(45));
    }
}
