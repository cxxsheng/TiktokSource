package com.bytedance.bdp.serviceapi.defaults.timeline;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface BdpTimelineService extends IBdpService {
    void bizPathTimeline(String str, JSONObject jSONObject);

    boolean isNeedReportAfterSample(String str, JSONObject jSONObject);
}
