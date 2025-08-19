package com.ss.android.account.adapter;

import X.InterfaceC802540VTl;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class MonitorAdapter implements InterfaceC802540VTl {
    @Override // X.InterfaceC802540VTl
    public final void LIZ(long j, String str) {
        AppLog.setUserId(j);
        AppLog.setSessionKey(str);
    }

    @Override // X.InterfaceC802540VTl
    public void onEvent(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.account.adapter.MonitorAdapter", "com.ss.android.account.adapter.MonitorAdapter", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
