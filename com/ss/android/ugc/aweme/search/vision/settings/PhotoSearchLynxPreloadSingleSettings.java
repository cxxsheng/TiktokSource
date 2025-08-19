package com.ss.android.ugc.aweme.search.vision.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("photo_search_lynx_preload_single_config")
/* loaded from: classes20.dex */
public final class PhotoSearchLynxPreloadSingleSettings {

    @Group(isDefault = true)
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ecom_photo_search_product_detail_low_price_main_picture", "photo_single"), TuplesKt.to("ecom_photo_search_product_detail_low_price_component", "photo_single"), TuplesKt.to("ecom_photo_search_cart_similar_single", "photo_single"), TuplesKt.to("ecom_photo_search_cart_similar_more", "photo_single"), TuplesKt.to("ecom_photo_search_video_first_card_bottom", "photo_single"), TuplesKt.to("ecom_photo_search_video_inner_trend", "photo_single"), TuplesKt.to("ecom_photo_search_live_bags", "photo_single"), TuplesKt.to("ecom_photo_search_feed_card", "photo_single"), TuplesKt.to("ecom_photo_search_feed_click_more", "photo_single"), TuplesKt.to("ecom_photo_search_shop_window_feed", "photo_single"), TuplesKt.to("ecom_photo_search_shop_feed_bid", "photo_single"), TuplesKt.to("ecom_photo_search_shop_hot_goods", "photo_single"), TuplesKt.to("ecom_photo_search_shop_lower_goods", "photo_single"), TuplesKt.to("product_detail_address_not_support", "photo_single"), TuplesKt.to("product_detail_sold_out", "photo_single"), TuplesKt.to("live_sold_out_find_similar", "photo_single"), TuplesKt.to("ecom_photo_search_goods_limit_multi_sku", "photo_single"), TuplesKt.to("ecom_photo_search_goods_limit_single_sku", "photo_single"), TuplesKt.to("ecom_photo_search_out_sale_have_notice", "photo_single"), TuplesKt.to("ecom_photo_search_out_sale_no_notice", "photo_single"), TuplesKt.to("ecom_photo_search_submit_selected_sold_out", "photo_single"), TuplesKt.to("ecom_photo_search_submit_all_sold_out", "photo_single"), TuplesKt.to("ecom_photo_search_live_product_long_press", "photo_single"), TuplesKt.to("ecom_photo_search_video_slide_up", "photo_single"), TuplesKt.to("order_cannot_buy_find_similar", "photo_single"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(894));

    public static boolean LIZ(String entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Map map = (Map) LIZIZ.getValue();
        if (map != null && map.containsKey(entrance)) {
            return true;
        }
        return false;
    }
}
