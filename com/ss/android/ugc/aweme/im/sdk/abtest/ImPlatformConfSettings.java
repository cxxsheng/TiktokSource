package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_platform_config_settings")
/* loaded from: classes29.dex */
public final class ImPlatformConfSettings {

    @Group(isDefault = true, value = "默认6h过期")
    public static final ConfSetting LIZ = new ConfSetting(21600000, 21600000, 21600000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(575));

    public static ConfSetting LIZ() {
        return (ConfSetting) LIZIZ.getValue();
    }
}
