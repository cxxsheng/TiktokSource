package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("opt_draw_leak_v1")
/* loaded from: classes.dex */
public final class OptDrawLeakV1 {

    @Group(isDefault = true, value = "关")
    public static final Map<String, Double> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((OptDrawLeakV1$config$2) new Function0<Map<String, Double>>() { // from class: com.ss.android.ugc.aweme.experiment.OptDrawLeakV1$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, Double> invoke() {
            ABManager aBManager = ABManager.getInstance();
            Map<String, Double> map = OptDrawLeakV1.LIZ;
            Map<String, Double> map2 = (Map) aBManager.getValueSafely(true, "opt_draw_leak_v1", 31744, Map.class, map);
            if (map2 == null) {
                Map<String, Double> map3 = OptDrawLeakV1.LIZ;
                return map;
            }
            return map2;
        }
    });

    public static int LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Double d = (Double) ((Map) LIZIZ.getValue()).get(scene);
        if (d != null) {
            return (int) d.doubleValue();
        }
        return 0;
    }
}
