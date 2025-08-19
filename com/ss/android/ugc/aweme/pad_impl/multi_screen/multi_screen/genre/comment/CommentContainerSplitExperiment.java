package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment;

import X.C1068910doU;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("libra_pad_container_comment_split")
/* loaded from: classes33.dex */
public final class CommentContainerSplitExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(476));

    @JvmStatic
    public static final boolean LIZ() {
        if (C1068910doU.LIZIZ.LJ()) {
            return false;
        }
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            return false;
        }
        return true;
    }
}
