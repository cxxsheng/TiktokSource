package com.ss.android.ecom.pigeon.imcloudproxy;

import X.C1100900ee5;
import java.util.List;

/* loaded from: classes19.dex */
public interface IMProxyMessageModel {
    void LIZ(long j);

    void LIZIZ(C1100900ee5 c1100900ee5);

    IMProxyConversation getConversation();

    List<IMProxyMessage> initMessageFromMsgDao(String str, int i);

    void initMessageList();

    void loadNewerMessageList();

    void loadOlderMessageList();

    void register(IMProxyMessageObserver iMProxyMessageObserver);

    void resume();

    void setPageLimit(int i);

    void setUpMsgReadStatus(boolean z);

    void stop();

    void unregister();
}
