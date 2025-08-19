package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_trigger_double_column_load_more_remain_count")
/* loaded from: classes.dex */
public final class SearchDoubleColumnLoadMoreRemainsAB {

    @Group("默认值")
    public static final Map<String, Double> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchDoubleColumnLoadMoreRemainsAB$value$2) new Function0<Map<String, ? extends Double>>() { // from class: com.ss.android.ugc.aweme.discover.absettings.SearchDoubleColumnLoadMoreRemainsAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Double> invoke() {
            return (Map) ABManager.getInstance().getValueSafely(true, "search_trigger_double_column_load_more_remain_count", 31744, Map.class, SearchDoubleColumnLoadMoreRemainsAB.LIZ);
        }
    });

    @JvmStatic
    public static final int LIZ(String key) {
        Double d;
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) ABManager.getInstance().getValueSafely(true, "search_trigger_double_column_load_more_remain_count", 31744, Map.class, LIZ);
        if (map != null && (d = (Double) map.get(key)) != null) {
            return (int) d.doubleValue();
        }
        return 0;
    }
}
