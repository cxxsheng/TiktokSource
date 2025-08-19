package com.ss.videoarch.live;

import X.C435790GwA;
import X.C437100GyH;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.TTDispatchResult;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.videoarch.live.LiveIOManagerPort;
import com.ss.videoarch.strategy.IFunctionCalledByStrategyEngine;
import com.ss.videoarch.strategy.LiveStrategyManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LiveIOWrapper {
    public static ILiveIOListener LJIL;
    public static Context LJJ;
    public String LJIIJJI;
    public LiveIONetworkMonitor LJIILLIIL;
    public final Object LIZ = new Object();
    public LiveIOManagerPort LIZIZ = null;
    public long LIZJ = 5000;
    public final long LIZLLL = 1500;
    public int LJ = 10;
    public int LJFF = 0;
    public final LiveIOLibraryLoader LJI = new LiveIOLibraryLoader();
    public String LJII = null;
    public ILiveIOSettingBundle LJIIIIZZ = null;
    public Handler LJIIIZ = null;
    public HandlerThread LJIIJ = null;
    public long LJIIL = 0;
    public int LJIILIIL = 0;
    public int LJIILJJIL = 0;
    public int LJIILL = 1;
    public final BroadcastReceiver LJIIZILJ = new BroadcastReceiver() { // from class: com.ss.videoarch.live.LiveIOWrapper.1
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final void LIZ(Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            if (!isInitialStickyBroadcast() && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                try {
                    if (LiveIOWrapper.this.LJIIIZ != null) {
                        Message message = new Message();
                        message.what = 1026;
                        message.obj = context;
                        LiveIOWrapper.this.LJIIIZ.sendMessage(message);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.l.LiveIOWrapper$1", "com_ss_videoarch_live_LiveIOWrapper$1__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    };
    public final LiveIOManagerPort.LiveIOALogListener LJIJ = new LiveIOManagerPort.LiveIOALogListener() { // from class: com.ss.videoarch.live.LiveIOWrapper.2
        @Override // com.ss.videoarch.live.LiveIOManagerPort.LiveIOALogListener
        public final void onALog(String str) {
            ILiveIOListener iLiveIOListener = LiveIOWrapper.LJIL;
            if (iLiveIOListener != null || str != null) {
                iLiveIOListener.LIZIZ(str);
            }
        }
    };
    public final LiveIOManagerPort.LiveIOStatisticsListener LJIJI = new LiveIOManagerPort.LiveIOStatisticsListener() { // from class: com.ss.videoarch.live.LiveIOWrapper.3
        @Override // com.ss.videoarch.live.LiveIOManagerPort.LiveIOStatisticsListener
        public final void onStatistics(String str, String str2) throws JSONException {
            if (LiveIOWrapper.LJIL != null && str2 != null && str != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("category", jSONObject);
                    LiveIOWrapper.LJIL.LIZ(str, jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.l.LiveIOWrapper$3", "onStatistics", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    };
    public final LiveIOManagerPort.LiveIOTTNetListener LJIJJ = new LiveIOManagerPort.LiveIOTTNetListener() { // from class: com.ss.videoarch.live.LiveIOWrapper.4
        @Override // com.ss.videoarch.live.LiveIOManagerPort.LiveIOTTNetListener
        public final int getEffectiveConnectionType() {
            return TTNetInit.getEffectiveConnectionType();
        }

        @Override // com.ss.videoarch.live.LiveIOManagerPort.LiveIOTTNetListener
        public final String getDomainUrl(String str) throws JSONException {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            try {
                TTDispatchResult tTDispatchResultTtUrlDispatch = TTNetInit.ttUrlDispatch(str);
                if (!TextUtils.isEmpty(tTDispatchResultTtUrlDispatch.getFinalUrl())) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, tTDispatchResultTtUrlDispatch.getFinalUrl());
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.l.LiveIOWrapper$4", "getDomainUrl", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }

        @Override // com.ss.videoarch.live.LiveIOManagerPort.LiveIOTTNetListener
        public final List<String> ttDnsResolve(String str) {
            List<String> list;
            List<String> arrayList = new ArrayList<>();
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("x-ttnet-httpdns-auth-id", "2102328933");
                linkedHashMap.put("x-ttnet-httpdns-auth-key", "NkVWU0FxeTBvN05xUHZONQ==");
                C437100GyH c437100GyHTTDnsResolve = TTNetInit.TTDnsResolve(str, 0, linkedHashMap);
                if (c437100GyHTTDnsResolve.LIZ == 0 && (list = c437100GyHTTDnsResolve.LIZIZ) != null && !list.isEmpty()) {
                    arrayList = c437100GyHTTDnsResolve.LIZIZ;
                    return arrayList;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.l.LiveIOWrapper$4", "ttDnsResolve", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return arrayList;
        }
    };
    public final LiveIOManagerPort.LiveIOStrategySDKListener LJIJJLI = new AnonymousClass5();

    public static class Holder {
        public static final LiveIOWrapper LIZ = new LiveIOWrapper();
    }

    public static LiveIOWrapper LIZIZ() {
        return Holder.LIZ;
    }

    /* renamed from: com.ss.videoarch.live.LiveIOWrapper$5, reason: invalid class name */
    public class AnonymousClass5 implements LiveIOManagerPort.LiveIOStrategySDKListener {
        @Override // com.ss.videoarch.live.LiveIOManagerPort.LiveIOStrategySDKListener
        public final String getP2pStrategyInfo() {
            return (String) LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(0, 52, new String(), null);
        }

        @Override // com.ss.videoarch.live.LiveIOManagerPort.LiveIOStrategySDKListener
        public final void notifyPreConnectInfo(String str) {
            LiveStrategyManager.inst().notifyInfo(2, 0, str);
        }

        @Override // com.ss.videoarch.live.LiveIOManagerPort.LiveIOStrategySDKListener
        public final JSONObject executeCommand(int i, JSONObject jSONObject) {
            return LiveStrategyManager.inst().executeCommand(2, i, 0, jSONObject);
        }
    }

    public class LiveIONetworkMonitor {
        public final ConnectivityManager LIZ = (ConnectivityManager) LiveIOWrapper.LJJ.getSystemService("connectivity");
        public long LIZIZ;
        public long LIZJ;
        public long LIZLLL;

        public final boolean LIZ() {
            try {
                if (Build.VERSION.SDK_INT < 24) {
                    return false;
                }
                if (this.LIZ == null) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.l.LiveIOWrapper$LiveIONetworkMonitor", "preCheck", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }

        public LiveIONetworkMonitor() {
        }

        public final void LIZIZ(long j) {
            if (LiveIOWrapper.this.LJIIIZ != null) {
                Message message = new Message();
                message.what = 1028;
                message.obj = Long.valueOf(j);
                LiveIOWrapper.this.LJIIIZ.sendMessage(message);
            }
        }

        public final void LIZJ(long j) {
            if (LiveIOWrapper.this.LJIIIZ != null) {
                Message message = new Message();
                message.what = 1029;
                message.obj = Long.valueOf(j);
                LiveIOWrapper.this.LJIIIZ.sendMessage(message);
            }
        }
    }

    public final boolean LJFF() {
        synchronized (this.LIZ) {
            LiveIOManagerPort liveIOManagerPort = this.LIZIZ;
            if (liveIOManagerPort == null) {
                return false;
            }
            return liveIOManagerPort.isRunning();
        }
    }

    public static int LIZ() {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) LJJ.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                return -1;
            }
            int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
            if (type != 0) {
                if (type != 1) {
                    return -1;
                }
                return 0;
            }
            int subtype = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtype();
            if (subtype != 20) {
                switch (subtype) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 3;
                    case 13:
                        return 1;
                    default:
                        return -1;
                }
            }
            return 4;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.l.LiveIOWrapper", "getCurrentNetworkType", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public class SysInfoSyncRunner implements Runnable {
        public CallbackRunnable _d_p;
        public final WeakReference<LiveIOWrapper> a;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            int intExtra;
            int intProperty;
            int intProperty2;
            LiveIOWrapper liveIOWrapper = this.a.get();
            if (liveIOWrapper != null && liveIOWrapper.LJFF()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    Runtime runtime = Runtime.getRuntime();
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ActivityManager activityManager = (ActivityManager) LiveIOWrapper.LJJ.getSystemService("activity");
                    if (activityManager != null) {
                        activityManager.getMemoryInfo(memoryInfo);
                    }
                    Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(LiveIOWrapper.LJJ, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                    int i = 0;
                    if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null) {
                        intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("temperature", 0) / 10;
                    } else {
                        intExtra = 0;
                    }
                    BatteryManager batteryManager = (BatteryManager) LiveIOWrapper.LJJ.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        intProperty2 = batteryManager.getIntProperty(4);
                        intProperty = batteryManager.getIntProperty(6);
                    } else {
                        intProperty = 0;
                        intProperty2 = 0;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("battery_percentage", intProperty2);
                    jSONObject2.put("battery_temperature", intExtra);
                    jSONObject2.put("battery_status", intProperty);
                    jSONObject.put("DEVICE-Battery", jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("sys_total_mem", memoryInfo.totalMem);
                    jSONObject3.put("sys_avail_mem", memoryInfo.availMem);
                    if (memoryInfo.lowMemory) {
                        i = 1;
                    }
                    jSONObject3.put("sys_low_mem_flag", i);
                    jSONObject3.put("app_max_mem", runtime.maxMemory());
                    jSONObject3.put("app_total_mem", runtime.totalMemory());
                    jSONObject3.put("app_free_mem", runtime.freeMemory());
                    jSONObject.put("DEVICE-Memory", jSONObject3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.l.LiveIOWrapper$SysInfoSyncRunner", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (jSONObject.length() != 0) {
                    liveIOWrapper.LIZIZ.setStringValue(1136, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                liveIOWrapper.LJIIIZ.postDelayed(LiveIOWrapper.this.new SysInfoSyncRunner(liveIOWrapper), liveIOWrapper.LJIIL);
            }
        }

        public SysInfoSyncRunner(LiveIOWrapper liveIOWrapper) {
            this.a = new WeakReference<>(liveIOWrapper);
        }
    }

    public final long LIZJ(int i) {
        if (LJFF()) {
            return this.LIZIZ.getLongValue(i);
        }
        return -1L;
    }

    public class LiveIOHandler extends TransmitHandler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                LJI(message);
            } finally {
                StackCarrier.restore();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0179  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJI(android.os.Message r16) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 848
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.live.LiveIOWrapper.LiveIOHandler.LJI(android.os.Message):void");
        }

        public LiveIOHandler(Looper looper) {
            super(looper);
        }
    }

    public final long LIZLLL(String str, int i) {
        if (LJFF()) {
            return this.LIZIZ.getLongValueByStr(str, i);
        }
        return -1L;
    }

    public final String LJ(String str, int i) {
        if (LJFF()) {
            return this.LIZIZ.getStringValueByStr(str, i);
        }
        return null;
    }

    public static class LiveIOFunctionCalledByStrategyEngine implements IFunctionCalledByStrategyEngine {
        @Override // com.ss.videoarch.strategy.IFunctionCalledByStrategyEngine
        public final <T> T callFunctionByKey(int i, T t2) {
            if (t2 == null) {
                return null;
            }
            LiveIOWrapper liveIOWrapper = Holder.LIZ;
            if (liveIOWrapper.LJFF() && i == 1) {
                try {
                    JSONObject jSONObject = new JSONObject(String.valueOf(t2));
                    String strOptString = jSONObject.optString("url_info");
                    String strOptString2 = jSONObject.optString("preconn_params");
                    if (strOptString != null && liveIOWrapper.LJFF()) {
                        liveIOWrapper.LIZIZ.preConnect(strOptString, strOptString2);
                        return null;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.l.LiveIOWrapper$LiveIOFunctionCalledByStrategyEngine", "callFunctionByKey", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return null;
        }
    }

    public final void LJI(int i, String str, long j) {
        if (LJFF()) {
            this.LIZIZ.setInt64ValueByStrKey(i, str, j);
        }
    }

    public final void LJII(Context context, C435790GwA c435790GwA, LiveIOConfig liveIOConfig) {
        if (context != null) {
            LJJ = context;
            this.LIZJ = ((Integer) c435790GwA.getSettingsValueForKey("liveio_load_so_interval", 5000)).intValue();
            this.LJ = ((Integer) c435790GwA.getSettingsValueForKey("liveio_load_so_maxcount", 10)).intValue();
            this.LJIIL = ((Integer) c435790GwA.getSettingsValueForKey("liveio_get_sysinfo_interval", 0)).intValue();
            this.LJIILIIL = ((Integer) c435790GwA.getSettingsValueForKey("liveio_use_least_thread", 0)).intValue();
            this.LJIILJJIL = ((Integer) c435790GwA.getSettingsValueForKey("check_before_load_quic_so", 0)).intValue();
            this.LJIILL = ((Integer) c435790GwA.getSettingsValueForKey("liveio_network_monitor", 1)).intValue();
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"device_id\":\"");
            sb.append(liveIOConfig.LIZIZ);
            sb.append("\",\"app_id\":");
            sb.append(liveIOConfig.LIZJ);
            sb.append(",\"device_score\":");
            sb.append(liveIOConfig.LIZLLL);
            sb.append("}");
            jSONObject.put("app_info", StringBuilderCache.release(sb));
            jSONObject.put("cache_dir", liveIOConfig.LIZ);
            this.LJIIIIZZ = c435790GwA;
            jSONObject.put("commom_container_conf", c435790GwA.getSettingsValueForKey("commom_container_conf", "{}"));
            jSONObject.put("http_container_conf", c435790GwA.getSettingsValueForKey("http_container_conf", "{}"));
            jSONObject.put("connect_pool_container_conf", c435790GwA.getSettingsValueForKey("connect_pool_container_conf", "{}"));
            jSONObject.put("pcdn_container_conf", c435790GwA.getSettingsValueForKey("pcdn_container_conf", "{}"));
            jSONObject.put("preconnect_container_conf", c435790GwA.getSettingsValueForKey("preconnect_container_conf", "{}"));
            jSONObject.put("ttquic_engine_config", c435790GwA.getSettingsValueForKey("ttquic_engine_config", "{}"));
            jSONObject.put("liveio_use_least_thread", c435790GwA.getSettingsValueForKey("liveio_use_least_thread", 0));
            String str = (String) c435790GwA.getSettingsValueForKey("io_lib_name", "avio");
            if (!str.endsWith(".so")) {
                str = String.format("lib%s.so", str);
            }
            jSONObject.put("io_lib_name", str);
            this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (this.LJIIJ == null) {
                HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM("startliveio", 1);
                this.LJIIJ = handlerThreadObtainReuseHandlerThreadForASM;
                ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
            }
            if (this.LJIIIZ == null) {
                LiveIOHandler liveIOHandler = new LiveIOHandler(this.LJIIJ.getLooper());
                QmiHandler.setName2(liveIOHandler, "LiveIOWrapper_startLiveIO_mLiveIOHandler");
                this.LJIIIZ = liveIOHandler;
                liveIOHandler.sendEmptyMessage(1025);
            }
        }
    }
}
