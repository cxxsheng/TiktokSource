package com.bytedance.novel.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("novel_sdk_url_common_config")
/* loaded from: classes13.dex */
public final class NovelUrlHostCommonSetting {
    public static final NovelUrlHostCommonSetting LIZ = new NovelUrlHostCommonSetting();

    @Group(isDefault = true, value = "default")
    public static final NovelUrlHostCommonConfig LIZIZ = new NovelUrlHostCommonConfig("api.fanqiesdk.com");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(145));
}
