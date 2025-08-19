package com.ss.android.ugc.aweme.search.abtest.settings;

import X.C013I;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.life.api.GuessSearchConfig;
import com.ss.android.ugc.aweme.search.life.api.LifeMallConfig;
import com.ss.android.ugc.aweme.search.life.api.SugConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_transfer_poi_conf")
/* loaded from: classes20.dex */
public final class LifeMallSearchSettings {
    public static final LifeMallSearchSettings LIZ = new LifeMallSearchSettings();
    public static final Map<String, LifeMallConfig> LIZIZ;
    public static final Map<String, LifeMallConfig> LIZJ;
    public static final Map<String, Object> LIZLLL;
    public static final Lazy LJ;

    static {
        LifeMallConfig lifeMallConfig = new LifeMallConfig();
        lifeMallConfig.setShowGuess(true);
        GuessSearchConfig guessSearchConfig = new GuessSearchConfig();
        guessSearchConfig.setBusinessTd("30120");
        lifeMallConfig.setGuessSearchConfig(guessSearchConfig);
        SugConfig sugConfig = new SugConfig();
        sugConfig.setSugSource("poi_page");
        lifeMallConfig.setSugConfig(sugConfig);
        lifeMallConfig.setSugConfig(null);
        LifeMallConfig lifeMallConfig2 = new LifeMallConfig();
        lifeMallConfig2.setShowGuess(true);
        GuessSearchConfig guessSearchConfig2 = new GuessSearchConfig();
        guessSearchConfig2.setBusinessTd("90140");
        guessSearchConfig2.setPd("poi_service");
        guessSearchConfig2.setCount(9);
        lifeMallConfig2.setGuessSearchConfig(guessSearchConfig2);
        SugConfig sugConfig2 = new SugConfig();
        sugConfig2.setSugSource("poi_service");
        lifeMallConfig2.setSugConfig(sugConfig2);
        lifeMallConfig2.setSugConfig(null);
        LifeMallConfig lifeMallConfig3 = new LifeMallConfig();
        lifeMallConfig3.setShowGuess(false);
        SugConfig sugConfig3 = new SugConfig();
        sugConfig3.setSugSource("poi_service");
        lifeMallConfig3.setSugConfig(sugConfig3);
        lifeMallConfig3.setSugConfig(null);
        LifeMallConfig lifeMallConfig4 = new LifeMallConfig();
        lifeMallConfig4.setShowGuess(false);
        LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("poi_page", lifeMallConfig), TuplesKt.to("homepage_fresh_search_tab", lifeMallConfig2), TuplesKt.to("general_search_second", lifeMallConfig3), TuplesKt.to("search_result_second", lifeMallConfig3), TuplesKt.to("life_activity", lifeMallConfig4));
        LIZJ = new LinkedHashMap();
        Map<String, Object> linkedHashMap = (Map) SettingsManager.getInstance().getValueSafely("search_transfer_poi_conf", Map.class, null);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        LIZLLL = linkedHashMap;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(582));
    }

    public final LifeMallConfig LIZ(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        String enterFromSecond;
        String lifePageConfigKey = null;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            enterFromSecond = searchEnterParam.getEnterFromSecond();
            lifePageConfigKey = searchEnterParam.getLifePageConfigKey();
        } else {
            enterSearchFrom = null;
            enterFromSecond = null;
        }
        return LIZJ(enterSearchFrom, enterFromSecond, lifePageConfigKey);
    }

    public static LifeMallConfig LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        Map<String, LifeMallConfig> map = LIZJ;
        if (map.containsKey(str)) {
            return (LifeMallConfig) ((LinkedHashMap) map).get(str);
        }
        Map<String, Object> map2 = LIZLLL;
        if (map2.containsKey(str)) {
            try {
                Lazy lazy = LJ;
                LifeMallConfig lifeMallConfig = (LifeMallConfig) ((Gson) lazy.getValue()).fromJson(((Gson) lazy.getValue()).toJson(map2.get(str)), new TypeToken<LifeMallConfig>() { // from class: X.0gL5
                }.getType());
                if (lifeMallConfig != null) {
                    LIZJ.put(str, lifeMallConfig);
                    return lifeMallConfig;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.set1.lif43", "glifmalcon", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("SearchCommand", e.toString());
            }
        }
        return LIZIZ.get(str);
    }

    public final LifeMallConfig LIZJ(String str, String str2, String str3) {
        LifeMallConfig lifeMallConfigLIZIZ;
        if (TextUtils.equals(str, "life_mall_channel") && !C013I.LIZ) {
            return null;
        }
        if (TextUtils.isEmpty(str3) || (lifeMallConfigLIZIZ = LIZIZ(str3)) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('-');
            sb.append(str2);
            LifeMallConfig lifeMallConfigLIZIZ2 = LIZIZ(StringBuilderCache.release(sb));
            if (lifeMallConfigLIZIZ2 == null) {
                return LIZIZ(str);
            }
            return lifeMallConfigLIZIZ2;
        }
        return lifeMallConfigLIZIZ;
    }
}
