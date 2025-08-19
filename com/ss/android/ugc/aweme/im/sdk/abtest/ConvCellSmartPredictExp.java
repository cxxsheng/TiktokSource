package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C14PT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_conv_cell_smart_predict")
/* loaded from: classes37.dex */
public final class ConvCellSmartPredictExp {

    @Group(isDefault = true, value = "对照组")
    public static final C14PT LIZ = new C14PT(false, 0.0f, 0, false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(371));

    public static boolean LIZ() {
        return ((C14PT) LIZIZ.getValue()).LIZIZ();
    }

    public static float LIZIZ() {
        Lazy lazy = ConvCellSmartPredictThreshold.LIZ;
        if (((Number) lazy.getValue()).floatValue() > 0.0f) {
            return ((Number) lazy.getValue()).floatValue();
        }
        return ((C14PT) LIZIZ.getValue()).LJFF();
    }
}
