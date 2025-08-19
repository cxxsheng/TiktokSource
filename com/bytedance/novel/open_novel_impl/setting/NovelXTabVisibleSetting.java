package com.bytedance.novel.open_novel_impl.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

@SettingsKey("homepage_novel_channel_visible_config")
/* loaded from: classes46.dex */
public final class NovelXTabVisibleSetting {
    public static final NovelXTabVisibleSetting LIZ = new NovelXTabVisibleSetting();

    @Group(isDefault = true, value = "default")
    public static final NovelXTabVisibleConfig LIZIZ = new NovelXTabVisibleConfig();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(62));
}
