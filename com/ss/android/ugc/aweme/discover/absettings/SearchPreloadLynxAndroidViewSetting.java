package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_preload_lynx_android_view_config")
/* loaded from: classes20.dex */
public final class SearchPreloadLynxAndroidViewSetting {

    @Group(isDefault = true, value = "空配置")
    public static final SearchPreloadAndroidViewConfigList LIZ = new SearchPreloadAndroidViewConfigList();
    public static final Lazy LIZIZ;

    static {
        SearchPreloadAndroidViewConfigList searchPreloadAndroidViewConfigList = new SearchPreloadAndroidViewConfigList();
        searchPreloadAndroidViewConfigList.setAsync(1);
        SearchPreloadAndroidViewConfig searchPreloadAndroidViewConfig = new SearchPreloadAndroidViewConfig();
        searchPreloadAndroidViewConfig.setTagName("search-video");
        searchPreloadAndroidViewConfig.setAmount(2);
        SearchPreloadAndroidViewConfig searchPreloadAndroidViewConfig2 = new SearchPreloadAndroidViewConfig();
        searchPreloadAndroidViewConfig2.setTagName("search-live");
        searchPreloadAndroidViewConfig2.setAmount(1);
        SearchPreloadAndroidViewConfig searchPreloadAndroidViewConfig3 = new SearchPreloadAndroidViewConfig();
        searchPreloadAndroidViewConfig3.setTagName("search-horizontal");
        searchPreloadAndroidViewConfig3.setAmount(1);
        searchPreloadAndroidViewConfigList.setLynxView(CollectionsKt__CollectionsKt.listOf((Object[]) new SearchPreloadAndroidViewConfig[]{searchPreloadAndroidViewConfig, searchPreloadAndroidViewConfig2, searchPreloadAndroidViewConfig3}));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(112));
    }
}
