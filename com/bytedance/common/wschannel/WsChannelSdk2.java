package com.bytedance.common.wschannel;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.wschannel.LifeCycleMonitor;
import com.bytedance.common.wschannel.app.OnMessageAckListener;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.app.OnServiceConnectListener;
import com.bytedance.common.wschannel.client.WsChannelApi;
import com.bytedance.common.wschannel.client.WsChannelSingleProcessImpl;
import com.bytedance.common.wschannel.model.SsWsApp;
import com.bytedance.common.wschannel.server.MainChannelManager;
import com.bytedance.common.wschannel.server.WsChannelReceiver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes44.dex */
public class WsChannelSdk2 {
    public static WsChannelApi impl = new WsChannelSingleProcessImpl();
    public static Map<Integer, WsChannelImpl> mChannels = new ConcurrentHashMap();
    public static AtomicBoolean sInited = new AtomicBoolean(false);
    public static boolean sIsCurrentBackground = true;

    public static class AppStateListener implements LifeCycleMonitor.AppStateListener {
        public final Application mApp;

        @Override // com.bytedance.common.wschannel.LifeCycleMonitor.AppStateListener
        public void onEnterToBackground() {
            WsChannelSdk2.sIsCurrentBackground = true;
            if (WsChannelSdk2.sInited.get()) {
                WsChannelSdk2.impl.onEnterToBackground(this.mApp);
            }
        }

        @Override // com.bytedance.common.wschannel.LifeCycleMonitor.AppStateListener
        public void onEnterToForeground() {
            WsChannelSdk2.sIsCurrentBackground = false;
            if (WsChannelSdk2.sInited.get()) {
                WsChannelSdk2.impl.onEnterToForeground(this.mApp);
            }
        }

        public AppStateListener(Application application) {
            this.mApp = application;
        }
    }

    public static WsChannelImpl getChannel(int i) {
        return mChannels.get(Integer.valueOf(i));
    }

    public static void unregister(int i) {
        mChannels.remove(Integer.valueOf(i));
    }

    public static void monitorLifeCycle(Context context) {
        Application application = (Application) context.getApplicationContext();
        LifeCycleMonitor lifeCycleMonitor = new LifeCycleMonitor();
        lifeCycleMonitor.setAppStateChangedListener(new AppStateListener(application));
        application.registerActivityLifecycleCallbacks(lifeCycleMonitor);
    }

    public static void tryInit(Context context) {
        if (sInited.compareAndSet(false, true)) {
            if (sIsCurrentBackground) {
                impl.onEnterToBackground(context);
            } else {
                impl.onEnterToForeground(context);
            }
            registerNetChangeReceiver(context);
        }
    }

    public static void registerNetChangeReceiver(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, new WsChannelReceiver(context, MainChannelManager.inst(context)), intentFilter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelSdk2", "registerNetChangeReceiver", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static SsWsApp createParameterMap(ChannelInfo channelInfo) {
        Map<String, String> map = channelInfo.extra;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(Uri.encode(entry.getValue()));
                arrayList.add(StringBuilderCache.release(sb));
            }
        }
        int i = channelInfo.aid;
        if (i > 0) {
            String str = channelInfo.deviceId;
            if (!StringUtils.isEmpty(str)) {
                String str2 = channelInfo.installId;
                if (!StringUtils.isEmpty(str2)) {
                    int i2 = channelInfo.fpid;
                    if (i2 > 0) {
                        String str3 = channelInfo.appKey;
                        if (!StringUtils.isEmpty(str3)) {
                            int i3 = channelInfo.updateVersionCode;
                            if (i3 > 0) {
                                int i4 = channelInfo.channelId;
                                if (i4 > 0) {
                                    int typeValue = channelInfo.transportMode.getTypeValue();
                                    SsWsApp.SsWsAppBuilder ssWsAppBuilder = new SsWsApp.SsWsAppBuilder();
                                    ssWsAppBuilder.setAppId(i);
                                    ssWsAppBuilder.setDeviceId(str);
                                    ssWsAppBuilder.setInstallId(str2);
                                    ssWsAppBuilder.setFPID(i2);
                                    ssWsAppBuilder.setAppKey(str3);
                                    ssWsAppBuilder.setConnectUrls(channelInfo.urls);
                                    ssWsAppBuilder.setAppVersion(i3);
                                    ssWsAppBuilder.setPlatform(0);
                                    ssWsAppBuilder.setChannelId(i4);
                                    ssWsAppBuilder.setHeaders(channelInfo.headers);
                                    ssWsAppBuilder.setExtra(TextUtils.join("&", arrayList.toArray()));
                                    ssWsAppBuilder.enableNewPrivateProtocol(channelInfo.privateProtocolEnabled);
                                    ssWsAppBuilder.setServiceIdList(channelInfo.serviceIdList);
                                    ssWsAppBuilder.setPrivateProtocolUrl(channelInfo.privateProtocolUrl);
                                    ssWsAppBuilder.setTransportMode(typeValue);
                                    ssWsAppBuilder.disableFallbackWS(channelInfo.disableFallbackWs);
                                    return ssWsAppBuilder.build();
                                }
                                throw new IllegalArgumentException("channelId <= 0 ,please set channelId first");
                            }
                            throw new IllegalArgumentException("appVersion <= 0 ,please set appVersion first");
                        }
                        throw new IllegalArgumentException("appKey is empty,please set appKey first");
                    }
                    throw new IllegalArgumentException("fpid <= 0 ,please set fpid first");
                }
                throw new IllegalArgumentException("installId is empty ,please set installId first");
            }
            throw new IllegalArgumentException("deviceId is empty ,please set deviceId first");
        }
        throw new IllegalArgumentException("aid == 0 ,please set aid first");
    }

    public static WsChannel registerChannel(Context context, ChannelInfo channelInfo, OnMessageReceiveListener onMessageReceiveListener) {
        return registerChannel(context.getApplicationContext(), channelInfo, onMessageReceiveListener, null, null);
    }

    public static WsChannel registerChannel(Context context, ChannelInfo channelInfo, OnMessageReceiveListener onMessageReceiveListener, OnServiceConnectListener onServiceConnectListener, OnMessageAckListener onMessageAckListener) {
        tryInit(context.getApplicationContext());
        WsChannelImpl wsChannelImpl = new WsChannelImpl(context.getApplicationContext(), impl, channelInfo, onMessageReceiveListener, onServiceConnectListener, onMessageAckListener);
        mChannels.put(Integer.valueOf(channelInfo.channelId), wsChannelImpl);
        wsChannelImpl.register();
        return wsChannelImpl;
    }
}
