package com.bytedance.apm;

import X.C0H0G;
import X.C0H0H;
import X.C0H5R;
import X.C0HT8;
import X.C0HTA;
import X.C1266750ixa;
import X.C1274060j9N;
import X.C1282670jNG;
import X.C1283230jOA;
import X.C1284030jPS;
import X.C1284060jPV;
import X.C1284380jQ1;
import X.C1284530jQG;
import X.C1284700jQX;
import X.C1285010jR2;
import X.C1285280jRT;
import X.C1285410jRg;
import X.C1286040jSh;
import X.C1286340jTB;
import X.C1287080jUN;
import X.C1287140jUT;
import X.C20161313ns;
import X.C2178211A6m;
import X.C445530HSi;
import X.InterfaceC1286490jTQ;
import Y.AComparatorS80S0000000_27;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.ApiData;
import com.bytedance.apm.data.type.CommonLogData;
import com.bytedance.apm.data.type.EventData;
import com.bytedance.apm.data.type.ExceptionLogData;
import com.bytedance.apm.data.type.MetricsData;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.data.type.UIActionData;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.apm.perf.PerfCollectUtils;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.FileUtils;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.apm.util.TimeUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.IFileUploadCallback;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.ss.android.ugc.aweme.lancet.CommonEventDelivererLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.net.monitor.TrafficErrorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApmAgent {
    public static boolean FAST_MODE = false;
    public static AtomicLong atomicLong = new AtomicLong(0);
    public static boolean sDeepCopy = false;
    public static long sLastCheckDiskTime = -1;
    public static MappedByteBuffer sMappedByteBuffer;
    public static File sProcessLogsFolder;

    public static void addBlockFilter(Map<String, String> map) {
    }

    public static void addFpsFilter(Map<String, String> map) {
    }

    public static void monitorCommonLog(String str, JSONObject jSONObject, boolean z) throws JSONException {
        com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorCommonLog(str, jSONObject, z);
    }

    public static void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorDuration(str, jSONObject, jSONObject2);
    }

    public static void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2, long j) throws JSONException {
        com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorDuration(str, jSONObject, jSONObject2, j);
    }

    public static void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void monitorExceptionLog(String str, JSONObject jSONObject) throws JSONException {
        com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorExceptionLog(str, jSONObject);
    }

    public static void monitorImageSample(String str, int i, String str2, long j, JSONObject jSONObject) {
    }

    public static void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
    }

    public static void monitorStatusAndEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorStatusAndEvent(str, i, jSONObject, jSONObject2, jSONObject3);
    }

    public static void monitorStatusRate(String str, int i, JSONObject jSONObject) throws JSONException {
        com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorStatusRate(str, i, jSONObject);
    }

    public static void reportLegacyMonitorLog(Context context, long j, long j2, boolean z) {
    }

    public static void trafficStats(long j, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_ApmLancet_trafficStats(j, str, str2, str3, jSONObject, jSONObject2);
    }

    public static boolean isConfigReady() {
        return ApmDelegate.getInstance().isConfigReady();
    }

    public static JSONObject getCapacity() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("battery_percent", C20161313ns.LIZIZ(ApmContext.getContext()));
            JSONObject jSONObjectLIZJ = C0H5R.LIZ.LIZJ();
            if (jSONObjectLIZJ.length() == 0) {
                jSONObject.put("more", "no-more-info");
                return jSONObject;
            }
            jSONObject.put("more", jSONObjectLIZJ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "gcap3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static JSONObject getGalvanicNow() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("battery_current", C20161313ns.LIZJ(ApmContext.getContext()));
            jSONObject.put(Scene.SCENE_SERVICE, ActivityLifeObserver.getInstance().getTopActivityClassName());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "ggal2now", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static void weedOutOldestLogFiles() {
        if (!ApmContext.isMainProcess() || !sProcessLogsFolder.exists()) {
            return;
        }
        File[] fileArrListFiles = sProcessLogsFolder.listFiles();
        Arrays.sort(fileArrListFiles, new AComparatorS80S0000000_27(4));
        int length = 60;
        if (fileArrListFiles.length <= 60) {
            length = fileArrListFiles.length;
        }
        for (int i = 0; i < length; i++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
        }
    }

    public static void reportFeedbackInfo() throws JSONException {
        JSONArray jSONArrayCall;
        try {
            C0H0G c0h0g = C0H0H.LIZ;
            if (!c0h0g.LIZJ && ApmContext.getContext() != null) {
                c0h0g.LIZ();
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectLIZIZ = C0HT8.LIZ().LIZIZ(true);
            jSONObjectLIZIZ.put("crash_section", ApmContext.getTimeRange(System.currentTimeMillis()));
            jSONObjectLIZIZ.put("crash_type", "feedback");
            JSONObject jSONObjectDumpInfos = PerfMonitorManager.getInstance().dumpInfos();
            Callable<JSONArray> callable = C1266750ixa.LIZ;
            if (callable != null) {
                try {
                    jSONArrayCall = callable.call();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.uti.ActivityUtils", "getActivityTrack", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                jSONArrayCall = null;
            }
            jSONObjectDumpInfos.put("activity_track", jSONArrayCall);
            if (C1282670jNG.LIZ == null) {
                synchronized (C1282670jNG.class) {
                    if (C1282670jNG.LIZ == null) {
                        C1282670jNG.LIZ = new C1282670jNG();
                    }
                }
            }
            C1282670jNG.LIZ.getClass();
            jSONObjectDumpInfos.put("cpu_info", C1282670jNG.LIZ());
            jSONObjectDumpInfos.put("memory_info", getMemInfo(PerfCollectUtils.getMemory(ApmContext.getContext())));
            jSONObjectDumpInfos.put("temperature", C0H0H.LIZ.LIZLLL);
            int i = C1286040jSh.LIZ;
            String strLIZLLL = C1286040jSh.LIZLLL(0L, SystemClock.uptimeMillis());
            if (!TextUtils.isEmpty(strLIZLLL)) {
                jSONObjectDumpInfos.put("evil_method", strLIZLLL);
                jSONObjectLIZIZ.put("with_evil_method", "true");
            }
            String strDumpSortedStackTrace = PerfMonitorManager.getInstance().dumpSortedStackTrace(0L, SystemClock.uptimeMillis());
            if (!TextUtils.isEmpty(strDumpSortedStackTrace) && strDumpSortedStackTrace.length() > 10) {
                jSONObjectDumpInfos.put("profiler_monitor", strDumpSortedStackTrace);
            }
            jSONObjectDumpInfos.put("battery", getCapacity());
            jSONObjectDumpInfos.put("battery_current", getGalvanicNow());
            jSONObject.put("custom", jSONObjectDumpInfos);
            jSONObject.put("filters", jSONObjectLIZIZ);
            jSONObject.put("stack", "at feedback.*(a.java:-1)");
            jSONObject.put("event_type", "serious_lag");
            ExceptionLogData exceptionLogData = new ExceptionLogData("serious_block_monitor", jSONObject);
            exceptionLogData.LIZJ = true;
            C1284700jQX.LJI().LIZIZ(exceptionLogData);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "reportFeedbackInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void setReportMode(C1287140jUT c1287140jUT) {
        ApmDelegate.getInstance().setReportConfig(c1287140jUT);
    }

    public static void startTrafficStats(String str) {
        C1286340jTB.LIZ.LJIILL(str, false);
    }

    public static void stopTrafficStats(String str) {
        C1286340jTB.LIZ.LJII(str);
    }

    public static boolean getLogTypeSwitch(String str) {
        return ApmDelegate.getInstance().getLogTypeSwitch(str);
    }

    public static boolean getMetricsSwitch(String str) {
        return ApmDelegate.getInstance().getMetricsTypeSwitch(str);
    }

    public static boolean getServiceSwitch(String str) {
        return ApmDelegate.getInstance().getServiceNameSwitch(str);
    }

    public static JSONObject optShallowCopyJson(JSONObject jSONObject) {
        if (FAST_MODE) {
            return JsonUtils.safeJsonObject(jSONObject);
        }
        if (sDeepCopy) {
            return preProcessExtJson(jSONObject);
        }
        return preProcessExtJson2(jSONObject);
    }

    public static int reportThreadCount(String str) {
        try {
            return C1283230jOA.LJIIJ(str, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "reportThreadCount", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static void startCollectCurrent(final String str) {
        if (ApmContext.getContext() != null) {
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jVE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1287570jVA c1287570jVA = C1286330jTA.LIZ;
                    String str2 = str;
                    if (c1287570jVA.h && !c1287570jVA.b && !c1287570jVA.r) {
                        synchronized (c1287570jVA.f3128m) {
                            C1287600jVD.LIZ(ApmContext.getContext(), c1287570jVA.u, c1287570jVA.i);
                            if (TextUtils.isEmpty(c1287570jVA.k)) {
                                AsyncEventManager.getInstance().addTimeTask(c1287570jVA);
                            }
                            c1287570jVA.k = str2;
                            c1287570jVA.LJIIJ();
                        }
                    }
                }
            });
        } else {
            C1285410jRg.LIZIZ("apm_debug", "ApmAgent#startCollectCurrent  apm do not be init");
        }
    }

    public static void startScene(String str) {
        C0HT8.LIZ().LIZ.add(str);
        C0HTA.LIZ().LIZ.add(str);
    }

    public static void stopCollectCurrent(final String str) {
        if (ApmContext.getContext() != null) {
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jVF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1287570jVA c1287570jVA = C1286330jTA.LIZ;
                    String str2 = str;
                    if (c1287570jVA.h) {
                        synchronized (c1287570jVA.f3128m) {
                            if (!str2.equals(c1287570jVA.k)) {
                                return;
                            }
                            c1287570jVA.k = null;
                            AsyncEventManager.getInstance().removeTimeTask(c1287570jVA);
                            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = C1287600jVD.LIZ;
                            if (pthreadHandlerThreadV2 != null) {
                                pthreadHandlerThreadV2.quit();
                                ((C1287580jVB) C1287600jVD.LIZJ).LIZ.LJIIJ();
                                C1287600jVD.LIZ = null;
                                C1287600jVD.LIZIZ = null;
                                C1287600jVD.LIZJ = null;
                            }
                            c1287570jVA.LJIIJ();
                        }
                    }
                }
            });
        } else {
            C1285410jRg.LIZIZ("apm_debug", "ApmAgent#stopCollectCurrent  apm do not be init");
        }
    }

    public static void stopScene(String str) {
        C0HT8.LIZ().LIZ.remove(str);
        C0HTA.LIZ().LIZ.remove(str);
    }

    public static void addDebugMessage(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ApmContext.getStartId());
            sb.append("_");
            sb.append(atomicLong.getAndAdd(1L));
            jSONObject2.put("_debug_uuid", StringBuilderCache.release(sb));
            jSONObject.put("_debug_self", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "addDebugMessage", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static JSONObject getExtraLog(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject.isNull("timestamp")) {
            try {
                jSONObject.put("timestamp", System.currentTimeMillis());
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "getExtraLog", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public static JSONObject getMemInfo(MemoryInfo memoryInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("javaTotalMemory", memoryInfo.javaTotalMemory);
        jSONObject.put("javaFreeMemory", memoryInfo.javaFreeMemory);
        jSONObject.put("javaUsedMemory", memoryInfo.javaUsedMemory);
        jSONObject.put("pssDalvik", memoryInfo.pssDalvik);
        jSONObject.put("pssNative", memoryInfo.pssNative);
        jSONObject.put("pssTotal", memoryInfo.pssTotal);
        jSONObject.put("graphics", memoryInfo.graphics);
        jSONObject.put("vmSize", memoryInfo.vmSize);
        return jSONObject;
    }

    public static JSONObject preProcessExtJson(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObjectCopyJson2 = JsonUtils.copyJson2(jSONObject);
            if (jSONObjectCopyJson2 == null) {
                jSONObjectCopyJson2 = new JSONObject();
            }
            if (jSONObjectCopyJson2.isNull("timestamp")) {
                jSONObjectCopyJson2.put("timestamp", System.currentTimeMillis());
            }
            return jSONObjectCopyJson2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "preProcessExtJson", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static JSONObject preProcessExtJson2(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "preProcessExtJson2", "java/lang/Exception", ProfileManager.VERSION);
                return jSONObject;
            }
        }
        if (jSONObject.isNull("timestamp")) {
            jSONObject.put("timestamp", System.currentTimeMillis());
        }
        return jSONObject;
    }

    public static void monitorEvent(final C1285280jRT c1285280jRT) {
        if (c1285280jRT == null) {
            return;
        }
        if (C1284060jPV.LJII(c1285280jRT.LIZ, Boolean.TRUE, c1285280jRT.LJ)) {
            notifyNotSampled(c1285280jRT.LIZ, null);
            return;
        }
        final JSONObject extraLog = getExtraLog(c1285280jRT.LJ);
        addDebugMessage(extraLog);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1285280jRT c1285280jRT2 = c1285280jRT;
                C1284060jPV.LJ(new C1284030jPS(c1285280jRT2.LIZ, c1285280jRT2.LIZIZ, null, c1285280jRT2.LIZJ, c1285280jRT2.LIZLLL, extraLog));
            }
        });
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(c1285280jRT.LIZJ, true);
            final JSONObject jSONObjectOptDeepCopyJson2 = optDeepCopyJson(c1285280jRT.LIZLLL, true);
            final JSONObject jSONObjectOptDeepCopyJson3 = optDeepCopyJson(extraLog, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jRG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C1285280jRT c1285280jRT2 = c1285280jRT;
                    JSONObject jSONObjectPackLog = new EventData(c1285280jRT2.LIZ, c1285280jRT2.LIZIZ, jSONObjectOptDeepCopyJson, jSONObjectOptDeepCopyJson2, jSONObjectOptDeepCopyJson3).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorEvent", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void monitorCommonLog(String str, JSONObject jSONObject) {
        monitorCommonLog(str, jSONObject, false);
    }

    public static void monitorCommonLogWithNoCopy(String str, JSONObject jSONObject) throws JSONException {
        monitorCommonLogWithNoCopy(str, jSONObject, false);
    }

    public static void com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorExceptionLog(String str, JSONObject jSONObject) throws JSONException {
        if (CommonEventDelivererLancet.isSampleLogType(str, jSONObject) != 0) {
            com_bytedance_apm_ApmAgent__monitorExceptionLog$___twin___(str, jSONObject);
        }
    }

    public static void startTrafficStats(String str, boolean z) {
        C1286340jTB.LIZ.LJIILL(str, z);
    }

    public static void addPerfTag(String str, String str2) {
        C0HT8.LIZ().LIZIZ.put(str, str2);
        C0HTA.LIZ().LIZIZ.put(str, str2);
    }

    public static void monitorPageLoad(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            monitorPerformance("page_load", "page_load", jSONObject, jSONObject2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "monitorPageLoad", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void notifyNotSampled(String str, JSONObject jSONObject) {
        if (ApmContext.isDebugMode()) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            C1284380jQ1.onReceivedEvent(str, jSONObject, false);
        }
    }

    public static JSONObject optDeepCopyJson(JSONObject jSONObject, boolean z) {
        if (!FAST_MODE && sDeepCopy) {
            return JsonUtils.deepCopy(jSONObject);
        }
        if (!z) {
            return jSONObject;
        }
        return JsonUtils.safeJsonObject(jSONObject);
    }

    public static void removePerfTag(String str, String str2) {
        C0HT8.LIZ().LIZIZ.remove(str, str2);
        C0HTA.LIZ().LIZIZ.remove(str, str2);
    }

    public static void com_bytedance_apm_ApmAgent__monitorExceptionLog$___twin___(final String str, JSONObject jSONObject) throws JSONException {
        final JSONObject jSONObjectPreProcessExtJson2;
        if (sDeepCopy) {
            jSONObjectPreProcessExtJson2 = preProcessExtJson(jSONObject);
        } else {
            jSONObjectPreProcessExtJson2 = preProcessExtJson2(jSONObject);
        }
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jOI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284700jQX.LJI().LIZIZ(new ExceptionLogData(str, jSONObjectPreProcessExtJson2));
            }
        });
        if (ApmContext.isInternalTest()) {
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jPG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new ExceptionLogData(str, jSONObjectPreProcessExtJson2).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorExceptionLog", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void uploadMappingFile(String str, IFileUploadCallback iFileUploadCallback) {
        String strOptString = ApmContext.getHeader().optString("aid");
        String strOptString2 = ApmContext.getHeader().optString("update_version_code");
        String strOptString3 = ApmContext.getHeader().optString("channel");
        String strOptString4 = ApmContext.getHeader().optString("release_build");
        String strOptString5 = ApmContext.getHeader().optString("device_id");
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4)) {
            C445530HSi.LIZIZ(strOptString, strOptString2, strOptString3, strOptString4, str, strOptString5, iFileUploadCallback);
        } else if (iFileUploadCallback != null) {
            iFileUploadCallback.onFail("Missing required parameters");
        }
    }

    public static void storeLogBypass(String str, String str2) {
        long j;
        long j2;
        try {
            synchronized (ApmAgent.class) {
                String currentProcessName = ApmContext.getCurrentProcessName();
                long id = ThreadMethodProxy.currentThread().getId();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String currentFormatTime = TimeUtils.getCurrentFormatTime();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append("#");
                stringBuffer.append(id);
                stringBuffer.append("#");
                stringBuffer.append(jCurrentTimeMillis);
                stringBuffer.append("#");
                stringBuffer.append(currentFormatTime);
                stringBuffer.append("\n");
                stringBuffer.append(str2);
                stringBuffer.append("\n");
                byte[] bytes = stringBuffer.toString().getBytes("UTF-8");
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(ApmContext.getContext(), null).getAbsolutePath();
                if (sMappedByteBuffer == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(absolutePath);
                    sb.append("/logs");
                    File file = new File(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(absolutePath);
                    sb2.append("/logs/proc: ");
                    sb2.append(currentProcessName);
                    sProcessLogsFolder = new File(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(absolutePath);
                    sb3.append("/logs/proc: ");
                    sb3.append(currentProcessName);
                    sb3.append("/");
                    sb3.append(currentFormatTime);
                    File file2 = new File(StringBuilderCache.release(sb3));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    if (!sProcessLogsFolder.exists()) {
                        sProcessLogsFolder.mkdirs();
                    }
                    file2.createNewFile();
                    FileChannel channel = new RandomAccessFile(file2, "rw").getChannel();
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    if (ApmContext.isMainProcess()) {
                        j2 = 2097152;
                    } else {
                        j2 = 262144;
                    }
                    sMappedByteBuffer = channel.map(mapMode, 0L, j2);
                }
                if (sMappedByteBuffer.remaining() < bytes.length) {
                    sMappedByteBuffer.force();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(absolutePath);
                    sb4.append("/logs/proc: ");
                    sb4.append(currentProcessName);
                    sb4.append("/");
                    sb4.append(currentFormatTime);
                    FileChannel channel2 = new RandomAccessFile(new File(StringBuilderCache.release(sb4)), "rw").getChannel();
                    FileChannel.MapMode mapMode2 = FileChannel.MapMode.READ_WRITE;
                    if (ApmContext.isMainProcess()) {
                        j = 2097152;
                    } else {
                        j = 262144;
                    }
                    sMappedByteBuffer = channel2.map(mapMode2, 0L, j);
                }
                sMappedByteBuffer.put(bytes);
                if (sLastCheckDiskTime == -1 || System.currentTimeMillis() - sLastCheckDiskTime > 3600000) {
                    if (FileUtils.getSize(sProcessLogsFolder) > 1073741824 || FileUtils.getExternalRootDir(ApmContext.getContext()).getFreeSpace() < 1073741824) {
                        weedOutOldestLogFiles();
                    }
                    sLastCheckDiskTime = System.currentTimeMillis();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.ApmAgent", "storeLogBypass", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void monitorUIAction(String str, String str2, JSONObject jSONObject) {
        monitorUIAction(str, str2, jSONObject, null);
    }

    public static void com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorCommonLog(String str, JSONObject jSONObject, boolean z) throws JSONException {
        if (CommonEventDelivererLancet.isSampleLogType(str, jSONObject) != 0) {
            com_bytedance_apm_ApmAgent__monitorCommonLog$___twin___(str, jSONObject, z);
        }
    }

    public static void com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorStatusRate(String str, int i, JSONObject jSONObject) throws JSONException {
        if (CommonEventDelivererLancet.isSampleService(str) != 0) {
            com_bytedance_apm_ApmAgent__monitorStatusRate$___twin___(str, i, jSONObject);
        }
    }

    public static void feedbackReport(final long j, final long j2, final boolean z) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ApmAgent.reportLegacyMonitorLog(ApmContext.getContext(), j, j2, z);
            }
        });
    }

    public static void com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (CommonEventDelivererLancet.isSampleService(str) != 0) {
            com_bytedance_apm_ApmAgent__monitorDuration$___twin___(str, jSONObject, jSONObject2);
        }
    }

    public static void monitorDirectOnTimer(final String str, final String str2, final float f) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jPe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284700jQX.LJI().LIZIZ(new MetricsData(str, str2, f));
            }
        });
        if (ApmContext.isInternalTest()) {
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jPd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new MetricsData(str, str2, f).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorDirectOnTimer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void com_bytedance_apm_ApmAgent__monitorCommonLog$___twin___(final String str, JSONObject jSONObject, final boolean z) throws JSONException {
        final JSONObject jSONObjectPreProcessExtJson2;
        if (C1284060jPV.LJII(str, Boolean.FALSE, jSONObject)) {
            notifyNotSampled(str, jSONObject);
            return;
        }
        if (sDeepCopy) {
            jSONObjectPreProcessExtJson2 = preProcessExtJson(jSONObject);
        } else {
            jSONObjectPreProcessExtJson2 = preProcessExtJson2(jSONObject);
        }
        addDebugMessage(jSONObjectPreProcessExtJson2);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jPm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284060jPV.LIZJ(str, jSONObjectPreProcessExtJson2);
            }
        });
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(jSONObjectPreProcessExtJson2, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable(str, jSONObjectOptDeepCopyJson, z) { // from class: X.0jS6
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a;
                public final /* synthetic */ JSONObject b;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new CommonLogData(this.a, this.b).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorCommonLog", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void com_bytedance_apm_ApmAgent__monitorStatusRate$___twin___(final String str, final int i, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectPreProcessExtJson2;
        if (C1284060jPV.LJII(str, Boolean.TRUE, jSONObject)) {
            notifyNotSampled(str, jSONObject);
            return;
        }
        if (sDeepCopy) {
            jSONObjectPreProcessExtJson2 = preProcessExtJson(jSONObject);
        } else {
            jSONObjectPreProcessExtJson2 = preProcessExtJson2(jSONObject);
        }
        addDebugMessage(jSONObjectPreProcessExtJson2);
        C1284060jPV.LJFF(str, i, null, null, jSONObjectPreProcessExtJson2);
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(jSONObjectPreProcessExtJson2, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jRM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new EventData(str, i, null, null, null, jSONObjectOptDeepCopyJson).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorStatusRate", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void monitorCommonLogWithNoCopy(final String str, JSONObject jSONObject, final boolean z) throws JSONException {
        if (C1284060jPV.LJII(str, Boolean.FALSE, jSONObject)) {
            notifyNotSampled(str, jSONObject);
            return;
        }
        final JSONObject jSONObjectPreProcessExtJson2 = preProcessExtJson2(jSONObject);
        addDebugMessage(jSONObjectPreProcessExtJson2);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jPn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284060jPV.LIZJ(str, jSONObjectPreProcessExtJson2);
            }
        });
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(jSONObjectPreProcessExtJson2, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable(str, jSONObjectOptDeepCopyJson, z) { // from class: X.0jS7
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a;
                public final /* synthetic */ JSONObject b;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new CommonLogData(this.a, this.b).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorCommonLog", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void com_bytedance_apm_ApmAgent__monitorDuration$___twin___(final String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObjectSafeCopyJson2;
        if (C1284060jPV.LJII(str, Boolean.TRUE, jSONObject2)) {
            notifyNotSampled(str, jSONObject);
            return;
        }
        JSONObject jSONObjectPreProcessExtJson2 = preProcessExtJson2(jSONObject2);
        addDebugMessage(jSONObjectPreProcessExtJson2);
        if (sDeepCopy) {
            jSONObjectSafeCopyJson2 = JsonUtils.safeCopyJson2(jSONObject);
        } else {
            jSONObjectSafeCopyJson2 = jSONObject;
        }
        C1284060jPV.LJ(new C1284030jPS(str, 0, jSONObjectSafeCopyJson2, null, null, jSONObjectPreProcessExtJson2));
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(jSONObject, true);
            final JSONObject jSONObjectOptDeepCopyJson2 = optDeepCopyJson(jSONObjectPreProcessExtJson2, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jRN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new EventData(str, 0, jSONObjectOptDeepCopyJson, null, null, jSONObjectOptDeepCopyJson2).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorDuration", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void activeUploadAlog(long j, long j2, String str, IALogActiveUploadObserver iALogActiveUploadObserver) {
        activeUploadAlog("", j, j2, str, iALogActiveUploadObserver);
    }

    public static void monitorPerformance(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        monitorPerformance(str, "", jSONObject, jSONObject2, jSONObject3);
    }

    public static void com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2, long j) throws JSONException {
        if (CommonEventDelivererLancet.isSampleService(str) != 0) {
            com_bytedance_apm_ApmAgent__monitorDuration$___twin___(str, jSONObject, jSONObject2, j);
        }
    }

    public static void com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (CommonEventDelivererLancet.isSampleService(str) != 0) {
            com_bytedance_apm_ApmAgent__monitorEvent$___twin___(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (CommonEventDelivererLancet.isSampleService(str) != 0) {
            com_bytedance_apm_ApmAgent__monitorStatusAndDuration$___twin___(str, i, jSONObject, jSONObject2);
        }
    }

    public static void monitorEventWithNoCopy(final String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (C1284060jPV.LJII(str, Boolean.TRUE, jSONObject3)) {
            notifyNotSampled(str, jSONObject);
            return;
        }
        JSONObject jSONObjectPreProcessExtJson2 = preProcessExtJson2(jSONObject3);
        addDebugMessage(jSONObjectPreProcessExtJson2);
        C1284060jPV.LJFF(str, 0, jSONObject, jSONObject2, jSONObjectPreProcessExtJson2);
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(jSONObject, true);
            final JSONObject jSONObjectOptDeepCopyJson2 = optDeepCopyJson(jSONObject2, true);
            final JSONObject jSONObjectOptDeepCopyJson3 = optDeepCopyJson(jSONObjectPreProcessExtJson2, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jRH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new EventData(str, 0, null, jSONObjectOptDeepCopyJson, jSONObjectOptDeepCopyJson2, jSONObjectOptDeepCopyJson3).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorEvent", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void monitorUIAction(final String str, final String str2, final JSONObject jSONObject, JSONObject jSONObject2) {
        final JSONObject jSONObjectPreProcessExtJson2;
        try {
            if (sDeepCopy) {
                jSONObjectPreProcessExtJson2 = preProcessExtJson(jSONObject2);
            } else {
                jSONObjectPreProcessExtJson2 = preProcessExtJson2(jSONObject2);
            }
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1284700jQX.LJI().LIZIZ(new UIActionData(str, str2, jSONObject, jSONObjectPreProcessExtJson2));
                }
            });
            if (ApmContext.isInternalTest()) {
                C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jPi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectPackLog = new UIActionData(str, str2, ApmAgent.optDeepCopyJson(jSONObject, true), jSONObjectPreProcessExtJson2).packLog();
                        if (jSONObjectPackLog != null) {
                            ApmAgent.storeLogBypass("monitorUIAction", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "monitorUIAction", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_apm_ApmAgent__monitorDuration$___twin___(final String str, final JSONObject jSONObject, JSONObject jSONObject2, long j) throws JSONException {
        if (C1284060jPV.LJII(str, Boolean.TRUE, jSONObject2)) {
            notifyNotSampled(str, jSONObject);
            return;
        }
        if (jSONObject2 != null) {
            try {
                jSONObject2.put("timestamp", j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "com_bytedance_apm_ApmAgent__monitorDuration$___twin___", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        final JSONObject jSONObjectOptShallowCopyJson = optShallowCopyJson(jSONObject2);
        addDebugMessage(jSONObjectOptShallowCopyJson);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jPj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284060jPV.LJ(new C1284030jPS(str, 0, ApmAgent.optDeepCopyJson(jSONObject, true), null, null, ApmAgent.optDeepCopyJson(jSONObjectOptShallowCopyJson, false)));
            }
        });
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(jSONObject, true);
            final JSONObject jSONObjectOptDeepCopyJson2 = optDeepCopyJson(jSONObjectOptShallowCopyJson, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jRO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new EventData(str, 0, jSONObjectOptDeepCopyJson, null, null, jSONObjectOptDeepCopyJson2).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorDuration", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void com_bytedance_apm_ApmAgent__monitorEvent$___twin___(final String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        JSONObject jSONObjectPreProcessExtJson2;
        if (C1284060jPV.LJII(str, Boolean.TRUE, jSONObject3)) {
            notifyNotSampled(str, jSONObject);
            return;
        }
        if (sDeepCopy) {
            jSONObjectPreProcessExtJson2 = preProcessExtJson(jSONObject3);
        } else {
            jSONObjectPreProcessExtJson2 = preProcessExtJson2(jSONObject3);
        }
        addDebugMessage(jSONObjectPreProcessExtJson2);
        C1284060jPV.LJFF(str, 0, optDeepCopyJson(jSONObject, true), optDeepCopyJson(jSONObject2, true), jSONObjectPreProcessExtJson2);
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(jSONObject, true);
            final JSONObject jSONObjectOptDeepCopyJson2 = optDeepCopyJson(jSONObject2, true);
            final JSONObject jSONObjectOptDeepCopyJson3 = optDeepCopyJson(jSONObjectPreProcessExtJson2, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jRJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new EventData(str, 0, null, jSONObjectOptDeepCopyJson, jSONObjectOptDeepCopyJson2, jSONObjectOptDeepCopyJson3).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorEvent", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void com_bytedance_apm_ApmAgent__monitorStatusAndDuration$___twin___(final String str, final int i, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (C1284060jPV.LJII(str, Boolean.TRUE, jSONObject2)) {
            notifyNotSampled(str, jSONObject);
            return;
        }
        JSONObject jSONObjectOptShallowCopyJson = optShallowCopyJson(jSONObject2);
        addDebugMessage(jSONObjectOptShallowCopyJson);
        C1284060jPV.LJ(new C1284030jPS(str, i, optDeepCopyJson(jSONObject, true), null, null, optDeepCopyJson(jSONObjectOptShallowCopyJson, false)));
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(jSONObject, true);
            final JSONObject jSONObjectOptDeepCopyJson2 = optDeepCopyJson(jSONObject2, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jRP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new EventData(str, i, jSONObjectOptDeepCopyJson, null, null, jSONObjectOptDeepCopyJson2).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorStatusAndDuration", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void activeUploadAlog(String str, long j, long j2, String str2, IALogActiveUploadObserver iALogActiveUploadObserver) {
        activeUploadAlog(str, j, j2, str2, iALogActiveUploadObserver, null);
    }

    public static void com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_CommonEventDelivererLancet_monitorStatusAndEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (CommonEventDelivererLancet.isSampleService(str) != 0) {
            com_bytedance_apm_ApmAgent__monitorStatusAndEvent$___twin___(str, i, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void com_bytedance_apm_ApmAgent__monitorStatusAndEvent$___twin___(final String str, final int i, final JSONObject jSONObject, final JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (C1284060jPV.LJII(str, Boolean.TRUE, jSONObject3)) {
            notifyNotSampled(str, jSONObject);
            return;
        }
        final JSONObject jSONObjectOptShallowCopyJson = optShallowCopyJson(jSONObject3);
        addDebugMessage(jSONObjectOptShallowCopyJson);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jPk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284060jPV.LJFF(str, i, ApmAgent.optDeepCopyJson(jSONObject, true), ApmAgent.optDeepCopyJson(jSONObject2, true), ApmAgent.optDeepCopyJson(jSONObjectOptShallowCopyJson, false));
            }
        });
        if (ApmContext.isInternalTest()) {
            final JSONObject jSONObjectOptDeepCopyJson = optDeepCopyJson(jSONObject, true);
            final JSONObject jSONObjectOptDeepCopyJson2 = optDeepCopyJson(jSONObject2, true);
            final JSONObject jSONObjectOptDeepCopyJson3 = optDeepCopyJson(jSONObjectOptShallowCopyJson, true);
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jRI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectPackLog = new EventData(str, i, null, jSONObjectOptDeepCopyJson, jSONObjectOptDeepCopyJson2, jSONObjectOptDeepCopyJson3).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorStatusAndEvent", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void monitorPerformance(final String str, final String str2, final JSONObject jSONObject, final JSONObject jSONObject2, JSONObject jSONObject3) {
        final JSONObject jSONObjectPreProcessExtJson2;
        try {
            if (sDeepCopy) {
                jSONObjectPreProcessExtJson2 = preProcessExtJson(jSONObject3);
            } else {
                jSONObjectPreProcessExtJson2 = preProcessExtJson2(jSONObject3);
            }
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5Z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1284700jQX.LJI().LIZIZ(new PerfData(str, str2, jSONObject, jSONObject2, jSONObjectPreProcessExtJson2));
                }
            });
            if (ApmContext.isInternalTest()) {
                C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jPl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectPackLog = new PerfData(str, str2, ApmAgent.optDeepCopyJson(jSONObject, true), ApmAgent.optDeepCopyJson(jSONObject2, true), jSONObjectPreProcessExtJson2).packLog();
                        if (jSONObjectPackLog != null) {
                            ApmAgent.storeLogBypass("monitorPerformance", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "monitorPerformance", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_apm_ApmAgent__trafficStats$___twin___(long j, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        C1287080jUN.LIZ.LIZIZ(j, str, str2, str3, jSONObject, jSONObject2);
    }

    public static void activeUploadAlog(String str, long j, long j2, String str2, IALogActiveUploadObserver iALogActiveUploadObserver, InterfaceC1286490jTQ interfaceC1286490jTQ) {
        ApmDelegate.getInstance().activeUploadAlog(str, j, j2, str2, iALogActiveUploadObserver, interfaceC1286490jTQ);
    }

    public static void com_bytedance_apm_ApmAgent_com_ss_android_ugc_aweme_lancet_ApmLancet_trafficStats(long j, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        com_bytedance_apm_ApmAgent__trafficStats$___twin___(j, str, str2, str3, jSONObject, jSONObject2);
        if (Lego.INSTANCE.isBootFinish()) {
            C1274060j9N.LIZ(j, str, str2);
        }
        if (!str2.equals("live") && !str2.startsWith("ttnet-stream")) {
            TrafficErrorManager.LIZ.LIZIZ(j, str, str2);
        }
    }

    public static void uploadMappingFile(String str, String str2, String str3, String str4, String str5, IFileUploadCallback iFileUploadCallback) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
            uploadMappingFileInternal(str, str2, str3, str4, str5, null, iFileUploadCallback);
        } else if (iFileUploadCallback != null) {
            iFileUploadCallback.onFail("Missing required parameters");
        }
    }

    public static void monitorApiError(final long j, final long j2, final String str, final String str2, final String str3, final int i, JSONObject jSONObject) {
        final JSONObject jSONObjectOptShallowCopyJson = optShallowCopyJson(jSONObject);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jQw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1286200jSx.LIZ.LIZIZ(new ApiData("api_error", j, j2, str, str2, str3, i, ApmAgent.optDeepCopyJson(jSONObjectOptShallowCopyJson, false)));
            }
        });
        if (ApmContext.isInternalTest()) {
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jR8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObjectPackLog = new ApiData("api_error", j, j2, str, str2, str3, i, jSONObjectOptShallowCopyJson).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorApiError", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void monitorSLA(final long j, final long j2, final String str, final String str2, final String str3, final int i, JSONObject jSONObject) {
        final JSONObject jSONObjectOptShallowCopyJson = optShallowCopyJson(jSONObject);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jQz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1286200jSx.LIZ.LIZIZ(new ApiData("api_all", j, j2, str, str2, str3, i, ApmAgent.optDeepCopyJson(jSONObjectOptShallowCopyJson, false)));
            }
        });
        if (ApmContext.isInternalTest()) {
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jR7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObjectPackLog = new ApiData("api_all", j, j2, str, str2, str3, i, jSONObjectOptShallowCopyJson).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorSLA", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void uploadMappingFile(final String str, final String str2, final String str3, final String str4, final String str5, final IFileUploadCallback iFileUploadCallback, String str6) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            C445530HSi.LIZ(str6);
            AsyncEventManager.getInstance().submitTask(new Runnable() { // from class: X.0HSl
                public CallbackRunnable _d_p;
                public final /* synthetic */ JSONObject f = null;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C445530HSi.LIZJ(str2, str3, str4, str5, str, this.f, null, iFileUploadCallback);
                }
            });
        } else if (iFileUploadCallback != null) {
            iFileUploadCallback.onFail("Missing required parameters");
        }
    }

    public static void uploadMappingFileInternal(String str, String str2, String str3, String str4, String str5, String str6, IFileUploadCallback iFileUploadCallback) {
        List<String> list = C1284530jQG.LIZIZ;
        if (ListUtils.isEmpty(list)) {
            if (iFileUploadCallback != null) {
                iFileUploadCallback.onFail("need host");
                return;
            }
            return;
        }
        try {
            C445530HSi.LIZ(new URL((String) ((ArrayList) list).get(0)).getHost());
            C445530HSi.LIZIZ(str2, str3, str4, str5, str, str6, iFileUploadCallback);
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmAgent", "uploadMappingFileInternal", "java/net/MalformedURLException", ProfileManager.VERSION);
            if (iFileUploadCallback != null) {
                iFileUploadCallback.onFail("MalformedURLException");
            }
        }
    }

    public static void uploadMappingFile(String str, String str2, String str3, String str4, String str5, String str6, IFileUploadCallback iFileUploadCallback) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            uploadMappingFileInternal(str, str2, str3, str4, str5, str6, iFileUploadCallback);
        } else if (iFileUploadCallback != null) {
            iFileUploadCallback.onFail("Missing required parameters");
        }
    }

    public static void monitorSLA(final long j, final long j2, final String str, final String str2, final String str3, final int i, JSONObject jSONObject, HttpRequestInfo httpRequestInfo) {
        final JSONObject jSONObjectOptShallowCopyJson = optShallowCopyJson(jSONObject);
        C2178211A6m.LIZIZ(httpRequestInfo, jSONObjectOptShallowCopyJson);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jQx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1286200jSx.LIZ.LIZIZ(new ApiData("api_all", j, j2, str, str2, str3, i, ApmAgent.optDeepCopyJson(jSONObjectOptShallowCopyJson, false)));
            }
        });
        if (ApmContext.isInternalTest()) {
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jR6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObjectPackLog = new ApiData("api_all", j, j2, str, str2, str3, i, jSONObjectOptShallowCopyJson).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorSLA", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }

    public static void uploadMappingFile(String str, String str2, String str3, String str4, String str5, IFileUploadCallback iFileUploadCallback, String str6, String str7) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str6)) {
            C445530HSi.LIZ(str6);
            C445530HSi.LIZIZ(str2, str3, str4, str5, str, str7, iFileUploadCallback);
        } else if (iFileUploadCallback != null) {
            iFileUploadCallback.onFail("Missing required parameters");
        }
    }

    public static void monitorApiError(final long j, final long j2, final String str, final String str2, final String str3, final int i, JSONObject jSONObject, HttpRequestInfo httpRequestInfo, Throwable th) {
        final JSONObject jSONObjectOptShallowCopyJson = optShallowCopyJson(jSONObject);
        if (jSONObjectOptShallowCopyJson != null && th != null) {
            try {
                jSONObjectOptShallowCopyJson.put("substatus", C2178211A6m.LIZ(th));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.apm.ttn.TTNetUtils", "updateNetErrorExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C2178211A6m.LIZIZ(httpRequestInfo, jSONObjectOptShallowCopyJson);
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jQy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1286200jSx.LIZ.LIZIZ(new ApiData("api_error", j, j2, str, str2, str3, i, ApmAgent.optDeepCopyJson(jSONObjectOptShallowCopyJson, false)));
            }
        });
        if (ApmContext.isInternalTest()) {
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jR9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObjectPackLog = new ApiData("api_error", j, j2, str, str2, str3, i, jSONObjectOptShallowCopyJson).packLog();
                    if (jSONObjectPackLog != null) {
                        ApmAgent.storeLogBypass("monitorApiError", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPackLog));
                    }
                }
            });
        }
    }
}
