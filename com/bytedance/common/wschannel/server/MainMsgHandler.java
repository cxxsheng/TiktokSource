package com.bytedance.common.wschannel.server;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.wschannel.MainClientMsgListener;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.app.IWsApp;
import com.bytedance.common.wschannel.channel.IMessageHandler;
import com.bytedance.common.wschannel.channel.IWsChannelClient;
import com.bytedance.common.wschannel.client.ClientMsgParser;
import com.bytedance.common.wschannel.converter.MsgConverterFactory;
import com.bytedance.common.wschannel.model.NewMsgTimeHolder;
import com.bytedance.common.wschannel.model.ServiceConnectEvent;
import com.bytedance.common.wschannel.model.SocketState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.common.wschannel.server.WsChannelService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MainMsgHandler implements IMessageHandler {
    public final ChannelKeeper channelKeeper;
    public final Context mContext;
    public ClientMsgParser.ParserListener mListener;
    public ChannelManager mManager;
    public final AtomicInteger mMsgCount;
    public ClientMsgParser parser;
    public final boolean traceEnable;

    private long getTsIfEnable() {
        return 0L;
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onLinkProgress(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void tryResendMsg() {
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void syncSocketState() {
        Intent intent = new Intent();
        intent.setAction("com.bytedance.article.wschannel.syncconnectstate");
        intent.putParcelableArrayListExtra("connection", new ArrayList<>(this.channelKeeper.mChannelState.values()));
        this.parser.parse(intent, null);
    }

    public void setChannelManager(ChannelManager channelManager) {
        this.mManager = channelManager;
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
            intent.putExtra("service", serviceConnectEvent);
            this.parser.parse(intent, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.MainMsgHandler", "onServiceConnectEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void handleMessage(WsChannelService.Msg msg) {
        boolean z;
        WsChannelMsg wsChannelMsgDecode;
        if (msg != null) {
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
                    Map<Integer, IWsApp> map = this.channelKeeper.mWsAppMap;
                    if (map != null && map.size() > 0) {
                        Iterator<Map.Entry<Integer, IWsApp>> it = this.channelKeeper.mWsAppMap.entrySet().iterator();
                        while (it.hasNext()) {
                            IWsApp value = it.next().getValue();
                            if (value != null && value.getChannelId() == wsChannelMsgDecode.getChannelId()) {
                                Intent intent = new Intent();
                                intent.setAction("com.bytedance.article.wschannel.receive.payload");
                                intent.putExtra("payload", wsChannelMsgDecode);
                                if (Logger.debug()) {
                                    intent.putExtra("msg_count", this.mMsgCount.addAndGet(1));
                                }
                                this.parser.parse(intent, null);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.MainMsgHandler", "hme", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof ProtocolException) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void replySendMsgResult(WsChannelMsg wsChannelMsg, boolean z) {
        this.mListener.replySendMsgResult(wsChannelMsg, z);
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onMessage(int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        handleMessage(new WsChannelService.Msg(i, bArr, 0L));
    }

    public MainMsgHandler(Context context, ChannelKeeper channelKeeper) {
        MainClientMsgListener mainClientMsgListener = new MainClientMsgListener();
        this.mListener = mainClientMsgListener;
        this.parser = new ClientMsgParser(mainClientMsgListener);
        this.mMsgCount = new AtomicInteger(0);
        this.traceEnable = false;
        this.mContext = context;
        this.channelKeeper = channelKeeper;
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onMessage(int i, WsChannelMsg wsChannelMsg) {
        if (wsChannelMsg == null) {
            return;
        }
        handleMessage(new WsChannelService.Msg(i, wsChannelMsg, 0L));
    }

    @Override // com.bytedance.common.wschannel.channel.IMessageHandler
    public void onConnection(IWsChannelClient iWsChannelClient, SocketState socketState) {
        if (socketState == null) {
            return;
        }
        this.channelKeeper.mChannelState.put(Integer.valueOf(socketState.getChannelId()), socketState);
        try {
            Intent intent = new Intent();
            intent.setAction("com.bytedance.article.wschannel.receive.connection");
            intent.putExtra("connection", socketState);
            this.parser.parse(intent, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.MainMsgHandler", "onConnection", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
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
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.MainMsgHandler", "onConnection", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        onConnection(iWsChannelClient, SocketState.fromJson(jSONObject));
        trySyncCurrentState(iWsChannelClient);
    }
}
