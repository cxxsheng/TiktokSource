package com.ss.android.ugc.aweme.dsp.guide.frequencycontrol;

import X.C12YE;
import X.C12YF;
import com.ss.android.ugc.aweme.dsp.common.arch.BaseFrequencyControl;
import com.ss.android.ugc.aweme.settings.MiniOptConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class MiniLunaProfileCardGuideFC extends BaseFrequencyControl {
    public static final Lazy<MiniLunaProfileCardGuideFC> h = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(461));

    /* JADX WARN: Illegal instructions before constructor call */
    public MiniLunaProfileCardGuideFC() {
        long jLIZIZ;
        long jLIZ;
        Lazy lazy = MiniOptConfig.LIZIZ;
        C12YF c12yfLIZIZ = ((C12YE) lazy.getValue()).LIZIZ();
        if (c12yfLIZIZ != null) {
            jLIZIZ = c12yfLIZIZ.LIZIZ();
        } else {
            jLIZIZ = 2;
        }
        C12YF c12yfLIZIZ2 = ((C12YE) lazy.getValue()).LIZIZ();
        if (c12yfLIZIZ2 != null) {
            jLIZ = c12yfLIZIZ2.LIZ();
        } else {
            jLIZ = 1;
        }
        super(jLIZIZ, jLIZ);
    }
}
