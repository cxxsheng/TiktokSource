package com.ss.android.ugc.aweme.feed.controller.refactor.impl;

import X.C19948612uf;
import X.C595102Dq;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes.dex */
public final class FeedPerformanceReporter {
    public static final Map<String, Map<String, Object>> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedPerformanceReporter$staticCommentParams$2) new Function0<Map<String, ? extends Float>>() { // from class: com.ss.android.ugc.aweme.feed.controller.refactor.impl.FeedPerformanceReporter$staticCommentParams$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Float> invoke() {
            float fFloatValue;
            Object objLJFF;
            String string;
            Float floatOrNull;
            C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("static");
            if (c19948612ufLJIIL != null && (objLJFF = c19948612ufLJIIL.LJFF("overall_score", null)) != null && (string = objLJFF.toString()) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string)) != null) {
                fFloatValue = floatOrNull.floatValue();
            } else {
                fFloatValue = -0.0f;
            }
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("device_score", Float.valueOf(fFloatValue)));
        }
    });

    public static Map LIZ(String str) {
        Map<String, Object> mapRemove;
        if (str == null) {
            return null;
        }
        Map<String, Map<String, Object>> map = LIZ;
        synchronized (map) {
            mapRemove = map.remove(str);
        }
        if (mapRemove == null) {
            return null;
        }
        mapRemove.putAll((Map) LIZIZ.getValue());
        return mapRemove;
    }
}
