package com.ss.android.ugc.aweme.frontier.ws;

import X.C158D;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.notice.api.bean.MessageType;

/* loaded from: classes44.dex */
public interface WsMessageService {
    void closeMessageWS();

    void connectMessageWS(String str);

    long firstConnectTime();

    String getRealWsUrl();

    LegoTask getWebSocketTask();

    boolean isConnected();

    void registerMessageListener(MessageType messageType, C158D c158d);
}
