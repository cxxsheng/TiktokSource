package com.ss.android.ugc.aweme.frontier.ws;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes35.dex */
public final class WsConnectCloseRetryManager {
    public static final WsConnectCloseRetryManager INSTANCE = new WsConnectCloseRetryManager();
    public static ConnectionState currentConnectState;
    public static final Handler handler;
    public static final Runnable runnable;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WsConnectCloseRetryManager_<clinit>_handler");
        handler = transmitHandler;
        runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsConnectCloseRetryManager$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (WsConnectCloseRetryManager.currentConnectState == ConnectionState.CONNECT_CLOSED) {
                    WsConnectManager.INSTANCE.connect("WsConnectCloseRetryManager", null);
                }
            }
        };
    }

    public final void onConnectEvent(ConnectEvent connectEvent) {
        if (connectEvent == null) {
            return;
        }
        ConnectionState connectionState = connectEvent.connectionState;
        currentConnectState = connectionState;
        if (connectionState == ConnectionState.CONNECT_CLOSED) {
            Handler handler2 = handler;
            Runnable runnable2 = runnable;
            QmiHandler.removeCallbacks2(handler2, runnable2);
            handler2.postDelayed(runnable2, 30000L);
        }
    }
}
