package com.ss.android.ugc.aweme.ad.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ad_comment_refresh_disable_exp")
/* loaded from: classes13.dex */
public final class AdCommentRefreshDisableExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(358));

    @JvmStatic
    public static final boolean LIZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
