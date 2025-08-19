package com.ss.android.ugc.aweme.frontier.ws;

import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import kotlin.Pair;

/* loaded from: classes31.dex */
public interface IWsListenerRegister {
    void beforeConnect();

    Pair<PsmIdentifier, WsDataReceiveListener> getWsListener();
}
