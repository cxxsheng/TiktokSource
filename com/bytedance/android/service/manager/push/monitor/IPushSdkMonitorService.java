package com.bytedance.android.service.manager.push.monitor;

import X.C0HN3;
import android.content.Context;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface IPushSdkMonitorService extends C0HN3 {
    boolean curIsDau();

    boolean curIsTransmit();

    void initOnApplication(Context context);

    void onActivityDepthsDeviceStatus(JSONObject jSONObject);

    void onActivityStartResult(boolean z, int i, String str, String str2, String str3, long j, String str4);

    void onActivityStartReturnValue(String str, JSONObject jSONObject, int i);

    void onBadgeOperateFailed(int i, Integer num, String str);

    void onBadgeOperateSuccess(int i, Integer num);

    void onContentRequest(String str, int i, int i2);

    void onContentShow(String str, String str2, int i);

    void onInvalidMrDepths(Context context, List<String> list);

    void onKeepAliveFrom(String str, String str2, int i);

    void onLaunchEvent(boolean z, boolean z2, long j, long j2, int i, int i2, String str);

    void onMessageArrive(long j);

    void onMessageShow(long j, long j2);

    void onProcessStartEvent(boolean z, boolean z2, long j, long j2, int i, int i2, String str, boolean z3);

    void onProfileIdOperateResult(int i, int i2, int i3, long j, String str);

    @Override // X.C0HN3
    /* synthetic */ void onRequestFailed(String str, String str2, String str3, String str4, long j);

    @Override // X.C0HN3
    /* synthetic */ void onRequestFailed(String str, String str2, String str3, String str4, long j, JSONObject jSONObject);

    @Override // X.C0HN3
    /* synthetic */ void onRequestSuccess(String str, String str2, String str3, long j);

    @Override // X.C0HN3
    /* synthetic */ void onRequestSuccess(String str, String str2, String str3, long j, JSONObject jSONObject);

    void onTokenRetry(int i, String str);

    void onTokenRetryResult(int i, boolean z, String str);

    void onTransmitStrategyRequest();
}
