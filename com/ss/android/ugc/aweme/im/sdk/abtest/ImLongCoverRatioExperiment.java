package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_long_cover_ratio")
/* loaded from: classes6.dex */
public final class ImLongCoverRatioExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(301));

    public static boolean LIZ(float f, float f2) {
        if (f <= 0.0f || f2 / f < ((Number) LIZ.getValue()).floatValue()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(float f, float f2) {
        if (f2 <= 0.0f || f / f2 < ((Number) LIZ.getValue()).floatValue()) {
            return false;
        }
        return true;
    }
}
