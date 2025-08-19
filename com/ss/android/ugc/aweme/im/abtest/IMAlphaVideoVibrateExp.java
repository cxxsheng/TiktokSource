package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("im_alpha_video_vibrate")
/* loaded from: classes36.dex */
public final class IMAlphaVideoVibrateExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(548));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
