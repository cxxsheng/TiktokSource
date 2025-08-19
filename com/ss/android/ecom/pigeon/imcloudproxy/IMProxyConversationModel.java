package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.Map;

/* loaded from: classes19.dex */
public interface IMProxyConversationModel {
    void createSubInfo(IMProxyCreateConversationBean iMProxyCreateConversationBean, IMProxyCallback<IMProxyConversationSubInfo> iMProxyCallback);

    void deleteConversation(IMProxyCallback<String> iMProxyCallback);

    void getConversationInfoFromHandler(int i, long j, int i2, IMProxyCallback<IMProxyConversation> iMProxyCallback);

    void markConversationRead(Long l);

    void mute(boolean z, IMProxyCallback<IMProxyConversation> iMProxyCallback);

    void saveDraft(String str);

    void stickTop(boolean z, IMProxyCallback<IMProxyConversation> iMProxyCallback);

    void updateLocalExt(Map<String, String> map);
}
