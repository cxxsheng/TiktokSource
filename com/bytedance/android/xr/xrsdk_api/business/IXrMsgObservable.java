package com.bytedance.android.xr.xrsdk_api.business;

import com.bytedance.android.xr.xrsdk_api.model.VoipSEISyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;

/* loaded from: classes31.dex */
public interface IXrMsgObservable {
    void onRTMMsgSendResult(long j, int i, String str);

    void onReceiveRTMInfo(XrMsgModel xrMsgModel, String str, boolean z);

    void onReceiveSEISyncInfo(VoipSEISyncInfo voipSEISyncInfo, boolean z);
}
