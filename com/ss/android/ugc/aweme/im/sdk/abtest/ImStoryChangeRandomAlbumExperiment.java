package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_exchange_image_random")
/* loaded from: classes29.dex */
public final class ImStoryChangeRandomAlbumExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(586));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() != 1 || (((Number) ImExchangeImageCameraAlbumTypeExp.LIZ.getValue()).intValue() == 2 && ImStoryChangeShowExperiment.LIZ(null, 3))) {
            return false;
        }
        return true;
    }
}
