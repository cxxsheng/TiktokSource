package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_predict_request_ack_timeout_config")
/* loaded from: classes20.dex */
public final class SearchPredictRequestAckTimeoutExperiment {

    @Group(isDefault = true, value = "对照组")
    public static final Map<String, Map<String, Map<String, Integer>>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("smart", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default", MapsKt__MapsKt.mapOf(TuplesKt.to("server", 60), TuplesKt.to("client", 50))))), TuplesKt.to("press", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default", MapsKt__MapsKt.mapOf(TuplesKt.to("server", 7), TuplesKt.to("client", 5))))), TuplesKt.to("vos_soft_vad", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default", MapsKt__MapsKt.mapOf(TuplesKt.to("server", 7), TuplesKt.to("client", 5))))), TuplesKt.to("specific", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default", MapsKt__MapsKt.mapOf(TuplesKt.to("server", 7), TuplesKt.to("client", 5))))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(555));

    public static int LIZ(String prefetchType, String searchSource) {
        Map map;
        Number number;
        Integer numValueOf;
        Map map2;
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Object obj = ((Map) LIZIZ.getValue()).get(prefetchType);
        Object obj2 = null;
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            Object obj3 = map.get(searchSource);
            if (obj3 == null) {
                obj3 = map.get("default");
            }
            if ((obj3 instanceof Map) && (map2 = (Map) obj3) != null) {
                obj2 = map2.get("client");
            }
            if ((obj2 instanceof Number) && (number = (Number) obj2) != null && (numValueOf = Integer.valueOf(number.intValue())) != null) {
                return numValueOf.intValue();
            }
            return 5;
        }
        return 5;
    }
}
