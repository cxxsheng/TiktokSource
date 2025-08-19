package com.bytedance.common.profilesdk;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.DeximageMonitor;
import com.bytedance.common.profilesdk.deximage.Deximage;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class DeximageMonitor {
    public static ExecutorService monitorService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: com.bytedance.common.profilesdk.DeximageMonitor.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(runnable);
            ThreadMethodProxy.setName(transmitThread, "deximage_monitor");
            return transmitThread;
        }
    });
    public static boolean sIsInit;

    public static synchronized ExecutorService getMonitorService() {
        return monitorService;
    }

    public static synchronized SDKMonitor getSdkMonitor() {
        return SDKMonitorUtils.getInstance("12468");
    }

    public static /* synthetic */ void lambda$monitorProfileCommit$4(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("commit_result", i);
            JSONObject jSONObject2 = new JSONObject();
            SDKMonitor sdkMonitor = getSdkMonitor();
            if (sdkMonitor != null) {
                sdkMonitor.monitorEvent("profile_commit", jSONObject, jSONObject2, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.dex1", "lam5procom46", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
        }
    }

    public static void monitorCompile(final long j, final int i) {
        monitorService.execute(new Runnable() { // from class: X.0Htt
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                DeximageMonitor.lambda$monitorCompile$3(i, j);
            }
        });
    }

    public static void monitorCompose(final long j, final int i) {
        monitorService.execute(new Runnable() { // from class: X.0Hts
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                DeximageMonitor.lambda$monitorCompose$1(i, j);
            }
        });
    }

    public static void monitorProfileCommit(long j, final int i) {
        monitorService.execute(new Runnable() { // from class: X.0Htr
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                DeximageMonitor.lambda$monitorProfileCommit$4(i);
            }
        });
    }

    public static void monitorRegisterJit(final long j, final int i) {
        monitorService.execute(new Runnable() { // from class: X.0Htu
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                DeximageMonitor.lambda$monitorRegisterJit$2(i, j);
            }
        });
    }

    public static synchronized void init(final Context context, final HostInfo hostInfo) {
        monitorService.execute(new Runnable() { // from class: X.0Htq
            @Override // java.lang.Runnable
            public final void run() {
                DeximageMonitor.lambda$init$0(context, hostInfo);
            }
        });
    }

    public static /* synthetic */ void lambda$monitorCompile$3(int i, long j) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", i);
            jSONObject.put("message", Deximage.compileMessage(i));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            SDKMonitor sdkMonitor = getSdkMonitor();
            if (sdkMonitor != null) {
                sdkMonitor.monitorEvent("deximage_compile", jSONObject, jSONObject2, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.dex1", "lam5com47", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
        }
    }

    public static /* synthetic */ void lambda$monitorCompose$1(int i, long j) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", i);
            jSONObject.put("message", Deximage.composeMessage(i));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            SDKMonitor sdkMonitor = getSdkMonitor();
            if (sdkMonitor != null) {
                sdkMonitor.monitorEvent("deximage_compose", jSONObject, jSONObject2, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.dex1", "lam5com48", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
        }
    }

    public static /* synthetic */ void lambda$monitorRegisterJit$2(int i, long j) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", i);
            jSONObject.put("message", Deximage.registerJitMessage(i));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            SDKMonitor sdkMonitor = getSdkMonitor();
            if (sdkMonitor != null) {
                sdkMonitor.monitorEvent("deximage_register_jit", jSONObject, jSONObject2, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.dex1", "lam5regjit1", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
        }
    }

    public static /* synthetic */ void lambda$init$0(Context context, HostInfo hostInfo) {
        if (!sIsInit && context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("device_id", hostInfo.getDeviceId());
                jSONObject.put("sdk_version", hostInfo.getSdkVersion());
                jSONObject.put("host_aid", hostInfo.getAppId());
                jSONObject.put("update_version_code", hostInfo.getUpdateVersionCode());
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, hostInfo.getVersionCode());
                jSONObject.put(Constants.PACKAGE_NAME, hostInfo.getPackageName());
                ArrayList arrayList = new ArrayList();
                arrayList.add(hostInfo.getConfigUrl());
                SDKMonitorUtils.setConfigUrl("12468", arrayList);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(hostInfo.getCollectUrl());
                SDKMonitorUtils.setDefaultReportUrl("12468", arrayList2);
                if (!(context instanceof Application)) {
                    context = context.getApplicationContext();
                }
                SDKMonitorUtils.initMonitor(context, "12468", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: com.bytedance.common.profilesdk.DeximageMonitor.2
                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public Map<String, String> getCommonParams() {
                        return null;
                    }

                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public String getSessionId() {
                        return null;
                    }
                });
                sIsInit = true;
            } finally {
                try {
                } finally {
                }
            }
        }
    }
}
