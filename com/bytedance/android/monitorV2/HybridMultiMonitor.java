package com.bytedance.android.monitorV2;

import X.C1563820qgj;
import X.C1905120zZD;
import X.C1GWK;
import X.C1GWM;
import X.C1GWO;
import X.C1GWP;
import X.C1GWR;
import X.C1GWZ;
import X.C2337871GWo;
import Y.ARunnableS387S0100000_51;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.ValidationReport;
import com.bytedance.android.monitorV2.base.IReportInterceptor;
import com.bytedance.android.monitorV2.dataprocessor.TypedDataDispatcher;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.monitorV2.hybridSetting.HybridSettingManagerImplV2;
import com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.listener.IBusinessEventListener;
import com.bytedance.android.monitorV2.listener.IHybridEventListener;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.bytedance.android.monitorV2.standard.ContainerType;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class HybridMultiMonitor {
    public static volatile HybridMultiMonitor LJIIJ;
    public volatile Application LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public C1905120zZD LIZLLL;
    public C1GWK LJ;
    public IHybridSettingManager LJFF;
    public final C1GWP LJI = new C1GWP();
    public List<IReportInterceptor> LJII;
    public final List<IHybridEventListener> LJIIIIZZ;
    public final List<IBusinessEventListener> LJIIIZ;

    public void updateSampleConfigsFromNet() {
        IHybridSettingManager iHybridSettingManager = this.LJFF;
        if (iHybridSettingManager != null) {
            iHybridSettingManager.loopUpdate();
        }
    }

    public HybridMultiMonitor() {
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList = C1GWM.LIZ;
        this.LJIIIIZZ = C1GWM.LIZ;
        this.LJIIIZ = C1GWM.LIZIZ;
    }

    public static HybridMultiMonitor getInstance() {
        if (LJIIJ == null) {
            synchronized (HybridMultiMonitor.class) {
                if (LJIIJ == null) {
                    LJIIJ = new HybridMultiMonitor();
                }
            }
        }
        return LJIIJ;
    }

    public IHybridSettingManager getHybridSettingManager() {
        IHybridSettingManager iHybridSettingManager = this.LJFF;
        if (iHybridSettingManager != null) {
            return iHybridSettingManager;
        }
        if (C1GWO.LJFF == null) {
            synchronized (C1GWO.class) {
                if (C1GWO.LJFF == null) {
                    C1GWO.LJFF = new C1GWO();
                }
            }
        }
        return C1GWO.LJFF;
    }

    public void setConfig(HybridSettingInitConfig hybridSettingInitConfig) throws JSONException {
        LIZIZ(hybridSettingInitConfig, false);
    }

    public void registerBusinessEventListener(IBusinessEventListener iBusinessEventListener) {
        if (iBusinessEventListener == null) {
            return;
        }
        synchronized (iBusinessEventListener) {
            ((CopyOnWriteArrayList) this.LJIIIZ).add(iBusinessEventListener);
        }
    }

    public void registerHybridEventListener(IHybridEventListener iHybridEventListener) {
        if (iHybridEventListener == null) {
            return;
        }
        synchronized (iHybridEventListener) {
            ((CopyOnWriteArrayList) this.LJIIIIZZ).add(iHybridEventListener);
        }
    }

    public final void LIZJ(C1GWR c1gwr) {
        List<IHybridEventListener> list;
        if (c1gwr != null && (list = this.LJIIIIZZ) != null && ((CopyOnWriteArrayList) list).size() != 0) {
            synchronized (c1gwr) {
                ((CopyOnWriteArrayList) this.LJIIIIZZ).remove(c1gwr);
            }
        }
    }

    public void registerReportInterceptor(IReportInterceptor iReportInterceptor) {
        if (iReportInterceptor == null) {
            return;
        }
        if (this.LJII == null) {
            this.LJII = new CopyOnWriteArrayList();
        }
        this.LJII.add(iReportInterceptor);
    }

    public void customReport(CustomInfo customInfo) {
        if (!IConditionCallKt.enableHybridMultiCustomReport()) {
            return;
        }
        if (customInfo.getMonitorId() != null) {
            ContainerDataCache containerDataCache = ContainerDataCache.INSTANCE;
            if (containerDataCache.getAttachedView(customInfo.getMonitorId()) != null) {
                ContainerType attachedView = containerDataCache.getAttachedView(customInfo.getMonitorId());
                if (attachedView != null) {
                    String str = attachedView.LIZ;
                    if (str.equals("web")) {
                        WebViewMonitorHelper.getInstance().customReport(attachedView.getContainer(), customInfo);
                        return;
                    } else {
                        if (!str.equals("lynx")) {
                            return;
                        }
                        LynxViewMonitor.Companion.getINSTANCE().customReport(attachedView.getContainer(), customInfo);
                        return;
                    }
                }
                return;
            }
        }
        CustomEvent customEvent = new CustomEvent(customInfo);
        TypedDataDispatcher typedDataDispatcher = DataReporter.LIZ;
        DataReporter.LJI(customEvent, Boolean.TRUE);
    }

    public void init(Application application) {
        String strSafeOptStr;
        int iSafeOptInt;
        if (application != null && !this.LIZIZ) {
            this.LIZIZ = true;
            this.LIZ = application;
            try {
                if (this.LIZ != null && !this.LIZJ) {
                    this.LIZLLL = new C1905120zZD();
                    this.LIZ.registerActivityLifecycleCallbacks(this.LIZLLL);
                    this.LIZ.registerActivityLifecycleCallbacks(C1GWZ.a);
                    this.LIZJ = true;
                }
                AnnieX.LJII();
                MonitorLog.i("HybridMultiMonitor", "init sdkinfo: 9.2.0, " + AnnieXMonitorConstants.LIZ() + ", false");
                StringBuilder sb = new StringBuilder("init hostinfo: ");
                try {
                    strSafeOptStr = JsonUtils.safeOptStr(ApmContext.getHeader(), "version_name");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.pac3", "gvena", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionUtil.handleException(th);
                    strSafeOptStr = "";
                }
                sb.append(strSafeOptStr);
                sb.append(", ");
                try {
                    iSafeOptInt = JsonUtils.safeOptInt(ApmContext.getHeader(), "version_code");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.mon1.uti.pac3", "gvecod", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionUtil.handleException(th2);
                    iSafeOptInt = 0;
                }
                sb.append(iSafeOptInt);
                MonitorLog.i("HybridMultiMonitor", sb.toString());
                HybridMonitorExecutor hybridMonitorExecutor = HybridMonitorExecutor.INSTANCE;
                hybridMonitorExecutor.getExecutor().execute(new ARunnableS387S0100000_51(this, 4));
                registerReportInterceptor(new IReportInterceptor() { // from class: X.1GWG
                    @Override // com.bytedance.android.monitorV2.base.IReportInterceptor
                    public final void onReport(String str, String eventType, String str2, JSONObject data) {
                        boolean z;
                        if (C1GWI.LIZIZ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("fileRecord, outputFile: ");
                            sb2.append(C1GWI.LIZIZ);
                            sb2.append(", service: ");
                            sb2.append(str);
                            sb2.append(", eventType: ");
                            sb2.append(eventType);
                            MonitorLog.i("HybridMultiMonitor", StringBuilderCache.release(sb2));
                            Intrinsics.checkNotNullParameter(eventType, "eventType");
                            Intrinsics.checkNotNullParameter(data, "data");
                            if (!Intrinsics.areEqual("samplecustom", eventType) && !Intrinsics.areEqual("newcustom", eventType) && !Intrinsics.areEqual("custom", eventType)) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                try {
                                    String strOptString = JSONObjectProtectorUtils.getJSONObject(data, MiPushMessage.KEY_EXTRA).optString("url", "");
                                    File fileLIZIZ = C1901280zT1.LIZIZ(HybridMultiMonitor.getInstance().LIZ, "monitor_data_debug");
                                    if (fileLIZIZ != null && fileLIZIZ.exists()) {
                                        String queryParameter = Uri.parse(strOptString).getQueryParameter("bytest_case_id");
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("custom_with_");
                                        sb3.append(queryParameter);
                                        String absolutePath = new File(fileLIZIZ, StringBuilderCache.release(sb3)).getAbsolutePath();
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("\n     ");
                                        sb4.append(data);
                                        sb4.append("\n     \n     ");
                                        C1901280zT1.LIZJ(absolutePath, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb4)));
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.mon12", "outputFile", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    return;
                                }
                            }
                            try {
                                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(data, MiPushMessage.KEY_EXTRA), "nativeBase");
                                String string = JSONObjectProtectorUtils.getString(jSONObject, "navigation_id");
                                String strOptString2 = jSONObject.optString("url", "");
                                File fileLIZIZ2 = C1901280zT1.LIZIZ(HybridMultiMonitor.getInstance().LIZ, "monitor_data_debug");
                                if (fileLIZIZ2 != null && fileLIZIZ2.exists()) {
                                    String queryParameter2 = Uri.parse(strOptString2).getQueryParameter("bytest_case_id");
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(string);
                                    sb5.append("_with_");
                                    sb5.append(queryParameter2);
                                    String absolutePath2 = new File(fileLIZIZ2, StringBuilderCache.release(sb5)).getAbsolutePath();
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("\n     ");
                                    sb6.append(data);
                                    sb6.append("\n     \n     ");
                                    C1901280zT1.LIZJ(absolutePath2, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb6)));
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.mon1.uti.mon12", "outputFile", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        }
                    }
                });
                hybridMonitorExecutor.submit(new Runnable() { // from class: X.1GWH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Application application2 = this.a.LIZ;
                        if (application2 != null) {
                            try {
                                File fileLIZIZ = C1901280zT1.LIZIZ(application2, "monitor_data_switch");
                                File file = new File(fileLIZIZ, "is_debug");
                                if (file.isFile() && file.exists()) {
                                    C1GWI.LIZ = true;
                                    HybridMultiMonitor.getInstance();
                                    MonitorLog.setLogVerbose(true);
                                }
                                File file2 = new File(fileLIZIZ, "is_output_file");
                                if (file2.isFile() && file2.exists()) {
                                    C1GWI.LIZIZ = true;
                                    HybridMultiMonitor.getInstance();
                                }
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.a.mon1.deb.mon28", "in", "java/lang/Throwable", ProfileManager.VERSION);
                                ExceptionUtil.handleException(th3);
                            }
                        }
                    }
                });
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.mon1.hyb3", "in", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException("startup_handle", th3);
            }
        }
    }

    public final void LIZIZ(final HybridSettingInitConfig hybridSettingInitConfig, boolean z) throws JSONException {
        IHybridSettingManager c2337871GWo;
        if (C1563820qgj.LIZ) {
            if (HybridSettingManagerImplV2.LJ.get()) {
                return;
            } else {
                c2337871GWo = new HybridSettingManagerImplV2(hybridSettingInitConfig);
            }
        } else {
            c2337871GWo = new C2337871GWo(hybridSettingInitConfig);
        }
        this.LJFF = c2337871GWo;
        try {
            c2337871GWo.init(this.LIZ, z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb3", "inhyset", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
        }
        try {
            HybridMonitorExecutor.INSTANCE.submit(new Runnable() { // from class: X.1GWJ
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v6, types: [X.1GWK] */
                @Override // java.lang.Runnable
                public final void run() {
                    SharedPreferences sharedPreferences;
                    HybridSettingInitConfig hybridSettingInitConfig2 = ValidationReport.LIZ;
                    ValidationReport.LIZ = hybridSettingInitConfig;
                    if (this.b.LIZ != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(this.b.LIZ, "monitor_sdk", 4)) != null) {
                        final HybridMultiMonitor hybridMultiMonitor = this.b;
                        hybridMultiMonitor.LJ = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: X.1GWK
                            public final C1GWR LIZ = new IHybridEventListener() { // from class: X.1GWR
                                @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
                                public void onEventCreated(HybridEvent event) throws JSONException {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    ValidationReport.LIZJ(event);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(event.getEventId());
                                    sb.append(" - ");
                                    sb.append(event.getEventType());
                                    sb.append(" onEventCreate");
                                    MonitorLog.d("EventDebugTools", StringBuilderCache.release(sb));
                                }

                                @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
                                public void onEventSampled(HybridEvent event) throws JSONException {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    ValidationReport.LIZJ(event);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(event.getEventId());
                                    sb.append(" - ");
                                    sb.append(event.getEventType());
                                    sb.append(" onEventSampled");
                                    MonitorLog.d("EventDebugTools", StringBuilderCache.release(sb));
                                }

                                @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
                                public void onEventTerminated(HybridEvent event) throws JSONException {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    ValidationReport.LIZJ(event);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(event.getEventId());
                                    sb.append(" - ");
                                    sb.append(event.getEventType());
                                    sb.append(" onEventTerminated eventPhase: + ");
                                    sb.append(event.getState().getEventPhase());
                                    MonitorLog.d("EventDebugTools", StringBuilderCache.release(sb));
                                }

                                @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
                                public void onEventUpdated(HybridEvent event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(event.getEventId());
                                    sb.append(" - ");
                                    sb.append(event.getEventType());
                                    sb.append(" onEventUpdated");
                                    MonitorLog.d("EventDebugTools", StringBuilderCache.release(sb));
                                }

                                @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
                                public void onEventUploaded(HybridEvent event) throws JSONException {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    ValidationReport.LIZJ(event);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(event.getEventId());
                                    sb.append(" - ");
                                    sb.append(event.getEventType());
                                    sb.append(" onEventUploaded");
                                    MonitorLog.d("EventDebugTools", StringBuilderCache.release(sb));
                                }
                            };

                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                                if (sharedPreferences2.getBoolean("monitor_validation_switch", false)) {
                                    hybridMultiMonitor.LIZJ(this.LIZ);
                                    hybridMultiMonitor.registerHybridEventListener(this.LIZ);
                                    hybridMultiMonitor.getClass();
                                    ApmContext.setDebugMode(true);
                                } else {
                                    hybridMultiMonitor.LIZJ(this.LIZ);
                                    hybridMultiMonitor.getClass();
                                    ApmContext.setDebugMode(false);
                                }
                                boolean z2 = C1GX6.LIZ;
                                C1GX6.LIZ = sharedPreferences2.getBoolean("monitor_immediate_switch", false);
                                C1GWI.LIZJ = sharedPreferences2.getBoolean("monitor_hdt_ignore_sample", false);
                                C1GWI.LIZLLL = sharedPreferences2.getBoolean("monitor_skip_inject_check", false);
                            }
                        };
                        sharedPreferences.registerOnSharedPreferenceChangeListener(this.b.LJ);
                        C1GWI.LIZJ = sharedPreferences.getBoolean("monitor_hdt_ignore_sample", false);
                    }
                }
            });
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.mon1.hyb3", "inecon63", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th2);
        }
        Application application = this.LIZ;
        if (application != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("device_id", hybridSettingInitConfig.LJFF);
                jSONObject.put("host_aid", hybridSettingInitConfig.getAid());
                jSONObject.put("sdk_version", "9.2.0");
                jSONObject.put("channel", hybridSettingInitConfig.getChannel());
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, hybridSettingInitConfig.getVersionCode());
                jSONObject.put("update_version_code", hybridSettingInitConfig.LJIIIIZZ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.hyb3", "inint1mo", "org/json/JSONException", ProfileManager.VERSION);
                ExceptionUtil.handleException("startup_handle", e);
            }
            if (hybridSettingInitConfig.LIZ() != null) {
                SDKMonitorUtils.setConfigUrl("8560", hybridSettingInitConfig.LIZ());
            }
            if (hybridSettingInitConfig.LIZIZ() != null) {
                SDKMonitorUtils.setDefaultReportUrl("8560", hybridSettingInitConfig.LIZIZ());
            }
            SDKMonitorUtils.initMonitor(application.getApplicationContext(), "8560", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.13KW
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final Map<String, String> getCommonParams() {
                    return null;
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final String getSessionId() {
                    return null;
                }
            });
        }
    }

    public final void LIZ(String str, String str2, String str3, JSONObject jSONObject) {
        List<IReportInterceptor> list = this.LJII;
        if (list != null && ((CopyOnWriteArrayList) list).size() > 0) {
            Iterator it = ((CopyOnWriteArrayList) this.LJII).iterator();
            while (it.hasNext()) {
                IReportInterceptor iReportInterceptor = (IReportInterceptor) it.next();
                if (iReportInterceptor != null) {
                    try {
                        iReportInterceptor.onReport(str, str2, str3, jSONObject);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb3", "norint5", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException(th);
                    }
                }
            }
        }
    }

    public void customReport(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
        JSONObject jSONObject5 = new JSONObject();
        CustomInfo.Builder builder = new CustomInfo.Builder(str3);
        builder.setUrl(str);
        builder.setBid(str2);
        builder.setCategory(jSONObject);
        builder.setMetric(jSONObject2);
        builder.setExtra(jSONObject3);
        builder.setBidInfo(jSONObject5);
        builder.setCommon(jSONObject4);
        builder.setSample(i);
        customReport(builder.build());
    }
}
