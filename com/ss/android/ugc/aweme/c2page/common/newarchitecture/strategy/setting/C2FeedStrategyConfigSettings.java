package com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("dcfeed_strategy_config")
/* loaded from: classes.dex */
public final class C2FeedStrategyConfigSettings {
    public static final HashMap<String, HashMap<String, Object>> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((C2FeedStrategyConfigSettings$value$2) new Function0<Map<String, ? extends Map<String, ? extends Object>>>() { // from class: com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.setting.C2FeedStrategyConfigSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Map<String, ? extends Object>> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            HashMap<String, HashMap<String, Object>> map = C2FeedStrategyConfigSettings.LIZ;
            Map<String, ? extends Map<String, ? extends Object>> map2 = (Map) settingsManager.getValueSafely("dcfeed_strategy_config", Map.class, null);
            if (map2 == null) {
                return null;
            }
            return map2;
        }
    });

    public static HashMap LIZ(String eventType) {
        Map<? extends String, ? extends Object> map;
        Map<? extends String, ? extends Object> map2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        HashMap<String, HashMap<String, Object>> map3 = LIZ;
        HashMap<String, Object> map4 = map3.get(eventType);
        if (map4 == null) {
            map4 = new HashMap<>();
            Lazy lazy = LIZIZ;
            Map map5 = (Map) lazy.getValue();
            if (map5 != null && (map2 = (Map) map5.get("global_strategy_config_layer")) != null) {
                map4.putAll(map2);
            }
            Map map6 = (Map) lazy.getValue();
            if (map6 != null && (map = (Map) map6.get(eventType)) != null) {
                map4.putAll(map);
            }
            map3.put(eventType, map4);
        }
        return map4;
    }
}
