package com.bytedance.im.core.model.metrics;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NetworkMetricStatics {
    public final Map<Integer, SingleNetworkMetric> LIZ;

    public final SingleNetworkMetric LIZ() {
        Iterator<Map.Entry<Integer, SingleNetworkMetric>> it = this.LIZ.entrySet().iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            SingleNetworkMetric value = it.next().getValue();
            i += value.LIZ;
            i2 += value.LIZIZ;
            i3 += value.LIZJ;
        }
        return new SingleNetworkMetric(i, i2, i3, Math.max(0, (i - i2) - i3), this.LIZ.keySet());
    }

    public NetworkMetricStatics(Map<Integer, SingleNetworkMetric> metricsMap) {
        Intrinsics.checkNotNullParameter(metricsMap, "metricsMap");
        this.LIZ = metricsMap;
    }
}
