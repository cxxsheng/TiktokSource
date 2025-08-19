package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("comment_SR_ratio")
/* loaded from: classes18.dex */
public final class CommentSRRatioExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(156));

    @JvmStatic
    public static final int LIZ() {
        float fFloatValue = ((Number) LIZ.getValue()).floatValue();
        if (fFloatValue == 1.1f) {
            return 4;
        }
        if (fFloatValue == 1.2f) {
            return 8;
        }
        if (fFloatValue == 1.3f) {
            return 16;
        }
        if (fFloatValue == 1.4f) {
            return 32;
        }
        if (fFloatValue == 1.5f) {
            return 1;
        }
        if (fFloatValue == 2.0f) {
            return 2;
        }
        return 32768;
    }
}
