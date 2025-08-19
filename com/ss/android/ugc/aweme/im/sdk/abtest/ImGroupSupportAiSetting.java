package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_group_ai_safe_setting")
/* loaded from: classes29.dex */
public final class ImGroupSupportAiSetting {

    @Group(isDefault = true)
    public static final int DEFAULT = 1;
    public static final ImGroupSupportAiSetting INSTANCE = new ImGroupSupportAiSetting();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(562));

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
