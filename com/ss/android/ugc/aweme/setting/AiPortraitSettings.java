package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("aigc_library_message")
/* loaded from: classes2.dex */
public final class AiPortraitSettings {
    public static final AiPortraitSettings INSTANCE = new AiPortraitSettings();

    @Group(isDefault = true, value = "默认")
    public static final AiPortraitSettingsConfig DEFAULT = new AiPortraitSettingsConfig("", "", "", "", "");
    public static final Lazy settings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(533));

    @JvmStatic
    public static /* synthetic */ void getSettings$annotations() {
    }

    public static final AiPortraitSettingsConfig getSettings() {
        return (AiPortraitSettingsConfig) settings$delegate.getValue();
    }
}
