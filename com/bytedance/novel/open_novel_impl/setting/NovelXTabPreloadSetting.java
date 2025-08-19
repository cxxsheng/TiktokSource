package com.bytedance.novel.open_novel_impl.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

@SettingsKey("homepage_novel_channel_preload_config")
/* loaded from: classes46.dex */
public final class NovelXTabPreloadSetting {
    public static final NovelXTabPreloadSetting LIZ = new NovelXTabPreloadSetting();

    @Group(isDefault = true, value = "default")
    public static final NovelChannelTabPreloadConfig LIZIZ = new NovelChannelTabPreloadConfig(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(61));

    public static NovelChannelTabPreloadConfig LIZ() {
        return (NovelChannelTabPreloadConfig) LIZJ.getValue();
    }
}
