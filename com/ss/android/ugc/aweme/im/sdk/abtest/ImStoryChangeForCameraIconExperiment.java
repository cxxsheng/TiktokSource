package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_exchange_image_input_camera")
/* loaded from: classes29.dex */
public final class ImStoryChangeForCameraIconExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(585));

    public static boolean LIZ(String str) {
        if (((Number) LIZ.getValue()).intValue() == 1 && ImStoryChangeShowExperiment.LIZ(str, 2)) {
            return true;
        }
        return false;
    }
}
