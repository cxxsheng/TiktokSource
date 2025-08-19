package com.ss.android.ugc.aweme.frontier.ws;

import X.C1754240vdr;
import android.os.Handler;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.ChannelInfo;
import com.bytedance.common.wschannel.MsgSendListener;
import com.bytedance.common.wschannel.WsChannel;
import com.bytedance.common.wschannel.WsChannelSdk;
import com.bytedance.common.wschannel.WsChannelSdk2;
import com.bytedance.common.wschannel.WschannelSdkInitParam;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.settins.WsConnectCostOpAb;
import com.ss.android.ugc.aweme.frontier.ws.settins.WsConnectNotStartPushServiceAb;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class WsChannelSdkManager {
    public static final WsChannelSdkManager INSTANCE = new WsChannelSdkManager();
    public static ChannelInfo channelInfo;
    public static final Handler handler;
    public static String mSource;
    public static ConnectionState mainConnectionState;
    public static final OnMessageReceiveListener mainProcessListener;
    public static final MsgSendListener mainProcessMsgSendListener;
    public static WsChannel mainWsChannel;
    public static OnMessageReceiveListener messageReceiveListener;
    public static ConnectionState pushConnectionState;
    public static final OnMessageReceiveListener pushProcessListener;
    public static final Runnable runnable;

    private final void delaySetNoSelfConnectChannelIds() {
        delayRunTask(AFLambdaS346S0000000_48.get$arr$(185));
    }

    private final void removeNoSelfConnectChannelIds() {
        realSetNoSelfConnectChannelIds(new ArrayList<>());
    }

    public final ConnectionState getWsState() {
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            return mainConnectionState;
        }
        return pushConnectionState;
    }

    public final boolean isMainWsConnected() {
        WsChannel wsChannel = mainWsChannel;
        if (wsChannel != null) {
            return wsChannel.isConnected();
        }
        return false;
    }

    public final boolean isPrivateProtocolEnabled() {
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            WsChannel wsChannel = mainWsChannel;
            if (wsChannel != null) {
                return wsChannel.isPrivateProtocolEnabled();
            }
            return false;
        }
        return WsChannelSdk.isPrivateProtocolEnabled(1239108);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WsChannelSdkManager_<clinit>_handler");
        handler = transmitHandler;
        runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelSdkManager$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (WsChannelSdkManager.pushConnectionState == null && !WsChannelSdkManager.INSTANCE.isMainWsConnected()) {
                    Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelSdkManager$runnable$1.1
                        @Override // java.util.concurrent.Callable
                        public final ChannelInfo call() {
                            ChannelInfo channelInfo2 = WsChannelSdkManager.channelInfo;
                            if (channelInfo2 != null) {
                                WsChannelSdkManager.mainWsChannel = WsChannelSdk2.registerChannel(AppContextManager.INSTANCE.getApplicationContext(), WsChannelSdkManager.channelInfo, WsChannelSdkManager.INSTANCE.wrapperMainProcessListenerWithSource("WsChannelSdkManager_Runnable"));
                                IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", "MainProcess registerChannel");
                                return channelInfo2;
                            }
                            return null;
                        }
                    }, ThreadPoolHelper.getIOExecutor());
                }
            }
        };
        mSource = "";
        mainProcessListener = new OnMessageReceiveListener() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelSdkManager$mainProcessListener$1
            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
            public void onReceiveMsg(WsChannelMsg wsChannelMsg) {
                Integer numValueOf;
                Integer numValueOf2;
                String msgId;
                Long lValueOf;
                OnMessageReceiveListener onMessageReceiveListener;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MainProcess onReceiveMsg: ");
                Long lValueOf2 = null;
                if (wsChannelMsg != null) {
                    numValueOf = Integer.valueOf(wsChannelMsg.getService());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    numValueOf2 = Integer.valueOf(wsChannelMsg.getMethod());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    msgId = wsChannelMsg.getMsgId();
                } else {
                    msgId = null;
                }
                sb.append(msgId);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    lValueOf = Long.valueOf(wsChannelMsg.getSeqId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    lValueOf2 = Long.valueOf(wsChannelMsg.getLogId());
                }
                sb.append(lValueOf2);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", StringBuilderCache.release(sb));
                if (WsChannelSdkManager.pushConnectionState != ConnectionState.CONNECTED && (onMessageReceiveListener = WsChannelSdkManager.messageReceiveListener) != null) {
                    onMessageReceiveListener.onReceiveMsg(wsChannelMsg);
                }
            }

            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
            public void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) {
                ConnectionState connectionState;
                OnMessageReceiveListener onMessageReceiveListener;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager MainProcess onReceiveConnectEvent: ");
                sb.append(connectEvent);
                sb.append(' ');
                sb.append(WsChannelSdkManager.pushConnectionState);
                sb.append(' ');
                sb.append(jSONObject);
                IMLog.i(StringBuilderCache.release(sb));
                ((C1754240vdr) IMProxy.get().getMobService()).LJIILL();
                if (connectEvent != null) {
                    connectionState = connectEvent.connectionState;
                } else {
                    connectionState = null;
                }
                WsChannelSdkManager.mainConnectionState = connectionState;
                if (WsChannelSdkManager.pushConnectionState == null && (onMessageReceiveListener = WsChannelSdkManager.messageReceiveListener) != null) {
                    onMessageReceiveListener.onReceiveConnectEvent(connectEvent, jSONObject);
                }
            }
        };
        pushProcessListener = new OnMessageReceiveListener() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelSdkManager$pushProcessListener$1
            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
            public void onReceiveMsg(WsChannelMsg wsChannelMsg) {
                Integer numValueOf;
                Integer numValueOf2;
                String msgId;
                Long lValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PushProcess onReceiveMsg: ");
                Long lValueOf2 = null;
                if (wsChannelMsg != null) {
                    numValueOf = Integer.valueOf(wsChannelMsg.getService());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    numValueOf2 = Integer.valueOf(wsChannelMsg.getMethod());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    msgId = wsChannelMsg.getMsgId();
                } else {
                    msgId = null;
                }
                sb.append(msgId);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    lValueOf = Long.valueOf(wsChannelMsg.getSeqId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    lValueOf2 = Long.valueOf(wsChannelMsg.getLogId());
                }
                sb.append(lValueOf2);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", StringBuilderCache.release(sb));
                OnMessageReceiveListener onMessageReceiveListener = WsChannelSdkManager.messageReceiveListener;
                if (onMessageReceiveListener != null) {
                    onMessageReceiveListener.onReceiveMsg(wsChannelMsg);
                }
            }

            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
            public void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) {
                ConnectionState connectionState;
                WsChannel wsChannel;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager PushProcess_onReceiveConnectEvent: ");
                sb.append(connectEvent);
                sb.append(' ');
                sb.append(WsChannelSdkManager.pushConnectionState);
                sb.append(' ');
                sb.append(jSONObject);
                IMLog.i(StringBuilderCache.release(sb));
                if (connectEvent != null) {
                    connectionState = connectEvent.connectionState;
                } else {
                    connectionState = null;
                }
                WsChannelSdkManager.pushConnectionState = connectionState;
                if (connectionState == ConnectionState.CONNECTED && (wsChannel = WsChannelSdkManager.mainWsChannel) != null) {
                    if (wsChannel.isConnected()) {
                        wsChannel.unregister();
                    }
                    WsChannelSdkManager.mainWsChannel = null;
                }
                OnMessageReceiveListener onMessageReceiveListener = WsChannelSdkManager.messageReceiveListener;
                if (onMessageReceiveListener != null) {
                    onMessageReceiveListener.onReceiveConnectEvent(connectEvent, jSONObject);
                }
            }
        };
        mainProcessMsgSendListener = new MsgSendListener() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelSdkManager$mainProcessMsgSendListener$1
            @Override // com.bytedance.common.wschannel.MsgSendListener
            public void onSendResult(WsChannelMsg wsChannelMsg, boolean z) {
                Integer numValueOf;
                Integer numValueOf2;
                String msgId;
                Long lValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MainProcess send msg ");
                Long lValueOf2 = null;
                if (wsChannelMsg != null) {
                    numValueOf = Integer.valueOf(wsChannelMsg.getService());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    numValueOf2 = Integer.valueOf(wsChannelMsg.getMethod());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    msgId = wsChannelMsg.getMsgId();
                } else {
                    msgId = null;
                }
                sb.append(msgId);
                sb.append("  ");
                if (wsChannelMsg != null) {
                    lValueOf = Long.valueOf(wsChannelMsg.getSeqId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(' ');
                if (wsChannelMsg != null) {
                    lValueOf2 = Long.valueOf(wsChannelMsg.getLogId());
                }
                sb.append(lValueOf2);
                sb.append(" onSendResult: ");
                sb.append(z);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", StringBuilderCache.release(sb));
            }
        };
    }

    private final void postStartMainProcessListener() {
        if (!WsConnectCostOpAb.INSTANCE.disableStartListenMainProcessService() && !WsConnectNotStartPushServiceAb.INSTANCE.isEnable()) {
            delayRunTask(AFLambdaS306S0000000_10.get$arr$(212));
        } else {
            IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", "disable start listen main process service");
        }
    }

    public final boolean isWsConnected() {
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            WsChannel wsChannel = mainWsChannel;
            if (wsChannel == null) {
                return false;
            }
            return wsChannel.isConnected();
        }
        if (pushConnectionState == ConnectionState.CONNECTED) {
            return true;
        }
        WsChannel wsChannel2 = mainWsChannel;
        if (wsChannel2 == null) {
            return false;
        }
        return wsChannel2.isConnected();
    }

    public final OnMessageReceiveListener wrapperMainProcessListenerWithSource(final String str) {
        return new OnMessageReceiveListener() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelSdkManager.wrapperMainProcessListenerWithSource.1
            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
            public void onReceiveMsg(WsChannelMsg wsChannelMsg) {
                WsChannelSdkManager.mainProcessListener.onReceiveMsg(wsChannelMsg);
            }

            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
            public void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) throws JSONException {
                OnMessageReceiveListener onMessageReceiveListener = WsChannelSdkManager.mainProcessListener;
                if (jSONObject != null) {
                    jSONObject.put("connect_source", str);
                } else {
                    jSONObject = null;
                }
                onMessageReceiveListener.onReceiveConnectEvent(connectEvent, jSONObject);
            }
        };
    }

    private final void delayRunTask(final Function0<? extends Object> function0) {
        if (WsConnectCostOpAb.INSTANCE.enableTaskWorkTypeBackground()) {
            Task.delay(15000L).continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelSdkManager.delayRunTask.1
                @Override // bolts.Continuation
                public final Object then(Task<Void> task) {
                    return function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    public final boolean isServiceConnect(int i) {
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            WsChannel wsChannel = mainWsChannel;
            if (wsChannel != null) {
                return wsChannel.isServiceConnected(i);
            }
            return false;
        }
        return WsChannelSdk.isWsServiceConnected(1239108, i);
    }

    public final void realSetNoSelfConnectChannelIds(ArrayList<Integer> arrayList) {
        try {
            WsChannelSdk.setAutoConnectDisabledChannelIds(AppContextManager.INSTANCE.getApplicationContext(), arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.wsc5", "rea1senosel2con9cha2ids", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", e);
        }
    }

    public final void unregisterChannel(int i) {
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            WsChannel wsChannel = mainWsChannel;
            if (wsChannel != null) {
                wsChannel.unregister();
                return;
            }
            return;
        }
        WsChannelSdk.unregisterChannel(i);
        WsChannel wsChannel2 = mainWsChannel;
        if (wsChannel2 == null) {
            return;
        }
        wsChannel2.unregister();
    }

    public final void registerService(PsmIdentifier psm) {
        Intrinsics.checkNotNullParameter(psm, "psm");
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            WsChannel wsChannel = mainWsChannel;
            if (wsChannel != null) {
                wsChannel.registerService(psm.getService());
                return;
            }
            return;
        }
        WsChannelSdk.registerService(1239108, psm.getService());
    }

    public final void unregisterService(PsmIdentifier psm) {
        Intrinsics.checkNotNullParameter(psm, "psm");
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            WsChannel wsChannel = mainWsChannel;
            if (wsChannel != null) {
                wsChannel.unregisterService(psm.getService());
                return;
            }
            return;
        }
        WsChannelSdk.unregisterService(1239108, psm.getService());
    }

    public final void sendPayload(WsChannelMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            WsChannel wsChannel = mainWsChannel;
            if (wsChannel != null) {
                if (wsChannel.isConnected()) {
                    wsChannel.sendMsg(msg, mainProcessMsgSendListener);
                    IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", "MainProcess sendPayload");
                    return;
                } else {
                    IMLog.e("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", "MainProcess connect close");
                    return;
                }
            }
            return;
        }
        if (pushConnectionState == ConnectionState.CONNECTED) {
            WsChannelSdk.sendPayload(msg);
            IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", "PushProcess sendPayload");
            return;
        }
        WsChannel wsChannel2 = mainWsChannel;
        if (wsChannel2 == null || !wsChannel2.isConnected()) {
            return;
        }
        wsChannel2.sendMsg(msg, mainProcessMsgSendListener);
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelSdkManager", "MainProcess sendPayload");
    }

    private final void tryRegisterChannelWithWsChannelSdk2(ChannelInfo channelInfo2, String str) {
        mainWsChannel = WsChannelSdk2.registerChannel(AppContextManager.INSTANCE.getApplicationContext(), channelInfo2, wrapperMainProcessListenerWithSource(str));
        delaySetNoSelfConnectChannelIds();
    }

    public final void init(WschannelSdkInitParam wschannelSdkInitParam, OnMessageReceiveListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        messageReceiveListener = listener;
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            postStartMainProcessListener();
            return;
        }
        if (wschannelSdkInitParam != null) {
            wschannelSdkInitParam.setOnMessageReceiveListener(pushProcessListener);
        }
        WsChannelSdk.init(wschannelSdkInitParam);
    }

    public final void registerChannel(ChannelInfo info, String source) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "source");
        channelInfo = info;
        mSource = source;
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            tryRegisterChannelWithWsChannelSdk2(info, source);
            return;
        }
        WsChannelSdk.registerChannel(channelInfo);
        if (pushConnectionState == null && !isMainWsConnected()) {
            Handler handler2 = handler;
            Runnable runnable2 = runnable;
            QmiHandler.removeCallbacks2(handler2, runnable2);
            handler2.postDelayed(runnable2, 30000L);
        }
        removeNoSelfConnectChannelIds();
    }
}
