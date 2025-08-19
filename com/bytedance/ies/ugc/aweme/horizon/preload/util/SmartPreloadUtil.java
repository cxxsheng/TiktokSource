package com.bytedance.ies.ugc.aweme.horizon.preload.util;

import com.bytedance.ies.ugc.aweme.photos.ab.SlidesSmartScrollSpeedPreloadAB;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesPreloadConfigExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes28.dex */
public final class SmartPreloadUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(28));

    public static int LIZ(int i, int i2) {
        if (i2 == 0) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return SlidesPreloadConfigExperiment.LIZ().getVerticalNextItemCount();
                    }
                    return SlidesSmartScrollSpeedPreloadAB.LIZ().getSlowVerticalPreloadCount();
                }
                return SlidesSmartScrollSpeedPreloadAB.LIZ().getFastVerticalPreloadCount();
            }
            return SlidesSmartScrollSpeedPreloadAB.LIZ().getNormalVerticalPreloadCount();
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return SlidesPreloadConfigExperiment.LIZ().getVerticalFirstPagePhotoCount();
                }
                return SlidesSmartScrollSpeedPreloadAB.LIZ().getSlowHorizontalPreloadCount();
            }
            return SlidesSmartScrollSpeedPreloadAB.LIZ().getFastHorizontalPreloadCount();
        }
        return SlidesSmartScrollSpeedPreloadAB.LIZ().getNormalHorizontalPreloadCount();
    }
}
