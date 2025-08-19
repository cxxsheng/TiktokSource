package com.ss.android.ugc.aweme.dsp;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public final class DspLargeFontUtils {
    public static final Lazy LIZ;
    public static final float LIZIZ;
    public static final float LIZJ;

    static {
        float scale;
        float fLIZ;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(206));
        LIZ = lazy;
        IDspLargeFontHelper iDspLargeFontHelper = (IDspLargeFontHelper) lazy.getValue();
        if (iDspLargeFontHelper != null) {
            scale = iDspLargeFontHelper.getScale();
        } else {
            scale = 1.0f;
        }
        LIZIZ = scale;
        IDspLargeFontHelper iDspLargeFontHelper2 = (IDspLargeFontHelper) lazy.getValue();
        if (iDspLargeFontHelper2 != null) {
            fLIZ = iDspLargeFontHelper2.LIZ();
        } else {
            fLIZ = 1.3f;
        }
        LIZJ = fLIZ;
    }
}
