package com.ss.android.ugc.aweme.discover.absettings.press;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_poi_strict_compare_params_list_settings")
/* loaded from: classes20.dex */
public final class SearchPoiStrictCompareParamsListSettings {

    @Group(isDefault = true, value = "默认检测列表")
    public static final String[] LIZ = {"cursor", "search_source", "extra_comment_search", "query_correct_type", "previous_searchid", "pre_search_id", "hot_search", "enter_from", "enter_from_second", "keyword", "large_font_mode", "search_session_id", "client_server_params", "client_server_pass_for_once", "is_from_life_7page", "is_part_show_status", "life_channel", "life_theme", "mall_city_code", "origin_enter_from", "sale_channel", "client_engine_extra", "client_history_need_store", "client_server_extra", "life_groupon_track_param", "common_trans_info"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchPoiStrictCompareParamsListSettings$checkList$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.discover.absettings.press.SearchPoiStrictCompareParamsListSettings$checkList$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = SearchPoiStrictCompareParamsListSettings.LIZ;
            ?? r0 = (Object[]) settingsManager.getValueSafely("search_poi_strict_compare_params_list_settings", String[].class, strArr);
            if (r0 == 0) {
                String[] strArr2 = SearchPoiStrictCompareParamsListSettings.LIZ;
            } else {
                strArr = r0;
            }
            return ArraysKt___ArraysKt.toList(strArr);
        }
    });
}
