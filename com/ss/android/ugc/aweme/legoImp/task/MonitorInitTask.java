package com.ss.android.ugc.aweme.legoImp.task;

import X.C1263520isN;
import X.C1268170izs;
import X.C1269640j2F;
import X.C1271630j5S;
import X.C1271640j5T;
import X.C1284880jQp;
import X.C1289520jYJ;
import X.C467910IGk;
import X.InterfaceC1286470jTO;
import X.InterfaceC1286480jTP;
import Y.AObjectS120S0000000_27;
import Y.ARunnableS155S0000000_27;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.config.ApmStartConfig;
import com.bytedance.apm.core.IDynamicParams;
import com.bytedance.apm.core.IQueryParams;
import com.bytedance.apm.impl.DefaultTTNetImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IRequestTagHeaderProvider;
import com.monitor.cloudmessage.CloudMessageWidget;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.ApmDiskCollectionExperiment;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.fps.FpsTracerUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.config.FlavorConfig;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.RheaTraceUploadTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MonitorInitTask implements LegoTask {
    public static final String[] a = {"https://mon.snssdk.com/monitor/appmonitor/v2/settings", "https://monsetting.toutiao.com/monitor/appmonitor/v2/settings"};
    public static final List b = Arrays.asList("MonitorCpu", "AppStartStats", "block_looper_info", "TemperatureCollector", "PageLoadTrace");

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return (WorkType) AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(12));
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) throws JSONException {
        int appId;
        CrashlyticsWrapper.log("MonitorInitTask");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        SDKMonitorUtils.setHostAid(String.valueOf(appContextManager.getAppId()));
        SDKMonitorUtils.setHttpService(new DefaultTTNetImpl());
        final ApmStartConfig.Builder builder = ApmStartConfig.builder();
        JSONObject headerCopy = AppLog.getHeaderCopy();
        if (headerCopy != null) {
            try {
                headerCopy.put("is_new_user", String.valueOf(Feed0VVManagerUtils.isFirstInstallAndFirstLaunch()));
                Npth.addTag("is_new_user", String.valueOf(Feed0VVManagerUtils.isFirstInstallAndFirstLaunch()));
                if (((ArrayList) C1269640j2F.LIZ).contains(appContextManager.getChannel())) {
                    headerCopy.put("release_build", C467910IGk.LIZ());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mon13", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            builder.LIZIZ(headerCopy);
        }
        builder.widget(new CloudMessageWidget());
        builder.LJIIJ = Arrays.asList(a);
        builder.LJIIZILJ = Math.min(10L, 30L);
        if (C1268170izs.LIZ()) {
            C1269640j2F.LIZ();
            appId = 3908;
        } else {
            appId = AppContextManager.INSTANCE.getAppId();
        }
        builder.aid(appId);
        builder.deviceId(AppLog.getServerDeviceId());
        AppContextManager appContextManager2 = AppContextManager.INSTANCE;
        builder.appVersion(appContextManager2.getBussinessVersionName());
        builder.LIZ("update_version_code", String.valueOf(appContextManager2.getUpdateVersionCode()));
        builder.LJIJ = new InterfaceC1286480jTP() { // from class: X.0I4E
            @Override // X.InterfaceC1286480jTP
            public final void onStartComplete() {
            }

            @Override // X.InterfaceC1286480jTP
            public final void onReady() {
                Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
                taskTransaction.addTask((LegoTask) new RheaTraceUploadTask());
                taskTransaction.commit();
            }
        };
        builder.channel(appContextManager2.getChannel());
        builder.LJIIIZ = true;
        builder.LJJ = new IRequestTagHeaderProvider() { // from class: com.ss.android.ugc.aweme.legoImp.task.MonitorInitTask.1
            @Override // com.bytedance.services.apm.api.IRequestTagHeaderProvider
            public final Map<String, String> getRequestTagHeader() {
                HashMap map = new HashMap();
                Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.legoImp.task.MonitorInitTask.1.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
                if (pairBuildBDNetworkTag != null && !TextUtils.isEmpty((CharSequence) pairBuildBDNetworkTag.first)) {
                    map.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
                }
                return map;
            }
        };
        if (((Boolean) ApmDiskCollectionExperiment.LIZ.getValue()).booleanValue()) {
            builder.LJI = true;
        }
        if (C1263520isN.LIZ()) {
            builder.LIZIZ = true;
            builder.LIZLLL = true;
        }
        if (C1289520jYJ.LIZ.LIZ().LIZLLL()) {
            builder.LJIJI = new InterfaceC1286470jTO(context) { // from class: X.0jR4
                @Override // X.InterfaceC1286470jTO
                public final void LIZ(String str, String str2, final JSONObject jSONObject) {
                    if (jSONObject != null && "performance_monitor".equals(str) && "page_load_trace".equals(str2)) {
                        Lazy lazy = FpsTracerUtil.LIZ;
                        if (C1285970jSa.LIZIZ("fps", "prf_page_start_time")) {
                            C0H2B.LJI().post(new Runnable() { // from class: X.0hu1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String strOptString;
                                    int length;
                                    int iLastIndexOf$default;
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("trace");
                                    if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("page_name")) != null && (length = strOptString.length()) > 0 && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strOptString, ".", 0, false, 6, (Object) null)) > 0 && iLastIndexOf$default < length - 2) {
                                        String strSubstring = strOptString.substring(iLastIndexOf$default + 1, length);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        C1289540jYL c1289540jYL = new C1289540jYL();
                                        long jOptLong = jSONObjectOptJSONObject.optLong("start");
                                        long jOptLong2 = jSONObjectOptJSONObject.optLong("end");
                                        if (jOptLong <= jOptLong2) {
                                            long jOptLong3 = 0;
                                            if (jOptLong2 > 0) {
                                                c1289540jYL.LIZIZ("page_name", strSubstring);
                                                c1289540jYL.LIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("launch_mode")), "launch_mode");
                                                c1289540jYL.LIZ(Long.valueOf(jOptLong2 - jOptLong), "total_time");
                                                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("spans");
                                                if (jSONArrayOptJSONArray != null) {
                                                    int length2 = jSONArrayOptJSONArray.length();
                                                    long jOptLong4 = 0;
                                                    long jOptLong5 = 0;
                                                    long jOptLong6 = 0;
                                                    for (int i = 0; i < length2; i++) {
                                                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                                                        if (jSONObjectOptJSONObject2 != null) {
                                                            Object objOpt = jSONObjectOptJSONObject2.opt("name");
                                                            if (Intrinsics.areEqual(objOpt, "onCreate")) {
                                                                jOptLong4 = jSONObjectOptJSONObject2.optLong("start");
                                                                jOptLong3 = jSONObjectOptJSONObject2.optLong("end");
                                                            } else if (Intrinsics.areEqual(objOpt, "onResume")) {
                                                                jOptLong5 = jSONObjectOptJSONObject2.optLong("start");
                                                                jOptLong6 = jSONObjectOptJSONObject2.optLong("end");
                                                            }
                                                        }
                                                    }
                                                    if (1 <= jOptLong4 && jOptLong4 <= jOptLong3) {
                                                        c1289540jYL.LIZ(Long.valueOf(jOptLong3 - jOptLong4), "on_create_time");
                                                    }
                                                    if (1 <= jOptLong5 && jOptLong5 <= jOptLong6) {
                                                        c1289540jYL.LIZ(Long.valueOf(jOptLong6 - jOptLong5), "on_resume_time");
                                                    }
                                                }
                                                TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_page_start_time", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.fps.PageTracerUtil", "com.ss.android.ugc.aweme.fps.PageTracerUtil$reportPageLoadTrace$1", "run", "()V", "0");
                                            }
                                        }
                                    }
                                }
                            });
                        }
                    }
                }
            };
        }
        if (ApmContext.getAlogFilesDir() == null && ALog.sConfig != null && ALog.sConfig.getLogDirPath() != null) {
            builder.LJJI = ALog.sConfig.getLogDirPath();
        }
        builder.LJIL = new C1284880jQp();
        builder.LJIJJ = new IQueryParams() { // from class: X.0fHK
            @Override // com.bytedance.apm.core.IQueryParams
            public final Map getQueryParams() {
                String str;
                HashMap map = new HashMap();
                if (ComplianceServiceProvider.businessService().isGuestMode()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_guest_mode", str);
                return map;
            }
        };
        C1271640j5T c1271640j5T = C1271630j5S.LIZ;
        builder.LJIILL = new DefaultTTNetImpl();
        builder.dynamicParams(new IDynamicParams() { // from class: X.0izt
            @Override // com.bytedance.apm.core.IDynamicParams
            public final String getSessionId() {
                AbstractC1633080sUR<C790930Utc> abstractC1633080sUR = C21684219mv.LIZ;
                return C21684219mv.LIZIZ;
            }

            @Override // com.bytedance.apm.core.IDynamicParams
            public final long getUid() {
                String curUserId = AccountService.LIZLLL().userService().getCurUserId();
                if (TextUtils.isEmpty(curUserId)) {
                    return 0L;
                }
                return Long.valueOf(curUserId).longValue();
            }

            @Override // com.bytedance.apm.core.IDynamicParams
            public final Map<String, String> getCommonParams() {
                final HashMap map = new HashMap();
                NetUtil.putCommonParams(map, true);
                if (((ArrayList) C1269640j2F.LIZ).contains(AppContextManager.INSTANCE.getChannel())) {
                    C1269640j2F.LIZ();
                    map.put("aid", String.valueOf(3908));
                }
                try {
                    FlavorConfig.INSTANCE.ensureFlavorSet();
                    AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.02ft
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            final Map map2 = map;
                            CallScope callScope = (CallScope) obj;
                            callScope.on(1, new Runnable() { // from class: X.02fs
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Map map3 = map2;
                                    float f = Keva.getRepo("ab_repo_cold_boot").getFloat("performance_device_overall_score", -1.0f);
                                    if (f > 0.0f) {
                                        map3.put("overall_score", String.valueOf(f));
                                    }
                                }
                            });
                            return callScope.onDefault(new ARunnableS155S0000000_27(10));
                        }
                    });
                    return map;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.awe17", "adevsco", "java/lang/Exception", ProfileManager.VERSION);
                    return map;
                }
            }
        });
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "apm_socket_hook_online", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.apm8", "g", "java/lang/Throwable", ProfileManager.VERSION);
        }
        TerminalMonitor.init(context, builder, intValue);
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.0jQl
            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDidLoadLocally(boolean z) {
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onRemoteConfigUpdate(boolean z, boolean z2) {
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDeviceRegistrationInfoChanged(String str, String str2) {
                if (AppLog.getHeaderCopy() != null) {
                    Context context2 = context;
                    ApmStartConfig.Builder builder2 = builder;
                    int intValue2 = 0;
                    try {
                        intValue2 = ABManager.getInstance().getIntValue(true, "apm_socket_hook_online", 31744, 0);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ex.apm8", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    TerminalMonitor.init(context2, builder2, intValue2);
                }
            }
        });
        NetworkUtils.setMonitorProcessHook(C1271630j5S.LIZ);
    }
}
