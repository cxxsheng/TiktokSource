package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_trigger_load_more_remain_count")
/* loaded from: classes13.dex */
public final class SearchLoadMoreRemainsAB {

    @Group("默认值")
    public static final Map<String, Double> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(454));

    @JvmStatic
    public static final int LIZ(String key) {
        Double d;
        Double d2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (SearchAbPreloadExp.LIZIZ) {
            Map map = (Map) LIZIZ.getValue();
            if (map == null || (d2 = (Double) map.get(key)) == null) {
                return 0;
            }
            return (int) d2.doubleValue();
        }
        Map map2 = (Map) ABManager.getInstance().getValueSafely(true, "search_trigger_load_more_remain_count", 31744, Map.class, LIZ);
        if (map2 == null || (d = (Double) map2.get(key)) == null) {
            return 0;
        }
        return (int) d.doubleValue();
    }
}
