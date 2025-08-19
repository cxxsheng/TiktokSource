package com.bytedance.ies.bullet.service.monitor;

import X.C0WN4;
import X.C1224970hsC;
import X.C1224980hsD;
import X.C1237220iBx;
import X.C1509930pHo;
import X.C1526560pid;
import X.C1526940pjF;
import X.C1526980pjJ;
import X.C1526990pjK;
import X.C1529640pnb;
import X.C1546710qF8;
import X.C1546740qFB;
import X.C1546750qFC;
import X.C1546770qFE;
import X.C1546790qFG;
import X.C1546800qFH;
import X.C1546810qFI;
import X.C1546820qFJ;
import X.C1546830qFK;
import X.C1546860qFN;
import X.C1546950qFW;
import X.C1547000qFb;
import X.C790190UsQ;
import X.C823300WBh;
import Y.ACallableS418S0100000_31;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import bolts.Task;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.anniex.utils.UrlExtKt;
import com.bytedance.android.monitorV2.entity.UnifyErrorDomain;
import com.bytedance.android.monitorV2.exception.HybridCrashHelper;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletOptContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.LoadStage;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.monitor.BulletTracert;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.kit.web.WebLoadError;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.DefaultBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.deviceperf.CpuMemoryHelper;
import com.bytedance.ies.bullet.service.monitor.deviceperf.ScrollInfo;
import com.bytedance.ies.bullet.service.monitor.standard.ContainerStandardMonitor;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.SLContainerTiming;
import com.bytedance.salamander.anniex.SLEndToEndErrorCode;
import com.bytedance.salamander.anniex.SLEndToEndStage;
import com.bytedance.salamander.anniex.SLEndToEndStatus;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DefaultBulletMonitorCallback extends AbsBulletMonitorCallback implements ForestInfoHelper {
    public static ILynxKitService q;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<IBulletContainer> f7576m;
    public boolean n;
    public final C1546810qFI d = new C1546810qFI();
    public final C1546800qFH e = new C1546800qFH();
    public final C1546810qFI f = new C1546810qFI();
    public final C1546800qFH g = new C1546800qFH();
    public final C1546810qFI h = new C1546810qFI();
    public final C1546800qFH i = new C1546800qFH();
    public final C1546950qFW j = new C1546950qFW();
    public final C1546820qFJ k = new C1546820qFJ();
    public final DefaultBulletMonitorCallback$bulletCallback$1 l = new IBulletLifeCycleV2.Base() { // from class: com.bytedance.ies.bullet.service.monitor.DefaultBulletMonitorCallback$bulletCallback$1
        public ILynxClientDelegate a;

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final ILynxClientDelegate getLynxClient() {
            return this.a;
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
        public final void onBulletViewCreate() throws JSONException {
            HybridLogger.INSTANCE.i("Monitor-Callback", "bullet_view_create", null, this.b.LIZJ().getLogContext());
            this.b.d.LJFF("bullet_view_create");
        }

        public final void LJJIIZI() throws JSONException {
            HybridLogger.INSTANCE.i("Monitor-Callback", "bullet_view_release", null, this.b.LIZJ().getLogContext());
            this.b.d.LJFF("bullet_view_release");
            this.b.LJJIJIIJI();
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
        public final void onBulletViewRelease() throws JSONException {
            if (C0WN4.LIZ()) {
                LJJIIZI();
                return;
            }
            try {
                SecurityServiceImpl.LJIIIIZZ().LIZJ();
                C1237220iBx.LIZ.LIZIZ(null, "bullet_release", null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.DefaultBulletMonitorCallback$bulletCallback$1", "com_bytedance_ies_bullet_service_monitor_DefaultBulletMonitorCallback$bulletCallback$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onBulletViewRelease", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LJJIIZI();
        }

        public final void LJJIJIIJI() throws JSONException {
            String strLIZIZ;
            this.b.d.LJI("view_enter_foreground");
            String bid = this.b.LIZJ().getBid();
            if (bid == null) {
                bid = "default_bid";
            }
            if (Intrinsics.areEqual(bid, "webcast") && !IConditionCallKt.disableActivityInfoRecordOpt()) {
                MessageQueue messageQueueMyQueue = Looper.myQueue();
                final DefaultBulletMonitorCallback defaultBulletMonitorCallback = this.b;
                messageQueueMyQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0pjM
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
                        String strLJ = defaultBulletMonitorCallback.LJ();
                        cpuMemoryHelper.getClass();
                        CpuMemoryHelper.LIZJ(strLJ);
                        return false;
                    }
                });
            } else {
                CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
                String strLJ = this.b.LJ();
                cpuMemoryHelper.getClass();
                CpuMemoryHelper.LIZJ(strLJ);
            }
            C1224980hsD uriIdentifier = this.b.LIZJ().getUriIdentifier();
            if (uriIdentifier != null && (strLIZIZ = uriIdentifier.LIZIZ()) != null) {
                C1224970hsC.LIZ(strLIZIZ, false);
            }
        }

        public final void LJJIJ() throws JSONException {
            String strLIZIZ;
            this.b.d.LJI("view_enter_background");
            if (this.b.d.LIZ("view_enter_foreground")) {
                DefaultBulletMonitorCallback defaultBulletMonitorCallback = this.b;
                defaultBulletMonitorCallback.e.LIZLLL(Long.valueOf(defaultBulletMonitorCallback.d.LJ("view_enter_foreground", "view_enter_background")), "stay_duration");
                BulletContext mContext = this.b.LIZJ();
                C1546800qFH durationMap = this.b.e;
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                Intrinsics.checkNotNullParameter(durationMap, "durationMap");
                BulletTracert bulletTracert = BulletTracert.INSTANCE;
                String strValueOf = String.valueOf(mContext.getLoadUri());
                bulletTracert.getClass();
                if (Uri.parse(strValueOf).getBooleanQueryParameter("enable_advanced_monitor", true)) {
                    long jLIZIZ = durationMap.LIZIZ("stay_duration");
                    ReportInfo reportInfo = new ReportInfo("bdx_monitor_stay_duration", null, null, null, null, Boolean.FALSE, null, null);
                    reportInfo.setPageIdentifier(mContext.getUriIdentifier());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("stay_duration", jLIZIZ);
                    reportInfo.setMetrics(jSONObject);
                    C1546830qFK.LIZ(reportInfo, mContext.getMonitorContext());
                    IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
                    String bid = mContext.getBid();
                    if (bid == null) {
                        bid = "default_bid";
                    }
                    IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
                    if (iMonitorReportService != null) {
                        iMonitorReportService.report(reportInfo);
                    }
                }
                C1546810qFI c1546810qFI = this.b.d;
                c1546810qFI.getClass();
                c1546810qFI.LIZ.remove("view_enter_foreground");
                C1546810qFI c1546810qFI2 = this.b.d;
                c1546810qFI2.getClass();
                c1546810qFI2.LIZ.remove("view_enter_background");
            }
            C1224980hsD uriIdentifier = this.b.LIZJ().getUriIdentifier();
            if (uriIdentifier != null && (strLIZIZ = uriIdentifier.LIZIZ()) != null) {
                C1224970hsC.LIZIZ(strLIZIZ);
            }
            C1546950qFW c1546950qFW = this.b.j;
            if (c1546950qFW.LJ && c1546950qFW.LIZJ) {
                JSONObject jSONObject2 = new JSONObject();
                DefaultBulletMonitorCallback defaultBulletMonitorCallback2 = this.b;
                jSONObject2.put("stage", "error_stage");
                String strOptString = defaultBulletMonitorCallback2.LIZJ().getMonitorContext().LIZLLL.optString("sdk_type");
                if (strOptString != null) {
                    jSONObject2.put("sdk_type", strOptString);
                }
                this.b.j.LIZIZ(jSONObject2);
            }
            this.b.LJJIJIIJI();
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
            this.a = iLynxClientDelegate;
        }

        {
            this.a = new ILynxClientDelegate.Base() { // from class: X.0qF9
                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onLoadSuccess(IKitViewService iKitViewService) throws JSONException {
                    HybridLogger.INSTANCE.i("Monitor-Callback", "on_load_success", null, defaultBulletMonitorCallback.LIZJ().getLogContext());
                    defaultBulletMonitorCallback.d.LJFF("lynx_load_success");
                }

                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onScrollStart(ScrollInfo scrollInfo) throws JSONException {
                    if (scrollInfo != null) {
                        DefaultBulletMonitorCallback defaultBulletMonitorCallback = defaultBulletMonitorCallback;
                        if (defaultBulletMonitorCallback.j.LJ) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("tag_name", scrollInfo.getMScrollMonitorTag());
                            jSONObject.put("stage", "after_fmp");
                            defaultBulletMonitorCallback.j.LIZ(jSONObject);
                        }
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onScrollStop(ScrollInfo scrollInfo) throws JSONException {
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback = defaultBulletMonitorCallback;
                    if (defaultBulletMonitorCallback.j.LJ && scrollInfo != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("tag_name", scrollInfo.getMScrollMonitorTag());
                        jSONObject.put("stage", "after_fmp");
                        String strOptString = defaultBulletMonitorCallback.LIZJ().getMonitorContext().LIZLLL.optString("sdk_type");
                        if (strOptString != null) {
                            jSONObject.put("sdk_type", strOptString);
                        }
                        defaultBulletMonitorCallback.j.LIZIZ(jSONObject);
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onFirstScreen(IKitViewService iKitViewService) throws JSONException {
                    HybridLogger.INSTANCE.i("Monitor-Callback", "on_first_screen", null, defaultBulletMonitorCallback.LIZJ().getLogContext());
                    defaultBulletMonitorCallback.d.LJFF("lynx_first_screen");
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback = defaultBulletMonitorCallback;
                    defaultBulletMonitorCallback.e.LIZJ(Long.valueOf(defaultBulletMonitorCallback.d.LJ("render_template_start", "lynx_first_screen")), "lynx_render");
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback2 = defaultBulletMonitorCallback;
                    defaultBulletMonitorCallback2.e.LIZJ(Long.valueOf(defaultBulletMonitorCallback2.d.LJ("containerInitTime", "lynx_first_screen")), "first_screen");
                    defaultBulletMonitorCallback.o.addAndGet(2);
                    defaultBulletMonitorCallback.LJJIJ();
                }

                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onTimingSetup(Map<String, Object> map) throws JSONException {
                    HybridLogger.INSTANCE.i("Monitor-Callback", "on_timing_setup", null, defaultBulletMonitorCallback.LIZJ().getLogContext());
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback = defaultBulletMonitorCallback;
                    C1546740qFB.LIZIZ(map, defaultBulletMonitorCallback.f, defaultBulletMonitorCallback.g);
                    CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
                    String strLJ = defaultBulletMonitorCallback.LJ();
                    cpuMemoryHelper.getClass();
                    CpuMemoryHelper.LIZLLL(strLJ, "lynxview_firstscreen");
                    defaultBulletMonitorCallback.o.addAndGet(1);
                    defaultBulletMonitorCallback.LJJIJ();
                    C1546750qFC monitorContext = defaultBulletMonitorCallback.LIZJ().getMonitorContext();
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback2 = defaultBulletMonitorCallback;
                    monitorContext.LIZIZ(null, C1546740qFB.LJFF(defaultBulletMonitorCallback2.f, defaultBulletMonitorCallback2.g));
                }

                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onLoadFailed(IKitViewService iKitViewService, String str) throws JSONException {
                    C1546950qFW c1546950qFW = defaultBulletMonitorCallback.j;
                    if (c1546950qFW.LJ && c1546950qFW.LIZJ) {
                        JSONObject jSONObject = new JSONObject();
                        DefaultBulletMonitorCallback defaultBulletMonitorCallback = defaultBulletMonitorCallback;
                        jSONObject.put("stage", "before_fmp");
                        String strOptString = defaultBulletMonitorCallback.LIZJ().getMonitorContext().LIZLLL.optString("sdk_type");
                        if (strOptString != null) {
                            jSONObject.put("sdk_type", strOptString);
                        }
                        defaultBulletMonitorCallback.j.LIZIZ(jSONObject);
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onPageStart(IKitViewService iKitViewService, String str) throws JSONException {
                    HybridLogger.INSTANCE.i("Monitor-Callback", "on_page_start", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", str)), defaultBulletMonitorCallback.LIZJ().getLogContext());
                    defaultBulletMonitorCallback.d.LJFF("lynx_page_start");
                    CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
                    String strLJ = defaultBulletMonitorCallback.LJ();
                    cpuMemoryHelper.getClass();
                    CpuMemoryHelper.LIZLLL(strLJ, "view_page_start");
                    if (defaultBulletMonitorCallback.j.LJ) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("stage", "before_fmp");
                        defaultBulletMonitorCallback.j.LIZ(jSONObject);
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onReceivedError(IKitViewService iKitViewService, String str) throws JSONException {
                    HybridLogger.INSTANCE.e("Monitor-Callback", "on_received_error", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", str)), defaultBulletMonitorCallback.LIZJ().getLogContext());
                    C1546950qFW c1546950qFW = defaultBulletMonitorCallback.j;
                    if (c1546950qFW.LJ && c1546950qFW.LIZJ) {
                        JSONObject jSONObject = new JSONObject();
                        DefaultBulletMonitorCallback defaultBulletMonitorCallback = defaultBulletMonitorCallback;
                        jSONObject.put("stage", "before_fmp");
                        String strOptString = defaultBulletMonitorCallback.LIZJ().getMonitorContext().LIZLLL.optString("sdk_type");
                        if (strOptString != null) {
                            jSONObject.put("sdk_type", strOptString);
                        }
                        defaultBulletMonitorCallback.j.LIZIZ(jSONObject);
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) throws JSONException {
                    HybridLogger.INSTANCE.e("Monitor-Callback", "on_received_error", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", String.valueOf(lynxError))), defaultBulletMonitorCallback.LIZJ().getLogContext());
                    C1546950qFW c1546950qFW = defaultBulletMonitorCallback.j;
                    if (c1546950qFW.LJ && c1546950qFW.LIZJ) {
                        JSONObject jSONObject = new JSONObject();
                        DefaultBulletMonitorCallback defaultBulletMonitorCallback = defaultBulletMonitorCallback;
                        jSONObject.put("stage", "before_fmp");
                        String strOptString = defaultBulletMonitorCallback.LIZJ().getMonitorContext().LIZLLL.optString("sdk_type");
                        if (strOptString != null) {
                            jSONObject.put("sdk_type", strOptString);
                        }
                        defaultBulletMonitorCallback.j.LIZIZ(jSONObject);
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) throws JSONException {
                    Map map3;
                    IBulletPerfClient iBulletPerfClient;
                    HybridLogger.INSTANCE.i("Monitor-Callback", "on_timing_update", null, defaultBulletMonitorCallback.LIZJ().getLogContext());
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback = defaultBulletMonitorCallback;
                    C1546740qFB.LIZIZ(map, defaultBulletMonitorCallback.f, defaultBulletMonitorCallback.g);
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback2 = defaultBulletMonitorCallback;
                    C1546740qFB.LIZJ(map, map2, defaultBulletMonitorCallback2.f, defaultBulletMonitorCallback2.g);
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback3 = defaultBulletMonitorCallback;
                    C1546740qFB.LIZLLL(map, map2, defaultBulletMonitorCallback3.h, defaultBulletMonitorCallback3.i);
                    CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
                    String strLJ = defaultBulletMonitorCallback.LJ();
                    cpuMemoryHelper.getClass();
                    CpuMemoryHelper.LIZLLL(strLJ, "lynxview_firstscreen");
                    if (defaultBulletMonitorCallback.j.LJ) {
                        JSONObject jSONObject = new JSONObject();
                        DefaultBulletMonitorCallback defaultBulletMonitorCallback4 = defaultBulletMonitorCallback;
                        jSONObject.put("stage", "before_fmp");
                        String strOptString = defaultBulletMonitorCallback4.LIZJ().getMonitorContext().LIZLLL.optString("sdk_type");
                        if (strOptString != null) {
                            jSONObject.put("sdk_type", strOptString);
                        }
                        defaultBulletMonitorCallback.j.LIZIZ(jSONObject);
                    }
                    defaultBulletMonitorCallback.o.addAndGet(1);
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback5 = defaultBulletMonitorCallback;
                    if (defaultBulletMonitorCallback5.o.get() > 2 && (iBulletPerfClient = (IBulletPerfClient) C1509930pHo.LIZ(defaultBulletMonitorCallback5.LJ()).provideInstance(IBulletPerfClient.class)) != null) {
                        iBulletPerfClient.onUpdate(C1546740qFB.LIZ(defaultBulletMonitorCallback5.h, defaultBulletMonitorCallback5.i), C1546740qFB.LIZ(defaultBulletMonitorCallback5.d, defaultBulletMonitorCallback5.e), str);
                    }
                    C1546750qFC monitorContext = defaultBulletMonitorCallback.LIZJ().getMonitorContext();
                    DefaultBulletMonitorCallback defaultBulletMonitorCallback6 = defaultBulletMonitorCallback;
                    monitorContext.LIZIZ(null, C1546740qFB.LJFF(defaultBulletMonitorCallback6.f, defaultBulletMonitorCallback6.g));
                    if (map != null) {
                        Object obj = map.get("update_timings");
                        if ((obj instanceof Map) && (map3 = (Map) obj) != null && map3.containsKey("__lynx_timing_actual_fmp")) {
                            DefaultBulletMonitorCallback defaultBulletMonitorCallback7 = defaultBulletMonitorCallback;
                            BulletContainerContext containerContext = defaultBulletMonitorCallback7.LIZJ().getContainerContext();
                            containerContext.getClass();
                            containerContext.LJIILLIIL = "update";
                            C1546750qFC monitorContext2 = defaultBulletMonitorCallback7.LIZJ().getMonitorContext();
                            LoadStage loadStage = LoadStage.UPDATE;
                            monitorContext2.getClass();
                            Intrinsics.checkNotNullParameter(loadStage, "<set-?>");
                            monitorContext2.LJFF = loadStage;
                            C1546750qFC monitorContext3 = defaultBulletMonitorCallback7.LIZJ().getMonitorContext();
                            monitorContext3.getClass();
                            monitorContext3.LJI = "data_update";
                            Regex regex = C1546710qF8.LIZ;
                            C1546710qF8.LJFF(defaultBulletMonitorCallback7.LIZJ());
                            if (defaultBulletMonitorCallback7.n) {
                                C1546710qF8.LJ(defaultBulletMonitorCallback7.LIZJ(), "update");
                            }
                        }
                    }
                }
            };
        }

        public final void LJJIJIL(Uri uri) throws JSONException {
            String str;
            Intrinsics.checkNotNullParameter(uri, "uri");
            HybridLogger.INSTANCE.i("Monitor-Callback", "load_uri_success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", uri.toString())), this.b.LIZJ().getLogContext());
            BulletContainerContext containerContext = this.b.LIZJ().getContainerContext();
            containerContext.getClass();
            containerContext.LJIILLIIL = "success";
            CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
            String strLJ = this.b.LJ();
            cpuMemoryHelper.getClass();
            CpuMemoryHelper.LIZLLL(strLJ, "view_load_end");
            DefaultBulletMonitorCallback defaultBulletMonitorCallback = this.b;
            if (defaultBulletMonitorCallback.n) {
                Regex regex = C1546710qF8.LIZ;
                BulletContext mContext = defaultBulletMonitorCallback.LIZJ();
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                ReportInfo reportInfo = new ReportInfo("bdx_monitor_container_load_url", null, null, null, null, Boolean.FALSE, null, null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "success");
                if (mContext.getContainerContext().LIZ) {
                    str = "reload_end";
                } else {
                    str = "end";
                }
                jSONObject.put("stage", str);
                reportInfo.setCategory(jSONObject);
                C1546710qF8.LJI(reportInfo, mContext);
                IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
                String bid = mContext.getBid();
                if (bid == null) {
                    bid = "default_bid";
                }
                IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
                if (iMonitorReportService != null) {
                    iMonitorReportService.report(reportInfo);
                }
            }
            C1546750qFC monitorContext = this.b.LIZJ().getMonitorContext();
            LoadStage loadStage = LoadStage.END;
            monitorContext.getClass();
            Intrinsics.checkNotNullParameter(loadStage, "<set-?>");
            monitorContext.LJFF = loadStage;
            C1546750qFC monitorContext2 = this.b.LIZJ().getMonitorContext();
            monitorContext2.getClass();
            monitorContext2.LJI = "load_success";
            SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
            String strLJ2 = this.b.LJ();
            SLContainerTiming sLContainerTiming = SLContainerTiming.EngineViewLoadEnd;
            long jCurrentTimeMillis = System.currentTimeMillis();
            sLMonitorCompat.getClass();
            SLMonitorCompat.LIZLLL(strLJ2, sLContainerTiming, jCurrentTimeMillis);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycleV2.Base, com.bytedance.ies.bullet.core.IBulletLifeCycleV2
        public final void onEnterBackground(Uri uri, IKitViewService iKitViewService) throws JSONException {
            BulletContext bulletContext;
            if (C0WN4.LIZ()) {
                LJJIJ();
                return;
            }
            if (iKitViewService == null) {
                bulletContext = null;
            } else {
                try {
                    bulletContext = (BulletContext) iKitViewService.getContext().getDependency(BulletContext.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.DefaultBulletMonitorCallback$bulletCallback$1", "com_bytedance_ies_bullet_service_monitor_DefaultBulletMonitorCallback$bulletCallback$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onEnterBackground", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            SecurityServiceImpl.LJIIIIZZ().LIZJ();
            C1237220iBx.LIZ.LIZIZ(uri, "bullet_hide", bulletContext);
            LJJIJ();
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycleV2.Base, com.bytedance.ies.bullet.core.IBulletLifeCycleV2
        public final void onEnterForeground(Uri uri, IKitViewService iKitViewService) throws JSONException {
            BulletContext bulletContext;
            if (C0WN4.LIZ()) {
                LJJIJIIJI();
                return;
            }
            if (iKitViewService == null) {
                bulletContext = null;
            } else {
                try {
                    bulletContext = (BulletContext) iKitViewService.getContext().getDependency(BulletContext.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.DefaultBulletMonitorCallback$bulletCallback$1", "com_bytedance_ies_bullet_service_monitor_DefaultBulletMonitorCallback$bulletCallback$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onEnterForeground", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            SecurityServiceImpl.LJIIIIZZ().LIZJ();
            C1237220iBx.LIZ.LIZIZ(uri, "bullet_show", bulletContext);
            LJJIJIIJI();
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) throws JSONException {
            BulletContext bulletContext;
            if (C0WN4.LIZ()) {
                LJJIJIIJIL(uri, iBulletContainer);
                return;
            }
            if (iBulletContainer == null) {
                bulletContext = null;
            } else {
                try {
                    bulletContext = iBulletContainer.getBulletContext();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.DefaultBulletMonitorCallback$bulletCallback$1", "com_bytedance_ies_bullet_service_monitor_DefaultBulletMonitorCallback$bulletCallback$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onLoadStart", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            SecurityServiceImpl.LJIIIIZZ().LIZJ();
            C1237220iBx.LIZ.LIZIZ(uri, "will_start_loading", bulletContext);
            LJJIJIIJIL(uri, iBulletContainer);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
            BulletContext bulletContext;
            if (C0WN4.LIZ()) {
                LJJIJIL(uri);
                return;
            }
            if (iKitViewService == null) {
                bulletContext = null;
            } else {
                try {
                    bulletContext = (BulletContext) iKitViewService.getContext().getDependency(BulletContext.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.DefaultBulletMonitorCallback$bulletCallback$1", "com_bytedance_ies_bullet_service_monitor_DefaultBulletMonitorCallback$bulletCallback$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onLoadUriSuccess", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            SecurityServiceImpl.LJIIIIZZ().LIZJ();
            C1237220iBx.LIZ.LIZIZ(uri, "did_finish_load", bulletContext);
            LJJIJIL(uri);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onFallback(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            HybridLogger.INSTANCE.i("Monitor-Callback", "fall_back", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri.toString()), TuplesKt.to("message", e.getMessage())), this.b.LIZJ().getLogContext());
            BulletContainerContext containerContext = this.b.LIZJ().getContainerContext();
            C1547000qFb c1547000qFb = new C1547000qFb();
            this.b.LIZJ().getLoadUri();
            c1547000qFb.LIZ = e.getMessage();
            containerContext.LJFF = c1547000qFb;
            ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
            String strLJ = this.b.LJ();
            Boolean bool = Boolean.TRUE;
            containerStandardMonitorWrapper.collect(strLJ, "invoke_fallback", bool);
            containerStandardMonitorWrapper.collect(this.b.LJ(), "is_fallback", bool);
            String strLJ2 = this.b.LJ();
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            containerStandardMonitorWrapper.collect(strLJ2, "fallback_url", string);
            containerStandardMonitorWrapper.collect(this.b.LJ(), "fallback_error_msg", String.valueOf(e.getMessage()));
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws JSONException {
            String str;
            View viewRealView;
            KitType kitType;
            Intrinsics.checkNotNullParameter(uri, "uri");
            HybridLogger.INSTANCE.i("Monitor-Callback", "kit_view_create_end", null, this.b.LIZJ().getLogContext());
            long jCurrentTimeMillis = System.currentTimeMillis();
            DefaultBulletMonitorCallback defaultBulletMonitorCallback = this.b;
            defaultBulletMonitorCallback.d.LIZJ(Long.valueOf(jCurrentTimeMillis), "prepare_component_end");
            ContainerStandardMonitorWrapper.INSTANCE.collect(defaultBulletMonitorCallback.LJ(), "prepare_component_end", Long.valueOf(jCurrentTimeMillis));
            SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
            String strLJ = defaultBulletMonitorCallback.LJ();
            SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareEngineEnd;
            sLMonitorCompat.getClass();
            SLMonitorCompat.LIZLLL(strLJ, sLContainerTiming, jCurrentTimeMillis);
            if (iKitViewService instanceof ILynxKitViewService) {
                str = "create_lynxview";
            } else {
                str = "create_webview";
            }
            defaultBulletMonitorCallback.e.LIZJ(Long.valueOf(defaultBulletMonitorCallback.d.LJ("prepare_component_start", "prepare_component_end")), str);
            defaultBulletMonitorCallback.e.LIZJ(Long.valueOf(defaultBulletMonitorCallback.d.LJ("container_init_start", "prepare_component_end")), "load_to_kitcreate");
            ILynxKitService iLynxKitServiceLIZ = C1546860qFN.LIZ();
            if (iLynxKitServiceLIZ != null) {
                iLynxKitServiceLIZ.endSection("create_lynxview");
            }
            ILynxKitService iLynxKitServiceLIZ2 = C1546860qFN.LIZ();
            if (iLynxKitServiceLIZ2 != null) {
                iLynxKitServiceLIZ2.endSection("load_to_kitcreate");
            }
            if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
                DefaultBulletMonitorCallback defaultBulletMonitorCallback2 = this.b;
                String strLJ2 = defaultBulletMonitorCallback2.LJ();
                C1224980hsD uriIdentifier = defaultBulletMonitorCallback2.LIZJ().getUriIdentifier();
                if (uriIdentifier == null || (kitType = uriIdentifier.getKitType()) == null) {
                    kitType = KitType.UNKNOWN;
                }
                ContainerStandardMonitorWrapper.LIZIZ(strLJ2, viewRealView, kitType.getTag());
            }
            CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
            String strLJ3 = this.b.LJ();
            cpuMemoryHelper.getClass();
            CpuMemoryHelper.LIZLLL(strLJ3, "view_create_end");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            HybridLogger.INSTANCE.e("Monitor-Callback", "load_fail", MapsKt__MapsKt.mapOf(TuplesKt.to("url", uri.toString()), TuplesKt.to("message", e.getMessage())), this.b.LIZJ().getLogContext());
            CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
            String strLJ = this.b.LJ();
            cpuMemoryHelper.getClass();
            CpuMemoryHelper.LIZLLL(strLJ, "view_load_fail");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.Engine;
            SLEndToEndStage sLEndToEndStage = SLEndToEndStage.LoadFail;
            SLEndToEndErrorCode sLEndToEndErrorCode = SLEndToEndErrorCode.EngineRenderFail;
            if (Intrinsics.areEqual(this.b.LIZJ().getContainerContext().LJIILIIL.getLoaderResult(), Boolean.FALSE)) {
                errStage = AbsBulletMonitorCallback.ErrStage.Plugin;
            } else if (StringsKt__StringsJVMKt.startsWith$default(message, "container_error", false, 2, null)) {
                errStage = AbsBulletMonitorCallback.ErrStage.Container;
                sLEndToEndStage = SLEndToEndStage.LoadContainerFail;
                sLEndToEndErrorCode = SLEndToEndErrorCode.LoadContainerFail;
            } else if (!(e instanceof WebLoadError) && Intrinsics.areEqual(this.b.LIZJ().getResourceContext().LIZ, "unknown")) {
                errStage = AbsBulletMonitorCallback.ErrStage.RL;
                sLEndToEndStage = SLEndToEndStage.LoadTemplateFail;
                sLEndToEndErrorCode = SLEndToEndErrorCode.LoadTemplateFail;
            }
            DefaultBulletMonitorCallback defaultBulletMonitorCallback = this.b;
            if (defaultBulletMonitorCallback.n) {
                defaultBulletMonitorCallback.LJIIZILJ(errStage, message, defaultBulletMonitorCallback.LIZJ().getContainerContext().LJIILL);
                SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
                String strLJ2 = this.b.LJ();
                SLEndToEndStatus sLEndToEndStatus = SLEndToEndStatus.Fail;
                sLMonitorCompat.getClass();
                SLMonitorCompat.LIZIZ(strLJ2, sLEndToEndStage, sLEndToEndStatus, sLEndToEndErrorCode, message);
            }
        }

        public final void LJJIJIIJIL(Uri uri, IBulletContainer iBulletContainer) throws JSONException {
            C1224980hsD c1224980hsD;
            Uri uri2;
            String str;
            C1526980pjJ c1526980pjJ;
            Intrinsics.checkNotNullParameter(uri, "uri");
            HybridLogger.INSTANCE.i("Monitor-Callback", "load_start", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", uri.toString())), this.b.LIZJ().getLogContext());
            ServiceCenter.Companion companion = ServiceCenter.Companion;
            IServiceCenter iServiceCenterInstance = companion.instance();
            String bid = this.b.LIZJ().getBid();
            String str2 = "default_bid";
            if (bid == null) {
                bid = "default_bid";
            }
            IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
            if (iMonitorReportServiceLIZ == null) {
                MonitorReportService.Companion.getClass();
                iMonitorReportServiceLIZ = C1526940pjF.LIZ();
            }
            iMonitorReportServiceLIZ.getMonitorConfig();
            Regex regex = C1546710qF8.LIZ;
            BulletContext mContext = this.b.LIZJ();
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_container_load_url", null, null, null, null, Boolean.FALSE, null, null);
            if (mContext.getSchemaData() != null) {
                c1224980hsD = mContext.getUriIdentifier();
            } else {
                C1224980hsD uriIdentifier = mContext.getUriIdentifier();
                if (uriIdentifier == null || (uri2 = uriIdentifier.LIZ) == null) {
                    uri2 = Uri.EMPTY;
                }
                Intrinsics.checkNotNullExpressionValue(uri2, "mContext.uriIdentifier?.getRawUri()?: Uri.EMPTY");
                c1224980hsD = new C1224980hsD(uri2);
            }
            reportInfo.setPageIdentifier(c1224980hsD);
            JSONObject jSONObject = new JSONObject();
            if (mContext.getContainerContext().LIZ) {
                str = "reload_begin";
            } else {
                str = "start_load";
            }
            jSONObject.put("stage", str);
            jSONObject.put("view_type", mContext.getScene().getTag());
            reportInfo.setCategory(jSONObject);
            C1546830qFK.LIZ(reportInfo, mContext.getMonitorContext());
            IServiceCenter iServiceCenterInstance2 = companion.instance();
            String bid2 = mContext.getBid();
            if (bid2 == null) {
                bid2 = "default_bid";
            }
            IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance2.get(bid2, IMonitorReportService.class);
            if (iMonitorReportService != null) {
                iMonitorReportService.report(reportInfo);
            }
            C1546750qFC monitorContext = this.b.LIZJ().getMonitorContext();
            LoadStage loadStage = LoadStage.START_LOAD;
            monitorContext.getClass();
            Intrinsics.checkNotNullParameter(loadStage, "<set-?>");
            monitorContext.LJFF = loadStage;
            C1546750qFC monitorContext2 = this.b.LIZJ().getMonitorContext();
            monitorContext2.getClass();
            monitorContext2.LJI = "load_template_start";
            DefaultBulletMonitorCallback defaultBulletMonitorCallback = this.b;
            defaultBulletMonitorCallback.n = true;
            if (iBulletContainer != null) {
                defaultBulletMonitorCallback.f7576m = new WeakReference<>(iBulletContainer);
            }
            ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
            containerStandardMonitorWrapper.collect(this.b.LJ(), "container_name", "AnnieX");
            long jCurrentTimeMillis = System.currentTimeMillis();
            DefaultBulletMonitorCallback defaultBulletMonitorCallback2 = this.b;
            defaultBulletMonitorCallback2.d.LIZJ(Long.valueOf(jCurrentTimeMillis), "container_init_start");
            defaultBulletMonitorCallback2.d.LIZJ(Long.valueOf(jCurrentTimeMillis), "containerInitTime");
            containerStandardMonitorWrapper.collect(defaultBulletMonitorCallback2.LJ(), "container_init_start", Long.valueOf(jCurrentTimeMillis));
            if (!this.b.LIZJ().getUseCardMode()) {
                CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
                BulletContext bulletContext = this.b.LIZJ();
                cpuMemoryHelper.getClass();
                Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
                if (!bulletContext.getUseCardMode()) {
                    boolean zAreEqual = Intrinsics.areEqual(new BooleanParam(bulletContext.getSchemaModelUnion().LIZ, "enable_perf_collection", Boolean.FALSE).getValue(), Boolean.TRUE);
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initRecordConfig=");
                    sb.append(zAreEqual);
                    bulletLogger.printCoreLog("initRecordConfig", StringBuilderCache.release(sb), "CpuMemoryHelper", LogLevel.I);
                    if (zAreEqual) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("initTime", Long.valueOf(System.currentTimeMillis()));
                        linkedHashMap.put("appCpuStat", Long.valueOf(CommonMonitorUtil.getAppCPUTime()));
                        linkedHashMap.put("totalCpuStat", Long.valueOf(CommonMonitorUtil.getTotalCPUTimeByTimeInStat()));
                        bulletContext.getContainerContext().LJIIJ = new C1526980pjJ();
                        Object obj = bulletContext.getContainerContext().LJIIJ;
                        if ((obj instanceof C1526980pjJ) && (c1526980pjJ = (C1526980pjJ) obj) != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("initRecordConfig=");
                            sb2.append(zAreEqual);
                            bulletLogger.printCoreLog("initRecordConfig", StringBuilderCache.release(sb2), "CpuMemoryPerfMetric", LogLevel.I);
                            c1526980pjJ.LIZLLL = linkedHashMap;
                            c1526980pjJ.LIZJ.set(zAreEqual);
                        }
                    }
                }
                CpuMemoryHelper.LIZLLL(this.b.LJ(), "container_load");
                DefaultBulletMonitorCallback defaultBulletMonitorCallback3 = this.b;
                C1546950qFW c1546950qFW = defaultBulletMonitorCallback3.j;
                BulletContext bulletContext2 = defaultBulletMonitorCallback3.LIZJ();
                c1546950qFW.getClass();
                Intrinsics.checkNotNullParameter(bulletContext2, "bulletContext");
                if (!bulletContext2.getUseCardMode()) {
                    c1546950qFW.LJ = Intrinsics.areEqual(new BooleanParam(bulletContext2.getSchemaModelUnion().LIZ, "enable_fluency_collection", Boolean.FALSE).getValue(), Boolean.TRUE);
                    C1546770qFE c1546770qFE = c1546950qFW.LIZ;
                    c1546770qFE.getClass();
                    c1546770qFE.LIZLLL = bulletContext2.getUriIdentifier();
                    c1546770qFE.LJFF = bulletContext2.getBid();
                    c1546770qFE.LJ = bulletContext2.getScene();
                }
            }
            containerStandardMonitorWrapper.collect(this.b.LJ(), "view_type", this.b.LIZJ().getScene().getTag());
            String strLJ = this.b.LJ();
            String bid3 = this.b.LIZJ().getBid();
            if (bid3 != null) {
                str2 = bid3;
            }
            containerStandardMonitorWrapper.collect(strLJ, "biz", str2);
            containerStandardMonitorWrapper.collect(this.b.LJ(), "core_view_type", "BulletCard");
            containerStandardMonitorWrapper.collect(this.b.LJ(), "client_component", this.b.LIZJ().getClientComponent().getTag());
            C790190UsQ.LIZ().LJII(this.b.LJ(), this.b.LIZJ().getClientComponent().getTag());
            SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
            String strLJ2 = this.b.LJ();
            ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(this.b, 88);
            sLMonitorCompat.getClass();
            SLMonitorCompat.LIZ(strLJ2, aLambdaS915S0100000_31);
            SLMonitorCompat.LIZLLL(this.b.LJ(), SLContainerTiming.ContainerInitEnd, System.currentTimeMillis());
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
            HybridLogger.INSTANCE.i("Monitor-Callback", "load_model_success", null, this.b.LIZJ().getLogContext());
            C790190UsQ.LIZ().LJIIIZ(this.b.LJ(), UrlExtKt.getSubUrl(uri));
            CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
            String strLJ = this.b.LJ();
            cpuMemoryHelper.getClass();
            CpuMemoryHelper.LIZLLL(strLJ, "view_create_begin");
        }
    };
    public final AtomicInteger o = new AtomicInteger(0);
    public final C1526990pjK p = new C1526990pjK();

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJJII() {
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final IBulletLifeCycleV2.Base LIZIZ() {
        return this.l;
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIILIIL() throws JSONException {
        this.d.LJFF("jsb_register_start");
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJJIIJZLJL() throws JSONException {
        this.d.LJFF("kit_load_start");
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIIIIZZ() throws JSONException {
        this.d.LJI("view_detach");
        LJJIJIIJI();
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIIL() {
        if (LIZJ().getUseCardMode()) {
            return;
        }
        Task.callInBackground(new ACallableS418S0100000_31(this, 8));
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIILJJIL() throws JSONException {
        this.d.LJI("jsb_register_end");
        this.e.LIZJ(Long.valueOf(this.d.LJ("jsb_register_start", "jsb_register_end")), "jsb_register");
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIL() {
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String strLJ = LJ();
        SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareGlobalPropsStart;
        long jCurrentTimeMillis = System.currentTimeMillis();
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(strLJ, sLContainerTiming, jCurrentTimeMillis);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJJ() {
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String strLJ = LJ();
        SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareGlobalPropsEnd;
        long jCurrentTimeMillis = System.currentTimeMillis();
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(strLJ, sLContainerTiming, jCurrentTimeMillis);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIIJ() throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.d.LIZJ(Long.valueOf(jCurrentTimeMillis), "container_init_end");
        ContainerStandardMonitorWrapper.INSTANCE.collect(LJ(), "container_init_end", Long.valueOf(jCurrentTimeMillis));
        ContainerStandardMonitorWrapper.LIZ(LJ(), "annie_view_type", LIZJ().getScene().getTag());
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIJ() throws JSONException {
        HybridLogger.INSTANCE.i("Monitor-Callback", "read_template_start", null, LIZJ().getLogContext());
        this.d.LJFF("read_template_start");
        ILynxKitService iLynxKitServiceLIZ = C1546860qFN.LIZ();
        if (iLynxKitServiceLIZ != null) {
            iLynxKitServiceLIZ.beginSection("read_template");
        }
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIJJLI() throws JSONException {
        HybridLogger.INSTANCE.i("Monitor-Callback", "render_template_end", null, LIZJ().getLogContext());
        this.d.LJFF("render_template_end");
        this.e.LIZJ(Long.valueOf(this.d.LJ("render_template_start", "render_template_end")), "render_template_main");
    }

    public final void LJJIJ() {
        IBulletPerfClient iBulletPerfClient;
        if (this.o.get() > 2 && (iBulletPerfClient = (IBulletPerfClient) C1509930pHo.LIZ(LJ()).provideInstance(IBulletPerfClient.class)) != null) {
            iBulletPerfClient.onSetup(C1546740qFB.LIZ(this.f, this.g), C1546740qFB.LIZ(this.d, this.e));
        }
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void onWebLoadUrl() throws JSONException {
        HybridLogger.INSTANCE.i("Monitor-Callback", "web_load_url", null, LIZJ().getLogContext());
        ContainerStandardMonitor.INSTANCE.collect(LJ(), "engineview_render_start", Long.valueOf(System.currentTimeMillis()));
        this.d.LJFF("page_load");
        this.e.LIZJ(Long.valueOf(this.d.LJ("prepare_component_end", "page_load")), "kitcreate_to_loadurl");
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final Map<String, Long> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("containerInitTime", Long.valueOf(this.d.LIZIZ("containerInitTime")));
        linkedHashMap.put("open_time", Long.valueOf(this.d.LIZIZ("open_time")));
        linkedHashMap.put("container_init_start", Long.valueOf(this.d.LIZIZ("container_init_start")));
        linkedHashMap.put("container_init_end", Long.valueOf(this.d.LIZIZ("container_init_end")));
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIILL() throws JSONException {
        HybridLogger.INSTANCE.i("Monitor-Callback", "kit_view_create_start", null, LIZJ().getLogContext());
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.d.LIZJ(Long.valueOf(jCurrentTimeMillis), "prepare_component_start");
        ContainerStandardMonitorWrapper.INSTANCE.collect(LJ(), "prepare_component_start", Long.valueOf(jCurrentTimeMillis));
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String strLJ = LJ();
        SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareEngineStart;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(strLJ, sLContainerTiming, jCurrentTimeMillis);
        this.e.LIZJ(Long.valueOf(LIZJ().getContainerContext().LJIILIIL.getDuration()), "loader_task_duration");
        ILynxKitService iLynxKitServiceLIZ = C1546860qFN.LIZ();
        if (iLynxKitServiceLIZ != null) {
            iLynxKitServiceLIZ.beginSection("create_lynxview");
        }
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIJI() throws JSONException {
        HybridLogger.INSTANCE.i("Monitor-Callback", "read_template_end", null, LIZJ().getLogContext());
        this.d.LJFF("read_template_end");
        this.e.LIZJ(Long.valueOf(this.d.LJ("prepare_template_end", "read_template_end")), "read_template");
        this.e.LIZJ(Long.valueOf(this.d.LJ("prepare_template_start", "read_template_end")), "resource_load");
        ILynxKitService iLynxKitServiceLIZ = C1546860qFN.LIZ();
        if (iLynxKitServiceLIZ != null) {
            iLynxKitServiceLIZ.endSection("read_template");
        }
        ILynxKitService iLynxKitServiceLIZ2 = C1546860qFN.LIZ();
        if (iLynxKitServiceLIZ2 != null) {
            iLynxKitServiceLIZ2.endSection("resource_load");
        }
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIJJ() throws JSONException {
        HybridLogger.INSTANCE.i("Monitor-Callback", "render_template_start", null, LIZJ().getLogContext());
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContainerStandardMonitor.INSTANCE.collect(LJ(), "engineview_render_start", Long.valueOf(jCurrentTimeMillis));
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String strLJ = LJ();
        SLContainerTiming sLContainerTiming = SLContainerTiming.EngineViewLoadStart;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(strLJ, sLContainerTiming, jCurrentTimeMillis);
        this.d.LJFF("render_template_start");
        this.e.LIZJ(Long.valueOf(this.d.LJ("read_template_end", "render_template_start")), "rl_to_render");
        this.e.LIZJ(Long.valueOf(this.d.LJ("containerInitTime", "render_template_start")), "init_to_start_render");
        ILynxKitService iLynxKitServiceLIZ = C1546860qFN.LIZ();
        if (iLynxKitServiceLIZ != null) {
            iLynxKitServiceLIZ.endSection("init_to_start_render");
        }
        this.o.set(0);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJJIIZ() {
        Regex regex = C1546710qF8.LIZ;
        BulletContext mContext = LIZJ();
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_container_page_error_page_click", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setPageIdentifier(mContext.getUriIdentifier());
        C1546830qFK.LIZ(reportInfo, mContext.getMonitorContext());
        IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
        String bid = mContext.getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJJIIZI() {
        Regex regex = C1546710qF8.LIZ;
        BulletContext mContext = LIZJ();
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_container_page_error_page_show", null, null, null, null, Boolean.FALSE, null, null);
        reportInfo.setPageIdentifier(mContext.getUriIdentifier());
        C1546830qFK.LIZ(reportInfo, mContext.getMonitorContext());
        IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
        String bid = mContext.getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void onWebPageFinished() throws JSONException {
        HybridLogger.INSTANCE.i("Monitor-Callback", "on_web_page_finished", null, LIZJ().getLogContext());
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String strLJ = LJ();
        SLContainerTiming sLContainerTiming = SLContainerTiming.EngineViewLoadEnd;
        long jCurrentTimeMillis = System.currentTimeMillis();
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(strLJ, sLContainerTiming, jCurrentTimeMillis);
        this.d.LJFF("page_finish");
        this.e.LIZJ(Long.valueOf(this.d.LJ("page_start", "page_finish")), "web_render");
        this.e.LIZJ(Long.valueOf(this.d.LJ("containerInitTime", "page_finish")), "first_screen");
        this.o.addAndGet(2);
        LJJIJ();
        if (Intrinsics.areEqual(LIZJ().getResourceContext().LIZ, "unknown")) {
            SLMonitorCompat.LIZLLL(LIZJ().getSessionId(), SLContainerTiming.PrepareTemplateEnd, System.currentTimeMillis());
        }
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJJIFFI() throws JSONException {
        Object objValueOf;
        ISchemaData schemaData = LIZJ().getSchemaData();
        if (schemaData != null) {
            long parseTimeStamp = schemaData.getParseTimeStamp();
            this.d.LIZJ(Long.valueOf(parseTimeStamp), "prepare_init_data_start");
            ContainerStandardMonitorWrapper.INSTANCE.collect(LJ(), "prepare_init_data_start", Long.valueOf(parseTimeStamp));
        }
        ISchemaData schemaData2 = LIZJ().getSchemaData();
        if (schemaData2 != null) {
            long convertEndTimeStamp = schemaData2.getConvertEndTimeStamp();
            this.d.LIZJ(Long.valueOf(convertEndTimeStamp), "prepare_init_data_end");
            this.e.LIZJ(Long.valueOf(this.d.LJ("prepare_init_data_start", "prepare_init_data_end")), "schema_convert");
            ContainerStandardMonitorWrapper.INSTANCE.collect(LJ(), "prepare_init_data_end", Long.valueOf(convertEndTimeStamp));
        }
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        String strLJ = LJ();
        ISchemaData schemaData3 = LIZJ().getSchemaData();
        if (schemaData3 == null || (objValueOf = schemaData3.getOriginUrl()) == null) {
            objValueOf = String.valueOf(LIZJ().getLoadUri());
        }
        containerStandardMonitorWrapper.collect(strLJ, "schema", objValueOf);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void onPrepareTemplateBegin() throws JSONException {
        String str;
        KitType kitType = null;
        HybridLogger.INSTANCE.i("Monitor-Callback", "prepare_template_start", null, LIZJ().getLogContext());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.d.LIZ("prepare_template_start")) {
            this.d.LJFF("prepare_template_start");
            ContainerStandardMonitorWrapper.INSTANCE.collect(LJ(), "prepare_template_start", Long.valueOf(jCurrentTimeMillis));
            SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
            String strLJ = LJ();
            SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareTemplateStart;
            sLMonitorCompat.getClass();
            SLMonitorCompat.LIZLLL(strLJ, sLContainerTiming, jCurrentTimeMillis);
            String strLJ2 = LJ();
            if (C1526560pid.LJIL(LIZJ())) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            ContainerStandardMonitorWrapper.LIZ(strLJ2, "enableForest", str);
        }
        C1224980hsD uriIdentifier = LIZJ().getUriIdentifier();
        if (uriIdentifier != null) {
            kitType = uriIdentifier.getKitType();
        }
        if (kitType == KitType.LYNX) {
            this.e.LIZJ(Long.valueOf(this.d.LJ("prepare_component_end", "prepare_template_start")), "kitcreate_to_rl");
            ILynxKitService iLynxKitServiceLIZ = C1546860qFN.LIZ();
            if (iLynxKitServiceLIZ != null) {
                iLynxKitServiceLIZ.beginSection("resource_load");
            }
            ILynxKitService iLynxKitServiceLIZ2 = C1546860qFN.LIZ();
            if (iLynxKitServiceLIZ2 != null) {
                iLynxKitServiceLIZ2.beginSection("download_template");
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void onPrepareTemplateEnd() throws JSONException, InterruptedException {
        HybridLogger.INSTANCE.i("Monitor-Callback", "prepare_template_end", null, LIZJ().getLogContext());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.d.LIZ("prepare_template_end")) {
            this.d.LJFF("prepare_template_end");
            ContainerStandardMonitorWrapper.INSTANCE.collect(LJ(), "prepare_template_end", Long.valueOf(jCurrentTimeMillis));
            SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
            String strLJ = LJ();
            SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareTemplateEnd;
            sLMonitorCompat.getClass();
            SLMonitorCompat.LIZLLL(strLJ, sLContainerTiming, jCurrentTimeMillis);
            Regex regex = C1546710qF8.LIZ;
            C1546710qF8.LJ(LIZJ(), "download_template");
        }
        ContainerStandardMonitorWrapper.INSTANCE.collect(LJ(), "template_res_type", LIZJ().getResourceContext().LIZ);
        this.e.LIZJ(Long.valueOf(this.d.LJ("prepare_template_start", "prepare_template_end")), "download_template");
        ILynxKitService iLynxKitServiceLIZ = C1546860qFN.LIZ();
        if (iLynxKitServiceLIZ != null) {
            iLynxKitServiceLIZ.endSection("download_template");
        }
        C1546750qFC monitorContext = LIZJ().getMonitorContext();
        LoadStage loadStage = LoadStage.DOWNLOAD_TEMPLATE;
        monitorContext.getClass();
        Intrinsics.checkNotNullParameter(loadStage, "<set-?>");
        monitorContext.LJFF = loadStage;
        C1546750qFC monitorContext2 = LIZJ().getMonitorContext();
        monitorContext2.getClass();
        monitorContext2.LJI = "load_template_end";
        SLMonitorCompat sLMonitorCompat2 = SLMonitorCompat.LIZ;
        String strLJ2 = LJ();
        long j = LIZJ().getResourceContext().LIZJ;
        String str = LIZJ().getResourceContext().LIZ;
        sLMonitorCompat2.getClass();
        SLMonitorCompat.LJ(j, strLJ2, str);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void onWebPageStarted() throws JSONException {
        HybridLogger.INSTANCE.i("Monitor-Callback", "on_web_page_started", null, LIZJ().getLogContext());
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String strLJ = LJ();
        SLContainerTiming sLContainerTiming = SLContainerTiming.EngineViewLoadStart;
        long jCurrentTimeMillis = System.currentTimeMillis();
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(strLJ, sLContainerTiming, jCurrentTimeMillis);
        this.d.LJFF("page_start");
        this.e.LIZJ(Long.valueOf(this.d.LJ("page_load", "page_start")), "loadurl_to_pagestart");
        this.e.LIZJ(Long.valueOf(this.d.LJ("prepare_component_end", "page_start")), "kitcreate_to_pagestart");
        this.e.LIZJ(Long.valueOf(this.d.LJ("containerInitTime", "page_start")), "init_to_start_render");
        CpuMemoryHelper cpuMemoryHelper = CpuMemoryHelper.INSTANCE;
        String strLJ2 = LJ();
        cpuMemoryHelper.getClass();
        CpuMemoryHelper.LIZLLL(strLJ2, "view_page_start");
        this.o.set(0);
        this.e.LIZJ(Long.valueOf(this.k.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("about_load_url_start", "about_load_url_end"), new Pair("web_load_url_start", "web_load_url_end")}))), "sec_dur_loadurl_to_pagestart");
        this.e.LIZJ(Long.valueOf(this.k.LJ(CollectionsKt__CollectionsJVMKt.listOf(new Pair("about_load_url_end", "web_load_url_start")))), "sec_dur_load_url_interval");
        this.e.LIZJ(Long.valueOf(this.k.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("create_container_start", "create_container_end"), new Pair("on_container_created_start", "on_container_created_end"), new Pair("about_load_url_start", "about_load_url_end"), new Pair("web_load_url_start", "web_load_url_end")}))), "sec_dur_init_to_start_render");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x06bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.monitor.DefaultBulletMonitorCallback.LJJIJIIJI():void");
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(BulletContext bulletContext) {
        return C1526560pid.LIZIZ(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIIIZZ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String getResTag(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIIZ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final Scene getSceneType(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIJ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final C1529640pnb<TemplateBundle> getTemplateBundleResponse(Response response) {
        return C1526560pid.LJIIJJI(response);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIILJJIL(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIZILJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(BulletContext bulletContext) {
        return C1526560pid.LJIJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(BulletContext bulletContext) {
        return C1526560pid.LJIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJJI(IBulletContainer monitorContainer) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorContainer, "monitorContainer");
        LJJIJIIJI();
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(Uri uri) {
        return C1526560pid.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(Uri uri) {
        return C1526560pid.LJFF(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(BulletContext bulletContext) {
        return C1526560pid.LJIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(BulletContext bulletContext) {
        return C1526560pid.LJIILLIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(IServiceToken iServiceToken) {
        return C1526560pid.LJIJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(Uri uri) {
        return C1526560pid.LJIJJLI(uri);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJII(IBulletContainer monitorContainer) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorContainer, "monitorContainer");
        this.d.LJI("view_attach");
        this.f7576m = new WeakReference<>(monitorContainer);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJJIIJ(String event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        C1546820qFJ c1546820qFJ = this.k;
        c1546820qFJ.getClass();
        c1546820qFJ.LIZJ(Long.valueOf(System.nanoTime()), event);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LIZJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(BulletContext bulletContext) {
        return C1526560pid.LJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(IServiceToken iServiceToken) {
        return C1526560pid.LJIILIIL(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(Uri uri) {
        return C1526560pid.LJIILL(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJJI(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(IServiceToken iServiceToken) {
        return C1526560pid.LJII(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(IServiceToken iServiceToken) {
        return C1526560pid.LJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final long LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.d.LIZIZ(key) > 0) {
            return this.d.LIZIZ(key);
        }
        if (this.e.LIZIZ(key) > 0) {
            return this.e.LIZIZ(key);
        }
        if (this.f.LIZIZ(key) > 0) {
            return this.f.LIZIZ(key);
        }
        if (this.g.LIZIZ(key) <= 0) {
            return 0L;
        }
        return this.g.LIZIZ(key);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJI(BulletContext context) throws JSONException {
        MonitorSettingsConfig monitorSettingsConfig;
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LJI(context);
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (monitorSettingsConfig = (MonitorSettingsConfig) iBulletSettingsService.obtainSettings(MonitorSettingsConfig.class)) != null && (mapLIZIZ = monitorSettingsConfig.LIZIZ()) != null) {
            for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                ContainerStandardMonitor.INSTANCE.addContext(LJ(), entry.getKey(), entry.getValue());
            }
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJ());
        sb.append(" onBulletContextCreated");
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "Monitor-Callback");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.Long r11) throws org.json.JSONException {
        /*
            r10 = this;
            if (r11 == 0) goto L9c
            long r2 = r11.longValue()
        L6:
            X.0qFI r0 = r10.d
            java.lang.String r7 = "container_create"
            boolean r0 = r0.LIZ(r7)
            if (r0 != 0) goto L9b
            X.0qFI r1 = r10.d
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r1.LIZJ(r0, r7)
            com.bytedance.ies.bullet.core.BulletContext r0 = r10.LIZJ()
            com.bytedance.ies.bullet.service.schema.ISchemaData r0 = r0.getSchemaData()
            r1 = 0
            java.lang.String r6 = "open_time"
            if (r0 == 0) goto L34
            android.os.Bundle r0 = r0.getBundle()
            if (r0 == 0) goto L34
            long r0 = r0.getLong(r6)
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L34:
            r8 = 0
            if (r1 == 0) goto L48
            long r4 = r1.longValue()
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r0 == 0) goto L48
            long r4 = r1.longValue()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L53
        L48:
            X.0qFI r0 = r10.d
            long r4 = r0.LIZIZ(r6)
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r0 > 0) goto L53
            r4 = r2
        L53:
            com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper r9 = com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper.INSTANCE
            java.lang.String r1 = r10.LJ()
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            r9.collect(r1, r6, r0)
            com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat r8 = com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat.LIZ
            java.lang.String r1 = r10.LJ()
            com.bytedance.salamander.anniex.SLContainerTiming r0 = com.bytedance.salamander.anniex.SLContainerTiming.OpenTime
            r8.getClass()
            com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat.LIZLLL(r1, r0, r4)
            java.lang.String r1 = r10.LJ()
            com.bytedance.salamander.anniex.SLContainerTiming r0 = com.bytedance.salamander.anniex.SLContainerTiming.ContainerInitStart
            com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat.LIZLLL(r1, r0, r2)
            java.lang.String r1 = r10.LJ()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r9.collect(r1, r7, r0)
            X.0qFI r0 = r10.d
            boolean r0 = r0.LIZ(r6)
            if (r0 == 0) goto L9b
            X.0qFH r2 = r10.e
            X.0qFI r0 = r10.d
            long r0 = r0.LJ(r6, r7)
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "router_to_create"
            r2.LIZJ(r1, r0)
        L9b:
            return
        L9c:
            long r2 = java.lang.System.currentTimeMillis()
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.monitor.DefaultBulletMonitorCallback.LJIIIZ(java.lang.Long):void");
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJJIII(String key, Function0<Unit> block) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        long jCurrentTimeMillis = System.currentTimeMillis();
        block.invoke();
        this.e.LIZJ(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), key);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIILLIIL(long j, boolean z) throws JSONException {
        String strLIZIZ;
        String strLIZIZ2;
        C1224980hsD c1224980hsD;
        Uri uri;
        String strSafeGetQueryParameter;
        C1546750qFC c1546750qFCRemove;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJ());
        sb.append(" onLoadEntryBullet ");
        sb.append(j);
        sb.append(' ');
        sb.append(z);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "Monitor-Callback");
        if (z) {
            this.d.LIZJ(Long.valueOf(j), "open_time");
        } else {
            this.d.LIZJ(Long.valueOf(j), "container_init_start");
        }
        if (!this.d.LIZ("containerInitTime")) {
            ILynxKitService iLynxKitServiceLIZ = C1546860qFN.LIZ();
            if (iLynxKitServiceLIZ != null) {
                iLynxKitServiceLIZ.beginSection("init_to_start_render");
            }
            ILynxKitService iLynxKitServiceLIZ2 = C1546860qFN.LIZ();
            if (iLynxKitServiceLIZ2 != null) {
                iLynxKitServiceLIZ2.beginSection("load_to_kitcreate");
            }
            this.d.LIZJ(Long.valueOf(j), "containerInitTime");
            BulletTracert bulletTracert = BulletTracert.INSTANCE;
            BulletContext bulletContext = LIZJ();
            long jLIZIZ = this.d.LIZIZ("containerInitTime");
            bulletTracert.getClass();
            Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
            if (Uri.parse(String.valueOf(bulletContext.getLoadUri())).getBooleanQueryParameter("enable_advanced_monitor", true)) {
                Uri loadUri = bulletContext.getLoadUri();
                if (loadUri != null && (strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(loadUri, "__x_session_id")) != null && (c1546750qFCRemove = BulletTracert.LIZ.remove(strSafeGetQueryParameter)) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("use oldMonitorContext with monitorId ");
                    sb2.append(c1546750qFCRemove.LIZ);
                    bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "");
                    bulletContext.setMonitorContext(c1546750qFCRemove);
                    BulletOptContext optimizeContext = bulletContext.getOptimizeContext();
                    JSONObject category = c1546750qFCRemove.LIZLLL;
                    optimizeContext.getClass();
                    Intrinsics.checkNotNullParameter(category, "category");
                    optimizeContext.LIZ = category.optBoolean("skipBizLogic", false);
                    optimizeContext.LIZIZ = category.optBoolean("asyncAdblockInit", false);
                    optimizeContext.LIZJ = category.optBoolean("skipAnimation", false);
                    optimizeContext.LIZLLL = category.optBoolean("skipPageProvideView", false);
                }
                bulletContext.getMonitorContext().LIZIZ = bulletContext.getSessionId();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Tracert associate sessionId ");
                sb3.append(bulletContext.getSessionId());
                sb3.append(" with monitorId ");
                sb3.append(bulletContext.getMonitorContext().LIZ);
                bulletLogger.printLog(StringBuilderCache.release(sb3), LogLevel.I, "");
                if (!bulletContext.getMonitorContext().LIZJ) {
                    bulletContext.getMonitorContext().LIZ(Long.valueOf(jLIZIZ), "undefine", "bullet");
                }
            }
            Regex regex = C1546710qF8.LIZ;
            BulletContext mContext = LIZJ();
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_container_load_url", null, null, null, null, Boolean.FALSE, null, null);
            if (mContext.getSchemaData() != null) {
                c1224980hsD = mContext.getUriIdentifier();
            } else {
                C1224980hsD uriIdentifier = mContext.getUriIdentifier();
                if (uriIdentifier == null || (uri = uriIdentifier.LIZ) == null) {
                    uri = Uri.EMPTY;
                }
                Intrinsics.checkNotNullExpressionValue(uri, "mContext.uriIdentifier?.getRawUri()?: Uri.EMPTY");
                c1224980hsD = new C1224980hsD(uri);
            }
            reportInfo.setPageIdentifier(c1224980hsD);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("view_type", mContext.getScene().getTag());
            jSONObject.put("stage", "begin");
            reportInfo.setCategory(jSONObject);
            C1546830qFK.LIZ(reportInfo, mContext.getMonitorContext());
            IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
            String bid = mContext.getBid();
            if (bid == null) {
                bid = "default_bid";
            }
            IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
            if (iMonitorReportService != null) {
                iMonitorReportService.report(reportInfo);
            }
        } else if (this.d.LIZ("container_create")) {
            this.d.LIZJ(Long.valueOf(j), "containerInitTime");
            this.e.LIZJ(Long.valueOf(this.d.LJ("container_create", "container_init_start")), "create_to_load");
        }
        C1224980hsD uriIdentifier2 = LIZJ().getUriIdentifier();
        if (uriIdentifier2 != null && (strLIZIZ2 = uriIdentifier2.LIZIZ()) != null) {
            C1224970hsC.LIZ(strLIZIZ2, true);
        }
        String str = HybridCrashHelper.LIZ;
        C1224980hsD uriIdentifier3 = LIZJ().getUriIdentifier();
        String strLIZ = null;
        if (uriIdentifier3 != null) {
            strLIZIZ = uriIdentifier3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C1224980hsD uriIdentifier4 = LIZJ().getUriIdentifier();
        if (uriIdentifier4 != null) {
            strLIZ = uriIdentifier4.LIZ();
        }
        HybridCrashHelper.LIZIZ(strLIZIZ, strLIZ);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJFF(BulletContext bulletContext, Integer num, Float f) throws JSONException {
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        C1546710qF8.LIZIZ(bulletContext, num, f);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIIJJI(String eventName, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (LIZJ().getContainerContext().LJIIJ == null) {
            LIZJ().getContainerContext().LJIIJ = new C1526980pjJ();
        }
        C1526990pjK c1526990pjK = this.p;
        c1526990pjK.getClass();
        if (Intrinsics.areEqual(eventName, "bdx_monitor_cpu")) {
            JSONObject category = c1526990pjK.LIZ.getCategory();
            if (category != null) {
                C823300WBh.LIZIZ(category, jSONObject);
            }
        } else if (Intrinsics.areEqual(eventName, "bdx_monitor_memory")) {
            JSONObject category2 = c1526990pjK.LIZIZ.getCategory();
            if (category2 != null) {
                C823300WBh.LIZIZ(category2, jSONObject);
            }
        } else {
            JSONObject category3 = c1526990pjK.LIZ.getCategory();
            if (category3 != null) {
                C823300WBh.LIZIZ(category3, jSONObject);
            }
            JSONObject category4 = c1526990pjK.LIZIZ.getCategory();
            if (category4 != null) {
                C823300WBh.LIZIZ(category4, jSONObject);
            }
        }
        if (Intrinsics.areEqual(eventName, "bdx_monitor_cpu")) {
            JSONObject metrics = c1526990pjK.LIZ.getMetrics();
            if (metrics != null) {
                C823300WBh.LIZIZ(metrics, jSONObject2);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(eventName, "bdx_monitor_memory")) {
            JSONObject metrics2 = c1526990pjK.LIZIZ.getMetrics();
            if (metrics2 == null) {
                return;
            }
            C823300WBh.LIZIZ(metrics2, jSONObject2);
            return;
        }
        JSONObject metrics3 = c1526990pjK.LIZ.getMetrics();
        if (metrics3 != null) {
            C823300WBh.LIZIZ(metrics3, jSONObject2);
        }
        JSONObject metrics4 = c1526990pjK.LIZIZ.getMetrics();
        if (metrics4 == null) {
            return;
        }
        C823300WBh.LIZIZ(metrics4, jSONObject2);
    }

    @Override // com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback
    public final void LJIIZILJ(AbsBulletMonitorCallback.ErrStage errStage, String errMessage, boolean z) throws JSONException {
        View viewRealView;
        int errorDomain;
        String str;
        Intrinsics.checkNotNullParameter(errStage, "errStage");
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        BulletContainerContext containerContext = LIZJ().getContainerContext();
        containerContext.getClass();
        containerContext.LJIILLIIL = "failure";
        ContainerStandardMonitor containerStandardMonitor = ContainerStandardMonitor.INSTANCE;
        ContainerStandardMonitorWrapper.INSTANCE.collect(LJ(), "is_fallback", Boolean.valueOf(LIZJ().isFallback()));
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        IServiceCenter iServiceCenterInstance = companion.instance();
        String bid = LIZJ().getBid();
        String str2 = "default_bid";
        if (bid == null) {
            bid = "default_bid";
        }
        IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
        if (iMonitorReportServiceLIZ == null) {
            MonitorReportService.Companion.getClass();
            iMonitorReportServiceLIZ = C1526940pjF.LIZ();
        }
        MonitorConfig monitorConfig = iMonitorReportServiceLIZ.getMonitorConfig();
        IKitViewService viewService = LIZJ().getViewService();
        KitType kitType = null;
        if (viewService != null) {
            viewRealView = viewService.realView();
        } else {
            viewRealView = null;
        }
        String strLJ = LJ();
        String bizTag = monitorConfig.getBizTag();
        String str3 = "";
        if (bizTag == null) {
            bizTag = "";
        }
        String virtualAID = monitorConfig.getVirtualAID();
        if (virtualAID != null) {
            str3 = virtualAID;
        }
        containerStandardMonitor.reportError(viewRealView, strLJ, -1, errMessage, bizTag, str3);
        C1546750qFC monitorContext = LIZJ().getMonitorContext();
        int i = C1546790qFG.LIZ[errStage.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        errorDomain = UnifyErrorDomain.AnnieXUnifyErrorDomainReserved.getErrorDomain();
                        str = "load_fail";
                    } else {
                        C1224980hsD uriIdentifier = LIZJ().getUriIdentifier();
                        if (uriIdentifier != null) {
                            kitType = uriIdentifier.getKitType();
                        }
                        if (kitType == KitType.LYNX) {
                            errorDomain = UnifyErrorDomain.AnnieXUnifyErrorDomainEngineLynx.getErrorDomain();
                        } else {
                            errorDomain = UnifyErrorDomain.AnnieXUnifyErrorDomainEngineWeb.getErrorDomain();
                        }
                        str = "load_engine_fail";
                    }
                } else {
                    errorDomain = UnifyErrorDomain.AnnieXUnifyErrorDomainResourceLoader.getErrorDomain();
                    str = "load_template_fail";
                }
            } else {
                errorDomain = UnifyErrorDomain.AnnieXUnifyErrorDomainContainerPlugin.getErrorDomain();
                str = "load_plugin_fail";
            }
        } else {
            errorDomain = UnifyErrorDomain.AnnieXUnifyErrorDomainContainerInit.getErrorDomain();
            str = "load_container_fail";
        }
        monitorContext.getClass();
        monitorContext.LJI = str;
        monitorContext.LJIIIIZZ = errorDomain;
        monitorContext.LJII = errMessage;
        Regex regex = C1546710qF8.LIZ;
        BulletContext mContext = LIZJ();
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_container_load_url", null, null, null, null, Boolean.FALSE, null, null);
        JSONObject jSONObject = new JSONObject();
        String strOptString = mContext.getMonitorContext().LIZLLL.optString("tracert_id");
        if (strOptString != null) {
            jSONObject.put("tracert_id", strOptString);
        }
        String strOptString2 = mContext.getMonitorContext().LIZLLL.optString("sdk_type");
        if (strOptString2 != null) {
            jSONObject.put("sdk_type", strOptString2);
        }
        reportInfo.setCategory(jSONObject);
        C1546710qF8.LJI(reportInfo, mContext);
        C1546710qF8.LJIIIIZZ(reportInfo, errStage, errMessage, z);
        IServiceCenter iServiceCenterInstance2 = companion.instance();
        String bid2 = mContext.getBid();
        if (bid2 != null) {
            str2 = bid2;
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance2.get(str2, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report(reportInfo);
        }
    }
}
