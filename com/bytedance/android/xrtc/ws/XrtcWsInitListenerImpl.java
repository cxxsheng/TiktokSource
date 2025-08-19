package com.bytedance.android.xrtc.ws;

import com.ss.android.ugc.aweme.frontier.ws.IWsListenerRegister;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import kotlin.Pair;

/* loaded from: classes31.dex */
public final class XrtcWsInitListenerImpl implements IWsListenerRegister {
    public static volatile XrtcWsInitListenerImpl LIZ;

    public static XrtcWsInitListenerImpl LIZ() {
        if (LIZ == null) {
            synchronized (XrtcWsInitListenerImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrtcWsInitListenerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.IWsListenerRegister
    public final Pair<PsmIdentifier, WsDataReceiveListener> getWsListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.IWsListenerRegister
    public final void beforeConnect() {
        XRtcWsObserver.a.LIZIZ("before_connect");
    }
}
