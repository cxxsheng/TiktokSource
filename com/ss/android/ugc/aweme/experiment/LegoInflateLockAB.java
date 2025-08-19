package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("lego_inflate_lock_opt")
/* loaded from: classes28.dex */
public final class LegoInflateLockAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(BuildConfig.VERSION_CODE));

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
