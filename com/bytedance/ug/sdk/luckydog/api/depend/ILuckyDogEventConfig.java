package com.bytedance.ug.sdk.luckydog.api.depend;

import android.os.Bundle;
import com.bytedance.ug.sdk.luckydog.api.model.MonitorEvent;
import com.bytedance.ug.sdk.luckydog.service.ILuckyCatReportADLogResultCallback;
import com.bytedance.ug.sdk.luckydog.service.model.LuckyCatXReportADLogParams;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyDogEventConfig {
    void LIZ(Bundle bundle);

    void onALogEvent(int i, String str, String str2, Throwable th);

    void onAppLogEvent(String str, JSONObject jSONObject);

    void onMonitorEvent(MonitorEvent monitorEvent);

    void onSecurityEvent(int i, String str);

    void reportADLog(String str, LuckyCatXReportADLogParams luckyCatXReportADLogParams, ILuckyCatReportADLogResultCallback iLuckyCatReportADLogResultCallback);
}
