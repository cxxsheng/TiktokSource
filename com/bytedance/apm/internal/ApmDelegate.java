package com.bytedance.apm.internal;

import X.AbstractC1283320jOJ;
import X.AbstractC1284560jQJ;
import X.C0H5U;
import X.C0HNI;
import X.C0HT6;
import X.C0HT7;
import X.C1230990i1u;
import X.C1249450iVg;
import X.C1267020iy1;
import X.C1270070j2w;
import X.C1276860jDt;
import X.C1282600jN9;
import X.C1282640jND;
import X.C1282650jNE;
import X.C1282840jNX;
import X.C1283230jOA;
import X.C1283730jOy;
import X.C1283930jPI;
import X.C1283990jPO;
import X.C1284060jPV;
import X.C1284120jPb;
import X.C1284180jPh;
import X.C1284500jQD;
import X.C1284530jQG;
import X.C1284570jQK;
import X.C1284590jQM;
import X.C1284620jQP;
import X.C1284640jQR;
import X.C1284700jQX;
import X.C1284740jQb;
import X.C1285040jR5;
import X.C1285200jRL;
import X.C1285340jRZ;
import X.C1285410jRg;
import X.C1285800jSJ;
import X.C1285810jSK;
import X.C1285970jSa;
import X.C1286000jSd;
import X.C1286020jSf;
import X.C1286040jSh;
import X.C1286200jSx;
import X.C1286220jSz;
import X.C1286330jTA;
import X.C1286340jTB;
import X.C1286360jTD;
import X.C1286370jTE;
import X.C1286430jTK;
import X.C1286570jTY;
import X.C1287140jUT;
import X.C1287670jVK;
import X.C1287700jVN;
import X.C445530HSi;
import X.C445540HSj;
import X.C467960IGp;
import X.InterfaceC1283960jPL;
import X.InterfaceC1284510jQE;
import X.InterfaceC1285980jSb;
import X.InterfaceC1286470jTO;
import X.InterfaceC1286480jTP;
import X.InterfaceC1286490jTQ;
import X.InterfaceC1286650jTg;
import X.InterfaceC1287150jUU;
import X.RunnableC1283410jOS;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.MonitorCoreExceptionManager;
import com.bytedance.apm.agent.tracing.AutoPageTraceHelper;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.config.ApmInitConfig;
import com.bytedance.apm.config.ApmStartConfig;
import com.bytedance.apm.config.SlardarConfigManagerImpl;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.core.IQueryParams;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.doctor.DoctorManager;
import com.bytedance.apm.impl.ApmAgentServiceImpl;
import com.bytedance.apm.impl.LaunchTraceImpl;
import com.bytedance.apm.impl.MonitorLogManagerImpl;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.ApmHandlerThread;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.thread.ThreadWithHandler;
import com.bytedance.apm.util.AppUtils;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.apm.util.UrlUtils;
import com.bytedance.apm6.consumer.slardar.send.LogReportController;
import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.article.common.monitor.stack.HttpUtil;
import com.bytedance.article.common.monitor.stack.Stack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.monitor.util.thread.AsyncTaskType;
import com.bytedance.news.common.service.manager.ServiceCreator;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.perf.monitor.EvilMethodTracer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IActivityLifeManager;
import com.bytedance.services.apm.api.IApmAgent;
import com.bytedance.services.apm.api.IDeviceInfoBridge;
import com.bytedance.services.apm.api.IEncrypt;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.ILaunchTrace;
import com.bytedance.services.apm.api.IMonitorLogManager;
import com.bytedance.services.apm.api.IMultipartUploader;
import com.bytedance.services.apm.api.IWidget;
import com.bytedance.services.apm.api.IZstdCompress;
import com.bytedance.services.apm.api.IZstdDict;
import com.bytedance.services.apm.api.QuotaHelper;
import com.bytedance.services.apm.api.WidgetParams;
import com.bytedance.services.slardar.config.IConfigListener;
import com.bytedance.services.slardar.config.IConfigManager;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApmDelegate implements IConfigListener {
    public static boolean sEvilMethodTraceEnable;
    public static long sEvilThresholdMs;
    public static boolean sLimitEvilMethodDepth;
    public boolean isBlockInited;
    public ApmInitConfig mApmInitConfig;
    public ApmStartConfig mApmStartConfig;
    public InterfaceC1286480jTP mApmStartListener;
    public volatile boolean mConfigReady;
    public List<String> mDefaultCongfigUrlsCompat;
    public List<String> mDefaultLogReportUrlsCompat;
    public IDeviceInfoBridge mDeviceInfoBridge;
    public boolean mEnableActiveCaptureTraceUploadAlog;
    public boolean mEnableActiveUploadAlog;
    public boolean mEnableAlogDeleteAfterUploadSuccess;
    public IEncrypt mEncrypt;
    public List<String> mExceptionLogReportUrlsCompat;
    public volatile boolean mInited;
    public boolean mIsMainProcess;
    public SlardarConfigManagerImpl mSlardarConfigManager;
    public volatile boolean mStarted;
    public C1286360jTD mTraceConfig;
    public InterfaceC1287150jUU mTraceListener;
    public Set<IWidget> mWidgetSet;

    private void initEvilMethodTraceInject() {
    }

    private void initMethodTrace(Application application) {
    }

    public void clearBufferLog() {
    }

    public void clearBufferLogSync() {
    }

    public void clearLegacyLog(long j) {
    }

    public void clearLegacyLogSync(long j) {
    }

    public void setReportConfig(C1287140jUT c1287140jUT) {
    }

    public void setTraceListener(InterfaceC1287150jUU interfaceC1287150jUU) {
    }

    public static ApmDelegate getInstance() {
        return C1286000jSd.LIZ;
    }

    public IDeviceInfoBridge getDeviceInfoBridge() {
        return this.mDeviceInfoBridge;
    }

    public IEncrypt getEncrypt() {
        return this.mEncrypt;
    }

    public boolean isConfigReady() {
        return this.mConfigReady;
    }

    public boolean isEnableAlogDeleteAfterUploadSuccess() {
        return this.mEnableAlogDeleteAfterUploadSuccess;
    }

    public boolean isInited() {
        return this.mInited;
    }

    public boolean isStarted() {
        return this.mStarted;
    }

    public ApmDelegate() {
        this.mEnableActiveUploadAlog = true;
        this.mEnableAlogDeleteAfterUploadSuccess = true;
    }

    private boolean isFpsDropSampleHit() {
        return C1285970jSa.LIZIZ("fps_drop", "");
    }

    private boolean isSampleHit() {
        return C1285970jSa.LIZIZ("fps", "");
    }

    public ApmInitConfig getApmInitConfig() {
        ApmInitConfig apmInitConfig = this.mApmInitConfig;
        if (apmInitConfig == null) {
            return ApmInitConfig.builder().build();
        }
        return apmInitConfig;
    }

    public void stop() {
        AsyncEventManager.getInstance().stopTimer();
        this.mStarted = false;
    }

    public static void printDataEventInDebugMode() {
        if (!ApmContext.isDebugMode()) {
            return;
        }
        DoctorManager.getInstance().registerApmListener(new DoctorManager.ApmListener() { // from class: X.0jQ2
            @Override // com.bytedance.apm.doctor.DoctorManager.ApmListener
            public void onEvent(String str, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEvent key=");
                sb.append(str);
                LIZ(StringBuilderCache.release(sb), str2, false);
            }

            @Override // com.bytedance.apm.doctor.DoctorManager.ApmListener
            public void onDataEvent(int i, String str, JSONObject jSONObject) {
                if (!TextUtils.equals(str, "DATA_CACHE") && !TextUtils.equals(str, "DATA_SEND_END") && !TextUtils.equals(str, "DATA_SEND_RESPONSE")) {
                    if (TextUtils.equals(str, "DATA_RECEIVE") && !jSONObject.optJSONObject("DATA_DOCTOR").optBoolean("DATA_SAMPLE")) {
                        str = "DATA_NOT_SAMPLED";
                    }
                    String strOptString = jSONObject.optString("service");
                    String strOptString2 = jSONObject.optString("log_type");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDataEvent[");
                    sb.append(i);
                    sb.append("] ");
                    sb.append(str);
                    sb.append(" [service:");
                    sb.append(strOptString);
                    sb.append("|logType:");
                    sb.append(strOptString2);
                    sb.append("] = ");
                    LIZ(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), str.contains("ERROR"));
                }
            }

            public static void LIZ(String str, String str2, boolean z) {
                String strSubstring;
                int length = (4000 - str.length()) - 5;
                if (str2.length() <= length) {
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" ");
                        sb.append(str2);
                        Logger.e("APM-Doctor-Log", str, StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" ");
                    sb2.append(str2);
                    Logger.i("APM-Doctor-Log", str, StringBuilderCache.release(sb2));
                    return;
                }
                int i = 0;
                while (i < str2.length()) {
                    int i2 = i + length;
                    if (i2 < str2.length()) {
                        strSubstring = str2.substring(i, i2);
                    } else {
                        strSubstring = str2.substring(i);
                    }
                    if (z) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" ");
                        sb3.append(strSubstring);
                        Logger.e("APM-Doctor-Log", str, StringBuilderCache.release(sb3));
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" ");
                        sb4.append(strSubstring);
                        Logger.i("APM-Doctor-Log", str, StringBuilderCache.release(sb4));
                    }
                    i = i2;
                }
            }
        });
    }

    public void destroyAllPlugins() {
        if (this.mWidgetSet == null) {
            return;
        }
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jIx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<IWidget> it = this.a.mWidgetSet.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().destroy();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm.in.ApmDelegate$15", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public boolean exitSafeMode() {
        if (this.mSlardarConfigManager != null) {
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.mSlardarConfigManager.exitSafeMode();
                }
            });
            return true;
        }
        return false;
    }

    public ApmStartConfig.Builder newStartConfigBuilder() {
        if (!this.mStarted) {
            Logger.e("ERROR", "apm sdk only can get startconfigBuilder after start finished");
            return ApmStartConfig.builder();
        }
        return new ApmStartConfig.Builder(this.mApmStartConfig);
    }

    public void pause() {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorManager.getInstance().stop();
            }
        });
        AsyncEventManager.getInstance().stopTimer();
    }

    public void resume() {
        AsyncEventManager.getInstance().resumeTimer();
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorManager.getInstance().start();
            }
        });
    }

    public void stopAllPlugins() {
        if (this.mWidgetSet == null) {
            return;
        }
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jIw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<IWidget> it = this.a.mWidgetSet.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().stop();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm.in.ApmDelegate$14", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    private void checkWhetherFirstInstall() {
        C0HT7 c0ht7 = C0HT6.LIZ;
        String string = c0ht7.LIZ.getString("update_version_code", null);
        String strOptString = ApmContext.getHeader().optString("update_version_code");
        if (!TextUtils.equals(string, strOptString)) {
            ApmContext.setLaunchMode(1);
            c0ht7.LIZ.edit().putString("update_version_code", strOptString).apply();
        } else {
            ApmContext.setLaunchMode(2);
        }
    }

    public static void initByTraceExtendParams() {
        String str;
        try {
            if (C1267020iy1.LIZ == null) {
                str = "";
            } else {
                str = C467960IGp.LIZJ().LIZLLL;
            }
            if (!TextUtils.isEmpty(str)) {
                ApmContext.getHeader().put("bytrace_id", str);
                ApmContext.getHeader().put("pid", String.valueOf(Process.myPid()));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.in.ApmDelegate", "initByTraceExtendParams", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void initTraceEvilMethod() {
        EvilMethodTracer.setEvilThresholdMs(sEvilThresholdMs);
        EvilMethodTracer.setIsEvilMethodTraceEnable(sEvilMethodTraceEnable);
        EvilMethodTracer.isMethodTraced = true;
        MainThreadMonitor.LJJII.LJI();
        C1286040jSh.LJII();
        new EvilMethodTracer(sLimitEvilMethodDepth).startTrace();
        PerfMonitorManager.getInstance().setEvilMethodEnable(true);
    }

    private void reportInnerCost() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("init", ApmContext.getInitCostTime());
            jSONObject.put("start", ApmContext.getStartCostTime());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_main_process", this.mIsMainProcess);
            ApmAgent.monitorEvent("apm_cost", jSONObject2, jSONObject, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.in.ApmDelegate", "reportInnerCost", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public void startAllPlugins() {
        Set<IWidget> set = this.mWidgetSet;
        if (set == null) {
            return;
        }
        Iterator<IWidget> it = set.iterator();
        while (it.hasNext()) {
            try {
                it.next().start();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.in.ApmDelegate", "startAllPlugins", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void compatV4() {
        if (ListUtils.isEmpty(this.mApmStartConfig.LIZ) && !ListUtils.isEmpty(this.mDefaultCongfigUrlsCompat)) {
            this.mApmStartConfig.LIZ = this.mDefaultCongfigUrlsCompat;
        }
        if (ListUtils.isEmpty(this.mApmStartConfig.LIZIZ) && !ListUtils.isEmpty(this.mDefaultLogReportUrlsCompat)) {
            this.mApmStartConfig.LIZIZ = this.mDefaultLogReportUrlsCompat;
        }
        if (ListUtils.isEmpty(this.mApmStartConfig.LIZJ) && !ListUtils.isEmpty(this.mExceptionLogReportUrlsCompat)) {
            this.mApmStartConfig.LIZJ = this.mExceptionLogReportUrlsCompat;
        }
    }

    private void initPerfMonitor() throws NumberFormatException {
        ApmInitConfig apmInitConfig;
        C1282600jN9 c1282600jN9 = C1270070j2w.LIZ;
        c1282600jN9.getClass();
        C1282640jND c1282640jND = C1282650jNE.LIZ;
        c1282640jND.LIZJ();
        c1282640jND.LIZLLL();
        c1282640jND.LIZ();
        c1282640jND.LIZIZ();
        if (this.mIsMainProcess && (apmInitConfig = this.mApmInitConfig) != null && apmInitConfig.LJIIL) {
            C1283730jOy c1283730jOy = new C1283730jOy(this.mApmStartConfig.LJIIJ);
            this.mApmStartConfig.getClass();
            c1283730jOy.LIZIZ();
        }
        this.mApmStartConfig.getClass();
        com.bytedance.apm6.foundation.context.ApmContext.LJIIIIZZ();
        this.mApmStartConfig.getClass();
        this.mApmStartConfig.getClass();
        c1282600jN9.getClass();
        ApmStartConfig apmStartConfig = this.mApmStartConfig;
        if (apmStartConfig.LJFF && !apmStartConfig.LJI) {
            this.mApmInitConfig.getClass();
            initBlockMonitor();
        }
    }

    private void registerServiceWhenStart() {
        SlardarConfigManagerImpl slardarConfigManagerImpl = new SlardarConfigManagerImpl();
        this.mSlardarConfigManager = slardarConfigManagerImpl;
        ServiceManager.registerService((Class<SlardarConfigManagerImpl>) IConfigManager.class, slardarConfigManagerImpl);
        ServiceManager.registerService(IMonitorLogManager.class, (ServiceCreator) new ServiceCreator<IMonitorLogManager>() { // from class: X.0jRz
            @Override // com.bytedance.news.common.service.manager.ServiceCreator
            public final IMonitorLogManager create() {
                return new MonitorLogManagerImpl();
            }
        });
        ServiceManager.registerService(IActivityLifeManager.class, (ServiceCreator) new ServiceCreator<IActivityLifeManager>() { // from class: X.0jS0
            @Override // com.bytedance.news.common.service.manager.ServiceCreator
            public final IActivityLifeManager create() {
                return ActivityLifeObserver.getInstance();
            }
        });
        ServiceManager.registerService(IApmAgent.class, (ServiceCreator) new ServiceCreator<IApmAgent>() { // from class: X.0jRp
            @Override // com.bytedance.news.common.service.manager.ServiceCreator
            public final IApmAgent create() {
                return new ApmAgentServiceImpl();
            }
        });
        ServiceManager.registerService(IZstdCompress.class, (ServiceCreator) new ServiceCreator<IZstdCompress>() { // from class: X.0jRq
            @Override // com.bytedance.news.common.service.manager.ServiceCreator
            public final IZstdCompress create() {
                return new C1286970jUC();
            }
        });
        ServiceManager.registerService(IZstdDict.class, (ServiceCreator) new ServiceCreator<IZstdDict>() { // from class: X.0jRn
            /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.services.apm.api.IZstdDict, java.lang.Object] */
            @Override // com.bytedance.news.common.service.manager.ServiceCreator
            public final IZstdDict create() {
                return C1283360jON.LIZ(IZstdDict.class);
            }
        });
        ServiceManager.registerService(ILaunchTrace.class, (ServiceCreator) new ServiceCreator<ILaunchTrace>() { // from class: X.0jS1
            @Override // com.bytedance.news.common.service.manager.ServiceCreator
            public final ILaunchTrace create() {
                return new LaunchTraceImpl();
            }
        });
    }

    public void startInternalSafely() {
        try {
            long jNanoTime = System.nanoTime();
            this.mApmStartConfig.getClass();
            startInternal();
            if (this.mIsMainProcess) {
                ApmContext.setStartCostTime(System.nanoTime() - jNanoTime);
                reportInnerCost();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.in.ApmDelegate", "startInternalSafely", "java/lang/Throwable", ProfileManager.VERSION);
            if (ApmContext.isDebugMode()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                DoctorManager.getInstance().onEvent("APM_START_ERROR", C1249450iVg.LIZ(30, th));
            }
            try {
                AsyncEventManager.getInstance().stopTimer();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.apm.in.ApmDelegate", "startInternalSafely", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void initBlockMonitor() {
        if (this.isBlockInited) {
            return;
        }
        this.isBlockInited = true;
        ApmHandlerThread.getDefaultMainHandler().post(new Runnable() { // from class: X.0jSN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1285850jSO.LJ();
            }
        });
        C1284620jQP c1284620jQP = new C1284620jQP();
        long j = this.mApmStartConfig.LJIIIIZZ;
        C1284640jQR c1284640jQR = c1284620jQP.c;
        c1284640jQR.getClass();
        if (j < 70) {
            j = 2500;
        }
        c1284640jQR.LIZJ = j;
        if (c1284640jQR.LIZLLL < j) {
            c1284640jQR.LIZLLL = j + 50;
        }
        c1284620jQP.c.LIZIZ = this.mApmStartConfig.LJII;
        ActivityLifeObserver.getInstance().register(c1284620jQP);
        List<InterfaceC1284510jQE> list = C1284500jQD.LIZ;
        synchronized (C1284500jQD.class) {
            ((ArrayList) C1284500jQD.LIZ).add(c1284620jQP);
        }
        C1284640jQR c1284640jQR2 = c1284620jQP.c;
        c1284640jQR2.getClass();
        ThreadWithHandler threadWithHandler = new ThreadWithHandler("StackThread");
        c1284640jQR2.LIZ = threadWithHandler;
        threadWithHandler.start();
        MainThreadMonitor.LJJII.LIZLLL(c1284620jQP);
        MainThreadMonitor.LJJIII = true;
        c1284620jQP.a = true;
        if (ApmContext.isDebugMode()) {
            Logger.d("BlockDetector", "BlockDetector init: ");
        }
        if (ActivityLifeObserver.getInstance().isForeground()) {
            c1284620jQP.LIZIZ();
        }
    }

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public void onReady() {
        boolean z;
        boolean z2;
        Boolean bool;
        this.mConfigReady = true;
        InterfaceC1286480jTP interfaceC1286480jTP = this.mApmStartListener;
        if (interfaceC1286480jTP != null) {
            interfaceC1286480jTP.onReady();
        }
        JSONObject config = this.mSlardarConfigManager.getConfig();
        if (this.mIsMainProcess) {
            new C1283230jOA().LIZIZ();
        }
        if (JsonUtils.optInt(config, "performance_modules", "traffic", "enable_collect") == 1) {
            z = true;
        } else {
            z = false;
        }
        if (JsonUtils.optInt(config, "performance_modules", "traffic", "enable_exception_collect") == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ApmDelegate.onReady initializing traffic: normalHit=");
            sb.append(z);
            sb.append(" exceptionHit=");
            sb.append(z2);
            Logger.i("apm_initializing", StringBuilderCache.release(sb));
        }
        if (ApmContext.isDebugMode()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ApmDelegate initializing traffic: normalHit=");
            sb2.append(z);
            sb2.append(" exceptionHit=");
            sb2.append(z2);
            Logger.i("APM-Traffic-Detail", StringBuilderCache.release(sb2));
        }
        if (z || z2) {
            C1286340jTB.LIZ.LIZ(z, z2);
        }
        if (this.mApmStartConfig.LJIIJJI && JsonUtils.optInt(config, "performance_modules", "battery", "enable_upload") == 1) {
            if (AppUtils.isMainProcess(ApmContext.getContext())) {
                new AbstractC1283320jOJ() { // from class: X.0jOL
                    public C439510H5e h;
                    public IntentFilter i;
                    public boolean j;

                    @Override // X.AbstractC1283320jOJ
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.AbstractC1283320jOJ
                    public final long LJIIIIZZ() {
                        return 0L;
                    }

                    {
                        this.e = "battery";
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0H5e] */
                    @Override // X.AbstractC1283320jOJ
                    public final void LIZLLL() {
                        this.h = new BroadcastReceiver() { // from class: X.0H5e
                            public AsyncContext _async_context;

                            @Override // android.content.BroadcastReceiver
                            public final void onReceive(Context context, Intent intent) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    LIZ(intent);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            public static void LIZ(Intent intent) {
                                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                                final float intExtra = intent.getIntExtra("temperature", 0) / 10.0f;
                                final float intExtra2 = (intent.getIntExtra("level", 0) * 100.0f) / intent.getIntExtra("scale", 100);
                                final String topActivityClassName = ActivityLifeObserver.getInstance().getTopActivityClassName();
                                if (!TextUtils.isEmpty(topActivityClassName)) {
                                    AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5f
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() throws JSONException {
                                            try {
                                                JSONObject jSONObject = new JSONObject();
                                                jSONObject.put("battery_temperature", intExtra);
                                                jSONObject.put("remaining_energy", intExtra2);
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put(Scene.SCENE_SERVICE, topActivityClassName);
                                                C1284700jQX.LJI().LIZIZ(new PerfData("temperature", "", jSONObject, jSONObject2, null));
                                                if (C1285410jRg.LIZIZ) {
                                                    C1285410jRg.LIZ("TemperatureCollector", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.apm.bat13.BatteryTemperatureCollector$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                }
                            }
                        };
                        this.i = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                    }

                    @Override // X.AbstractC1283320jOJ
                    public final void LIZ(JSONObject jSONObject) {
                        boolean z3 = false;
                        if (jSONObject.optInt("temperature_enable_upload", 0) == 1) {
                            z3 = true;
                        }
                        this.f = z3;
                    }

                    @Override // X.AbstractC1283320jOJ, com.bytedance.services.apm.api.IActivityLifeObserver
                    public final void onBackground(Activity activity) {
                        super.onBackground(activity);
                        if (this.j) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(ApmContext.getContext(), this.h);
                                this.j = false;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.bat13.BatteryTemperatureCollector", "unRegisterBatteryReceiver", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }

                    @Override // X.AbstractC1283320jOJ, com.bytedance.services.apm.api.IActivityLifeObserver
                    public final void onFront(Activity activity) {
                        super.onFront(activity);
                        if (!this.j) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(ApmContext.getContext(), this.h, this.i);
                                this.j = true;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.bat13.BatteryTemperatureCollector", "regbat2rec4", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                }.LIZIZ();
                C1286330jTA.LIZ.LIZIZ();
            }
            new AbstractC1283320jOJ() { // from class: X.0jOK
                public boolean h;

                @Override // X.AbstractC1283320jOJ
                public final long LJIIIIZZ() {
                    return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                }

                @Override // X.AbstractC1283320jOJ
                public final boolean LIZJ() {
                    return this.h;
                }

                {
                    this.e = "battery";
                }

                @Override // X.AbstractC1283320jOJ
                public final void LJ() throws JSONException {
                    Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
                    int intExtra;
                    if (this.h && !this.b && (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(ApmContext.getContext(), null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null && (intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("status", -1)) != 2 && intExtra != 5) {
                        float fLIZJ = C20161313ns.LIZJ(ApmContext.getContext());
                        if (fLIZJ < 10) {
                            return;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("timing_current", fLIZJ);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(Scene.SCENE_SERVICE, ActivityLifeObserver.getInstance().getTopActivityClassName());
                            LJI(new PerfData("battery", "", jSONObject, jSONObject2, null));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.BatteryEnergyTimerCollector", "ost", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                }

                @Override // X.AbstractC1283320jOJ
                public final void LIZ(JSONObject jSONObject) {
                    boolean z3 = false;
                    if (jSONObject.optInt("energy_enable", 0) == 1) {
                        z3 = true;
                    }
                    this.h = z3;
                }

                @Override // X.AbstractC1283320jOJ, com.bytedance.services.apm.api.IActivityLifeObserver
                public final void onBackground(Activity activity) {
                    super.onBackground(activity);
                    AsyncEventManager.getInstance().removeTimeTask(this);
                }

                @Override // X.AbstractC1283320jOJ, com.bytedance.services.apm.api.IActivityLifeObserver
                public final void onFront(Activity activity) {
                    super.onFront(activity);
                    if (this.h) {
                        AsyncEventManager.getInstance().addTimeTask(this);
                    }
                }
            }.LIZIZ();
            C0H5U.LIZ.LIZIZ();
        }
        if (this.mApmStartConfig.LJI && (bool = (Boolean) ((ConcurrentHashMap) C1284180jPh.LIZ.b).get("block_monitor")) != null && bool.booleanValue()) {
            initBlockMonitor();
        }
    }

    private void startInternal() throws NumberFormatException {
        String str;
        C0HT7 c0ht7 = C0HT6.LIZ;
        ApmContext.setStartTimeStamp(System.currentTimeMillis());
        ApmContext.setQueryParams(this.mApmStartConfig.LJIILL);
        this.mApmStartConfig.getClass();
        List<InterfaceC1283960jPL> list = C1283930jPI.LIZ;
        compatV4();
        C1285970jSa.LIZ = new InterfaceC1285980jSb() { // from class: X.0jPg
            @Override // X.InterfaceC1285980jSb
            public final boolean LIZJ(String str2) {
                return ApmDelegate.getInstance().getMetricsTypeSwitch(str2);
            }

            @Override // X.InterfaceC1285980jSb
            public final boolean getLogTypeSwitch(String str2) {
                return ApmDelegate.getInstance().getLogTypeSwitch(str2);
            }

            @Override // X.InterfaceC1285980jSb
            public final boolean getServiceSwitch(String str2) {
                return ApmDelegate.getInstance().getServiceNameSwitch(str2);
            }

            @Override // X.InterfaceC1285980jSb
            public final boolean LIZ(String str2) {
                Boolean bool = (Boolean) ((ConcurrentHashMap) C1284180jPh.LIZ.a).get(str2);
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }

            @Override // X.InterfaceC1285980jSb
            public final boolean LIZIZ(String str2) {
                Boolean bool = (Boolean) ((ConcurrentHashMap) C1284180jPh.LIZ.b).get(str2);
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }

            @Override // X.InterfaceC1285980jSb
            public final boolean LIZLLL(String str2, String str3) {
                boolean z;
                C1284160jPf c1284160jPf = C1284180jPh.LIZ;
                Boolean bool = (Boolean) ((ConcurrentHashMap) c1284160jPf.b).get(str2);
                if (c1284160jPf.h != null && c1284160jPf.h.optInt(str3) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if ((bool == null || !bool.booleanValue()) && !z) {
                    return false;
                }
                return true;
            }
        };
        MonitorCoreExceptionManager.getInstance().setExceptionCallback(new MonitorCoreExceptionManager.ExceptionCallBack() { // from class: X.0jIo
            @Override // com.bytedance.apm.MonitorCoreExceptionManager.ExceptionCallBack
            public final void ensureNotReachHere(String str2) {
                ExceptionMonitor.ensureNotReachHere(str2);
            }

            @Override // com.bytedance.apm.MonitorCoreExceptionManager.ExceptionCallBack
            public final void ensureNotReachHere(Throwable th, String str2) {
                ExceptionMonitor.ensureNotReachHere(th, str2);
            }

            @Override // com.bytedance.apm.MonitorCoreExceptionManager.ExceptionCallBack
            public final void directReportError(Throwable th, String str2) {
                C1279930jIq c1279930jIqLIZIZ = C1279930jIq.LIZIZ();
                c1279930jIqLIZIZ.getClass();
                try {
                    StackTraceElement[] stackTrace = th.getStackTrace();
                    String className = stackTrace[0].getClassName();
                    String methodName = stackTrace[0].getMethodName();
                    int lineNumber = stackTrace[0].getLineNumber();
                    String exceptionStack = Stack.getExceptionStack(th);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                    jSONObject.put("timestamp", System.currentTimeMillis());
                    jSONObject.put("class_ref", className);
                    jSONObject.put("method", methodName);
                    jSONObject.put("line_num", lineNumber);
                    jSONObject.put("stack", exceptionStack);
                    jSONObject.put("exception_type", 1);
                    jSONObject.put("is_core", 1);
                    jSONObject.put("message", str2);
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    jSONObject2.put("data", jSONArray);
                    if (c1279930jIqLIZIZ.e == null) {
                        c1279930jIqLIZIZ.e = ApmContext.getHeader();
                    }
                    jSONObject2.put("header", c1279930jIqLIZIZ.e);
                    HttpUtil.LIZ(UrlUtils.addParamsToURL(C1279930jIq.h, ApmContext.getQueryParamsMap()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).getBytes(), HttpUtil.CompressType.GZIP);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.art1.com.mon.stack.ExceptionMonitorManager", "directReport", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // com.bytedance.apm.MonitorCoreExceptionManager.ExceptionCallBack
            public final void ensureNotReachHere(Throwable th, String str2, Map<String, String> map) {
                ExceptionMonitor.ensureNotReachHere(th, str2, map);
            }

            @Override // com.bytedance.apm.MonitorCoreExceptionManager.ExceptionCallBack
            public final void directReportError(StackTraceElement stackTraceElement, String str2, String str3) {
                C1279930jIq c1279930jIqLIZIZ = C1279930jIq.LIZIZ();
                c1279930jIqLIZIZ.getClass();
                try {
                    String className = stackTraceElement.getClassName();
                    String methodName = stackTraceElement.getMethodName();
                    int lineNumber = stackTraceElement.getLineNumber();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                    jSONObject.put("timestamp", System.currentTimeMillis());
                    jSONObject.put("class_ref", className);
                    jSONObject.put("method", methodName);
                    jSONObject.put("line_num", lineNumber);
                    jSONObject.put("stack", str2);
                    jSONObject.put("exception_type", 1);
                    jSONObject.put("is_core", 1);
                    jSONObject.put("message", str3);
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    jSONObject2.put("data", jSONArray);
                    if (c1279930jIqLIZIZ.e == null) {
                        c1279930jIqLIZIZ.e = ApmContext.getHeader();
                    }
                    jSONObject2.put("header", c1279930jIqLIZIZ.e);
                    HttpUtil.LIZ(UrlUtils.addParamsToURL(C1279930jIq.h, ApmContext.getQueryParamsMap()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).getBytes(), HttpUtil.CompressType.GZIP);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.art1.com.mon.stack.ExceptionMonitorManager", "directReport", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        ApmContext.setHeaderInfo(this.mApmStartConfig.LJIILIIL);
        ApmContext.setDynamicParams(this.mApmStartConfig.LJIILJJIL);
        ApmContext.setHttpService(this.mApmStartConfig.LJIILLIIL);
        ApmContext.setRequestTagHeaderProvider(this.mApmStartConfig.LJJ);
        ApmContext.setSlardarConfigUrls(this.mApmStartConfig.LIZ);
        ApmContext.setAlogFilesDir(this.mApmStartConfig.LJIL);
        ApmStartConfig apmStartConfig = this.mApmStartConfig;
        this.mEncrypt = apmStartConfig.LJIJJLI;
        this.mDeviceInfoBridge = apmStartConfig.LJJI;
        this.mWidgetSet = apmStartConfig.LJIIZILJ;
        initPerfMonitor();
        C1285810jSK c1285810jSKLIZ = C1285810jSK.LIZ();
        InterfaceC1286470jTO interfaceC1286470jTO = this.mApmStartConfig.LJIJJ;
        c1285810jSKLIZ.getClass();
        if (interfaceC1286470jTO != null) {
            try {
                c1285810jSKLIZ.LIZ.add(interfaceC1286470jTO);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.ob.LogObserver", "addLogObserver", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C1284700jQX c1284700jQXLJI = C1284700jQX.LJI();
        c1284700jQXLJI.getClass();
        ((IConfigManager) ServiceManager.getService(IConfigManager.class)).registerConfigListener(c1284700jQXLJI);
        C1284570jQK c1284570jQK = C1286200jSx.LIZ;
        c1284570jQK.getClass();
        ((IConfigManager) ServiceManager.getService(IConfigManager.class)).registerConfigListener(c1284570jQK);
        c1284570jQK.x = this.mApmStartConfig.LJIIL;
        this.mApmInitConfig.getClass();
        c1284570jQK.y = false;
        ApmContext.getContext();
        InterfaceC1286650jTg interfaceC1286650jTg = this.mApmInitConfig.LJJ;
        if (C1286570jTY.LIZ == null) {
            C1286570jTY.LIZ = interfaceC1286650jTg;
        }
        initByTraceExtendParams();
        long j = this.mApmStartConfig.LJIJ;
        Runnable runnable = new Runnable() { // from class: X.0jQe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (ApmContext.isDebugMode()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ApmDelegate.startInternal, enableMultiProcessRequestSetting: ");
                    this.a.mApmStartConfig.getClass();
                    sb.append(false);
                    Logger.i("apm_initializing", StringBuilderCache.release(sb));
                }
                ApmDelegate apmDelegate = this.a;
                SlardarConfigManagerImpl slardarConfigManagerImpl = apmDelegate.mSlardarConfigManager;
                apmDelegate.mApmStartConfig.getClass();
                slardarConfigManagerImpl.initParams(false, new IQueryParams() { // from class: X.0jRi
                    @Override // com.bytedance.apm.core.IQueryParams
                    public final Map<String, String> getQueryParams() {
                        return ApmContext.getQueryParamsMap();
                    }
                }, this.a.mApmStartConfig.LIZ);
                this.a.mApmStartConfig.getClass();
                this.a.mSlardarConfigManager.fetchConfig();
            }
        };
        if (j <= 0) {
            AsyncEventManager.getInstance().post(runnable);
        } else {
            AsyncEventManager.getInstance().postDelay(runnable, 1000 * j);
        }
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delayRequestSeconds:");
            sb.append(j);
            C1285410jRg.LIZIZ("apm_debug", StringBuilderCache.release(sb));
        }
        if (this.mIsMainProcess) {
            checkWhetherFirstInstall();
        }
        initAllPlugins(ApmContext.getContext());
        WidgetParams widgetParams = new WidgetParams();
        widgetParams.setReportDomain(this.mApmStartConfig.LIZIZ);
        notifyPluginsParams(widgetParams);
        startAllPlugins();
        AsyncEventManager asyncEventManager = AsyncEventManager.getInstance();
        this.mApmStartConfig.getClass();
        asyncEventManager.injectExecutor(null);
        injectReportUrl(this.mApmStartConfig);
        InterfaceC1286480jTP interfaceC1286480jTP = this.mApmStartConfig.LJIJI;
        this.mApmStartListener = interfaceC1286480jTP;
        if (interfaceC1286480jTP != null) {
            interfaceC1286480jTP.onStartComplete();
        }
        C1286370jTE.LIZIZ();
        ServiceManager.registerService((Class<IHttpService>) IHttpService.class, new IHttpService() { // from class: com.bytedance.apm.internal.ApmDelegate.9
            @Override // com.bytedance.services.apm.api.IHttpService
            public HttpResponse doGet(String str2, Map<String, String> map) {
                return ApmContext.doGet(str2, map);
            }

            @Override // com.bytedance.services.apm.api.IHttpService
            public IMultipartUploader buildMultipartUpload(String str2, String str3, boolean z) {
                return ApmContext.buildMultipartUploader(str2, str3, z);
            }

            @Override // com.bytedance.services.apm.api.IHttpService
            public HttpResponse doPost(String str2, byte[] bArr, Map<String, String> map) {
                return ApmContext.doPost(str2, bArr, map);
            }

            @Override // com.bytedance.services.apm.api.IHttpService
            public HttpResponse uploadFiles(String str2, List<File> list2, Map<String, String> map) {
                return ApmContext.uploadFiles(str2, list2, map);
            }

            @Override // com.bytedance.services.apm.api.IHttpService
            public IMultipartUploader buildMultipartUpload(String str2, String str3, boolean z, Map<String, String> map) {
                return ApmContext.buildMultipartUploader(str2, str3, z, map);
            }
        });
        C1284120jPb c1284120jPb = new C1284120jPb();
        boolean z = C1284060jPV.LIZ;
        synchronized (C1284060jPV.class) {
            C1284060jPV.LJFF = c1284120jPb;
        }
        C1284700jQX.LJI().e = c1284120jPb;
        c1284570jQK.e = c1284120jPb;
        if (ApmContext.isDebugMode()) {
            DoctorManager doctorManager = DoctorManager.getInstance();
            if (this.mIsMainProcess) {
                str = "APM_START";
            } else {
                str = "APM_START_OTHER_PROCESS";
            }
            doctorManager.onEvent(str, this.mApmStartConfig.toString());
        }
    }

    public void setTraceConfig(C1286360jTD c1286360jTD) {
        if (c1286360jTD != null) {
            this.mTraceConfig = c1286360jTD;
        }
    }

    public boolean getLogTypeSwitch(String str) {
        SlardarConfigManagerImpl slardarConfigManagerImpl;
        if (this.mConfigReady && (slardarConfigManagerImpl = this.mSlardarConfigManager) != null) {
            return slardarConfigManagerImpl.getLogTypeSwitch(str);
        }
        return false;
    }

    public boolean getMetricsTypeSwitch(String str) {
        SlardarConfigManagerImpl slardarConfigManagerImpl;
        if (this.mConfigReady && (slardarConfigManagerImpl = this.mSlardarConfigManager) != null) {
            return slardarConfigManagerImpl.getMetricTypeSwitch(str);
        }
        return false;
    }

    public boolean getServiceNameSwitch(String str) {
        SlardarConfigManagerImpl slardarConfigManagerImpl;
        if (this.mConfigReady && (slardarConfigManagerImpl = this.mSlardarConfigManager) != null) {
            return slardarConfigManagerImpl.getServiceSwitch(str);
        }
        return false;
    }

    public void setConfigUrlCompat(List<String> list) {
        if (this.mStarted || ListUtils.isEmpty(list)) {
            return;
        }
        this.mDefaultCongfigUrlsCompat = list;
    }

    public void setDefaultLogReportUrlsCompat(List<String> list) {
        if (this.mStarted || ListUtils.isEmpty(list)) {
            return;
        }
        this.mDefaultLogReportUrlsCompat = list;
    }

    public void setExceptionLogReportUrlsCompat(List<String> list) {
        if (this.mStarted || ListUtils.isEmpty(list)) {
            return;
        }
        this.mExceptionLogReportUrlsCompat = list;
    }

    public static boolean isTeaSampleHit(float f) {
        if (new Random().nextFloat() < f) {
            return true;
        }
        return false;
    }

    public boolean enterSafeMode(final long j) {
        if (this.mSlardarConfigManager != null) {
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.mSlardarConfigManager.enterSafeMode(j);
                }
            });
            return false;
        }
        return false;
    }

    public void restart(final ApmStartConfig apmStartConfig) {
        if (ApmContext.isDebugMode()) {
            Logger.i("apm_initializing", "ApmDelegate.restart");
        }
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.restartInternal(apmStartConfig);
            }
        });
    }

    private void initAllPlugins(Context context) {
        Set<IWidget> set = this.mWidgetSet;
        if (set == null) {
            return;
        }
        Iterator<IWidget> it = set.iterator();
        while (it.hasNext()) {
            try {
                it.next().init(context);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.in.ApmDelegate", "initAllPlugins", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void init(Context context) {
        ApmInitConfig.Builder builder = ApmInitConfig.builder();
        builder.getClass();
        C1286360jTD c1286360jTD = this.mTraceConfig;
        if (c1286360jTD != null) {
            builder.LIZIZ = c1286360jTD.LIZIZ;
            builder.LIZJ = c1286360jTD.LIZ;
            c1286360jTD.getClass();
            builder.reportEvilMethodSwitch(false);
            this.mTraceConfig.getClass();
            builder.evilMethodThresholdMs(1000);
        }
        init(context, builder.build());
    }

    public void notifyPluginsParams(WidgetParams widgetParams) {
        Set<IWidget> set = this.mWidgetSet;
        if (set == null) {
            return;
        }
        Iterator<IWidget> it = set.iterator();
        while (it.hasNext()) {
            try {
                it.next().notifyParams(widgetParams);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.in.ApmDelegate", "notifyPluginsParams", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void restartInternal(ApmStartConfig apmStartConfig) {
        this.mApmStartConfig = apmStartConfig;
        ApmContext.setQueryParams(apmStartConfig.LJIILL);
        ApmContext.setHeaderInfo(apmStartConfig.LJIILIIL);
        ApmContext.setDynamicParams(apmStartConfig.LJIILJJIL);
        ApmContext.setHttpService(apmStartConfig.LJIILLIIL);
        this.mEncrypt = apmStartConfig.LJIJJLI;
        if (this.mIsMainProcess) {
            this.mSlardarConfigManager.forceUpdateFromRemote(new IQueryParams() { // from class: X.0jRh
                @Override // com.bytedance.apm.core.IQueryParams
                public final Map<String, String> getQueryParams() {
                    return ApmContext.getQueryParamsMap();
                }
            }, apmStartConfig.LIZ);
        }
        C1286200jSx.LIZ.x = apmStartConfig.LJIIL;
        injectReportUrl(this.mApmStartConfig);
        AsyncEventManager.getInstance().injectExecutor(null);
    }

    public void start(ApmStartConfig apmStartConfig) {
        if (ApmContext.isDebugMode()) {
            Logger.i("apm_initializing", "ApmDelegate.start");
        }
        if (this.mInited) {
            if (apmStartConfig != null) {
                if (this.mStarted) {
                    return;
                }
                AsyncEventManager.getInstance().resumeTimer();
                this.mStarted = true;
                this.mApmStartConfig = apmStartConfig;
                AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jS8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.startInternalSafely();
                    }
                });
                return;
            }
            throw new IllegalArgumentException("startConfig must not be allowed");
        }
        throw new IllegalArgumentException("You must call Apm.getInstance().init() on Application.onCreate from version 5.x.x, pls call init() before start().");
    }

    private void injectReportUrl(ApmStartConfig apmStartConfig) {
        List<String> list = apmStartConfig.LIZIZ;
        if (!ListUtils.isEmpty(list)) {
            try {
                String host = new URL(list.get(0)).getHost();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(host);
                sb.append("/monitor/collect/c/logcollect");
                C445530HSi.LIZ = StringBuilderCache.release(sb);
                C445530HSi.LIZJ = host;
                C445530HSi.LIZ(host);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("https://");
                sb2.append(host);
                sb2.append("/monitor/collect/c/logcollect");
                C445540HSj.LIZ = StringBuilderCache.release(sb2);
                QuotaHelper.setApmHost(host);
            } catch (MalformedURLException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.in.ApmDelegate", "injectReportUrl", "java/net/MalformedURLException", ProfileManager.VERSION);
            }
            ArrayList arrayList = new ArrayList(2);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                try {
                    String host2 = new URL(list.get(i)).getHost();
                    if (!TextUtils.isEmpty(host2) && host2.indexOf(46) > 0) {
                        arrayList.add("https://" + host2 + "/monitor/collect/batch/");
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.apm.in.ApmDelegate", "injectReportUrl", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            LogReportController.getInstance().setDefaultReportUrlList(arrayList);
        }
        LogReportController.getInstance().setTraceReportUrlList(C1284530jQG.LIZJ);
        LogReportController.getInstance().setDefaultExceptionUrlList(C1284530jQG.LIZLLL);
        List<String> list2 = apmStartConfig.LIZJ;
        LogReportController.getInstance().setDefaultExceptionUrlList(list2);
        if (!ListUtils.isEmpty(list)) {
            ExceptionMonitor.setUploadUrl(list2.get(0));
        }
    }

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public void onRefresh(JSONObject jSONObject, boolean z) {
        boolean z2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("general");
        boolean z3 = false;
        if (jSONObjectOptJSONObject != null && !ApmContext.isDebugMode()) {
            this.mEnableActiveUploadAlog = jSONObjectOptJSONObject.optBoolean("enable_active_upload_alog", true);
            if (jSONObjectOptJSONObject.optInt("enable_active_capture_trace_upload_alog", 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.mEnableActiveCaptureTraceUploadAlog = z2;
            if (jSONObjectOptJSONObject.optInt("enable_alog_delete_after_upload_success", 1) == 1) {
                z3 = true;
            }
            this.mEnableAlogDeleteAfterUploadSuccess = z3;
            return;
        }
        this.mEnableActiveUploadAlog = true;
        this.mEnableActiveCaptureTraceUploadAlog = false;
    }

    public void setSocketHookModeForAB(boolean z, boolean z2) {
        int i = 0;
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(z);
            sb.append("_");
            sb.append(z2);
            Logger.i("APM-Socket-AB", StringBuilderCache.release(sb));
        }
        if (z2 || z) {
            i = 2;
        }
        if (z2) {
            i |= 4;
        }
        if (i > 0 && ApmContext.isDebugMode()) {
            i |= 8;
        }
        int iLIZ = C1284740jQb.LIZ() & i;
        ApmContext.setTrafficSocketMode(iLIZ);
        PerfMonitorManager.getInstance().updateSocketHookMode(iLIZ);
    }

    public void init(final Context context, final ApmInitConfig apmInitConfig) {
        boolean z;
        String str;
        boolean z2;
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ApmDelegate.init mInited=");
            sb.append(this.mInited);
            Logger.i("apm_initializing", StringBuilderCache.release(sb));
        }
        if (!this.mInited) {
            long jNanoTime = System.nanoTime();
            this.mInited = true;
            ApmContext.getStartId();
            ApmContext.setTrafficMetricEnabled(true);
            this.mApmInitConfig = apmInitConfig;
            C1286360jTD c1286360jTD = this.mTraceConfig;
            if (c1286360jTD != null) {
                apmInitConfig.LIZIZ = c1286360jTD.LIZIZ;
                apmInitConfig.LIZJ = c1286360jTD.LIZ;
                apmInitConfig.LJ = false;
                c1286360jTD.getClass();
                apmInitConfig.LJFF = 1000;
            }
            AbstractC1284560jQJ.f = apmInitConfig.LIZ;
            AbstractC1284560jQJ.h = false;
            boolean z3 = C1284060jPV.LIZ;
            synchronized (C1284060jPV.class) {
                C1284060jPV.LJ = false;
            }
            if ((apmInitConfig.LJIIIIZZ & 1) != 0 && !C1286220jSz.LIZ.LIZ().LIZIZ) {
                z = false;
            } else {
                z = true;
            }
            C1284570jQK.C = z;
            C1285340jRZ c1285340jRZ = C1286220jSz.LIZ;
            long j = c1285340jRZ.LIZ().LIZJ;
            if (j == -1) {
                j = apmInitConfig.LJIIIZ;
            }
            C1284570jQK.B = j;
            Application application = AppUtils.getApplication(context);
            ApmContext.setContext(application);
            ActivityLifeObserver.init(application);
            registerServiceWhenStart();
            printDataEventInDebugMode();
            ApmContext.getProgressListener();
            ApmContext.setCurrentProcessName(null);
            this.mIsMainProcess = ApmContext.isMainProcess();
            final RunnableC1283410jOS runnableC1283410jOSLIZ = C1283990jPO.LIZ(context);
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jQL
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v2, types: [X.0jTR] */
                /* JADX WARN: Type inference failed for: r2v1, types: [X.0jQO] */
                @Override // java.lang.Runnable
                public final void run() throws SecurityException, IllegalArgumentException {
                    boolean z4;
                    String str2;
                    int threadPriority = Process.getThreadPriority(0);
                    Process.setThreadPriority(this.d.mApmInitConfig.LJIJJ);
                    if (ApmContext.isDebugMode()) {
                        Logger.i("apm_initializing", "ApmDelegate.init.registerConfigListener");
                    }
                    this.d.mSlardarConfigManager.registerConfigListener(ApmDelegate.getInstance());
                    boolean z5 = true;
                    if ((apmInitConfig.LJIIIIZZ & 1) != 0 && !C1286220jSz.LIZ.LIZ().LIZIZ) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    C1284570jQK.C = z4;
                    ApmInitConfig apmInitConfig2 = apmInitConfig;
                    apmInitConfig2.getClass();
                    long j2 = C1286220jSz.LIZ.LIZ().LIZJ;
                    if (j2 == -1) {
                        j2 = apmInitConfig2.LJIIIZ;
                    }
                    C1284570jQK.B = j2;
                    C464340I2r.LIZIZ(context);
                    ApmContext.getProgressListener();
                    if (this.d.mIsMainProcess) {
                        MainThreadMonitor mainThreadMonitor = MainThreadMonitor.LJJII;
                        ThreadMethodProxy.start(mainThreadMonitor.LJIILIIL.LIZ);
                        mainThreadMonitor.LJIILL.start();
                        int iLIZ = C1284740jQb.LIZ() & ApmContext.getTrafficSocketMode();
                        C1285290jRU c1285290jRU = new C1285290jRU();
                        long j3 = C464340I2r.LJ;
                        c1285290jRU.LJFF = j3;
                        if (j3 == 0 || !C464340I2r.LIZ(2)) {
                            z5 = false;
                        }
                        c1285290jRU.LIZ = z5;
                        apmInitConfig.getClass();
                        c1285290jRU.LIZIZ = false;
                        c1285290jRU.LJ = C464340I2r.LIZ(64);
                        c1285290jRU.LJII = iLIZ;
                        c1285290jRU.LIZJ = false;
                        c1285290jRU.LIZLLL = C464340I2r.LIZ(128);
                        c1285290jRU.LJI = ((-536870912) & C464340I2r.LIZJ) >>> 29;
                        PerfMonitorManager.getInstance().init(ApmContext.getContext(), new C1284740jQb(c1285290jRU));
                        PerfMonitorManager.getInstance().start();
                        PerfMonitorManager.getInstance().setEnableCpuOpt(this.d.mApmInitConfig.LJIILIIL);
                        this.d.mApmInitConfig.getClass();
                        ApmCpuManager.setCpuMergeOpt(false);
                        C1211980hXF.LIZ = this.d.mApmInitConfig.LJIL;
                    } else {
                        PerfMonitorManager.loadLibrary(ApmContext.getContext());
                    }
                    C1284460jQ9.LIZ().getClass();
                    final ?? r1 = new InterfaceC1283820jP7() { // from class: X.0jTR
                    };
                    if (C1283790jP4.LIZ != null) {
                        final ?? r2 = new InterfaceC1267030iy2() { // from class: X.0jQO
                            @Override // X.InterfaceC1267030iy2
                            public final Map<String, String> getData() {
                                r1.getClass();
                                HashMap map = new HashMap();
                                JSONObject jSONObjectDumpInfos = PerfMonitorManager.getInstance().dumpInfos();
                                Iterator<String> itKeys = jSONObjectDumpInfos.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map.put(next, jSONObjectDumpInfos.optString(next));
                                }
                                HashMap map2 = new HashMap();
                                int i = C1286040jSh.LIZ;
                                String strLIZLLL = C1286040jSh.LIZLLL(0L, SystemClock.uptimeMillis());
                                if (!TextUtils.isEmpty(strLIZLLL)) {
                                    map.put("evil_method", strLIZLLL);
                                    map2.put("with_evil_method", "true");
                                } else {
                                    map2.put("with_evil_method", "false");
                                }
                                String strDumpSortedStackTrace = PerfMonitorManager.getInstance().dumpSortedStackTrace(0L, SystemClock.uptimeMillis());
                                if (!TextUtils.isEmpty(strDumpSortedStackTrace) && strDumpSortedStackTrace.length() > 10) {
                                    map.put("profiler_monitor", strDumpSortedStackTrace);
                                    map2.put("with_stack_trace", "true");
                                } else {
                                    map2.put("with_stack_trace", "false");
                                }
                                map2.put("with_apm_trace", String.valueOf(C464340I2r.LIZ(2)));
                                if (C1283790jP4.LIZ != null) {
                                    C1267020iy1.LIZ(map2);
                                }
                                return map;
                            }
                        };
                        if (C1267020iy1.LIZ != null) {
                            Npth.addAttachUserData(new AttachUserData() { // from class: X.0iy3
                                @Override // com.bytedance.crash.AttachUserData
                                public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                                    return r2.getData();
                                }
                            }, CrashType.ALL);
                        }
                    }
                    Runnable runnable = runnableC1283410jOSLIZ;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Process.setThreadPriority(threadPriority);
                    if (ApmContext.isDebugMode()) {
                        DoctorManager doctorManager = DoctorManager.getInstance();
                        if (this.d.mIsMainProcess) {
                            str2 = "APM_INIT_ASYNC";
                        } else {
                            str2 = "APM_INIT_ASYNC_OTHER_PROCESS";
                        }
                        doctorManager.onEvent(str2, "done");
                    }
                }
            });
            if (this.mIsMainProcess) {
                C1285040jR5 c1285040jR5 = this.mApmInitConfig.LJIIJ;
                if (application != null && c1285040jR5 != null && !C1284590jQM.LJII) {
                    C1284590jQM.LJII = true;
                    C1284590jQM c1284590jQM = C1284590jQM.LJI;
                    c1284590jQM.LIZLLL = c1285040jR5;
                    c1284590jQM.LJ = c1285040jR5.LIZIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "DetectActivityLeakTask_initLeakCheck_mHandler");
                    c1284590jQM.LIZ = transmitHandler;
                    c1284590jQM.LIZIZ = new ReferenceQueue<>();
                    c1284590jQM.LIZJ = new CopyOnWriteArraySet();
                    application.registerActivityLifecycleCallbacks(new C1230990i1u() { // from class: X.0jQY
                        public final /* synthetic */ C1284590jQM a = C1284590jQM.LJI;

                        @Override // X.C1230990i1u, android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                            boolean zLIZLLL = C1285970jSa.LIZLLL("activity_leak_switch");
                            if (ApmContext.isDebugMode()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("activity_leak_switch : ");
                                sb2.append(zLIZLLL);
                                Logger.i("DetectActivityLeakTask", StringBuilderCache.release(sb2));
                            }
                            if (zLIZLLL) {
                                String string = UUID.randomUUID().toString();
                                ((CopyOnWriteArraySet) this.a.LIZJ).add(string);
                                final C1283900jPF c1283900jPF = new C1283900jPF(activity, string, this.a.LIZIZ);
                                this.a.getClass();
                                final String localClassName = activity.getLocalClassName();
                                if (ApmContext.isDebugMode()) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Wait Check Leak:");
                                    sb3.append(localClassName);
                                    Logger.i("DetectActivityLeakTask", StringBuilderCache.release(sb3));
                                }
                                final C1284590jQM c1284590jQM2 = this.a;
                                if (c1284590jQM2.LJFF == null) {
                                    c1284590jQM2.LJFF = C1286230jT0.LIZ;
                                }
                                if (c1284590jQM2.LJFF != null) {
                                    C1284900jQr c1284900jQr = c1284590jQM2.LJFF;
                                    C1284890jQq c1284890jQq = new C1284890jQq(AsyncTaskType.LIGHT_WEIGHT, new Runnable() { // from class: X.0jQZ
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            try {
                                                C1284590jQM c1284590jQM3 = c1284590jQM2;
                                                while (true) {
                                                    C1283900jPF c1283900jPF2 = (C1283900jPF) c1284590jQM3.LIZIZ.poll();
                                                    if (c1283900jPF2 == null) {
                                                        break;
                                                    } else {
                                                        ((CopyOnWriteArraySet) c1284590jQM3.LIZJ).remove(c1283900jPF2.LIZ);
                                                    }
                                                }
                                                if (!((CopyOnWriteArraySet) c1284590jQM2.LIZJ).contains(c1283900jPF.LIZ)) {
                                                    if (ApmContext.isDebugMode()) {
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("No Leak First Check:");
                                                        sb4.append(localClassName);
                                                        Logger.d("DetectActivityLeakTask", StringBuilderCache.release(sb4));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                C1284590jQM c1284590jQM4 = c1284590jQM2;
                                                if (c1284590jQM4.LIZLLL.LIZ) {
                                                    C1284590jQM.LIZIZ();
                                                    C1284590jQM c1284590jQM5 = c1284590jQM2;
                                                    while (true) {
                                                        C1283900jPF c1283900jPF3 = (C1283900jPF) c1284590jQM5.LIZIZ.poll();
                                                        if (c1283900jPF3 == null) {
                                                            break;
                                                        } else {
                                                            ((CopyOnWriteArraySet) c1284590jQM5.LIZJ).remove(c1283900jPF3.LIZ);
                                                        }
                                                    }
                                                    if (!((CopyOnWriteArraySet) c1284590jQM2.LIZJ).contains(c1283900jPF.LIZ)) {
                                                        if (ApmContext.isDebugMode()) {
                                                            StringBuilder sb5 = StringBuilderCache.get();
                                                            sb5.append("No Leak:");
                                                            sb5.append(localClassName);
                                                            Logger.d("DetectActivityLeakTask", StringBuilderCache.release(sb5));
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    c1284590jQM2.LIZ(c1283900jPF, localClassName);
                                                    return;
                                                }
                                                c1284590jQM4.LIZ(c1283900jPF, localClassName);
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.apm.per1.mem.DetectActivityLeakTask$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                        }
                                    }, "LeakCheck-Thread");
                                    if (c1284590jQM2.LJ <= 0) {
                                        c1284590jQM2.LJ = 60000L;
                                    }
                                    c1284900jQr.LJIIIIZZ(c1284890jQq, c1284590jQM2.LJ);
                                }
                            }
                        }
                    });
                    if (ApmContext.isDebugMode()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initActivityLeakCheck done, cost: ");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb2.append(" ms.");
                        Logger.i("DetectActivityLeakTask", StringBuilderCache.release(sb2));
                    }
                }
                if (apmInitConfig.LIZIZ) {
                    C1286430jTK c1286430jTK = new C1286430jTK();
                    c1286430jTK.f = apmInitConfig.LIZJ;
                    c1286430jTK.g = true;
                    ActivityLifeObserver.getInstance().register(c1286430jTK);
                }
                AutoPageTraceHelper.LIZLLL = apmInitConfig.LIZJ;
                C1286370jTE.LJIILL = apmInitConfig.LIZLLL;
                initMethodTrace(application);
                sLimitEvilMethodDepth = false;
                sEvilThresholdMs = apmInitConfig.LJFF;
                sEvilMethodTraceEnable = apmInitConfig.LJ;
                C1287670jVK.d = false;
                boolean z4 = apmInitConfig.LJI;
                MainThreadMonitor mainThreadMonitor = MainThreadMonitor.LJJII;
                mainThreadMonitor.LJI();
                ApmInitConfig apmInitConfig2 = this.mApmInitConfig;
                mainThreadMonitor.LJIIZILJ = apmInitConfig2.LJIILIIL;
                mainThreadMonitor.LJIJ = apmInitConfig2.LJIILL;
                mainThreadMonitor.LJIL = apmInitConfig2.LJIILJJIL;
                if (new Random().nextInt(1000) < apmInitConfig2.LJIJ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mainThreadMonitor.LJIJI = z2;
                ApmInitConfig apmInitConfig3 = this.mApmInitConfig;
                mainThreadMonitor.LJIJJ = apmInitConfig3.LJIIZILJ;
                C1276860jDt.LIZJ = apmInitConfig3.LJIILLIIL;
                C1282840jNX.LJII = apmInitConfig3.LJIJI;
                if (z4) {
                    C1287670jVK c1287670jVK = new C1287670jVK();
                    C1287670jVK.e = this.mApmInitConfig.LJIJJLI;
                    C1287700jVN.LJIJ = c1287670jVK;
                    C1287700jVN.LJIIZILJ = isTeaSampleHit(apmInitConfig.LJII);
                    EvilMethodTracer.setBlockListener(new C1286020jSf(c1287670jVK));
                    if (Build.VERSION.SDK_INT < 24 || !this.mApmInitConfig.LJIILL) {
                        mainThreadMonitor.LIZLLL(c1287670jVK);
                    }
                    MainThreadMonitor.LJJIIJ = c1287670jVK;
                }
                initEvilMethodTraceInject();
                C1285200jRL.LIZ();
                C1285800jSJ c1285800jSJ = apmInitConfig.LJIIJJI;
                if (c1285800jSJ != null) {
                    c1285340jRZ.LIZIZ(c1285800jSJ);
                }
                ApmContext.setDeviceInfoOnPerfDataEnabled(false);
                ApmContext.setSupportMultiFrameRate(false);
                ApmContext.setInitCostTime(System.nanoTime() - jNanoTime);
            }
            if (ApmContext.isDebugMode()) {
                DoctorManager doctorManager = DoctorManager.getInstance();
                if (this.mIsMainProcess) {
                    str = "APM_INIT";
                } else {
                    str = "APM_INIT_OTHER_PROCESS";
                }
                doctorManager.onEvent(str, apmInitConfig.toString());
            }
            if (C1285410jRg.LIZ && C1285410jRg.LIZJ != null) {
                C1285410jRg.LIZIZ("apm_debug", "apm_init");
            }
            C1283990jPO.LIZ(context);
            ApmContext.setIsInitFinish(true);
        }
    }

    public void activeUploadAlog(final String str, final long j, final long j2, final String str2, final IALogActiveUploadObserver iALogActiveUploadObserver, final InterfaceC1286490jTQ interfaceC1286490jTQ) {
        if (this.mEnableActiveUploadAlog) {
            AsyncEventManager.getInstance().submitTask(new Runnable() { // from class: X.0jQW
                public CallbackRunnable _d_p;

                /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(1:4)(12:7|(2:13|(1:15)(4:(1:17)(1:43)|18|(2:20|(6:22|(1:24)|25|(1:27)(1:42)|28|(3:94|(6:96|145|97|(1:99)|100|126)|127)(13:38|(2:41|39)|162|44|(1:46)(2:50|(1:52)(1:53))|47|(1:49)|149|54|63|64|(3:66|(1:68)|69)(4:158|83|(2:147|85)|92)|(3:71|(3:73|(4:76|(1:170)(3:166|82|171)|167|74)|163)|93)))(10:101|156|102|155|103|104|(1:112)(4:108|(1:110)|172|111)|117|(2:151|119)|120))(1:123)|128))(2:9|(1:11)(3:12|13|(0)(0)))|6|160|129|132|(2:(1:135)|136)|137|153|138|141|142)|5|6|160|129|132|(0)|137|153|138|141|142|(1:(0))) */
                /* JADX WARN: Code restructure failed: missing block: B:130:0x0420, code lost:
                
                    r5 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:131:0x0421, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.b.apm.alo.AlogActiveUploadManager", "tryUploadAlog", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:139:0x0465, code lost:
                
                    r3 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:140:0x0466, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.b.apm.alo.AlogActiveUploadManager", "tryUploadAlog", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3);
                 */
                /* JADX WARN: Removed duplicated region for block: B:134:0x0436  */
                /* JADX WARN: Removed duplicated region for block: B:151:0x03e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0084  */
                /* JADX WARN: Removed duplicated region for block: B:16:0x0088  */
                /* JADX WARN: Removed duplicated region for block: B:71:0x0259  */
                /* JADX WARN: Type inference failed for: r2v11 */
                /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Exception, org.json.JSONObject] */
                /* JADX WARN: Type inference failed for: r2v25 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 1144
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1284690jQW.run():void");
                }
            });
        } else if (interfaceC1286490jTQ != null) {
            interfaceC1286490jTQ.LIZ(C0HNI.LIZ(false, 9, null, null), false);
        }
        if (this.mEnableActiveCaptureTraceUploadAlog) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("alog_scene: ");
            sb.append(str2);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }
}
