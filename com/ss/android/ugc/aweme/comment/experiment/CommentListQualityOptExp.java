package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

@ABKey("comment_list_quality_opt_exp")
/* loaded from: classes48.dex */
public final class CommentListQualityOptExp {

    @Group(isDefault = true, value = "线上")
    public static final CommentQualityOptConfig LIZ = new CommentQualityOptConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(167));

    public static boolean LIZ() {
        Integer asyncInflate;
        CommentQualityOptConfig commentQualityOptConfig = (CommentQualityOptConfig) LIZIZ.getValue();
        if (commentQualityOptConfig != null && (asyncInflate = commentQualityOptConfig.getAsyncInflate()) != null && asyncInflate.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer clickAnimate;
        CommentQualityOptConfig commentQualityOptConfig = (CommentQualityOptConfig) LIZIZ.getValue();
        if (commentQualityOptConfig != null && (clickAnimate = commentQualityOptConfig.getClickAnimate()) != null && clickAnimate.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        Integer qualityOpt;
        CommentQualityOptConfig commentQualityOptConfig = (CommentQualityOptConfig) LIZIZ.getValue();
        if (commentQualityOptConfig != null && (qualityOpt = commentQualityOptConfig.getQualityOpt()) != null && qualityOpt.intValue() == 1) {
            return true;
        }
        return false;
    }
}
