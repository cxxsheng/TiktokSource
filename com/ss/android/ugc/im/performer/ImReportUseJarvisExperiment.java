package com.ss.android.ugc.im.performer;

import X.C1737930vDY;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_report_use_jarvis_experiment")
/* loaded from: classes29.dex */
public final class ImReportUseJarvisExperiment {

    @Group("线上对照")
    public static final C1737930vDY LIZ = new C1737930vDY(false, 0, 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(749));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(748));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static C1737930vDY LIZIZ() {
        return (C1737930vDY) LIZIZ.getValue();
    }
}
