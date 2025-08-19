package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("search_entrance_poi_conf")
/* loaded from: classes18.dex */
public final class SearchEntrancePoiConfSettings {
    public static final SearchEntrancePoiConfSettings INSTANCE = new SearchEntrancePoiConfSettings();
    public static final Map<String, SearchEntrancePoiConfig> LIZ;
    public static final Map<String, SearchEntrancePoiConfig> LIZIZ;
    public static final Map<String, Object> LIZJ;
    public static final Lazy LIZLLL;

    static {
        SearchEntrancePoiConfig searchEntrancePoiConfig = new SearchEntrancePoiConfig();
        searchEntrancePoiConfig.setInnerStreamSelfEnterFrom("homepage_fresh_video_detail");
        SearchEntrancePoiConfig searchEntrancePoiConfig2 = new SearchEntrancePoiConfig();
        searchEntrancePoiConfig2.setInnerStreamSelfEnterFrom("homepage_life_video_detail");
        SearchEntrancePoiConfig searchEntrancePoiConfig3 = new SearchEntrancePoiConfig();
        searchEntrancePoiConfig3.setInnerStreamSelfEnterFrom("life_dual_idpt_video_detail");
        searchEntrancePoiConfig3.setInnerStreamShouldAppendEnterFromSecond(true);
        LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("homepage_fresh", searchEntrancePoiConfig), TuplesKt.to("homepage_life", searchEntrancePoiConfig2), TuplesKt.to("life_dual_idpt", searchEntrancePoiConfig3));
        LIZIZ = new LinkedHashMap();
        Map<String, Object> linkedHashMap = (Map) SettingsManager.getInstance().getValueSafely("search_entrance_poi_conf", Map.class, null);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        LIZJ = linkedHashMap;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(351));
    }

    public final SearchEntrancePoiConfig getSearchEntrancePoiConfig(String str) {
        if (str == null) {
            return null;
        }
        Map<String, SearchEntrancePoiConfig> map = LIZIZ;
        if (map.containsKey(str)) {
            return (SearchEntrancePoiConfig) ((LinkedHashMap) map).get(str);
        }
        Map<String, Object> map2 = LIZJ;
        if (map2.containsKey(str)) {
            try {
                Lazy lazy = LIZLLL;
                SearchEntrancePoiConfig searchEntrancePoiConfig = (SearchEntrancePoiConfig) ((Gson) lazy.getValue()).fromJson(((Gson) lazy.getValue()).toJson(map2.get(str)), new TypeToken<SearchEntrancePoiConfig>() { // from class: X.0e1D
                }.getType());
                if (searchEntrancePoiConfig != null) {
                    LIZIZ.put(str, searchEntrancePoiConfig);
                    return searchEntrancePoiConfig;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.sea313", "gseaentpoicon", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("SearchEntrancePoiConf", e.toString());
            }
        }
        return LIZ.get(str);
    }
}
