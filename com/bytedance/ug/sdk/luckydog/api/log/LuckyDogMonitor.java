package com.bytedance.ug.sdk.luckydog.api.log;

import X.C1159840gB9;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.MonitorEvent;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class LuckyDogMonitor {
    public static final CopyOnWriteArrayList<MonitorEvent> LIZ = new CopyOnWriteArrayList<>();
    public static volatile boolean LIZIZ = false;

    public static void LIZ(MonitorEvent monitorEvent) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        if (monitorEvent == null) {
            return;
        }
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.isDebug()) {
            try {
                String serviceName = monitorEvent.getServiceName();
                int status = monitorEvent.getStatus();
                JSONObject duration = monitorEvent.getDuration();
                JSONObject category = monitorEvent.getCategory();
                JSONObject metric = monitorEvent.getMetric();
                JSONObject logExtra = monitorEvent.getLogExtra();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = "empty";
                if (category == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "empty";
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(category);
                }
                if (metric == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "empty";
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(metric);
                }
                if (duration == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = "empty";
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(duration);
                }
                if (logExtra != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(logExtra);
                }
                String str = "LuckyDogMonitor_" + serviceName;
                LuckyDogLogger.d(str, "status: " + status + ", category: " + strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString + ", metric: " + strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 + ", duration: " + strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 + ", logExtra: " + strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 + ", did : " + luckyDogApiConfigManager.getDeviceId());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.log.LuckyDogMonitor", "printMonitorEvent", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.d("LuckyDogMonitor", th.getMessage());
            }
        }
        String serviceName2 = monitorEvent.getServiceName();
        JSONObject category2 = monitorEvent.getCategory();
        JSONObject metric2 = monitorEvent.getMetric();
        JSONObject logExtra2 = monitorEvent.getLogExtra();
        LuckyDogApiConfigManager luckyDogApiConfigManager2 = LuckyDogApiConfigManager.INSTANCE;
        Context appContext = luckyDogApiConfigManager2.getAppContext();
        if (appContext != null) {
            if (!C1159840gB9.LIZIZ) {
                C1159840gB9.LIZIZ = true;
                Npth.registerSdk(Integer.parseInt("290983"), LuckyDogUtils.getLuckyDogApiVersionName());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("device_id", luckyDogApiConfigManager2.getDeviceId());
                    jSONObject.put("host_aid", String.valueOf(luckyDogApiConfigManager2.getAppId()));
                    jSONObject.put("sdk_version", LuckyDogUtils.getLuckyDogApiVersionName());
                    jSONObject.put("update_version_code", String.valueOf(luckyDogApiConfigManager2.getUpdateVersionCode()));
                    SDKMonitorUtils.setDefaultReportUrl("290983", CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/collect/"));
                    SDKMonitorUtils.setConfigUrl("290983", CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/appmonitor/v2/settings"));
                    SDKMonitorUtils.initMonitor(appContext, "290983", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0Gxu
                        @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                        public final String getSessionId() {
                            return null;
                        }

                        @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                        public final Map<String, String> getCommonParams() {
                            HashMap map = new HashMap();
                            map.put("oversea", "0");
                            return map;
                        }
                    });
                    C1159840gB9.LIZ = SDKMonitorUtils.getInstance("290983");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.log.SDKMonitorUtil", "in", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("SDKMonitorUtil", e.getMessage());
                    C1159840gB9.LIZIZ = false;
                }
            }
            if (C1159840gB9.LIZIZ && C1159840gB9.LIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Monitor] ");
                sb.append(serviceName2);
                sb.append(", ");
                sb.append(category2);
                sb.append(", ");
                sb.append(metric2);
                sb.append(", ");
                sb.append(logExtra2);
                LuckyDogLogger.d("SDKMonitorUtil", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(serviceName2)) {
                    SDKMonitor sDKMonitor = C1159840gB9.LIZ;
                    if (sDKMonitor == null) {
                        Intrinsics.throwNpe();
                    }
                    sDKMonitor.monitorEvent(serviceName2, category2, metric2, logExtra2);
                }
            }
        }
    }

    public static void onMonitorEvent(String str, JSONObject jSONObject) {
        onMonitorEvent(str, 0, null, jSONObject, null, null);
    }

    public static void onMonitorEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) throws JSONException {
        MonitorEvent monitorEvent = new MonitorEvent();
        monitorEvent.setServiceName(str);
        monitorEvent.setStatus(i);
        monitorEvent.setCategory(jSONObject2);
        monitorEvent.setDuration(jSONObject);
        monitorEvent.setLogExtra(jSONObject4);
        monitorEvent.setMetric(jSONObject3);
        if (TextUtils.isEmpty(LuckyDogApiConfigManager.INSTANCE.getDeviceId())) {
            LuckyDogLogger.d("LuckyDogMonitor", "add cache monitor event");
            LIZ.add(monitorEvent);
            LIZIZ = true;
            return;
        }
        LIZ(monitorEvent);
        if (!LIZIZ) {
            return;
        }
        LuckyDogLogger.d("LuckyDogMonitor", "flushCacheMonitorEvent");
        CopyOnWriteArrayList<MonitorEvent> copyOnWriteArrayList = LIZ;
        synchronized (copyOnWriteArrayList) {
            LIZIZ = false;
            if (copyOnWriteArrayList.size() <= 0) {
                return;
            }
            Iterator<MonitorEvent> it = copyOnWriteArrayList.iterator();
            if (it == null) {
                return;
            }
            while (it.hasNext()) {
                LIZ(it.next());
            }
            LIZ.clear();
            LuckyDogLogger.d("LuckyDogMonitor", "flush cache monitor end");
        }
    }
}
