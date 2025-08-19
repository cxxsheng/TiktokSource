package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_preset_effect_model_fix")
/* loaded from: classes.dex */
public final class PresetEffectModelFix {

    @Group(isDefault = true, value = "不优化")
    public static final boolean DISABLE = false;

    @Group("优化")
    public static final boolean ENABLED = true;
    public static final PresetEffectModelFix INSTANCE = new PresetEffectModelFix();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_preset_effect_model_fix", 31744, false);
    }
}
