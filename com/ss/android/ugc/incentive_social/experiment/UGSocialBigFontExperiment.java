package com.ss.android.ugc.incentive_social.experiment;

import X.C21620319cc;
import X.C775280UMp;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_ug_social_large_font_adaptation")
/* loaded from: classes13.dex */
public final class UGSocialBigFontExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(979));

    public static boolean LIZIZ() {
        if (C21620319cc.LIZIZ.LIZ() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static float LIZ() {
        int i = C775280UMp.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return 1.15f;
        }
        return 1.0f;
    }
}
