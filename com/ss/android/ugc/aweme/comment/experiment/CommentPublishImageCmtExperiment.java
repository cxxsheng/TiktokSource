package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("comment_image_publish_entrance_style")
/* loaded from: classes18.dex */
public final class CommentPublishImageCmtExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(143));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ() == 1 && !CommentPublishImageFlowStyleExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ() == 4 && !CommentPublishImageFlowStyleExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (LIZ() == 3 && !CommentPublishImageFlowStyleExperiment.LIZ()) {
            return true;
        }
        return false;
    }
}
