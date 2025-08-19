package com.ss.android.ugc.aweme.miniapp_impl;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppConstantService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class DouyinMiniAppConstantServiceImpl implements IMiniAppConstantService {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("FEED_PLAY", "023041"), TuplesKt.to("FEED_CARD", "023040"), TuplesKt.to("HOMEPAGE", "021036"), TuplesKt.to("PERSONAL_HOMEPAGE_MP", "021036"), TuplesKt.to("SETTING_PAGE", "021001"), TuplesKt.to("SCHEME", "021002"), TuplesKt.to("SCAN", "021002"), TuplesKt.to("PERSONAL_COLLECTION", "021003"), TuplesKt.to("SOLID_ENTRANCE", "021008"), TuplesKt.to("IN_MP", "021009"), TuplesKt.to("BACK_MP", "021010"), TuplesKt.to("MP_CENTER_MP", "021012"), TuplesKt.to("ORDER_ENTRANCE", "021013"), TuplesKt.to("PUBLISH_ANCHOR_POINT", "021014"), TuplesKt.to("PUBLISH_PAGE", "021017"), TuplesKt.to("DESKTOP", "021020"), TuplesKt.to("LOCAL_TEST", "021021"), TuplesKt.to("MP_ASSISTANT", "021022"), TuplesKt.to("GAME_STATION", "021023"), TuplesKt.to("WONDER_LAND", "021024"), TuplesKt.to("COUPONS", "021025"), TuplesKt.to("NOTICE_DROPDOWN", "021026"), TuplesKt.to("GENERAL_SEARCH_MICROAPP", "022001"), TuplesKt.to("GENERAL_SEARCH_ECOMMERCE", "022001"), TuplesKt.to("SEARCH_RESULT", "022001"), TuplesKt.to("GENERAL_SEARCH_ALADDIN", "022002"), TuplesKt.to("IXIGUA_FULL_SCREEN_PLAYER", "022003"), TuplesKt.to("GENERAL_SEARCH_MICRO_TOUTIAO", "022004"), TuplesKt.to("HOMEPAGE_HOT_IN_VIDEO_TAG", "023001"), TuplesKt.to("HOMEPAGE_HOT_COMMENT_PAGE", "023002"), TuplesKt.to("PERSONAL_HOMEPAGE_ELITE", "023003"), TuplesKt.to("OTHERS_HOMEPAGE_ELITE", "023003"), TuplesKt.to("VERTICAL_HASHTAG", "023004"), TuplesKt.to("POI_DETAIL", "023005"), TuplesKt.to("ENTERTAINMENT_DETAIL", "023006"), TuplesKt.to("OTHERS_HOMEPAGE", "023007"), TuplesKt.to("EVENT_PAGE", "023008"), TuplesKt.to("LIVE_ANCHOR", "023009"), TuplesKt.to("LIVE_IN_LIVE_LINK", "023010"), TuplesKt.to("LIVE_IN_LIVE_CARD", "023010"), TuplesKt.to("LIVE_BANNER", "023011"), TuplesKt.to("LIVE_COM_COMPONENT", "023012"), TuplesKt.to("HOMEPAGE_BOTTOM", "023015"), TuplesKt.to("CHAT", "024001"), TuplesKt.to("QRCODE_SHARE_SHARE_WECHAT", "024002"), TuplesKt.to("QRCODE_SHARE_SHARE_MOMENTS", "024003"), TuplesKt.to("QRCODE_SHARE_SHARE_QQ", "024004"), TuplesKt.to("QRCODE_SHARE_SHARE_QZONE", "024005"), TuplesKt.to("SHARE_TOKEN", "024008"), TuplesKt.to("AD", "025001"), TuplesKt.to("AD_SITE", "025002"), TuplesKt.to("BANNER", "026001"), TuplesKt.to("TAG", "026002"), TuplesKt.to("PUSH", "026003"), TuplesKt.to("NOTICE", "026004"), TuplesKt.to("MAGIC", "026005"), TuplesKt.to("BUSINESS_NOTICE", "026006"), TuplesKt.to("PERSONAL_HOMEPAGE_BANNER", "026007"), TuplesKt.to("FULL_SCREEN_CARD", "027001"), TuplesKt.to("OTHERS_HOMEPAGE_STORE_ENTRANCE", "027002"), TuplesKt.to("PERSONAL_HOMEPAGE_STORE_ENTRANCE", "027002"), TuplesKt.to("STORE_CARD", "027003"), TuplesKt.to("LIVE_PRODUCT_LIST", "027004"), TuplesKt.to("LIVE_LIVE_CART_CARD", "027005"), TuplesKt.to("DYNAMIC_ANCHOR", "023023"), TuplesKt.to("BOTTOM_RELATED_VIDEO", "023024"), TuplesKt.to("MY_MINIAPP", "021001"), TuplesKt.to("GLOBAL_SCAN", "021002"), TuplesKt.to("GLOBAL_SEARCH", "022001"), TuplesKt.to("FEED_DETAIL", "023001"), TuplesKt.to("FEED_COMMENT_DETAIL", "023002"), TuplesKt.to("COMPANY_PAGE", "023003"), TuplesKt.to("IM_ENTRY", "024001"), TuplesKt.to("WEI_CHAT", "024002"), TuplesKt.to("WEI_CHAT_MOMENTS", "024003"), TuplesKt.to("QQ", "024004"), TuplesKt.to("QQ_ZONE", "024005"), TuplesKt.to("SPLASH", "025001"), TuplesKt.to("AD_FEED", "025002"), TuplesKt.to("AD_LINK", "025003"), TuplesKt.to("HOME_PAGE", "027002"), TuplesKt.to("HOME_PAGE_BAR", "023015"), TuplesKt.to("LIVE_ANCHOR_POINT", "023009"), TuplesKt.to("ALADDIN", "022002"), TuplesKt.to("IXIGUA", "022003"), TuplesKt.to("IXIGUA_RECOMMEND", "023032"), TuplesKt.to("IXIGUA_MIX", "023033"), TuplesKt.to("TEST_ENV", "029999"));
    public static volatile DouyinMiniAppConstantServiceImpl LIZIZ;

    /* loaded from: classes12.dex */
    public static final class a {
    }

    public static DouyinMiniAppConstantServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (DouyinMiniAppConstantServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DouyinMiniAppConstantServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppConstantService
    public final String getV8PluginName() {
        return "com.ss.android.ugc.aweme.v8";
    }

    public static IMiniAppConstantService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppConstantService.class, false);
        if (serviceFromMap != null) {
            return (IMiniAppConstantService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppConstantService
    public final String getScene(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = LIZ.get(key);
        if (str == null) {
            str = "";
        }
        String strReplaceHotSoonScene = BdpApiUtils.replaceHotSoonScene(str);
        Intrinsics.checkNotNullExpressionValue(strReplaceHotSoonScene, "replaceHotSoonScene(...)");
        return strReplaceHotSoonScene;
    }
}
