package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_privacy_setting_underage_disable_toast")
/* loaded from: classes48.dex */
public final class ImPrivacyToastSetting {
    public static final ImPrivacyToastSetting INSTANCE = new ImPrivacyToastSetting();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true)
    public static OptionConfig f60default;
    public static final Lazy value$delegate;

    public final OptionConfig getDefault() {
        return f60default;
    }

    public final String getValue() {
        return (String) value$delegate.getValue();
    }

    static {
        OptionConfig optionConfig = new OptionConfig();
        optionConfig.setEveryone("根据实名认证信息，本选项暂未开放");
        f60default = optionConfig;
        value$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS349S0000000_51.get$arr$(222));
    }

    public final void setDefault(OptionConfig optionConfig) {
        Intrinsics.checkNotNullParameter(optionConfig, "<set-?>");
        f60default = optionConfig;
    }
}
