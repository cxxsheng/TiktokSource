package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1715400udD;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_conv_cell_smart_preload_config")
/* loaded from: classes29.dex */
public final class ConvCellSmartPredictConfig {

    @Group(isDefault = true, value = "对照组")
    public static final C1715400udD LIZ = new C1715400udD(false, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(507));

    public static boolean LIZ() {
        return ((C1715400udD) LIZIZ.getValue()).LJ();
    }

    public static boolean LIZIZ() {
        return ((C1715400udD) LIZIZ.getValue()).LJFF();
    }
}
