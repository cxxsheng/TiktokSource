package com.ss.android.ugc.aweme.frontier.ws;

import android.os.Handler;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes35.dex */
public final class WsConnectCheckManager {
    public static final WsConnectCheckManager INSTANCE = new WsConnectCheckManager();
    public static ConnectionState currentConnectState;
    public static final Handler handler;
    public static int retryCount;
    public static final Runnable runnable;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WsConnectCheckManager_<clinit>_handler");
        handler = transmitHandler;
        runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsConnectCheckManager$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (WsConnectCheckManager.currentConnectState == ConnectionState.CONNECTING) {
                    WsConnectCheckManager.retryCount++;
                    Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsConnectCheckManager$runnable$1.1
                        @Override // java.util.concurrent.Callable
                        public /* bridge */ /* synthetic */ Object call() {
                            call();
                            return Unit.INSTANCE;
                        }

                        @Override // java.util.concurrent.Callable
                        public final void call() {
                            WsChannelBridge.Companion.get().close();
                            WsConnectManager.INSTANCE.connect("WsConnectCheckManager", null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("retry connectMessageWS with retryCount: ");
                            sb.append(WsConnectCheckManager.retryCount);
                            IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsConnectCheckManager", StringBuilderCache.release(sb));
                        }
                    }, ThreadPoolHelper.getIOExecutor());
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
        if (connectionState == ConnectionState.CONNECTING) {
            if (retryCount < 3) {
                Handler handler2 = handler;
                Runnable runnable2 = runnable;
                QmiHandler.removeCallbacks2(handler2, runnable2);
                handler2.postDelayed(runnable2, 30000L);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("post check task with retryCount: ");
                sb.append(retryCount);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsConnectCheckManager", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (currentConnectState != ConnectionState.CONNECTED && currentConnectState != ConnectionState.CONNECT_FAILED) {
            return;
        }
        QmiHandler.removeCallbacks2(handler, runnable);
        retryCount = 0;
    }
}
