package com.bytedance.ug.sdk.luckyhost;

import X.InterfaceC1160060gBV;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.settings.LuckyDogInitOptimizerAB;
import kotlin.Lazy;

/* loaded from: classes19.dex */
public final class LuckyInitOptimizer implements InterfaceC1160060gBV {
    @Override // X.InterfaceC1160060gBV
    public boolean enableOptimize() {
        Lazy lazy = LuckyDogInitOptimizerAB.LIZ;
        if (((Number) LuckyDogInitOptimizerAB.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
