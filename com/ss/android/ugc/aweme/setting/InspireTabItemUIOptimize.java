package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("inspire_tab_item_ui_optimize")
/* loaded from: classes13.dex */
public final class InspireTabItemUIOptimize {
    public static final int INSPIRE_ITEM_EFFECT_EXTRA_INFO_1 = 1;
    public static final int INSPIRE_ITEM_EFFECT_EXTRA_INFO_2 = 2;
    public static final int INSPIRE_ITEM_VIEW_STRATEGY_1 = 1;
    public static final int INSPIRE_ITEM_VIEW_STRATEGY_2 = 2;
    public static final InspireTabItemUIOptimize INSTANCE = new InspireTabItemUIOptimize();

    @Group(isDefault = true, value = "线上")
    public static final InspireItemViewConfig DEFAULT = new InspireItemViewConfig(false, 0, 0);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(877));

    private final InspireItemViewConfig getValue() {
        return (InspireItemViewConfig) value$delegate.getValue();
    }

    public final boolean enableOptimize() {
        if (getValue().getEnable() && getValue().getItemViewStrategy() > 0) {
            return true;
        }
        return false;
    }

    public final boolean useItemEffectExtraInfo1() {
        if (getValue().getEnable() && getValue().getItemEffectExtraInfo() == 1) {
            return true;
        }
        return false;
    }

    public final boolean useItemEffectExtraInfo2() {
        if (getValue().getEnable() && getValue().getItemEffectExtraInfo() == 2) {
            return true;
        }
        return false;
    }

    public final boolean useItemViewStrategy1() {
        if (getValue().getEnable() && getValue().getItemViewStrategy() == 1) {
            return true;
        }
        return false;
    }

    public final boolean useItemViewStrategy2() {
        if (getValue().getEnable() && getValue().getItemViewStrategy() == 2) {
            return true;
        }
        return false;
    }
}
