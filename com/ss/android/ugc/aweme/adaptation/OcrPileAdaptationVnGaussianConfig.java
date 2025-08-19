package com.ss.android.ugc.aweme.adaptation;

import X.C20278314Gc;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("ocr_pile_adaptation_vn_gaussian_config")
/* loaded from: classes28.dex */
public final class OcrPileAdaptationVnGaussianConfig {

    @Group(isDefault = true)
    public static final C20278314Gc LIZ = new C20278314Gc(false, 0, false, 0, 0.0f, "", 0.5f, 0.0f, 1.0f, 1.0f, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(69));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(70));

    public static C20278314Gc LIZ() {
        return (C20278314Gc) LIZIZ.getValue();
    }
}
