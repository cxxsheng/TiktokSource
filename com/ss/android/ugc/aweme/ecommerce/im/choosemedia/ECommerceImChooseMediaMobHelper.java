package com.ss.android.ugc.aweme.ecommerce.im.choosemedia;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS20S2000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ECommerceImChooseMediaMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String scene, String errorMsg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("ecom_im_media_choose", new ALambdaS20S2000000_6(errorMsg, scene, 2));
    }
}
