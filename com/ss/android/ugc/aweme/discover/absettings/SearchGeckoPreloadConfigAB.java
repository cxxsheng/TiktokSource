package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.search.components.model.GeckoPreloadChannel;
import com.ss.android.ugc.aweme.search.components.model.GeckoPreloadConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_predownload_config")
/* loaded from: classes20.dex */
public final class SearchGeckoPreloadConfigAB {

    @Group(isDefault = true, value = "空配置")
    public static final GeckoPreloadConfig LIZ = new GeckoPreloadConfig();
    public static final Lazy LIZIZ;

    static {
        GeckoPreloadConfig geckoPreloadConfig = new GeckoPreloadConfig();
        GeckoPreloadChannel geckoPreloadChannel = new GeckoPreloadChannel();
        geckoPreloadChannel.setChannel("fe_lynx_main_v2_high");
        geckoPreloadChannel.setPriority(3);
        GeckoPreloadChannel geckoPreloadChannel2 = new GeckoPreloadChannel();
        geckoPreloadChannel2.setChannel("fe_lynx_main_search_card_v1");
        geckoPreloadChannel2.setPriority(3);
        GeckoPreloadChannel geckoPreloadChannel3 = new GeckoPreloadChannel();
        geckoPreloadChannel3.setChannel("fe_lynx_main_search_card_v2");
        geckoPreloadChannel3.setPriority(3);
        GeckoPreloadChannel geckoPreloadChannel4 = new GeckoPreloadChannel();
        geckoPreloadChannel4.setChannel("fe_lynx_main_user_card_vertical");
        geckoPreloadChannel4.setPriority(3);
        geckoPreloadConfig.setGeckoChannel(CollectionsKt__CollectionsKt.listOf((Object[]) new GeckoPreloadChannel[]{geckoPreloadChannel, geckoPreloadChannel2, geckoPreloadChannel3, geckoPreloadChannel4}));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(90));
    }
}
