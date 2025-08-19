package com.bytedance.common.jato;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class JatoSdkMonitor {
    public static ExecutorService monitorService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: com.bytedance.common.jato.JatoSdkMonitor.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(runnable);
            ThreadMethodProxy.setName(transmitThread, "jato_monitor");
            return transmitThread;
        }
    });
    public static boolean sIsInit;

    public static synchronized ExecutorService getMonitorService() {
        return monitorService;
    }

    public static synchronized SDKMonitor getSdkMonitor() {
        return SDKMonitorUtils.getInstance("2021");
    }

    public static void monitorInitCost(final long j) {
        monitorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoSdkMonitor.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("init_cost", j);
                    JatoSdkMonitor.getSdkMonitor().monitorDuration("jato_base", jSONObject, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.jat5.JatoSdkMonitor$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public static synchronized void init(final Context context, final HostInfoModel hostInfoModel) {
        monitorService.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoSdkMonitor.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!JatoSdkMonitor.sIsInit && context != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("host_aid", hostInfoModel.getAid());
                        jSONObject.put("update_version_code", hostInfoModel.getUpdateVersionCode());
                        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, hostInfoModel.getVersionCode());
                        jSONObject.put(Constants.PACKAGE_NAME, hostInfoModel.getPackageName());
                        jSONObject.put("device_id", hostInfoModel.getDid());
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(hostInfoModel.getConfigUrl());
                        SDKMonitorUtils.setConfigUrl("2021", arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(hostInfoModel.getCollectUrl());
                        SDKMonitorUtils.setDefaultReportUrl("2021", arrayList2);
                        Context applicationContext = context;
                        if (!(applicationContext instanceof Application)) {
                            applicationContext = applicationContext.getApplicationContext();
                        }
                        SDKMonitorUtils.initMonitor(applicationContext, "2021", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: com.bytedance.common.jato.JatoSdkMonitor.2.1
                            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                            public Map<String, String> getCommonParams() {
                                return null;
                            }

                            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                            public String getSessionId() {
                                return null;
                            }
                        });
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            }
        });
    }
}
