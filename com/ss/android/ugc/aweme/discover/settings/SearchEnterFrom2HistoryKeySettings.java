package com.ss.android.ugc.aweme.discover.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_history_keys")
/* loaded from: classes.dex */
public final class SearchEnterFrom2HistoryKeySettings {

    @Group(isDefault = true)
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_order_center_ecom_brand_channel", "ecom_brand_history"), TuplesKt.to("search_order_center_mix_department_store", "mix_department_store"), TuplesKt.to("search_order_center_mix_3c_digital", "mix_3c_digital"), TuplesKt.to("search_order_center_mix_home_decoration", "mix_home_decoration"), TuplesKt.to("search_order_center_mix_beauty_makeup", "mix_beauty_makeup"), TuplesKt.to("search_order_center_mix_clothes_shoes", "mix_clothes_shoes"), TuplesKt.to("search_order_center_mix_jewelry_ornament", "mix_jewelry_ornament"), TuplesKt.to("search_order_center_mix_mother_baby", "mix_mother_baby"), TuplesKt.to("search_order_center_mix_book_education", "mix_book_education"), TuplesKt.to("search_order_center_mix_local_product", "mix_local_product"), TuplesKt.to("search_order_center_mix_tea_wenwan", "mix_tea_wenwan"), TuplesKt.to("search_order_center_mix_secondhand_product", "mix_secondhand_product"), TuplesKt.to("search_order_center_mix_quality_goods", "mix_quality_goods"), TuplesKt.to("search_order_center_mix_origin_selected", "mix_origin_selected"), TuplesKt.to("search_order_center_mix_global_imports", "mix_global_imports"), TuplesKt.to("search_order_center_mix_full_commodity", "mix_full_commodity"), TuplesKt.to("search_order_center_category_page", "category_page"), TuplesKt.to("search_order_center_supermarket_pop_mall", "market_search_channel"), TuplesKt.to("search_order_center_supermarket_retail_mall", "market_search_channel"), TuplesKt.to("search_live_product", "search_live_product"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchEnterFrom2HistoryKeySettings$value$2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.discover.settings.SearchEnterFrom2HistoryKeySettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Map<String, String> map = SearchEnterFrom2HistoryKeySettings.LIZ;
            Map<String, ? extends String> map2 = (Map) settingsManager.getValueSafely("search_history_keys", Map.class, map);
            if (map2 == null) {
                Map<String, String> map3 = SearchEnterFrom2HistoryKeySettings.LIZ;
                return map;
            }
            return map2;
        }
    });

    public static Map LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            return (Map) LIZIZ.getValue();
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("search_history_keys", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }
}
