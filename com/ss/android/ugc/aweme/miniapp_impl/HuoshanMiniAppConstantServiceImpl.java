package com.ss.android.ugc.aweme.miniapp_impl;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppConstantService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class HuoshanMiniAppConstantServiceImpl implements IMiniAppConstantService {
    public static final a Companion = new a();
    public static final Map<String, String> scenes = MapsKt__MapsKt.mapOf(TuplesKt.to("FEED_PLAY", "233041"), TuplesKt.to("FEED_CARD", "233040"), TuplesKt.to("HOMEPAGE", "231036"), TuplesKt.to("PERSONAL_HOMEPAGE_MP", "231036"), TuplesKt.to("SETTING_PAGE", "231001"), TuplesKt.to("SCHEME", "231002"), TuplesKt.to("SCAN", "231002"), TuplesKt.to("PERSONAL_COLLECTION", "231003"), TuplesKt.to("SOLID_ENTRANCE", "231008"), TuplesKt.to("IN_MP", "231009"), TuplesKt.to("BACK_MP", "231010"), TuplesKt.to("MP_CENTER_MP", "231012"), TuplesKt.to("ORDER_ENTRANCE", "231013"), TuplesKt.to("PUBLISH_ANCHOR_POINT", "231014"), TuplesKt.to("PUBLISH_PAGE", "231017"), TuplesKt.to("DESKTOP", "231020"), TuplesKt.to("LOCAL_TEST", "231021"), TuplesKt.to("MP_ASSISTANT", "231022"), TuplesKt.to("GAME_STATION", "231023"), TuplesKt.to("WONDER_LAND", "231024"), TuplesKt.to("COUPONS", "231025"), TuplesKt.to("NOTICE_DROPDOWN", "231026"), TuplesKt.to("GENERAL_SEARCH_MICROAPP", "232001"), TuplesKt.to("GENERAL_SEARCH_ECOMMERCE", "232001"), TuplesKt.to("SEARCH_RESULT", "232001"), TuplesKt.to("GENERAL_SEARCH_ALADDIN", "232002"), TuplesKt.to("IXIGUA_FULL_SCREEN_PLAYER", "232003"), TuplesKt.to("GENERAL_SEARCH_MICRO_TOUTIAO", "232004"), TuplesKt.to("HOMEPAGE_HOT_IN_VIDEO_TAG", "233001"), TuplesKt.to("HOMEPAGE_HOT_COMMENT_PAGE", "233002"), TuplesKt.to("PERSONAL_HOMEPAGE_ELITE", "233003"), TuplesKt.to("OTHERS_HOMEPAGE_ELITE", "233003"), TuplesKt.to("VERTICAL_HASHTAG", "233004"), TuplesKt.to("POI_DETAIL", "233005"), TuplesKt.to("ENTERTAINMENT_DETAIL", "233006"), TuplesKt.to("OTHERS_HOMEPAGE", "233007"), TuplesKt.to("EVENT_PAGE", "233008"), TuplesKt.to("LIVE_ANCHOR", "233039"), TuplesKt.to("LIVE_IN_LIVE_LINK", "233010"), TuplesKt.to("LIVE_IN_LIVE_CARD", "233010"), TuplesKt.to("LIVE_BANNER", "233011"), TuplesKt.to("LIVE_COM_COMPONENT", "233012"), TuplesKt.to("HOMEPAGE_BOTTOM", "233015"), TuplesKt.to("CHAT", "234001"), TuplesKt.to("QRCODE_SHARE_SHARE_WECHAT", "234002"), TuplesKt.to("QRCODE_SHARE_SHARE_MOMENTS", "234003"), TuplesKt.to("QRCODE_SHARE_SHARE_QQ", "234004"), TuplesKt.to("QRCODE_SHARE_SHARE_QZONE", "234005"), TuplesKt.to("SHARE_TOKEN", "234008"), TuplesKt.to("AD", "235001"), TuplesKt.to("AD_SITE", "235002"), TuplesKt.to("BANNER", "236001"), TuplesKt.to("TAG", "236002"), TuplesKt.to("PUSH", "236003"), TuplesKt.to("NOTICE", "236004"), TuplesKt.to("MAGIC", "236005"), TuplesKt.to("BUSINESS_NOTICE", "236006"), TuplesKt.to("PERSONAL_HOMEPAGE_BANNER", "236007"), TuplesKt.to("FULL_SCREEN_CARD", "237001"), TuplesKt.to("OTHERS_HOMEPAGE_STORE_ENTRANCE", "237002"), TuplesKt.to("PERSONAL_HOMEPAGE_STORE_ENTRANCE", "237002"), TuplesKt.to("STORE_CARD", "237003"), TuplesKt.to("LIVE_PRODUCT_LIST", "237004"), TuplesKt.to("LIVE_LIVE_CART_CARD", "237005"), TuplesKt.to("DYNAMIC_ANCHOR", "233023"), TuplesKt.to("BOTTOM_RELATED_VIDEO", "233024"), TuplesKt.to("MY_MINIAPP", "231001"), TuplesKt.to("GLOBAL_SCAN", "231002"), TuplesKt.to("GLOBAL_SEARCH", "232001"), TuplesKt.to("FEED_DETAIL", "233001"), TuplesKt.to("FEED_COMMENT_DETAIL", "233002"), TuplesKt.to("COMPANY_PAGE", "233003"), TuplesKt.to("IM_ENTRY", "234001"), TuplesKt.to("WEI_CHAT", "234002"), TuplesKt.to("WEI_CHAT_MOMENTS", "234003"), TuplesKt.to("QQ", "234004"), TuplesKt.to("QQ_ZONE", "234005"), TuplesKt.to("SPLASH", "235001"), TuplesKt.to("AD_FEED", "235002"), TuplesKt.to("AD_LINK", "235003"), TuplesKt.to("HOME_PAGE", "237002"), TuplesKt.to("HOME_PAGE_BAR", "233015"), TuplesKt.to("LIVE_ANCHOR_POINT", "233039"), TuplesKt.to("ALADDIN", "232002"), TuplesKt.to("IXIGUA", "232003"), TuplesKt.to("IXIGUA_RECOMMEND", "233032"), TuplesKt.to("IXIGUA_MIX", "233033"), TuplesKt.to("TEST_ENV", "239999"));

    public static final class a {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppConstantService
    public String getV8PluginName() {
        return "com.ss.android.ugc.aweme.v8";
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppConstantService
    public String getScene(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SchemaInfo.Companion companion = SchemaInfo.Companion;
        String str = scenes.get(key);
        if (str == null) {
            str = "";
        }
        companion.updateScene(str);
        return str;
    }
}
