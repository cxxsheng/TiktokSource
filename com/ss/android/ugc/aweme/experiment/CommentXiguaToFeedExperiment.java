package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("xigua_feed_comment_experiment")
/* loaded from: classes18.dex */
public final class CommentXiguaToFeedExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(344));

    @JvmStatic
    public static final boolean LIZ(boolean z) {
        if (!((Boolean) LIZ.getValue()).booleanValue() && !z) {
            return false;
        }
        return true;
    }
}
