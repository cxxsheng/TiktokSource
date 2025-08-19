package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.ClientMetricType;
import java.util.Map;

/* loaded from: classes37.dex */
public class MetricsInfo {
    public final ClientMetricType LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final Map<String, String> LIZLLL;

    public MetricsInfo(ClientMetricType clientMetricType, String str, long j) {
        this(clientMetricType, str, j, null);
    }

    public MetricsInfo(ClientMetricType clientMetricType, String str, long j, Map<String, String> map) {
        this.LIZ = clientMetricType;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = map;
    }
}
