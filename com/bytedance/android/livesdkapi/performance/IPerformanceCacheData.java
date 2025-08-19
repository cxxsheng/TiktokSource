package com.bytedance.android.livesdkapi.performance;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public interface IPerformanceCacheData {
    long getRoomId();

    boolean isDataValid();

    void resetStreamType();

    void setupPrefDataForStart(long j, boolean z);

    void setupPrefDataForStop(double d, JSONObject jSONObject, Map<String, Long> map, long j);

    void setupReportParams(Map<String, String> map);
}
