package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C558200Lo7;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_wallpaper_config_setting")
/* loaded from: classes6.dex */
public final class IMWallpaperConfigSetting {

    @Group(isDefault = true, value = "默认打开")
    public static final C558200Lo7 LIZ = new C558200Lo7();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(296));

    public static C558200Lo7 LIZ() {
        return (C558200Lo7) LIZIZ.getValue();
    }
}
