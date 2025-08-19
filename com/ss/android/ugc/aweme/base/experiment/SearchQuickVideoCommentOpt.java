package com.ss.android.ugc.aweme.base.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_qucik_video_comment_opt")
/* loaded from: classes15.dex */
public final class SearchQuickVideoCommentOpt {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(18));
        LIZ = lazy;
        int iIntValue = ((Number) lazy.getValue()).intValue();
        boolean z = true;
        if (iIntValue != 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
