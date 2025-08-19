package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("aigc_ugc_fusion_inspire_card_ui_optimize")
/* loaded from: classes2.dex */
public final class AigcUgcFusionInspireCardUiOptimize {

    @Group(isDefault = true, value = "默认，线上")
    public static final int DEFAULT = 0;
    public static final int INSPIRE_CARD_HAS_SHOOT_SAME = 2;
    public static final int INSPIRE_CARD_NO_SHOOT_SAME = 1;
    public static final AigcUgcFusionInspireCardUiOptimize INSTANCE = new AigcUgcFusionInspireCardUiOptimize();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(535));

    @JvmStatic
    public static /* synthetic */ void getValue$annotations() {
    }

    public static final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final boolean enableOptimize() {
        if (getValue() > 0) {
            return true;
        }
        return false;
    }

    public final boolean useHasShootSame() {
        if (getValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean useNoShootSame() {
        if (getValue() == 1) {
            return true;
        }
        return false;
    }
}
