package com.ss.android.ugc.aweme.requestcombine;

import X.AbstractC1294860jgv;
import X.AnonymousClass0133;
import X.C01BH;
import X.C1006140cBF;
import X.C1290710jaE;
import X.C1292500jd7;
import X.C1294840jgt;
import X.C1294870jgw;
import X.C1294930jh2;
import X.C1318810kJY;
import X.C152200bN;
import X.C205200jv;
import X.C2401111IsM;
import X.C442330HGa;
import X.C461700Hwr;
import X.InterfaceC1294900jgz;
import Y.ACallableS1S1001000_19;
import Y.ACallableS8S0001000_4;
import Y.AFunctionS452S0100000_19;
import android.content.Context;
import android.os.SystemClock;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.IFreeFlowMemberService;
import com.ss.android.ugc.aweme.ab.GcSuppressAB;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.degrade.experiment.SettingRequestDegradeAB;
import com.ss.android.ugc.aweme.degrade.experiment.SettingRequestDegradeConfig;
import com.ss.android.ugc.aweme.experiment.BigObjectMemoryOptV1AB;
import com.ss.android.ugc.aweme.experiment.JankMethodOptAB;
import com.ss.android.ugc.aweme.experiment.NoticePreferenceSwitch;
import com.ss.android.ugc.aweme.experiment.QPerformanceOptAB;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.net.BaseResponseObjectTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.CollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.MusicTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.UserTypeAdapterFactory;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt;
import com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse;
import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner;
import com.ss.android.ugc.aweme.requestcombine.ab.FetchComplianceSettingErrorAB;
import com.ss.android.ugc.aweme.requestcombine.ab.MomentEnableTfeShowMaskSetting;
import com.ss.android.ugc.aweme.requestcombine.api.SettingCombineApi;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SameCityCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.UnifiedSettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.request.CombineComplianceRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombineLiveSettingRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombineNearbyFenceRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombineYellowPointRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedActivitySettingRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedNoticeCountRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedPortraitRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedRateSettingsRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedSameCityRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedShareSettingsRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedSocialCountRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedSocialFamiliarSettingsRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedSocialSettingCenterRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedUnifiedSettingRequest;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedUserSettingsRequest;
import com.ss.android.ugc.aweme.requesttask.p0.FetchCombineSettingRequest;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.typeadapter.BackgroundVideoDeserializer;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS14S0400100_27;
import kotlin.jvm.internal.ALambdaS155S1200000_27;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS250S0300000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ColdLaunchRequestCombiner implements IColdLaunchRequestCombiner {
    public static final ColdLaunchRequestCombiner LIZ = new ColdLaunchRequestCombiner();
    public static final List<InterfaceC1294900jgz> LIZIZ = new CopyOnWriteArrayList();
    public static final LinkedHashMap<String, AbstractC1294860jgv> LIZJ = new LinkedHashMap<>();
    public static Context LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class HandleState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HandleState[] $VALUES;
        public static final HandleState END;
        public static final HandleState ERROR;
        public static final HandleState START;

        public static EnumEntries<HandleState> getEntries() {
            return $ENTRIES;
        }

        public static HandleState[] values() {
            return (HandleState[]) $VALUES.clone();
        }

        static {
            HandleState handleState = new HandleState("START", 0);
            START = handleState;
            HandleState handleState2 = new HandleState("ERROR", 1);
            ERROR = handleState2;
            HandleState handleState3 = new HandleState("END", 2);
            END = handleState3;
            HandleState[] handleStateArr = {handleState, handleState2, handleState3};
            $VALUES = handleStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(handleStateArr);
        }

        public static HandleState valueOf(String str) {
            return (HandleState) Enum.valueOf(HandleState.class, str);
        }

        public HandleState(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.requestcombine.IColdLaunchRequestCombiner
    public final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "combine_settings_req", 31744, true)) {
            return true;
        }
        return false;
    }

    static {
        LIZJ(new CombinedUnifiedSettingRequest());
        LIZJ(new CombinedSocialSettingCenterRequest());
        LIZJ(new CombinedNoticeCountRequest());
        LIZJ(new CombinedSocialCountRequest());
        LIZJ(new CombinedRateSettingsRequest());
        LIZJ(new CombinedSameCityRequest());
        LIZJ(new CombineNearbyFenceRequest());
        LIZJ(new CombinedShareSettingsRequest());
        LIZJ(new CombinedUserSettingsRequest());
        LIZJ(new CombineLiveSettingRequest());
        LIZJ(new CombineComplianceRequest());
        LIZJ(new CombineYellowPointRequest());
        ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
        if (iCoinStrategyParamsServiceLIZ == null || !iCoinStrategyParamsServiceLIZ.openSeparateActivityExp()) {
            LIZJ(new CombinedActivitySettingRequest());
        }
        if (AnonymousClass0133.LIZ.booleanValue() || C205200jv.LIZ.booleanValue() || C01BH.LIZ()) {
            LIZJ(new CombinedPortraitRequest());
        }
        if (!((Boolean) MomentEnableTfeShowMaskSetting.LIZ.getValue()).booleanValue()) {
            LIZJ(new CombinedSocialFamiliarSettingsRequest());
        }
    }

    public static void LIZJ(AbstractC1294860jgv abstractC1294860jgv) {
        String strLIZIZ = abstractC1294860jgv.LIZIZ();
        if (strLIZIZ != null) {
            LIZJ.put(strLIZIZ, abstractC1294860jgv);
        }
    }

    @Override // com.ss.android.ugc.aweme.requestcombine.IColdLaunchRequestCombiner
    public final void LIZIZ(InterfaceC1294900jgz interfaceC1294900jgz) {
        if (interfaceC1294900jgz != null) {
            ((CopyOnWriteArrayList) LIZIZ).add(interfaceC1294900jgz);
        }
    }

    @Override // com.ss.android.ugc.aweme.requestcombine.IColdLaunchRequestCombiner
    public final BaseCombineMode getResponse(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        AbstractC1294860jgv abstractC1294860jgv = LIZJ.get(url);
        if (abstractC1294860jgv != null) {
            return abstractC1294860jgv.LIZLLL();
        }
        return null;
    }

    public static String LJII(List list) {
        Object obj;
        String value;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                obj = null;
                String name = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Header header = (Header) next;
                if (header != null) {
                    name = header.getName();
                }
                if (StringsKt__StringsJVMKt.equals("x-tt-logid", name, true)) {
                    obj = next;
                    break;
                }
            }
            Header header2 = (Header) obj;
            if (header2 != null && (value = header2.getValue()) != null) {
                return value;
            }
        }
        return "";
    }

    public static SettingCombineModel LJIIIIZZ(SsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        GsonBuilder gsonBuilderCreateAdapterGsonBuilder = JsonParseUtils.createAdapterGsonBuilder();
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new CollectionTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new MusicTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new UserTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapter(BackgroundVideo.class, new BackgroundVideoDeserializer());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new BaseResponseObjectTypeAdapterFactory());
        Gson gsonCreate = gsonBuilderCreateAdapterGsonBuilder.create();
        try {
            if (C1290710jaE.LIZ) {
                C1290710jaE.LIZIZ.incrementAndGet();
                C1290710jaE.LIZJ.set(Boolean.TRUE);
            }
            SettingCombineModel settingCombineModel = (SettingCombineModel) gsonCreate.fromJson((String) response.body(), SettingCombineModel.class);
            settingCombineModel.checkValid();
            SettingCombineModel settingCombineModel2 = settingCombineModel;
            C1290710jaE.LIZ();
            settingCombineModel2.setLogId(LJII(response.headers()));
            Intrinsics.checkNotNull(settingCombineModel2);
            return settingCombineModel2;
        } catch (Throwable th) {
            C1290710jaE.LIZ();
            throw th;
        }
    }

    public static void LJFF(String str, Integer num) {
        try {
            if (NetworkStateManager.getInstance().LIZ()) {
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("errorCode", num);
                eventJsonBuilderNewBuilder.addValuePair("url", str);
                TerminalMonitor.monitorStatusRate("combine_settings_monitor_service", 2, eventJsonBuilderNewBuilder.build());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.req3.col20", "isnetava", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(long j, final C1294870jgw c1294870jgw) {
        SettingCombineModel settingCombineModel;
        final Runnable runnable;
        SettingCombineDataModel data;
        SameCityCombineModel sameCityModel;
        PoiSameCityActiveResponse sameCityModel2;
        if (C461700Hwr.LIZJ()) {
            settingCombineModel = c1294870jgw.LIZIZ;
        } else {
            settingCombineModel = c1294870jgw.LIZ;
        }
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null && (sameCityModel = data.getSameCityModel()) != null && sameCityModel.getHttpCode() == 200 && (sameCityModel2 = sameCityModel.getSameCityModel()) != null) {
            NearbyCities.CityBean cityBeanLJJLIIIJLLLLLLLZ = sameCityModel2.LJJLIIIJLLLLLLLZ();
            if (cityBeanLJJLIIIJLLLLLLLZ != null) {
                C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                NearbyPageType nearbyPageType = NearbyPageType.PAGE_GROUP_BUY;
                if (!c2401111IsM.LJJIIJ(nearbyPageType)) {
                    CrashlyticsWrapper.log("NearbyTabTitle", "PAGE_GROUP_BUY saveCityResult");
                    C1006140cBF.LJIJJ(cityBeanLJJLIIIJLLLLLLLZ, nearbyPageType);
                }
            }
            NearbyCities.CityBean cityBeanLJJLIIJ = sameCityModel2.LJJLIIJ();
            if (cityBeanLJJLIIJ != null) {
                C2401111IsM c2401111IsM2 = C2401111IsM.LIZIZ;
                NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
                if (!c2401111IsM2.LJJIIJ(nearbyPageType2)) {
                    CrashlyticsWrapper.log("NearbyTabTitle", "TAB_GROUP_BUY saveCityResult");
                    C1006140cBF.LJIJJ(cityBeanLJJLIIJ, nearbyPageType2);
                }
            }
            NearbyCities.CityBean cityBeanLJJLIIIJLJLI = sameCityModel2.LJJLIIIJLJLI();
            if (cityBeanLJJLIIIJLJLI != null) {
                if (C2401111IsM.LIZIZ.LJJIIJ(NearbyPageType.TAB_NEARBY)) {
                    CrashlyticsWrapper.log("NearbyTabTitle", "saveCityResult return for create");
                } else {
                    CrashlyticsWrapper.log("NearbyTabTitle", "saveCityResult");
                    C1006140cBF.LJIJI(cityBeanLJJLIIIJLJLI);
                }
            }
        }
        Iterator it = ((CopyOnWriteArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            final InterfaceC1294900jgz interfaceC1294900jgz = (InterfaceC1294900jgz) it.next();
            if (((Boolean) JankMethodOptAB.LJ.getValue()).booleanValue()) {
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0jgy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1294900jgz.onSettingCombileFetchSuccess();
                    }
                });
            } else {
                interfaceC1294900jgz.onSettingCombileFetchSuccess();
            }
        }
        C1294930jh2.LIZ.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Task.call(new Callable() { // from class: X.0L1Z
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cost_duration", jCurrentTimeMillis);
                    TerminalMonitor.monitorStatusRate("settings_response_cost_duration", 1, EventJsonBuilder.fromJSONObject(jSONObject).build());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.req3.RequestCombineFlavorUtils$mobCostDuration$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
        if (C461700Hwr.LIZJ()) {
            runnable = new Runnable() { // from class: X.0jgx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FreeFlowMemberServiceImpl.LJIJI().LJIILIIL(c1294870jgw.LIZJ, true);
                }
            };
        } else {
            final SettingCombineModel settingCombineModel2 = c1294870jgw.LIZ;
            runnable = new Runnable() { // from class: X.0jgs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JsonElement setting;
                    SettingCombineDataModel data2;
                    UnifiedSettingCombineModel unifiedSettingCombineModel;
                    IFreeFlowMemberService iFreeFlowMemberServiceLJIJI = FreeFlowMemberServiceImpl.LJIJI();
                    SettingCombineModel settingCombineModel3 = settingCombineModel2;
                    if (settingCombineModel3 != null && (data2 = settingCombineModel3.getData()) != null && (unifiedSettingCombineModel = data2.getUnifiedSettingCombineModel()) != null) {
                        setting = unifiedSettingCombineModel.getSetting();
                    } else {
                        setting = null;
                    }
                    iFreeFlowMemberServiceLJIJI.LJIILIIL(setting, false);
                }
            };
        }
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask(new LegoTask() { // from class: com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner$afterHandleCombineSuccess$2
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
                return WorkType.BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                runnable.run();
            }
        });
        taskTransaction.commit();
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [T, kotlin.Unit] */
    public static void LJI(Context context, FetchCombineSettingRequest.AnonymousClass1 provider) {
        Integer numValueOf;
        String launchMode;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(provider, "provider");
        StringBuilder sb = new StringBuilder();
        LIZLLL = context;
        int i = 0;
        for (Object obj : LIZJ.keySet()) {
            int i2 = i + 1;
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String str = (String) obj;
            if (i != 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(str);
            i = i2;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(context, "setting_repo_sp", 0);
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp != null) {
            numValueOf = Integer.valueOf(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.getInt("key_has_local_cache", 0));
        } else {
            numValueOf = null;
        }
        HashMap map = new HashMap();
        map.put("api_list", sb.toString());
        map.put("has_local_cache", String.valueOf(numValueOf));
        map.put("settings_time", String.valueOf(ConfigSyncRequestManager.INSTANCE.getLastSyncConfigFinishTime()));
        map.put("card_partition_ex_tag", "0");
        map.put("resource_type", CombinedActivitySettingRequest.LIZIZ);
        ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
        if (iCoinStrategyParamsServiceLIZ != null && (launchMode = iCoinStrategyParamsServiceLIZ.getLaunchMode()) != null) {
            map.put("launch_method", launchMode);
        }
        map.put("elder_mode", String.valueOf(C1318810kJY.LIZIZ.isElderModeEnable() ? 1 : 0));
        try {
            String strLIZJ = C442330HGa.LIZJ();
            if (!StringUtils.isEmpty(strLIZJ)) {
                map.put("rom_version", strLIZJ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.req3.col20", "re", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Collection<AbstractC1294860jgv> collectionValues = LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            Map<String, String> mapLIZJ = ((AbstractC1294860jgv) it.next()).LIZJ(context);
            if (mapLIZJ != null) {
                map.putAll(mapLIZJ);
            }
        }
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (!C152200bN.LIZ) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = PlayerLaunchOpt.LIZ;
            SettingCombineApi.LIZ.getClass();
            SettingCombineApi settingCombineApiLIZ = C1292500jd7.LIZ();
            Intrinsics.checkNotNull(str2);
            Observable map2 = settingCombineApiLIZ.requestPost(str2, 1, null, map).subscribeOn(Schedulers.io()).map(new AFunctionS452S0100000_19((Function1) AFLambdaS385S0000000_27.get$arr$(90), 27)).map(new AFunctionS452S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), 27));
            Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
            PlayerLaunchOpt.LIZ(map2).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SettingCombineModel>() { // from class: X.0jh0
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if ((e instanceof CronetIOException) && ((CronetIOException) e).getStatusCode() == 509) {
                        return;
                    }
                    if ((e instanceof ApiServerException) && ((ApiException) e).getErrorCode() == 509) {
                        return;
                    }
                    if (e instanceof IllegalStateException) {
                        try {
                            Ensure.ensureNotReachHere(new Exception("exception:" + e), "tfe_combine_response_error");
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.req3.ColdLaunchRequestCombiner$SettingObserver", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                    ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
                    Lego.RequestTransaction requestTransaction = Lego.INSTANCE.requestTransaction();
                    for (AbstractC1294860jgv abstractC1294860jgv : ColdLaunchRequestCombiner.LIZJ.values()) {
                        Intrinsics.checkNotNullExpressionValue(abstractC1294860jgv, "next(...)");
                        abstractC1294860jgv.LJ(requestTransaction);
                    }
                    requestTransaction.commit();
                    Iterator<InterfaceC1294900jgz> it2 = ColdLaunchRequestCombiner.LIZIZ.iterator();
                    while (it2.hasNext()) {
                        it2.next().onSettingCombileFetchError(e);
                    }
                    Task.call(new ACallableS1S1001000_19(e.getMessage(), ColdLaunchRequestCombiner.LIZJ.size(), 1), MobClickHelper.getExecutorService());
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    ConcurrentHashMap<Integer, Long> concurrentHashMap = C205075156g.LIZ;
                    if (NoticePreferenceSwitch.LIZ()) {
                        C205075156g.LIZ.put(1, Long.valueOf(SystemClock.elapsedRealtime()));
                    }
                    if (((Boolean) FetchComplianceSettingErrorAB.LIZ.getValue()).booleanValue()) {
                        boolean zIsTeenModeON = TeenModeServiceImpl.LIZ().isTeenModeON();
                        IComplianceSettingsService iComplianceSettingsService = ComplianceServiceProvider.settingsService();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initTeenModeStateWhenTfeRequestBegin isTeenModeOn ");
                        sb2.append(zIsTeenModeON);
                        iComplianceSettingsService.LIZJ(StringBuilderCache.release(sb2));
                        CombineComplianceRequest.LIZLLL = Boolean.valueOf(zIsTeenModeON);
                    }
                    if (((Boolean) JankMethodOptAB.LIZIZ.getValue()).booleanValue()) {
                        ComplianceServiceProvider.parentalService();
                        C2397761Imx.LIZIZ.getPushSettingsManager();
                        RedPointManager redPointManager = RedPointManager.y;
                        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
                    }
                    if (((Boolean) JankMethodOptAB.LIZJ.getValue()).booleanValue()) {
                        QPerformanceOptAB.LIZ();
                    }
                    ((Boolean) JankMethodOptAB.LIZLLL.getValue()).booleanValue();
                    ((Boolean) JankMethodOptAB.LJ.getValue()).booleanValue();
                }

                @Override // io.reactivex.Observer
                public final void onNext(SettingCombineModel settingCombineModel) {
                    C1294870jgw c1294870jgw;
                    SameCityCombineModel sameCityModel;
                    JsonElement setting;
                    UnifiedSettingCombineModel unifiedSettingCombineModel;
                    SettingCombineModel settingCombineModel2 = settingCombineModel;
                    Intrinsics.checkNotNullParameter(settingCombineModel2, "settingCombineModel");
                    if (((Boolean) GcSuppressAB.LIZJ.getValue()).booleanValue()) {
                        Jato.requestBlockGc(2000L);
                    }
                    ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
                    Context context2 = ColdLaunchRequestCombiner.LIZLLL;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context2 = null;
                    }
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(context2, "setting_repo_sp", 0);
                    if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp2 != null) {
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp2.storeInt("key_has_local_cache", 1);
                    }
                    BigObjectMemoryOptV1AB.LIZIZ.getValue().getClass();
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    final LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    if (C461700Hwr.LIZJ()) {
                        SettingCombineDataModel data = settingCombineModel2.getData();
                        if (data != null) {
                            sameCityModel = data.getSameCityModel();
                        } else {
                            sameCityModel = null;
                        }
                        SettingCombineModel settingCombineModel3 = new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, sameCityModel, null, null, null, null, null, null, null, null, null, null, null, null));
                        IFreeFlowMemberService iFreeFlowMemberServiceLJIJI = FreeFlowMemberServiceImpl.LJIJI();
                        SettingCombineDataModel data2 = settingCombineModel2.getData();
                        if (data2 != null && (unifiedSettingCombineModel = data2.getUnifiedSettingCombineModel()) != null) {
                            setting = unifiedSettingCombineModel.getSetting();
                        } else {
                            setting = null;
                        }
                        c1294870jgw = new C1294870jgw(null, settingCombineModel3, iFreeFlowMemberServiceLJIJI.LIZIZ(setting), 1);
                    } else {
                        c1294870jgw = new C1294870jgw(settingCombineModel2, null, null, 6);
                    }
                    for (Map.Entry<String, AbstractC1294860jgv> entry : ColdLaunchRequestCombiner.LIZJ.entrySet()) {
                        Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                        Map.Entry<String, AbstractC1294860jgv> entry2 = entry;
                        String key = entry2.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                        String str3 = key;
                        AbstractC1294860jgv value = entry2.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                        AbstractC1294860jgv abstractC1294860jgv = value;
                        linkedHashMap3.put(str3, abstractC1294860jgv.LJI(settingCombineModel2));
                        if (!NunkiOptAB.LIZ()) {
                            String simpleName = abstractC1294860jgv.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                            SettingRequestDegradeConfig settingRequestDegradeConfig = SettingRequestDegradeAB.LIZ;
                            if (((Set) SettingRequestDegradeAB.LIZIZ.getValue()).contains(simpleName)) {
                                linkedHashMap.put(str3, abstractC1294860jgv);
                            } else {
                                linkedHashMap2.put(str3, abstractC1294860jgv);
                            }
                        } else {
                            ALambdaS155S1200000_27 aLambdaS155S1200000_27 = new ALambdaS155S1200000_27(linkedHashMap, (LinkedHashMap<String, AbstractC1294860jgv>) str3, (String) abstractC1294860jgv, (AbstractC1294860jgv) 2);
                            String simpleName2 = abstractC1294860jgv.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                            ALambdaS155S1200000_27 aLambdaS155S1200000_272 = new ALambdaS155S1200000_27(linkedHashMap2, (LinkedHashMap<String, AbstractC1294860jgv>) str3, (String) abstractC1294860jgv, (AbstractC1294860jgv) 1);
                            Nunki nunki = C818850VxY.LIZ;
                            if (nunki.LJIIIIZZ && nunki.LJII) {
                                Object objLIZJ = nunki.LIZIZ().LIZJ(simpleName2, aLambdaS155S1200000_27, aLambdaS155S1200000_272);
                                Intrinsics.checkNotNull(objLIZJ);
                                C1277010jE8.LIZIZ(objLIZJ, aLambdaS155S1200000_272);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("nunki is not working!!!hasInit:");
                                sb2.append(nunki.LJII);
                                NunkiLog.LIZIZ(StringBuilderCache.release(sb2));
                                aLambdaS155S1200000_272.invoke();
                            }
                        }
                    }
                    if (!linkedHashMap2.isEmpty()) {
                        context2 = context2;
                        ColdLaunchRequestCombiner.LJ(context2, linkedHashMap3, c1294870jgw, linkedHashMap2, jCurrentTimeMillis);
                    }
                    if (!linkedHashMap.isEmpty()) {
                        if (!NunkiOptAB.LIZ()) {
                            final Context context3 = context2;
                            final C1294870jgw c1294870jgw2 = c1294870jgw;
                            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner$onCombineSuccess$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    ColdLaunchRequestCombiner coldLaunchRequestCombiner2 = ColdLaunchRequestCombiner.LIZ;
                                    ColdLaunchRequestCombiner.LJ(context3, linkedHashMap3, c1294870jgw2, linkedHashMap, jCurrentTimeMillis);
                                    return Unit.INSTANCE;
                                }
                            };
                            long jLIZ = C2065907wM.LIZ("enable_setting_request_degrade");
                            if (jLIZ > 0) {
                                BizDegradeStrategy.LIZIZ(jLIZ, "enable_setting_request_degrade", function0);
                            } else {
                                BizDegradeStrategy.LIZJ("enable_setting_request_degrade", function0);
                            }
                        } else {
                            ALambdaS14S0400100_27 aLambdaS14S0400100_27 = new ALambdaS14S0400100_27(context2, (Context) linkedHashMap3, (LinkedHashMap<String, SettingCombineModel>) c1294870jgw, (C1294870jgw) linkedHashMap, (LinkedHashMap<String, AbstractC1294860jgv>) jCurrentTimeMillis, 1L);
                            Nunki nunki2 = C818850VxY.LIZ;
                            if (nunki2.LJIIIIZZ && nunki2.LJII) {
                                if (!C800620VMb.LIZ()) {
                                    aLambdaS14S0400100_27.invoke();
                                } else {
                                    C1277010jE8.LIZLLL(aLambdaS14S0400100_27, new ALambdaS203S1100000_27("setting_response_delay", (String) aLambdaS14S0400100_27, 18));
                                }
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("nunki is not working!!!hasInit:");
                                sb3.append(nunki2.LJII);
                                NunkiLog.LIZIZ(StringBuilderCache.release(sb3));
                                aLambdaS14S0400100_27.invoke();
                            }
                        }
                    }
                    if (!ABManager.getInstance().getBooleanValue(true, "cold_launch_request_opt_experiment", 31744, false)) {
                        ColdLaunchRequestCombiner.LIZLLL(jCurrentTimeMillis, c1294870jgw);
                    }
                    Task.call(new ACallableS8S0001000_4(ColdLaunchRequestCombiner.LIZJ.size(), 1), MobClickHelper.getExecutorService());
                }
            });
        } else {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList2 = PlayerLaunchOpt.LIZ;
            SettingCombineApi.LIZ.getClass();
            SettingCombineApi settingCombineApiLIZ2 = C1292500jd7.LIZ();
            Intrinsics.checkNotNull(str2);
            Observable map3 = settingCombineApiLIZ2.requestPostStream(str2, 1, null, map).subscribeOn(Schedulers.io()).map(new AFunctionS452S0100000_19((Function1) AFLambdaS385S0000000_27.get$arr$(91), 27)).map(new AFunctionS452S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(515), 27));
            Intrinsics.checkNotNullExpressionValue(map3, "map(...)");
            PlayerLaunchOpt.LIZ(map3).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SettingCombineModel>() { // from class: X.0jh0
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if ((e instanceof CronetIOException) && ((CronetIOException) e).getStatusCode() == 509) {
                        return;
                    }
                    if ((e instanceof ApiServerException) && ((ApiException) e).getErrorCode() == 509) {
                        return;
                    }
                    if (e instanceof IllegalStateException) {
                        try {
                            Ensure.ensureNotReachHere(new Exception("exception:" + e), "tfe_combine_response_error");
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.req3.ColdLaunchRequestCombiner$SettingObserver", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                    ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
                    Lego.RequestTransaction requestTransaction = Lego.INSTANCE.requestTransaction();
                    for (AbstractC1294860jgv abstractC1294860jgv : ColdLaunchRequestCombiner.LIZJ.values()) {
                        Intrinsics.checkNotNullExpressionValue(abstractC1294860jgv, "next(...)");
                        abstractC1294860jgv.LJ(requestTransaction);
                    }
                    requestTransaction.commit();
                    Iterator<InterfaceC1294900jgz> it2 = ColdLaunchRequestCombiner.LIZIZ.iterator();
                    while (it2.hasNext()) {
                        it2.next().onSettingCombileFetchError(e);
                    }
                    Task.call(new ACallableS1S1001000_19(e.getMessage(), ColdLaunchRequestCombiner.LIZJ.size(), 1), MobClickHelper.getExecutorService());
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    ConcurrentHashMap<Integer, Long> concurrentHashMap = C205075156g.LIZ;
                    if (NoticePreferenceSwitch.LIZ()) {
                        C205075156g.LIZ.put(1, Long.valueOf(SystemClock.elapsedRealtime()));
                    }
                    if (((Boolean) FetchComplianceSettingErrorAB.LIZ.getValue()).booleanValue()) {
                        boolean zIsTeenModeON = TeenModeServiceImpl.LIZ().isTeenModeON();
                        IComplianceSettingsService iComplianceSettingsService = ComplianceServiceProvider.settingsService();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initTeenModeStateWhenTfeRequestBegin isTeenModeOn ");
                        sb2.append(zIsTeenModeON);
                        iComplianceSettingsService.LIZJ(StringBuilderCache.release(sb2));
                        CombineComplianceRequest.LIZLLL = Boolean.valueOf(zIsTeenModeON);
                    }
                    if (((Boolean) JankMethodOptAB.LIZIZ.getValue()).booleanValue()) {
                        ComplianceServiceProvider.parentalService();
                        C2397761Imx.LIZIZ.getPushSettingsManager();
                        RedPointManager redPointManager = RedPointManager.y;
                        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
                    }
                    if (((Boolean) JankMethodOptAB.LIZJ.getValue()).booleanValue()) {
                        QPerformanceOptAB.LIZ();
                    }
                    ((Boolean) JankMethodOptAB.LIZLLL.getValue()).booleanValue();
                    ((Boolean) JankMethodOptAB.LJ.getValue()).booleanValue();
                }

                @Override // io.reactivex.Observer
                public final void onNext(SettingCombineModel settingCombineModel) {
                    C1294870jgw c1294870jgw;
                    SameCityCombineModel sameCityModel;
                    JsonElement setting;
                    UnifiedSettingCombineModel unifiedSettingCombineModel;
                    SettingCombineModel settingCombineModel2 = settingCombineModel;
                    Intrinsics.checkNotNullParameter(settingCombineModel2, "settingCombineModel");
                    if (((Boolean) GcSuppressAB.LIZJ.getValue()).booleanValue()) {
                        Jato.requestBlockGc(2000L);
                    }
                    ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
                    Context context2 = ColdLaunchRequestCombiner.LIZLLL;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context2 = null;
                    }
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(context2, "setting_repo_sp", 0);
                    if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp2 != null) {
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp2.storeInt("key_has_local_cache", 1);
                    }
                    BigObjectMemoryOptV1AB.LIZIZ.getValue().getClass();
                    final LinkedHashMap<String, AbstractC1294860jgv> linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    final LinkedHashMap<String, SettingCombineModel> linkedHashMap3 = new LinkedHashMap();
                    if (C461700Hwr.LIZJ()) {
                        SettingCombineDataModel data = settingCombineModel2.getData();
                        if (data != null) {
                            sameCityModel = data.getSameCityModel();
                        } else {
                            sameCityModel = null;
                        }
                        SettingCombineModel settingCombineModel3 = new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, sameCityModel, null, null, null, null, null, null, null, null, null, null, null, null));
                        IFreeFlowMemberService iFreeFlowMemberServiceLJIJI = FreeFlowMemberServiceImpl.LJIJI();
                        SettingCombineDataModel data2 = settingCombineModel2.getData();
                        if (data2 != null && (unifiedSettingCombineModel = data2.getUnifiedSettingCombineModel()) != null) {
                            setting = unifiedSettingCombineModel.getSetting();
                        } else {
                            setting = null;
                        }
                        c1294870jgw = new C1294870jgw(null, settingCombineModel3, iFreeFlowMemberServiceLJIJI.LIZIZ(setting), 1);
                    } else {
                        c1294870jgw = new C1294870jgw(settingCombineModel2, null, null, 6);
                    }
                    for (Map.Entry<String, AbstractC1294860jgv> entry : ColdLaunchRequestCombiner.LIZJ.entrySet()) {
                        Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                        Map.Entry<String, AbstractC1294860jgv> entry2 = entry;
                        String key = entry2.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                        String str3 = key;
                        AbstractC1294860jgv value = entry2.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                        AbstractC1294860jgv abstractC1294860jgv = value;
                        linkedHashMap3.put(str3, abstractC1294860jgv.LJI(settingCombineModel2));
                        if (!NunkiOptAB.LIZ()) {
                            String simpleName = abstractC1294860jgv.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                            SettingRequestDegradeConfig settingRequestDegradeConfig = SettingRequestDegradeAB.LIZ;
                            if (((Set) SettingRequestDegradeAB.LIZIZ.getValue()).contains(simpleName)) {
                                linkedHashMap.put(str3, abstractC1294860jgv);
                            } else {
                                linkedHashMap2.put(str3, abstractC1294860jgv);
                            }
                        } else {
                            ALambdaS155S1200000_27 aLambdaS155S1200000_27 = new ALambdaS155S1200000_27(linkedHashMap, (LinkedHashMap<String, AbstractC1294860jgv>) str3, (String) abstractC1294860jgv, (AbstractC1294860jgv) 2);
                            String simpleName2 = abstractC1294860jgv.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                            ALambdaS155S1200000_27 aLambdaS155S1200000_272 = new ALambdaS155S1200000_27(linkedHashMap2, (LinkedHashMap<String, AbstractC1294860jgv>) str3, (String) abstractC1294860jgv, (AbstractC1294860jgv) 1);
                            Nunki nunki = C818850VxY.LIZ;
                            if (nunki.LJIIIIZZ && nunki.LJII) {
                                Object objLIZJ = nunki.LIZIZ().LIZJ(simpleName2, aLambdaS155S1200000_27, aLambdaS155S1200000_272);
                                Intrinsics.checkNotNull(objLIZJ);
                                C1277010jE8.LIZIZ(objLIZJ, aLambdaS155S1200000_272);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("nunki is not working!!!hasInit:");
                                sb2.append(nunki.LJII);
                                NunkiLog.LIZIZ(StringBuilderCache.release(sb2));
                                aLambdaS155S1200000_272.invoke();
                            }
                        }
                    }
                    if (!linkedHashMap2.isEmpty()) {
                        context2 = context2;
                        ColdLaunchRequestCombiner.LJ(context2, linkedHashMap3, c1294870jgw, linkedHashMap2, jCurrentTimeMillis);
                    }
                    if (!linkedHashMap.isEmpty()) {
                        if (!NunkiOptAB.LIZ()) {
                            final Context context3 = context2;
                            final C1294870jgw c1294870jgw2 = c1294870jgw;
                            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner$onCombineSuccess$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    ColdLaunchRequestCombiner coldLaunchRequestCombiner2 = ColdLaunchRequestCombiner.LIZ;
                                    ColdLaunchRequestCombiner.LJ(context3, linkedHashMap3, c1294870jgw2, linkedHashMap, jCurrentTimeMillis);
                                    return Unit.INSTANCE;
                                }
                            };
                            long jLIZ = C2065907wM.LIZ("enable_setting_request_degrade");
                            if (jLIZ > 0) {
                                BizDegradeStrategy.LIZIZ(jLIZ, "enable_setting_request_degrade", function0);
                            } else {
                                BizDegradeStrategy.LIZJ("enable_setting_request_degrade", function0);
                            }
                        } else {
                            ALambdaS14S0400100_27 aLambdaS14S0400100_27 = new ALambdaS14S0400100_27(context2, (Context) linkedHashMap3, (LinkedHashMap<String, SettingCombineModel>) c1294870jgw, (C1294870jgw) linkedHashMap, (LinkedHashMap<String, AbstractC1294860jgv>) jCurrentTimeMillis, 1L);
                            Nunki nunki2 = C818850VxY.LIZ;
                            if (nunki2.LJIIIIZZ && nunki2.LJII) {
                                if (!C800620VMb.LIZ()) {
                                    aLambdaS14S0400100_27.invoke();
                                } else {
                                    C1277010jE8.LIZLLL(aLambdaS14S0400100_27, new ALambdaS203S1100000_27("setting_response_delay", (String) aLambdaS14S0400100_27, 18));
                                }
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("nunki is not working!!!hasInit:");
                                sb3.append(nunki2.LJII);
                                NunkiLog.LIZIZ(StringBuilderCache.release(sb3));
                                aLambdaS14S0400100_27.invoke();
                            }
                        }
                    }
                    if (!ABManager.getInstance().getBooleanValue(true, "cold_launch_request_opt_experiment", 31744, false)) {
                        ColdLaunchRequestCombiner.LIZLLL(jCurrentTimeMillis, c1294870jgw);
                    }
                    Task.call(new ACallableS8S0001000_4(ColdLaunchRequestCombiner.LIZJ.size(), 1), MobClickHelper.getExecutorService());
                }
            });
        }
        ?? r3 = Unit.INSTANCE;
        callResult.value = r3;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            SettingCombineApi.LIZ.getClass();
            SettingCombineApi settingCombineApiLIZ3 = C1292500jd7.LIZ();
            Intrinsics.checkNotNull(str2);
            Observable<R> map4 = settingCombineApiLIZ3.request(str2, map).subscribeOn(Schedulers.io()).map(new AFunctionS452S0100000_19((Function1) AFLambdaS385S0000000_27.get$arr$(92), 27));
            Intrinsics.checkNotNullExpressionValue(map4, "map(...)");
            PlayerLaunchOpt.LIZ(map4).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SettingCombineModel>() { // from class: X.0jh0
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if ((e instanceof CronetIOException) && ((CronetIOException) e).getStatusCode() == 509) {
                        return;
                    }
                    if ((e instanceof ApiServerException) && ((ApiException) e).getErrorCode() == 509) {
                        return;
                    }
                    if (e instanceof IllegalStateException) {
                        try {
                            Ensure.ensureNotReachHere(new Exception("exception:" + e), "tfe_combine_response_error");
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.req3.ColdLaunchRequestCombiner$SettingObserver", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                    ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
                    Lego.RequestTransaction requestTransaction = Lego.INSTANCE.requestTransaction();
                    for (AbstractC1294860jgv abstractC1294860jgv : ColdLaunchRequestCombiner.LIZJ.values()) {
                        Intrinsics.checkNotNullExpressionValue(abstractC1294860jgv, "next(...)");
                        abstractC1294860jgv.LJ(requestTransaction);
                    }
                    requestTransaction.commit();
                    Iterator<InterfaceC1294900jgz> it2 = ColdLaunchRequestCombiner.LIZIZ.iterator();
                    while (it2.hasNext()) {
                        it2.next().onSettingCombileFetchError(e);
                    }
                    Task.call(new ACallableS1S1001000_19(e.getMessage(), ColdLaunchRequestCombiner.LIZJ.size(), 1), MobClickHelper.getExecutorService());
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    ConcurrentHashMap<Integer, Long> concurrentHashMap = C205075156g.LIZ;
                    if (NoticePreferenceSwitch.LIZ()) {
                        C205075156g.LIZ.put(1, Long.valueOf(SystemClock.elapsedRealtime()));
                    }
                    if (((Boolean) FetchComplianceSettingErrorAB.LIZ.getValue()).booleanValue()) {
                        boolean zIsTeenModeON = TeenModeServiceImpl.LIZ().isTeenModeON();
                        IComplianceSettingsService iComplianceSettingsService = ComplianceServiceProvider.settingsService();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initTeenModeStateWhenTfeRequestBegin isTeenModeOn ");
                        sb2.append(zIsTeenModeON);
                        iComplianceSettingsService.LIZJ(StringBuilderCache.release(sb2));
                        CombineComplianceRequest.LIZLLL = Boolean.valueOf(zIsTeenModeON);
                    }
                    if (((Boolean) JankMethodOptAB.LIZIZ.getValue()).booleanValue()) {
                        ComplianceServiceProvider.parentalService();
                        C2397761Imx.LIZIZ.getPushSettingsManager();
                        RedPointManager redPointManager = RedPointManager.y;
                        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
                    }
                    if (((Boolean) JankMethodOptAB.LIZJ.getValue()).booleanValue()) {
                        QPerformanceOptAB.LIZ();
                    }
                    ((Boolean) JankMethodOptAB.LIZLLL.getValue()).booleanValue();
                    ((Boolean) JankMethodOptAB.LJ.getValue()).booleanValue();
                }

                @Override // io.reactivex.Observer
                public final void onNext(SettingCombineModel settingCombineModel) {
                    C1294870jgw c1294870jgw;
                    SameCityCombineModel sameCityModel;
                    JsonElement setting;
                    UnifiedSettingCombineModel unifiedSettingCombineModel;
                    SettingCombineModel settingCombineModel2 = settingCombineModel;
                    Intrinsics.checkNotNullParameter(settingCombineModel2, "settingCombineModel");
                    if (((Boolean) GcSuppressAB.LIZJ.getValue()).booleanValue()) {
                        Jato.requestBlockGc(2000L);
                    }
                    ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
                    Context context2 = ColdLaunchRequestCombiner.LIZLLL;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context2 = null;
                    }
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(context2, "setting_repo_sp", 0);
                    if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp2 != null) {
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp2.storeInt("key_has_local_cache", 1);
                    }
                    BigObjectMemoryOptV1AB.LIZIZ.getValue().getClass();
                    final LinkedHashMap<String, AbstractC1294860jgv> linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    final LinkedHashMap<String, SettingCombineModel> linkedHashMap3 = new LinkedHashMap();
                    if (C461700Hwr.LIZJ()) {
                        SettingCombineDataModel data = settingCombineModel2.getData();
                        if (data != null) {
                            sameCityModel = data.getSameCityModel();
                        } else {
                            sameCityModel = null;
                        }
                        SettingCombineModel settingCombineModel3 = new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, sameCityModel, null, null, null, null, null, null, null, null, null, null, null, null));
                        IFreeFlowMemberService iFreeFlowMemberServiceLJIJI = FreeFlowMemberServiceImpl.LJIJI();
                        SettingCombineDataModel data2 = settingCombineModel2.getData();
                        if (data2 != null && (unifiedSettingCombineModel = data2.getUnifiedSettingCombineModel()) != null) {
                            setting = unifiedSettingCombineModel.getSetting();
                        } else {
                            setting = null;
                        }
                        c1294870jgw = new C1294870jgw(null, settingCombineModel3, iFreeFlowMemberServiceLJIJI.LIZIZ(setting), 1);
                    } else {
                        c1294870jgw = new C1294870jgw(settingCombineModel2, null, null, 6);
                    }
                    for (Map.Entry<String, AbstractC1294860jgv> entry : ColdLaunchRequestCombiner.LIZJ.entrySet()) {
                        Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                        Map.Entry<String, AbstractC1294860jgv> entry2 = entry;
                        String key = entry2.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                        String str3 = key;
                        AbstractC1294860jgv value = entry2.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                        AbstractC1294860jgv abstractC1294860jgv = value;
                        linkedHashMap3.put(str3, abstractC1294860jgv.LJI(settingCombineModel2));
                        if (!NunkiOptAB.LIZ()) {
                            String simpleName = abstractC1294860jgv.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                            SettingRequestDegradeConfig settingRequestDegradeConfig = SettingRequestDegradeAB.LIZ;
                            if (((Set) SettingRequestDegradeAB.LIZIZ.getValue()).contains(simpleName)) {
                                linkedHashMap.put(str3, abstractC1294860jgv);
                            } else {
                                linkedHashMap2.put(str3, abstractC1294860jgv);
                            }
                        } else {
                            ALambdaS155S1200000_27 aLambdaS155S1200000_27 = new ALambdaS155S1200000_27(linkedHashMap, (LinkedHashMap<String, AbstractC1294860jgv>) str3, (String) abstractC1294860jgv, (AbstractC1294860jgv) 2);
                            String simpleName2 = abstractC1294860jgv.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                            ALambdaS155S1200000_27 aLambdaS155S1200000_272 = new ALambdaS155S1200000_27(linkedHashMap2, (LinkedHashMap<String, AbstractC1294860jgv>) str3, (String) abstractC1294860jgv, (AbstractC1294860jgv) 1);
                            Nunki nunki = C818850VxY.LIZ;
                            if (nunki.LJIIIIZZ && nunki.LJII) {
                                Object objLIZJ = nunki.LIZIZ().LIZJ(simpleName2, aLambdaS155S1200000_27, aLambdaS155S1200000_272);
                                Intrinsics.checkNotNull(objLIZJ);
                                C1277010jE8.LIZIZ(objLIZJ, aLambdaS155S1200000_272);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("nunki is not working!!!hasInit:");
                                sb2.append(nunki.LJII);
                                NunkiLog.LIZIZ(StringBuilderCache.release(sb2));
                                aLambdaS155S1200000_272.invoke();
                            }
                        }
                    }
                    if (!linkedHashMap2.isEmpty()) {
                        context2 = context2;
                        ColdLaunchRequestCombiner.LJ(context2, linkedHashMap3, c1294870jgw, linkedHashMap2, jCurrentTimeMillis);
                    }
                    if (!linkedHashMap.isEmpty()) {
                        if (!NunkiOptAB.LIZ()) {
                            final Context context3 = context2;
                            final C1294870jgw c1294870jgw2 = c1294870jgw;
                            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner$onCombineSuccess$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    ColdLaunchRequestCombiner coldLaunchRequestCombiner2 = ColdLaunchRequestCombiner.LIZ;
                                    ColdLaunchRequestCombiner.LJ(context3, linkedHashMap3, c1294870jgw2, linkedHashMap, jCurrentTimeMillis);
                                    return Unit.INSTANCE;
                                }
                            };
                            long jLIZ = C2065907wM.LIZ("enable_setting_request_degrade");
                            if (jLIZ > 0) {
                                BizDegradeStrategy.LIZIZ(jLIZ, "enable_setting_request_degrade", function0);
                            } else {
                                BizDegradeStrategy.LIZJ("enable_setting_request_degrade", function0);
                            }
                        } else {
                            ALambdaS14S0400100_27 aLambdaS14S0400100_27 = new ALambdaS14S0400100_27(context2, (Context) linkedHashMap3, (LinkedHashMap<String, SettingCombineModel>) c1294870jgw, (C1294870jgw) linkedHashMap, (LinkedHashMap<String, AbstractC1294860jgv>) jCurrentTimeMillis, 1L);
                            Nunki nunki2 = C818850VxY.LIZ;
                            if (nunki2.LJIIIIZZ && nunki2.LJII) {
                                if (!C800620VMb.LIZ()) {
                                    aLambdaS14S0400100_27.invoke();
                                } else {
                                    C1277010jE8.LIZLLL(aLambdaS14S0400100_27, new ALambdaS203S1100000_27("setting_response_delay", (String) aLambdaS14S0400100_27, 18));
                                }
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("nunki is not working!!!hasInit:");
                                sb3.append(nunki2.LJII);
                                NunkiLog.LIZIZ(StringBuilderCache.release(sb3));
                                aLambdaS14S0400100_27.invoke();
                            }
                        }
                    }
                    if (!ABManager.getInstance().getBooleanValue(true, "cold_launch_request_opt_experiment", 31744, false)) {
                        ColdLaunchRequestCombiner.LIZLLL(jCurrentTimeMillis, c1294870jgw);
                    }
                    Task.call(new ACallableS8S0001000_4(ColdLaunchRequestCombiner.LIZJ.size(), 1), MobClickHelper.getExecutorService());
                }
            });
            callResult2.value = r3;
        }
        callScope.getCallResult();
    }

    public static void LJ(Context context, Map map, final C1294870jgw c1294870jgw, LinkedHashMap linkedHashMap, final long j) {
        BaseCombineMode baseCombineModeLIZLLL;
        Integer numValueOf;
        if (ABManager.getInstance().getBooleanValue(true, "cold_launch_request_opt_experiment", 31744, false)) {
            final Lego.RequestTransaction requestTransaction = new Lego.RequestTransaction();
            Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
            for (Map.Entry entry : setEntrySet) {
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                arrayList.add(new C1294840jgt((String) key, (AbstractC1294860jgv) value));
            }
            Observable.create(new ObservableOnSubscribe() { // from class: X.023a
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C1294840jgt> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        emitter.onNext(it.next());
                    }
                    emitter.onComplete();
                }
            }).subscribeOn(Schedulers.single()).map(new AFunctionS452S0100000_19((Function1) new ALambdaS911S0100000_27(map, (Map<String, SettingCombineModel>) 72), 27)).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS452S0100000_19((Function1) new ALambdaS250S0300000_27(map, (Map<String, SettingCombineModel>) context, (Context) requestTransaction, (Lego.RequestTransaction) 8), 27)).subscribe(new Observer<C1294840jgt>() { // from class: X.0jgu
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    requestTransaction.commit();
                    ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
                    ColdLaunchRequestCombiner.LIZLLL(j, c1294870jgw);
                }

                @Override // io.reactivex.Observer
                public final void onNext(C1294840jgt t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    CrashlyticsWrapper.log("ColdLaunchRequestCombiner handleCombineSuccessNew err", e.toString());
                }
            });
            return;
        }
        Lego.RequestTransaction requestTransaction2 = new Lego.RequestTransaction();
        for (Object obj : linkedHashMap.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry2 = (Map.Entry) obj;
            Object key2 = entry2.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "component1(...)");
            String str = (String) key2;
            Object value2 = entry2.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "component2(...)");
            AbstractC1294860jgv abstractC1294860jgv = (AbstractC1294860jgv) value2;
            if (!abstractC1294860jgv.LJFF((SettingCombineModel) map.get(str)) && ((baseCombineModeLIZLLL = abstractC1294860jgv.LIZLLL()) == null || baseCombineModeLIZLLL.getHttpCode() != 509)) {
                abstractC1294860jgv.LJ(requestTransaction2);
                BaseCombineMode baseCombineModeLIZLLL2 = abstractC1294860jgv.LIZLLL();
                if (baseCombineModeLIZLLL2 != null) {
                    numValueOf = Integer.valueOf(baseCombineModeLIZLLL2.getHttpCode());
                } else {
                    numValueOf = null;
                }
                LJFF(str, numValueOf);
            }
        }
        requestTransaction2.commit();
    }
}
