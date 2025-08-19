package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

@SettingsKey("tools_ai_creation_preLoad_requestcnt_opt_ids_list")
/* loaded from: classes.dex */
public final class AICreationPreloadRequestCountOptimzationConfig {

    @Group(isDefault = true, value = "默认")
    public static final HashMap<String, Double> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AICreationPreloadRequestCountOptimzationConfig$value$2) new Function0<Map<String, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.property.AICreationPreloadRequestCountOptimzationConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Integer> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            HashMap<String, Double> map = AICreationPreloadRequestCountOptimzationConfig.LIZ;
            HashMap<String, Double> map2 = (HashMap) settingsManager.getValueSafely("tools_ai_creation_preLoad_requestcnt_opt_ids_list", HashMap.class, map);
            if (map2 != null) {
                map = map2;
            }
            Set<Map.Entry<String, Double>> setEntrySet = map.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Pair pair = TuplesKt.to(entry.getKey(), Integer.valueOf((int) ((Number) entry.getValue()).doubleValue()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
    });
}
