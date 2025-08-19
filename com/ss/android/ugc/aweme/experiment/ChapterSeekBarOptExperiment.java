package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("publish_chapter_bar_up_opt")
/* loaded from: classes28.dex */
public final class ChapterSeekBarOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(174));

    public static boolean LIZ() {
        if (LIZIZ() == 1 || LIZIZ() == 3) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZJ() {
        if (LIZIZ() != 3 && LIZIZ() != 2) {
            return false;
        }
        return true;
    }
}
