package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_exchange_image_camera_album_type")
/* loaded from: classes29.dex */
public final class ImExchangeImageCameraAlbumTypeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(552));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1 && ImStoryChangeShowExperiment.LIZ(null, 3)) {
            return true;
        }
        return false;
    }
}
