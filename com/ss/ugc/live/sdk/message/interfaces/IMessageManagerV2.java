package com.ss.ugc.live.sdk.message.interfaces;

import X.C12Z6;
import X.C1DHL;
import X.InterfaceC1626610sK0;
import com.ss.ugc.live.sdk.message.data.HistoryMessageFetchParams;

/* loaded from: classes27.dex */
public interface IMessageManagerV2 extends IMessageManager {
    void fetchHistoryMessage(HistoryMessageFetchParams historyMessageFetchParams, OnHistoryMessageListener onHistoryMessageListener);

    C1DHL getMessageConfig();

    boolean isPaused();

    boolean isReleased();

    boolean isRunning();

    void sendRequest(long j, C12Z6 c12z6, InterfaceC1626610sK0 interfaceC1626610sK0);
}
