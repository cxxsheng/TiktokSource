package com.bytedance.common.wschannel;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.wschannel.LifeCycleMonitor;
import com.bytedance.common.wschannel.WschannelSdkInitParam;
import com.bytedance.common.wschannel.app.OnBindWsChannelServiceListener;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.client.WsChannelApi;
import com.bytedance.common.wschannel.client.WsChannelMultiProcessImpl;
import com.bytedance.common.wschannel.heartbeat.BaseHeartBeatPolicy;
import com.bytedance.common.wschannel.heartbeat.model.IHeartBeatMeta;
import com.bytedance.common.wschannel.heartbeat.monitor.HeartBeatMonitor;
import com.bytedance.common.wschannel.model.SsWsApp;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.common.wschannel.monitor.IWsSdkMonitor;
import com.bytedance.common.wschannel.server.PushChannelManager;
import com.bytedance.common.wschannel.server.WsChannelReceiver;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class WsChannelSdk {
    public static Application sApplication;
    public static boolean sCalculateAppState;
    public static DelayParam sDelayParams;
    public static volatile boolean sInit;
    public static boolean sIsCurrentBackground;
    public static String sProcessName;
    public static final Object sLock = new Object();
    public static WsChannelApi impl = new WsChannelMultiProcessImpl();
    public static AppStateListener mAppStateChangedListener = new AppStateListener();
    public static MemTrimListener mMemTrimListener = null;
    public static Map<Integer, ChannelInfo> mRegisterMap = new ConcurrentHashMap();
    public static Map<Integer, BaseHeartBeatPolicy> sHeartbeatPolicy = new ConcurrentHashMap();

    public static Context getContext() {
        return sApplication;
    }

    public static MemTrimListener getMemTrimListener() {
        return mMemTrimListener;
    }

    public static class AppStateListener implements LifeCycleMonitor.AppStateListener {
        public AppStateListener() {
        }

        @Override // com.bytedance.common.wschannel.LifeCycleMonitor.AppStateListener
        public void onEnterToBackground() {
            WsChannelSdk.sIsCurrentBackground = true;
            DelayParam delayParam = WsChannelSdk.sDelayParams;
            if (delayParam == null || delayParam.finishDelay) {
                WsChannelSdk.impl.onEnterToBackground(WsChannelSdk.sApplication);
            }
        }

        @Override // com.bytedance.common.wschannel.LifeCycleMonitor.AppStateListener
        public void onEnterToForeground() {
            WsChannelSdk.sIsCurrentBackground = false;
            DelayParam delayParam = WsChannelSdk.sDelayParams;
            if (delayParam == null || delayParam.finishDelay) {
                WsChannelSdk.impl.onEnterToForeground(WsChannelSdk.sApplication);
            }
        }
    }

    public static class DelayParam {
        public boolean finishDelay;
        public Map<Integer, ChannelInfo> mDelayMap;

        public DelayParam() {
            this.mDelayMap = new ConcurrentHashMap();
        }
    }

    public static void checkInit() {
        if (sInit) {
        } else {
            throw new IllegalStateException("please init first");
        }
    }

    public static void enterToBackground() {
        if (sInit && !sCalculateAppState) {
            mAppStateChangedListener.onEnterToBackground();
        }
    }

    public static void enterToForeground() {
        if (sInit && !sCalculateAppState) {
            mAppStateChangedListener.onEnterToForeground();
        }
    }

    public static void registerNetChangeReceiver() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            Application application = sApplication;
            Application application2 = sApplication;
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, new WsChannelReceiver(application2, PushChannelManager.inst(application2)), intentFilter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelSdk", "registerNetChangeReceiver", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void finishDelay() {
        checkInit();
        synchronized (sLock) {
            DelayParam delayParam = sDelayParams;
            if (delayParam != null && !delayParam.finishDelay) {
                delayParam.finishDelay = true;
                if (!delayParam.mDelayMap.isEmpty()) {
                    Iterator<ChannelInfo> it = sDelayParams.mDelayMap.values().iterator();
                    while (it.hasNext()) {
                        registerChannel(it.next());
                    }
                    sDelayParams.mDelayMap.clear();
                } else {
                    impl.tryStartPushProcess(sApplication, true, true);
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "WsChannelSdk_finishDelay");
                transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.common.wschannel.WsChannelSdk.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (WsChannelSdk.sIsCurrentBackground) {
                            WsChannelSdk.impl.onEnterToBackground(WsChannelSdk.sApplication);
                        } else {
                            WsChannelSdk.impl.onEnterToForeground(WsChannelSdk.sApplication);
                        }
                    }
                }, 2000L);
            }
        }
    }

    public static void init(WschannelSdkInitParam wschannelSdkInitParam) {
        doInitWithParam(wschannelSdkInitParam);
    }

    public static void setMemTrimListener(MemTrimListener memTrimListener) {
        mMemTrimListener = memTrimListener;
    }

    public static boolean isPrivateProtocolEnabled(int i) {
        return WsConstants.isPrivateProtocolEnabled(i);
    }

    public static void setMonitorInPush(IWsSdkMonitor iWsSdkMonitor) {
        HeartBeatMonitor.getInstance().setHeartBeatMonitor(iWsSdkMonitor);
    }

    public static <T extends IHeartBeatMeta> BaseHeartBeatPolicy<T> getHeartBeatPolicy(int i) {
        return sHeartbeatPolicy.get(Integer.valueOf(i));
    }

    public static boolean isEnable(Context context) {
        return WsChannelSettings.inst(context).isEnable();
    }

    public static boolean isOkChannelEnable(Context context) {
        return WsChannelSettings.inst(context).isOkChannelEnable();
    }

    public static void onTrimMemory(int i) {
        if (!sInit) {
            return;
        }
        impl.onTrimMemory(sApplication, i);
    }

    public static void doRealRegisterOrParametersChangedMethod(ChannelInfo channelInfo) {
        mRegisterMap.put(Integer.valueOf(channelInfo.channelId), channelInfo);
        impl.registerApp(sApplication, createParameterMap(channelInfo));
    }

    public static boolean isWsConnected(int i) {
        DelayParam delayParam = sDelayParams;
        if (delayParam == null || delayParam.finishDelay) {
            WsChannelApi wsChannelApi = impl;
            Application application = sApplication;
            wsChannelApi.tryStartPushProcess(application, Utils.isMainProcess(application, sProcessName));
        }
        return WsConstants.isWsChannelConnected(i);
    }

    public static void onParametersChanged(ChannelInfo channelInfo) {
        checkInit();
        synchronized (sLock) {
            DelayParam delayParam = sDelayParams;
            if (delayParam != null && !delayParam.finishDelay) {
                delayParam.mDelayMap.put(Integer.valueOf(channelInfo.channelId), channelInfo);
            } else {
                SsWsApp ssWsAppCreateParameterMap = createParameterMap(channelInfo);
                mRegisterMap.put(Integer.valueOf(channelInfo.channelId), channelInfo);
                impl.onParameterChange(sApplication, ssWsAppCreateParameterMap);
            }
        }
    }

    public static void registerChannel(ChannelInfo channelInfo) {
        checkInit();
        synchronized (sLock) {
            DelayParam delayParam = sDelayParams;
            if (delayParam != null && !delayParam.finishDelay) {
                delayParam.mDelayMap.put(Integer.valueOf(channelInfo.channelId), channelInfo);
            } else {
                doRealRegisterOrParametersChangedMethod(channelInfo);
            }
        }
    }

    public static void unregisterChannel(int i) {
        checkInit();
        WsConstants.remove(i);
        mRegisterMap.remove(Integer.valueOf(i));
        synchronized (sLock) {
            DelayParam delayParam = sDelayParams;
            if (delayParam != null && !delayParam.finishDelay) {
                delayParam.mDelayMap.remove(Integer.valueOf(i));
            }
        }
        finishDelay();
        impl.unRegisterApp(sApplication, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void doInitWithParam(com.bytedance.common.wschannel.WschannelSdkInitParam r9) {
        /*
            boolean r0 = com.bytedance.common.wschannel.WsChannelSdk.sInit
            if (r0 == 0) goto L5
            return
        L5:
            android.app.Application r8 = r9.getApplication()
            com.bytedance.common.wschannel.app.OnMessageReceiveListener r7 = r9.getListener()
            boolean r6 = r9.isCalculateAppState()
            boolean r1 = r9.isDelayStartPushProcess()
            com.bytedance.common.wschannel.app.OnBindWsChannelServiceListener r5 = r9.bindWsChannelServiceListener
            boolean r4 = r9.isEnableOfflineDetect()
            r3 = 1
            com.bytedance.common.wschannel.WsChannelSdk.sInit = r3
            com.bytedance.common.wschannel.WsChannelSdk.sApplication = r8
            com.bytedance.common.wschannel.WsChannelSdk.sCalculateAppState = r6
            java.lang.String r0 = com.bytedance.common.wschannel.utils.Utils.getCurProcessName(r8)
            com.bytedance.common.wschannel.WsChannelSdk.sProcessName = r0
            boolean r2 = com.bytedance.common.wschannel.utils.Utils.isMainProcess(r8, r0)
            if (r1 == 0) goto L6e
            if (r2 == 0) goto L71
            com.bytedance.common.wschannel.WsChannelSdk$DelayParam r1 = new com.bytedance.common.wschannel.WsChannelSdk$DelayParam
            r0 = 0
            r1.<init>()
            com.bytedance.common.wschannel.WsChannelSdk.sDelayParams = r1
            r0 = 0
            r1.finishDelay = r0
        L3b:
            if (r6 == 0) goto L4a
            com.bytedance.common.wschannel.LifeCycleMonitor r1 = new com.bytedance.common.wschannel.LifeCycleMonitor
            r1.<init>()
            com.bytedance.common.wschannel.WsChannelSdk$AppStateListener r0 = com.bytedance.common.wschannel.WsChannelSdk.mAppStateChangedListener
            r1.setAppStateChangedListener(r0)
            r8.registerActivityLifecycleCallbacks(r1)
        L4a:
            com.bytedance.common.wschannel.WsConstants.setOnMessageReceiveListener(r7)
            com.bytedance.common.wschannel.ConfigProvider r0 = r9.getOptLogic()
            com.bytedance.common.wschannel.WsConstants.setOptLogic(r0)
            com.bytedance.common.wschannel.WsConstants.setBindWsChannelServiceListener(r5)
            if (r8 == 0) goto L62
            com.bytedance.common.wschannel.WsChannelSettings r0 = com.bytedance.common.wschannel.WsChannelSettings.inst(r8)
            if (r0 == 0) goto L62
            r0.setEnableOfflineDetect(r4)
        L62:
            com.bytedance.common.wschannel.WsChannelSdk$DelayParam r0 = com.bytedance.common.wschannel.WsChannelSdk.sDelayParams
            if (r0 != 0) goto L6d
            com.bytedance.common.wschannel.client.WsChannelApi r1 = com.bytedance.common.wschannel.WsChannelSdk.impl
            android.app.Application r0 = com.bytedance.common.wschannel.WsChannelSdk.sApplication
            r1.tryStartPushProcess(r0, r2, r3)
        L6d:
            return
        L6e:
            if (r2 == 0) goto L71
            goto L3b
        L71:
            java.lang.String r0 = com.bytedance.common.wschannel.WsChannelSdk.sProcessName
            boolean r0 = com.bytedance.common.wschannel.utils.Utils.isMessageProcess(r0)
            if (r0 == 0) goto L62
            registerNetChangeReceiver()
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.wschannel.WsChannelSdk.doInitWithParam(com.bytedance.common.wschannel.WschannelSdkInitParam):void");
    }

    public static void sendPayload(WsChannelMsg wsChannelMsg) {
        checkInit();
        if (wsChannelMsg != null) {
            if (wsChannelMsg.getChannelId() > 0) {
                if (wsChannelMsg.getService() >= 0) {
                    if (wsChannelMsg.getMethod() > 0) {
                        if (wsChannelMsg.getPayload() != null) {
                            DelayParam delayParam = sDelayParams;
                            if (delayParam != null && !delayParam.finishDelay) {
                                finishDelay();
                            }
                            impl.sendPayload(sApplication, wsChannelMsg);
                            return;
                        }
                        throw new IllegalArgumentException("illegal payload");
                    }
                    throw new IllegalArgumentException("illegal method");
                }
                throw new IllegalArgumentException("illegal service");
            }
            throw new IllegalArgumentException("illegal channelId");
        }
        throw new IllegalArgumentException("WsChannelMsg can't be null");
    }

    public static String sendPayloadWithAck(WsChannelMsg wsChannelMsg) {
        checkInit();
        if (wsChannelMsg != null) {
            if (wsChannelMsg.getChannelId() > 0) {
                if (wsChannelMsg.getService() >= 0) {
                    if (wsChannelMsg.getMethod() > 0) {
                        if (wsChannelMsg.getPayload() != null) {
                            DelayParam delayParam = sDelayParams;
                            if (delayParam != null && !delayParam.finishDelay) {
                                finishDelay();
                            }
                            String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                            wsChannelMsg.setUUID(strReplace);
                            impl.sendPayload(sApplication, wsChannelMsg);
                            return strReplace;
                        }
                        throw new IllegalArgumentException("illegal payload");
                    }
                    throw new IllegalArgumentException("illegal method");
                }
                throw new IllegalArgumentException("illegal service");
            }
            throw new IllegalArgumentException("illegal channelId");
        }
        throw new IllegalArgumentException("WsChannelMsg can't be null");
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
                                    boolean z = channelInfo.privateProtocolEnabled;
                                    List<Integer> list = channelInfo.serviceIdList;
                                    if (!z || (list != null && !list.isEmpty())) {
                                        boolean z2 = channelInfo.disableFallbackWs;
                                        WsConstants.initServiceState(i4, list);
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
                                        ssWsAppBuilder.setExtra(TextUtils.join("&", arrayList.toArray()));
                                        ssWsAppBuilder.setHeaders(channelInfo.headers);
                                        ssWsAppBuilder.enableNewPrivateProtocol(z);
                                        ssWsAppBuilder.setServiceIdList(list);
                                        ssWsAppBuilder.setPrivateProtocolUrl(channelInfo.privateProtocolUrl);
                                        ssWsAppBuilder.setTransportMode(typeValue);
                                        ssWsAppBuilder.disableFallbackWS(z2);
                                        return ssWsAppBuilder.build();
                                    }
                                    throw new IllegalArgumentException("ServiceIdList cannot be empty when private protocol is enabled.");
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

    public static JSONObject parseServerTiming(String str) throws JSONException, NumberFormatException {
        long j;
        boolean z;
        long j2;
        String strRelease = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!splitStringIntoKeyValueMap(strRelease, "=", ";", Constants.ACCEPT_TIME_SEPARATOR_SP, linkedHashMap) || !linkedHashMap.containsKey("ttnet")) {
            return null;
        }
        Map map = (Map) linkedHashMap.get("ttnet");
        if (!map.containsKey("recv_time")) {
            return null;
        }
        long j3 = Long.parseLong((String) map.get("recv_time"));
        if (j3 < 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (map.containsKey("sta")) {
            j = Long.parseLong((String) map.get("sta"));
        } else {
            j = -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > 0) {
            j2 = j3 - j;
            z = true;
        } else {
            z = false;
            j2 = 0;
        }
        long j4 = jCurrentTimeMillis - j3;
        jSONObject.put("is_ack", z);
        jSONObject.put("tt_dur", j2);
        jSONObject.put("recv_call_dur", j4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j3);
        String str2 = "";
        sb.append("");
        jSONObject.put("receive_time", StringBuilderCache.release(sb));
        jSONObject.put("im_recv_time", jCurrentTimeMillis);
        Iterator it = linkedHashMap.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            if (str3.startsWith("client_") && str3.length() > 7) {
                str2 = str3;
                break;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("msg_type", str2.substring(7));
            Map map2 = (Map) linkedHashMap.get(str2);
            if (map2.containsKey("sta")) {
                long j5 = Long.parseLong((String) map2.get("sta"));
                if (j5 > 0) {
                    jSONObject.put("im_dur", jCurrentTimeMillis - j5);
                    jSONObject.put("send_call_dur", j - j5);
                }
            }
        }
        if (strRelease.substring(strRelease.length() - 1) != Constants.ACCEPT_TIME_SEPARATOR_SP) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("im_recv;dur=");
        sb3.append(j4);
        jSONObject.put("server_timing", StringBuilderCache.release(sb3));
        return jSONObject;
    }

    public static void initWithoutLifeCycle(Application application, OnMessageReceiveListener onMessageReceiveListener) {
        doInit(application, onMessageReceiveListener, false, false, null);
    }

    public static boolean isWsServiceConnected(int i, int i2) {
        return WsConstants.isServiceConnected(i, i2);
    }

    public static void setAutoConnectDisabledChannelIds(Context context, ArrayList<Integer> arrayList) {
        WsChannelSettings.inst(context).setAutoConnectDisabledChannelIds(arrayList);
    }

    public static void setEnableReportAppState(Context context, boolean z) {
        WsChannelSettings.inst(context).setReportAppStateEnable(z);
    }

    public static void setOkChannelEnable(Context context, boolean z) {
        WsChannelSettings.inst(context).setOKChannelEnable(z);
    }

    public static void setRetrySendMsgDelayTimeMillis(Context context, long j) {
        WsChannelSettings.inst(context).setRetrySendMsgDelay(j);
    }

    public static void setSocketLimit(Context context, long j) {
        WsChannelSettings.inst(context).setSocketReadLimitSize(j);
    }

    public static void init(Application application, OnMessageReceiveListener onMessageReceiveListener) {
        doInit(application, onMessageReceiveListener, false, true, null);
    }

    public static void onToutiaoWsChannelParametersChanged(ChannelInfo channelInfo, String str) {
        channelInfo.extra.put("sid", str);
        onParametersChanged(channelInfo);
    }

    public static void registerService(int i, int i2) {
        checkInit();
        impl.registerServiceId(sApplication, i, i2);
    }

    public static void registerToutianChannel(ChannelInfo channelInfo, String str) {
        channelInfo.extra.put("sid", str);
        registerChannel(channelInfo);
    }

    public static <T extends IHeartBeatMeta> void setHeartBeatPolicy(int i, BaseHeartBeatPolicy<T> baseHeartBeatPolicy) {
        sHeartbeatPolicy.put(Integer.valueOf(i), baseHeartBeatPolicy);
    }

    public static void unregisterService(int i, int i2) {
        checkInit();
        impl.unregisterServiceId(sApplication, i, i2);
        WsConstants.removeService(i, i2);
    }

    public static void setEnable(Context context, boolean z) {
        boolean zIsEnable = WsChannelSettings.inst(context).isEnable();
        WsChannelSettings.inst(context).setEnable(z);
        if (!zIsEnable && z) {
            Iterator<ChannelInfo> it = mRegisterMap.values().iterator();
            while (it.hasNext()) {
                registerChannel(it.next());
            }
        }
    }

    public static JSONObject reportFrontierMessageMetrics(WsChannelMsg wsChannelMsg, int i) throws JSONException {
        ChannelInfo channelInfo = mRegisterMap.get(Integer.valueOf(i));
        if (channelInfo != null && wsChannelMsg != null) {
            try {
                JSONObject serverTiming = parseServerTiming(wsChannelMsg.getServerTiming());
                if (serverTiming == null) {
                    return null;
                }
                serverTiming.put("im_rt", true);
                serverTiming.put("msgid", wsChannelMsg.getMsgId());
                serverTiming.put("service_id", wsChannelMsg.getService());
                serverTiming.put("fpid", channelInfo.fpid);
                serverTiming.put("qid", channelInfo.aid);
                if (channelInfo.privateProtocolEnabled) {
                    serverTiming.put("mode", channelInfo.transportMode.getTypeValue());
                    serverTiming.put("host", channelInfo.privateProtocolUrl);
                } else {
                    serverTiming.put("mode", 4);
                    serverTiming.put("host", channelInfo.urls.get(0));
                }
                Logger.debug();
                return serverTiming;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelSdk", "reportFrontierMessageMetrics", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public static void init(Application application, OnMessageReceiveListener onMessageReceiveListener, boolean z) {
        doInit(application, onMessageReceiveListener, z, true, null);
    }

    public static void init(Application application, OnMessageReceiveListener onMessageReceiveListener, OnBindWsChannelServiceListener onBindWsChannelServiceListener, boolean z) {
        doInit(application, onMessageReceiveListener, z, true, onBindWsChannelServiceListener);
    }

    public static void doInit(Application application, OnMessageReceiveListener onMessageReceiveListener, boolean z, boolean z2, OnBindWsChannelServiceListener onBindWsChannelServiceListener) {
        WschannelSdkInitParam.Builder builder = new WschannelSdkInitParam.Builder();
        builder.application(application);
        builder.messageReceiveListener(onMessageReceiveListener);
        builder.delayStartPushProcess(z);
        builder.calculateAppState(z2);
        builder.enableOfflineDetect(false);
        builder.bindWsChannelServiceListener(onBindWsChannelServiceListener);
        doInitWithParam(builder.build());
    }

    public static boolean splitStringIntoKeyValueMap(String str, String str2, String str3, String str4, Map<String, Map<String, String>> map) {
        String[] strArrSplit;
        String[] strArrSplit2;
        String[] strArrSplit3;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || map == null || (strArrSplit = str.split(str4)) == null) {
            return false;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            if (!TextUtils.isEmpty(strArrSplit[i]) && (strArrSplit2 = strArrSplit[i].trim().split(str3)) != null && strArrSplit2.length >= 2) {
                String str5 = strArrSplit2[0];
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (int i2 = 1; i2 < strArrSplit2.length; i2++) {
                    if (!TextUtils.isEmpty(strArrSplit2[i2]) && (strArrSplit3 = strArrSplit2[i2].trim().split(str2)) != null && strArrSplit3.length == 2 && !TextUtils.isEmpty(strArrSplit3[0]) && !TextUtils.isEmpty(strArrSplit3[1])) {
                        linkedHashMap.put(strArrSplit3[0], strArrSplit3[1]);
                    }
                }
                if (linkedHashMap.size() > 0) {
                    map.put(str5, linkedHashMap);
                }
            }
        }
        if (map.size() == 0) {
            return false;
        }
        return true;
    }
}
