package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_group_ai_detail_opt_setting")
/* loaded from: classes.dex */
public final class ImGroupAiDetailOptSetting {

    @Group(isDefault = true)
    public static final int DEFAULT = 1;
    public static final ImGroupAiDetailOptSetting INSTANCE = new ImGroupAiDetailOptSetting();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((ImGroupAiDetailOptSetting$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupAiDetailOptSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_group_ai_detail_opt_setting", 1));
        }
    });

    private final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final boolean isEnable() {
        if (getValue() == 1) {
            return true;
        }
        return false;
    }
}
