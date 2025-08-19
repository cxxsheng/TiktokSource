package com.bytedance.android.xr.xrsdk_api.business;

import com.bytedance.android.xr.xrsdk_api.model.MsgCacheModel;
import com.bytedance.android.xr.xrsdk_api.model.VoipSEISyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes31.dex */
public interface IXrRTCMsgAbility {
    void addMessageObservable(IXrMsgObservable iXrMsgObservable);

    boolean containMessageObservable(IXrMsgObservable iXrMsgObservable);

    ConcurrentLinkedQueue<MsgCacheModel> getRtmMessageCache();

    void onSEIDataReceive(String str);

    void removeMessageObservable(IXrMsgObservable iXrMsgObservable);

    void sendRTMMessage(String str, String str2, List<Long> list, XrMsgModel xrMsgModel);

    void sendSEIMessage(VoipSEISyncInfo voipSEISyncInfo);
}
