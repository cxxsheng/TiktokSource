package com.bytedance.common.wschannel.server;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.app.IWsApp;
import com.bytedance.common.wschannel.channel.IMessageHandler;
import com.bytedance.common.wschannel.channel.IWsChannelClient;
import com.bytedance.common.wschannel.client.WsClientService;
import com.bytedance.common.wschannel.converter.MsgConverterFactory;
import com.bytedance.common.wschannel.model.NewMsgTimeHolder;
import com.bytedance.common.wschannel.model.ServiceConnectEvent;
import com.bytedance.common.wschannel.model.SocketState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.common.wschannel.server.WsChannelService;
import com.bytedance.common.wschannel.utils.TimeCompactUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class WsChannelMsgHandler implements IMessageHandler {
    public static AtomicBoolean mDispatcherAlive = new AtomicBoolean(true);
    public final Context mContext;
    public final ChannelKeeper mKeeper;
    public ChannelManager mManager;
    public final ClientMsgSender mMessageSender;
    public BlockingQueue<WsChannelService.Msg> mMessageQueue = new LinkedBlockingQueue();
    public ExecutorService mExecutorService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public Runnable mMessageDispatcher = createMessageDispatcher();
    public Future<?> mMessageDispatcherFeature = null;
    public final boolean traceEnable = true;

    private Runnable createMessageDispatcher() {
        return new Runnable() { // from class: com.bytedance.common.wschannel.server.WsChannelMsgHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), "MessageDispatcher");
                    while (true) {
                        ThreadMethodProxy.currentThread();
                        if (Thread.interrupted()) {
                            break;
                        }
                        WsChannelMsgHandler.mDispatcherAlive.getAndSet(true);
                        try {
                            WsChannelMsgHandler.this.handleMessage(WsChannelMsgHandler.this.mMessageQueue.take());
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ser4.WsChannelMsgHandler$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                WsChannelMsgHandler.mDispatcherAlive.getAndSet(false);
            }
        };
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void tryResendMsg() {
        this.mMessageSender.tryResendMsg();
    }

    private long getTsIfEnable() {
        if (this.traceEnable) {
            return TimeCompactUtil.getTimeStampNanos();
        }
        return 0L;
    }

    private void startMessageDispatcher() {
        if (this.mMessageDispatcher == null) {
            this.mMessageDispatcher = createMessageDispatcher();
        }
        try {
            this.mMessageDispatcherFeature = this.mExecutorService.submit(this.mMessageDispatcher);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "startMessageDispatcher", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void onDestroy() {
        try {
            Future<?> future = this.mMessageDispatcherFeature;
            if (future != null) {
                future.cancel(true);
                this.mMessageDispatcherFeature = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            ExecutorService executorService = this.mExecutorService;
            if (executorService != null) {
                executorService.shutdown();
                this.mExecutorService = null;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void syncSocketState() {
        try {
            Intent intent = new Intent();
            intent.setAction("com.bytedance.article.wschannel.syncconnectstate");
            intent.setComponent(new ComponentName(this.mContext, (Class<?>) WsClientService.class));
            intent.putParcelableArrayListExtra("connection", new ArrayList<>(this.mKeeper.mChannelState.values()));
            startOrBindService(intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "syncSocketState", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void setChannelManager(ChannelManager channelManager) {
        this.mManager = channelManager;
    }

    private void startOrBindService(Intent intent) {
        this.mMessageSender.sendMsg(intent);
    }

    private void trySyncCurrentState(IWsChannelClient iWsChannelClient) {
        if (!WsChannelSettings.inst(this.mContext).isReportAppStateEnable()) {
            return;
        }
        this.mManager.syncCurrentState(iWsChannelClient);
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onServiceConnectEvent(ServiceConnectEvent serviceConnectEvent) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.bytedance.article.wschannel.receive.service");
            intent.setComponent(new ComponentName(this.mContext, (Class<?>) WsClientService.class));
            intent.putExtra("service", serviceConnectEvent);
            startOrBindService(intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "onServiceConnectEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void handleMessage(WsChannelService.Msg msg) {
        boolean z;
        WsChannelMsg wsChannelMsgDecode;
        if (msg == null) {
            return;
        }
        if (msg.data == null && msg.message == null) {
            return;
        }
        if (msg.message != null) {
            z = true;
        } else {
            z = false;
        }
        try {
            long tsIfEnable = getTsIfEnable();
            if (z) {
                wsChannelMsgDecode = msg.message;
            } else {
                byte[] bArr = msg.data;
                Logger.debug();
                wsChannelMsgDecode = MsgConverterFactory.getConverter().decode(bArr);
            }
            long tsIfEnable2 = getTsIfEnable();
            if (wsChannelMsgDecode != WsChannelMsg.EMPTY && !FrontierMessageManager.shouldDropMessageByFilter(wsChannelMsgDecode)) {
                wsChannelMsgDecode.setNewMsgTimeHolder(new NewMsgTimeHolder(msg.ts, tsIfEnable, tsIfEnable2));
                wsChannelMsgDecode.setChannelId(msg.channelId);
                wsChannelMsgDecode.setReplayToComponentName(new ComponentName(this.mContext, (Class<?>) WsChannelService.class));
                Logger.debug();
                Map<Integer, IWsApp> map = this.mKeeper.mWsAppMap;
                if (map != null && map.size() > 0) {
                    Iterator<Map.Entry<Integer, IWsApp>> it = this.mKeeper.mWsAppMap.entrySet().iterator();
                    while (it.hasNext()) {
                        IWsApp value = it.next().getValue();
                        if (value != null && value.getChannelId() == wsChannelMsgDecode.getChannelId()) {
                            try {
                                Intent intent = new Intent();
                                intent.setAction("com.bytedance.article.wschannel.receive.payload");
                                intent.setComponent(new ComponentName(this.mContext, (Class<?>) WsClientService.class));
                                intent.putExtra("payload", wsChannelMsgDecode);
                                startOrBindService(intent);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "hme", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "hme", "java/lang/Throwable", ProfileManager.VERSION);
            if (!(th2 instanceof ProtocolException)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }

    public WsChannelMsgHandler(Context context, ChannelKeeper channelKeeper) {
        this.mContext = context;
        this.mKeeper = channelKeeper;
        this.mMessageSender = new ClientMsgSender(context, WsClientService.class);
        startMessageDispatcher();
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onLinkProgress(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "onLinkProgress", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        jSONObject.put("link_progress", str);
        Intent intent = new Intent();
        intent.setAction("com.bytedance.article.wschannel.receive.progress");
        intent.setComponent(new ComponentName(this.mContext, (Class<?>) WsClientService.class));
        intent.putExtra("link_progress", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        startOrBindService(intent);
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onMessage(int i, WsChannelMsg wsChannelMsg) {
        if (wsChannelMsg == null) {
            return;
        }
        try {
            this.mMessageQueue.offer(new WsChannelService.Msg(i, wsChannelMsg, getTsIfEnable()));
            mDispatcherAlive.getAndSet(true);
            startMessageDispatcher();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "ome", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onConnection(IWsChannelClient iWsChannelClient, SocketState socketState) {
        if (socketState == null) {
            return;
        }
        this.mKeeper.mChannelState.put(Integer.valueOf(socketState.getChannelId()), socketState);
        try {
            Intent intent = new Intent();
            intent.setAction("com.bytedance.article.wschannel.receive.connection");
            intent.setComponent(new ComponentName(this.mContext, (Class<?>) WsClientService.class));
            intent.putExtra("connection", socketState);
            startOrBindService(intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "onConnection", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onMessage(int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            this.mMessageQueue.offer(new WsChannelService.Msg(i, bArr, getTsIfEnable()));
            mDispatcherAlive.getAndSet(true);
            startMessageDispatcher();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "ome", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void replySendMsgResult(WsChannelMsg wsChannelMsg, boolean z) {
        ComponentName replayToComponentName = wsChannelMsg.getReplayToComponentName();
        if (replayToComponentName != null) {
            try {
                byte[] payload = wsChannelMsg.getPayload();
                if (payload == null) {
                    payload = new byte[1];
                }
                Intent intent = new Intent();
                intent.setAction("com.bytedance.article.wschannel.send.payload");
                intent.setComponent(replayToComponentName);
                intent.putExtra("send_result", z);
                intent.putExtra("payload_md5", DigestUtils.md5Hex(payload));
                Logger.debug();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.mContext, intent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "replySendMsgResult", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onConnection(IWsChannelClient iWsChannelClient, int i, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("channel_id", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.WsChannelMsgHandler", "onConnection", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onConnection(iWsChannelClient, SocketState.fromJson(jSONObject));
        trySyncCurrentState(iWsChannelClient);
        Logger.debug();
    }
}
