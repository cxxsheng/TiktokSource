package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("tmg_feed_game_ui_config")
/* loaded from: classes28.dex */
public final class FeedDirectPlayGameUiConfigSettings {

    @Group(isDefault = true)
    public static final FeedDirectPlayGameUiConfig LIZ = new FeedDirectPlayGameUiConfig(true, true, true, false, "#000000", "#161616", "#000000", "#000000", CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.34f), Float.valueOf(0.0f), Float.valueOf(0.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.7f), Float.valueOf(0.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.34f), Float.valueOf(0.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.5f)), CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f)}), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.65f), Float.valueOf(0.85f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.54545456f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(0.8f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f)), CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f)), 48, 88, 88, 280, 254, 254, "取消订阅", "不感兴趣", "", "", "", "#FFFFFF", "#FFFFFF", 0.12f, 1.0f, "#FFFFFF", "#161823", 1.0f, 1.0f, "立即前往", "查看详情");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(496));

    public static FeedDirectPlayGameUiConfig LIZ() {
        return (FeedDirectPlayGameUiConfig) LIZIZ.getValue();
    }
}
