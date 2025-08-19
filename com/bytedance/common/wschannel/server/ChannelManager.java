package com.bytedance.common.wschannel.server;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.app.IWsApp;
import com.bytedance.common.wschannel.channel.IMessageHandler;
import com.bytedance.common.wschannel.channel.IWsChannelClient;
import com.bytedance.common.wschannel.channel.WsChannelClient;
import com.bytedance.common.wschannel.converter.MsgConverterFactory;
import com.bytedance.common.wschannel.log.WsChannelLog;
import com.bytedance.common.wschannel.model.SocketState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.common.wschannel.server.IEnableObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public class ChannelManager implements WeakHandler.IHandler, IEnableObserver.OnWsChannelEnableChangedObserver {
    public final ChannelKeeper mChannelKeeper;
    public final IWsChannelSaver mChannelSaver;
    public final Context mContext;
    public final IMessageHandler mMessageHandler;
    public final WeakHandler mThreadHandler;
    public IEnableObserver mWsChannelEnableObserver;
    public final Object mLock = new Object();
    public AtomicLong mCounter = new AtomicLong(0);
    public boolean mIsForeground = false;

    private boolean isForeground() {
        return this.mIsForeground;
    }

    private boolean isEnable() {
        return this.mWsChannelEnableObserver.isEnable();
    }

    private boolean isEnableOfflineDetect() {
        WsChannelSettings wsChannelSettingsInst;
        Context context = this.mContext;
        if (context == null || (wsChannelSettingsInst = WsChannelSettings.inst(context)) == null) {
            return false;
        }
        return wsChannelSettingsInst.isEnableOfflineDetect();
    }

    public WsChannelMsg createStateChangedMsg() {
        String str;
        WsChannelMsg.Builder builderCreate = WsChannelMsg.Builder.create(UserPublishActiveness.INVALID_VALUE);
        builderCreate.setMethod(4);
        builderCreate.setService(9000);
        builderCreate.setLogId(1008601L);
        builderCreate.setPayload(new byte[0]);
        builderCreate.setPayloadEncoding("pb");
        builderCreate.setPayloadType("pb");
        if (isForeground()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        builderCreate.addMsgHeader("IsBackground", str);
        return builderCreate.build();
    }

    private void stopAllSocket() {
        try {
            synchronized (this.mLock) {
                Iterator<Map.Entry<Integer, IWsChannelClient>> it = this.mChannelKeeper.mWsChannelClientMap.entrySet().iterator();
                while (it.hasNext()) {
                    IWsChannelClient value = it.next().getValue();
                    if (value != null) {
                        value.destroy();
                    }
                }
                this.mChannelKeeper.mWsChannelClientMap.clear();
            }
            this.mChannelKeeper.mWsAppMap.clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.ChannelManager", "stopAllSocket", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void runOnHandlerThread(Runnable runnable) {
        this.mThreadHandler.post(runnable);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        final Message messageObtain = Message.obtain(message);
        runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.server.ChannelManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (messageObtain.what != 1 && !ChannelManager.this.mWsChannelEnableObserver.isEnable()) {
                    return;
                }
                ChannelManager.this.doHandleMsg(messageObtain);
            }
        });
    }

    @Override // com.bytedance.common.wschannel.server.IEnableObserver.OnWsChannelEnableChangedObserver
    public void onWsChannelEnableChange(boolean z) {
        if (z) {
            tryConnectIfEnable(this.mChannelSaver.loadWsChannels());
        } else {
            stopAllSocket();
        }
    }

    private void onNullParamLog(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("param_name", str);
        WsChannelLog.onEventV3Bundle(this.mContext, "wschannel_param_null", bundle);
    }

    public void sendAppStateChangeMessage(IWsChannelClient iWsChannelClient) {
        if (iWsChannelClient == null) {
            return;
        }
        WsChannelMsg wsChannelMsgCreateStateChangedMsg = createStateChangedMsg();
        if (iWsChannelClient.privateProtocolEnabled()) {
            iWsChannelClient.sendMessage(wsChannelMsgCreateStateChangedMsg);
        } else {
            iWsChannelClient.sendMessage(MsgConverterFactory.getConverter().encode(wsChannelMsgCreateStateChangedMsg));
        }
    }

    public void syncCurrentState(final IWsChannelClient iWsChannelClient) {
        if (!iWsChannelClient.isConnected()) {
            return;
        }
        this.mThreadHandler.post(new Runnable() { // from class: com.bytedance.common.wschannel.server.ChannelManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ChannelManager.this.sendAppStateChangeMessage(iWsChannelClient);
            }
        });
    }

    private void sendAppStateChangeEvent(Collection<IWsChannelClient> collection) {
        if (!WsChannelSettings.inst(this.mContext).isReportAppStateEnable()) {
            return;
        }
        Iterator<IWsChannelClient> it = collection.iterator();
        while (it.hasNext()) {
            try {
                sendAppStateChangeMessage(it.next());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.ChannelManager", "sendAppStateChangeEvent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void tryConnectIfEnable(Map<Integer, IWsApp> map) {
        if ((!isEnableOfflineDetect() || NetworkUtils.isNetworkAvailable(this.mContext)) && this.mWsChannelEnableObserver.isEnable() && map != null) {
            for (IWsApp iWsApp : map.values()) {
                if (iWsApp != null) {
                    doRegisterChannel(iWsApp);
                }
            }
        }
    }

    private void doOnParamChange(IWsApp iWsApp) {
        Logger.debug();
        int clientKey = WsChannelService.getClientKey(iWsApp);
        if (isEnable()) {
            try {
                IWsChannelClient iWsChannelClient = this.mChannelKeeper.mWsChannelClientMap.get(Integer.valueOf(iWsApp.getChannelId()));
                synchronized (WsChannelService.class) {
                    IWsApp iWsApp2 = this.mChannelKeeper.mWsAppMap.get(Integer.valueOf(clientKey));
                    if (iWsChannelClient == null || (iWsApp.equals(iWsApp2) && iWsChannelClient.isConnected())) {
                        return;
                    }
                    this.mChannelKeeper.mWsAppMap.put(Integer.valueOf(clientKey), iWsApp);
                    this.mChannelSaver.saveWsChannels(this.mChannelKeeper.mWsAppMap);
                    Map<String, Object> configMap = getConfigMap(iWsApp);
                    if (configMap != null) {
                        iWsChannelClient.onParameterChange(configMap, iWsApp.getConnectUrls());
                        return;
                    }
                    throw new IllegalArgumentException("configMap is empty !!!");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.ChannelManager", "doOnParamChange", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    private void doRegisterChannel(IWsApp iWsApp) {
        boolean z;
        boolean z2;
        int clientKey = WsChannelService.getClientKey(iWsApp);
        if (!isEnable()) {
            return;
        }
        synchronized (WsChannelService.class) {
            IWsApp iWsApp2 = this.mChannelKeeper.mWsAppMap.get(Integer.valueOf(clientKey));
            IWsChannelClient iWsChannelClient = this.mChannelKeeper.mWsChannelClientMap.get(Integer.valueOf(clientKey));
            z = false;
            z2 = true;
            if (iWsApp2 != null) {
                if (iWsApp.equals(iWsApp2)) {
                    if (iWsChannelClient != null) {
                        z2 = false;
                    }
                }
            } else {
                this.mChannelKeeper.mWsAppMap.put(Integer.valueOf(clientKey), iWsApp);
                this.mChannelSaver.saveWsChannels(this.mChannelKeeper.mWsAppMap);
            }
            z2 = false;
            z = true;
        }
        if (z) {
            tryOpenConnection(iWsApp);
        } else {
            if (!z2) {
                return;
            }
            doOnParamChange(iWsApp);
        }
    }

    private void tryOpenConnection(IWsApp iWsApp) {
        IWsChannelClient iWsChannelClientNewInstance;
        Logger.debug();
        synchronized (this.mLock) {
            iWsChannelClientNewInstance = this.mChannelKeeper.mWsChannelClientMap.get(Integer.valueOf(iWsApp.getChannelId()));
            if (iWsChannelClientNewInstance == null) {
                iWsChannelClientNewInstance = WsChannelClient.newInstance(iWsApp.getChannelId(), this.mMessageHandler, this.mThreadHandler);
                iWsChannelClientNewInstance.init(this.mContext, iWsChannelClientNewInstance);
                this.mChannelKeeper.mWsChannelClientMap.put(Integer.valueOf(iWsApp.getChannelId()), iWsChannelClientNewInstance);
            }
        }
        if (iWsChannelClientNewInstance.isConnected()) {
            SocketState socketState = this.mChannelKeeper.mChannelState.get(Integer.valueOf(iWsApp.getChannelId()));
            if (socketState != null) {
                try {
                    this.mMessageHandler.onConnection(iWsChannelClientNewInstance, socketState);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.ChannelManager", "tryOpenConnection", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        try {
            Logger.debug();
            Map<String, Object> configMap = getConfigMap(iWsApp);
            if (configMap != null) {
                iWsChannelClientNewInstance.openConnection(configMap, iWsApp.getConnectUrls());
                return;
            }
            throw new IllegalArgumentException("configMap is empty !!!");
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.ser4.ChannelManager", "tryOpenConnection", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    private Map<String, Object> getConfigMap(IWsApp iWsApp) {
        String str;
        HashMap map = new HashMap();
        map.put("app_key", iWsApp.getAppKey());
        map.put("fpid", Integer.valueOf(iWsApp.getFPID()));
        map.put("sdk_version", 2);
        map.put("platform", 0);
        map.put(Constants.EXTRA_KEY_APP_VERSION, Integer.valueOf(iWsApp.getAppVersion()));
        map.put("aid", Integer.valueOf(iWsApp.getAppId()));
        map.put("device_id", iWsApp.getDeviceId());
        map.put("iid", iWsApp.getInstallId());
        map.put("custom_headers", iWsApp.getHeaders());
        String extra = iWsApp.getExtra();
        if (extra == null) {
            onNullParamLog(MiPushMessage.KEY_EXTRA);
            extra = "";
        }
        if (WsChannelSettings.inst(this.mContext).isReportAppStateEnable()) {
            String[] strArrSplit = extra.split("&");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is_background=");
            if (isForeground()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (strArrSplit.length > 0 && !TextUtils.isEmpty(strArrSplit[0])) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(extra);
                sb2.append("&");
                sb2.append(strRelease);
                extra = StringBuilderCache.release(sb2);
            } else {
                extra = strRelease;
            }
        }
        map.put(MiPushMessage.KEY_EXTRA, extra);
        if (iWsApp.getDeviceId() == null) {
            onNullParamLog("device_id");
        }
        if (iWsApp.getInstallId() == null) {
            onNullParamLog("install_id");
        }
        if (StringUtils.isEmpty(iWsApp.getAppKey())) {
            onNullParamLog("app_key");
        }
        map.put("private_protocol_enable", Boolean.valueOf(iWsApp.newPrivateProtocolEnabled()));
        if (iWsApp.getServiceIdList() != null) {
            map.put("service_id_list", iWsApp.getServiceIdList());
        }
        if (!TextUtils.isEmpty(iWsApp.getPrivateProtocolUrl())) {
            map.put("private_protocol_url", iWsApp.getPrivateProtocolUrl());
        }
        map.put("transport_mode", Integer.valueOf(iWsApp.getTransportMode()));
        map.put("disable_fallback_websocket", Boolean.valueOf(iWsApp.disableFallbackWSEnabled()));
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x014a A[Catch: all -> 0x0278, TryCatch #2 {all -> 0x0278, blocks: (B:2:0x0000, B:21:0x0024, B:23:0x0040, B:25:0x005d, B:27:0x0064, B:29:0x0080, B:31:0x009d, B:36:0x00ab, B:38:0x00c7, B:40:0x00d3, B:41:0x00dc, B:44:0x00f2, B:46:0x00f6, B:48:0x00ff, B:49:0x0102, B:51:0x0108, B:53:0x010e, B:54:0x0112, B:61:0x0132, B:68:0x014f, B:67:0x014a, B:57:0x011f, B:66:0x0144, B:33:0x00a4, B:70:0x0153, B:72:0x016f, B:74:0x0175, B:76:0x0185, B:77:0x0191, B:79:0x0197, B:81:0x019f, B:82:0x01a3, B:85:0x01ab, B:87:0x01b8, B:88:0x01cf, B:90:0x01d5, B:92:0x01dd, B:93:0x01e1, B:95:0x01fd, B:96:0x0205, B:99:0x021b, B:100:0x021d, B:104:0x022f, B:105:0x0235, B:109:0x0252, B:112:0x0255, B:113:0x0256, B:115:0x0272, B:101:0x021e, B:102:0x022c, B:97:0x0206, B:98:0x021a), top: B:124:0x0000, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void doHandleMsg(android.os.Message r11) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.wschannel.server.ChannelManager.doHandleMsg(android.os.Message):void");
    }

    public WsChannelMsg tryAddOkWsPayloadOpaque(IWsChannelClient iWsChannelClient, WsChannelMsg wsChannelMsg) {
        WsChannelSettings.OkOpaqueCallback okOpaqueCallback = WsChannelSettings.getOkOpaqueCallback();
        if (okOpaqueCallback == null) {
            return wsChannelMsg;
        }
        try {
            for (Map.Entry<String, String> entry : okOpaqueCallback.onCallToWSPayloadOpaque(wsChannelMsg.toMap()).entrySet()) {
                wsChannelMsg.addHeader(entry.getKey(), entry.getValue());
            }
            return wsChannelMsg;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.ChannelManager", "tryAddOkWsPayloadOpaque", "java/lang/Exception", ProfileManager.VERSION);
            return wsChannelMsg;
        }
    }

    public ChannelManager(Context context, Looper looper, IWsChannelSaver iWsChannelSaver, ChannelKeeper channelKeeper, IMessageHandler iMessageHandler, final IEnableObserver iEnableObserver) {
        this.mContext = context.getApplicationContext();
        WeakHandler weakHandler = new WeakHandler(looper, this);
        QmiHandler.setName2(weakHandler, "ChannelManager_<init>_mThreadHandler");
        this.mThreadHandler = weakHandler;
        this.mChannelSaver = iWsChannelSaver;
        this.mChannelKeeper = channelKeeper;
        this.mMessageHandler = iMessageHandler;
        this.mWsChannelEnableObserver = iEnableObserver;
        iEnableObserver.setEnableListener(this);
        runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.server.ChannelManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                iEnableObserver.startLoad();
                ChannelManager channelManager = ChannelManager.this;
                channelManager.tryConnectIfEnable(channelManager.mChannelSaver.loadWsChannels());
            }
        });
    }
}
