package com.bytedance.retrofit2;

import org.json.JSONObject;

/* loaded from: classes41.dex */
public interface LegacyLogRecorder {
    void generateOldFormatLog(JSONObject jSONObject);

    void setAccountRetryCallbackDuration(long j);

    void setBdTuringCallbackDuration(long j);

    void setKernelDns(long j);

    void setKernelPush(long j);

    void setKernelReceiveBody(long j);

    void setKernelSend(long j);

    void setKernelTCPConnect(long j);

    void setKernelTTFB(long j);

    void setKernelTls(long j);

    void setKernelTotal(long j);

    void setNetworkKernelRawRequestLog(String str);

    void setRequestEnd(long j);

    void setRequestEndAppResumeState(long j);
}
