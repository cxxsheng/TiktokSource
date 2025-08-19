package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ml_channel_pin_tab_exp")
/* loaded from: classes47.dex */
public final class MLTopTabPinExp {
    public static final MLTopTabPinExp LIZ = new MLTopTabPinExp();

    @Group("V1")
    public static final int LIZIZ = 1;

    @Group("V2")
    public static final int LIZJ = 2;

    @Group("V3")
    public static final int LIZLLL = 3;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((MLTopTabPinExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.abtest.MLTopTabPinExp$value$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_pin_tab_exp", 31744, 0));
            }
            return (Integer) callScope.getCallResult().value;
        }
    });
    public static final boolean LJFF;
    public static final boolean LJI;
    public static final boolean LJII;
    public static final boolean LJIIIIZZ;

    public static int LIZ() {
        return ((Number) LJ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if (LIZ() != 0) {
            z = true;
        } else {
            z = false;
        }
        LJFF = z;
        if (LIZ() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJI = z2;
        if (LIZ() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        LJII = z3;
        if (LIZ() != 3) {
            z4 = false;
        }
        LJIIIIZZ = z4;
    }
}
