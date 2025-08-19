package com.ss.android.ugc.appdownload.impl;

import X.InterfaceC19579511cE;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadMonitorLogSender implements InterfaceC19579511cE {
    public void sendMonitorLog(String eventName, JSONObject monitorLogJson) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(monitorLogJson, "monitorLogJson");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, monitorLogJson, "com.ss.android.ugc.appdownload.impl.DownloadMonitorLogSender", "com.ss.android.ugc.appdownload.impl.DownloadMonitorLogSender", "sendMonitorLog", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
