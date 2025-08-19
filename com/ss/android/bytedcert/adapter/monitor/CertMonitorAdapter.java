package com.ss.android.bytedcert.adapter.monitor;

import com.ss.android.cert.manager.ablity.ICertMonitorConfig;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class CertMonitorAdapter implements ICertMonitorConfig {
    @Override // com.ss.android.cert.manager.ablity.ICertMonitorConfig
    public int getAppId() {
        return AppLog.getAppId();
    }

    @Override // com.ss.android.cert.manager.ablity.ICertMonitorConfig
    public void onEvent(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.bytedcert.adapter.monitor.CertMonitorAdapter", "com.ss.android.bytedcert.adapter.monitor.CertMonitorAdapter", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
