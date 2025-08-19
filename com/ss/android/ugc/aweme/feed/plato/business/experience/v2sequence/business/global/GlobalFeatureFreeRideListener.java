package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global;

import X.AbstractC8145030a;
import X.C02FP;
import X.C030C;
import X.C030M;
import X.C030Z;
import X.C795602wx;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FeatureFreeRideListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GlobalFeatureFreeRideListener implements FeatureFreeRideListener {
    public static final Map<String, Map<String, GlobalFeatureConfig>> LIZIZ = new LinkedHashMap();

    public static GlobalFeatureFreeRideListener LIZIZ() {
        return new GlobalFeatureFreeRideListener();
    }

    static {
        GlobalFeatureConfigMap globalFeatureConfigMap = GlobalFeatureConfigAB.LIZ;
        for (GlobalFeatureConfig globalFeatureConfig : (List) GlobalFeatureConfigAB.LIZIZ.getValue()) {
            if (globalFeatureConfig.getSequenceName() != null) {
                Map<String, Map<String, GlobalFeatureConfig>> map = LIZIZ;
                Map<String, GlobalFeatureConfig> linkedHashMap = map.get(globalFeatureConfig.getSequenceName());
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                    map.put(globalFeatureConfig.getSequenceName(), linkedHashMap);
                }
                Set<String> pathStr = globalFeatureConfig.getPathStr();
                if (pathStr != null) {
                    Iterator<T> it = pathStr.iterator();
                    while (it.hasNext()) {
                        linkedHashMap.put(it.next(), globalFeatureConfig);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FeatureFreeRideListener
    public final void LIZ(C030M context) {
        GlobalFeatureConfig globalFeatureConfig;
        Set<String> features;
        Object objLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Map map = (Map) ((LinkedHashMap) LIZIZ).get(context.LIZJ);
        if (map != null && (globalFeatureConfig = (GlobalFeatureConfig) map.get(context.LIZ)) != null && (features = globalFeatureConfig.getFeatures()) != null) {
            for (Object obj : features) {
                C030Z c030z = C030C.LIZIZ.get(obj);
                if (c030z != null && (objLIZ = c030z.c.LIZ(c030z.b, new C02FP(Integer.valueOf(context.LIZIZ)))) != null) {
                    c030z.a.LIZ(objLIZ);
                }
                AbstractC8145030a abstractC8145030a = C795602wx.LIZ.get(obj);
                if (abstractC8145030a != null) {
                    abstractC8145030a.LJIIIZ(context);
                }
            }
        }
    }
}
