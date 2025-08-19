package com.ss.android.download.api.runtime;

import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IAdSDKMonitorProvider {

    public static final class DefaultImpls {
    }

    SDKMonitor registerSDKMonitor(int i, String str, Map<String, String> map, List<String> list, List<String> list2);

    void ttMonitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2);

    void ttMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void ttMonitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2);

    void ttMonitorStatusRate(String str, int i, JSONObject jSONObject);
}
