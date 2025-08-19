package com.ss.android.ugc.aweme.framework;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_life_mall_tab_config")
/* loaded from: classes20.dex */
public final class SearchTabLifeMallSettings {
    public static final List<TabFeedModel> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new TabFeedModel("poi", "团购", 7), new TabFeedModel("life_service_live", "直播", 16), new TabFeedModel("life_service_video", "视频", 22));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(370));
}
