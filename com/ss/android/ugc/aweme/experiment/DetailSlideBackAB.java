package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("detail_slide_back_style")
/* loaded from: classes6.dex */
public final class DetailSlideBackAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS310S0000000_13.get$arr$(97));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
