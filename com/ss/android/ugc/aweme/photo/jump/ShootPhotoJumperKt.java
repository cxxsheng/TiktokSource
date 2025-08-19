package com.ss.android.ugc.aweme.photo.jump;

import X.C684990Qn8;
import X.C697930RJc;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.TakePhotoService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ShootPhotoJumperKt {
    public static final TakePhotoService.TakePhotoConfig LIZ(C697930RJc c697930RJc) {
        Intrinsics.checkNotNullParameter(c697930RJc, "<this>");
        ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(c697930RJc, 318);
        TakePhotoService.TakePhotoConfig.Builder builder = new TakePhotoService.TakePhotoConfig.Builder();
        aLambdaS900S0100000_16.invoke(builder);
        return new TakePhotoService.TakePhotoConfig(builder);
    }

    public static final Ratio LIZIZ(com.ss.android.ugc.aweme.shortvideo.record.Ratio ratio) {
        Intrinsics.checkNotNullParameter(ratio, "<this>");
        int i = C684990Qn8.LIZ[ratio.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return Ratio.RATIO_9_TO_16;
                }
                throw new NoWhenBranchMatchedException();
            }
            return Ratio.RATIO_3_TO_4;
        }
        return Ratio.RATIO_1_TO_1;
    }
}
