package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_demote_unread_count_after_x_days")
/* loaded from: classes29.dex */
public final class DemoteExpiredSessionExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(509));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
