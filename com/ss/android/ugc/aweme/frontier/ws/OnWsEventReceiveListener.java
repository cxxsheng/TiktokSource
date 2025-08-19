package com.ss.android.ugc.aweme.frontier.ws;

import X.C1DF0;
import X.C1DF1;
import X.C1DF2;
import X.C1DF3;
import com.ss.android.websocket.ws.output.ReceivedMsgEvent;

/* loaded from: classes44.dex */
public interface OnWsEventReceiveListener {
    void onCloseWSSuccessEvent(C1DF3 c1df3);

    void onOpenWSSuccessEvent(C1DF2 c1df2);

    void onReceivedMsgEvent(ReceivedMsgEvent receivedMsgEvent);

    void onWSFailEvent(C1DF1 c1df1);

    void onWSStatusChangeEvent(C1DF0 c1df0);
}
