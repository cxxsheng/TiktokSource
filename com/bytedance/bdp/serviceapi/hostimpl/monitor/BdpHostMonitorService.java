package com.bytedance.bdp.serviceapi.hostimpl.monitor;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface BdpHostMonitorService extends IBdpService {
    void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);
}
