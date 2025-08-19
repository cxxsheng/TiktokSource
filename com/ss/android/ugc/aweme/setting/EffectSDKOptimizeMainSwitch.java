package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("effect_sdk_optimize_main_switch")
/* loaded from: classes.dex */
public final class EffectSDKOptimizeMainSwitch {
    public static final EffectSDKOptimizeMainSwitch INSTANCE = new EffectSDKOptimizeMainSwitch();

    @Group(isDefault = true, value = "使用")
    public static final boolean OPEN = true;

    @JvmStatic
    public static final boolean open() {
        return ABManager.getInstance().getBooleanValue(true, "effect_sdk_optimize_main_switch", 31744, true);
    }
}
