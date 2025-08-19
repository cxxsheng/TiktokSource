package com.bytedance.im.core.metric;

import com.bytedance.im.core.model.metrics.SingleNetworkMetric;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public final class NetworkMetricCollect {
    public static final NetworkMetricCollect LIZ = new NetworkMetricCollect();
    public static final ConcurrentHashMap<Integer, SingleNetworkMetric> LIZIZ = new ConcurrentHashMap<>();

    public static SingleNetworkMetric LIZ(int i) {
        ConcurrentHashMap<Integer, SingleNetworkMetric> concurrentHashMap = LIZIZ;
        SingleNetworkMetric singleNetworkMetric = concurrentHashMap.get(Integer.valueOf(i));
        if (singleNetworkMetric != null) {
            return singleNetworkMetric;
        }
        SingleNetworkMetric singleNetworkMetric2 = new SingleNetworkMetric(0, 0, 0, 0, null);
        concurrentHashMap.put(Integer.valueOf(i), singleNetworkMetric2);
        return singleNetworkMetric2;
    }
}
