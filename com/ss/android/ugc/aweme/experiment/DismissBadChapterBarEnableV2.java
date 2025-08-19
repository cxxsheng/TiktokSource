package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("dismiss_bad_chapter_bar_with_new_strategy_enable")
/* loaded from: classes28.dex */
public final class DismissBadChapterBarEnableV2 {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(181));
        LIZ = lazy;
        boolean z2 = true;
        if (((Number) lazy.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() != 3) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
