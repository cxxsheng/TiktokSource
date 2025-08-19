package com.bytedance.android.livesdk.performance;

import X.C904730ZUm;
import com.bytedance.android.livesdk.config.LIVE_ADAPTIVE_GRADING_CONFIG;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AddAdaptiveGradingParamKt {
    public static final LiveRequest.Builder addAdaptiveGradingParam(LiveRequest.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        C904730ZUm value = LIVE_ADAPTIVE_GRADING_CONFIG.INSTANCE.getValue();
        int iLJFF = value.LJFF();
        builder.getClass();
        int i = -1;
        if (iLJFF < 0 || iLJFF > 255) {
            iLJFF = -1;
        }
        builder.LJIIZILJ = iLJFF;
        int iLJI = value.LJI();
        if (iLJI < 0 || iLJI > 100) {
            iLJI = -1;
        }
        builder.LJIJ = iLJI;
        int iLJII = value.LJII();
        if (iLJII >= 0 && iLJII <= 100) {
            i = iLJII;
        }
        builder.LJIJI = i;
        float fLJIIIIZZ = value.LJIIIIZZ();
        float[] fArr = {value.LJIIJJI(), fLJIIIIZZ};
        float[] fArr2 = null;
        if (fArr[0] >= fLJIIIIZZ) {
            fArr = null;
        }
        builder.LJIL = fArr;
        float fLJIIIZ = value.LJIIIZ();
        float[] fArr3 = {value.LJIIL(), fLJIIIZ};
        if (fArr3[0] >= fLJIIIZ) {
            fArr3 = null;
        }
        builder.LJJ = fArr3;
        float fLJIIJ = value.LJIIJ();
        float[] fArr4 = {value.LJIILIIL(), fLJIIJ};
        if (fArr4[0] < fLJIIJ) {
            fArr2 = fArr4;
        }
        builder.LJJI = fArr2;
        int iLJ = value.LJ();
        if (iLJ <= 0) {
            iLJ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        builder.LJIJJLI = iLJ;
        return builder;
    }
}
