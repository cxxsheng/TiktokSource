package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_only_see_once_experiment")
/* loaded from: classes31.dex */
public final class IMOnlySeeOnceExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(292));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
