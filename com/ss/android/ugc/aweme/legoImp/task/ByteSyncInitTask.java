package com.ss.android.ugc.aweme.legoImp.task;

import X.C1056660dUj;
import X.C156F;
import X.C156I;
import X.C1855070yGU;
import X.C20340214bd;
import X.C20465914vu;
import X.C20466214vx;
import X.C20466614w1;
import X.C2209631BTi;
import X.C2401111IsM;
import X.C561650Ltg;
import X.C814402zz;
import X.C815690VsS;
import X.InterfaceC1005860cAn;
import X.InterfaceC20329714Zw;
import X.InterfaceC20340414bf;
import X.InterfaceC20340614bh;
import X.InterfaceC20341114bm;
import X.InterfaceC20341614br;
import X.InterfaceC20466414vz;
import X.InterfaceC20466714w2;
import X.InterfaceC852610XQa;
import Y.ARunnableS41S1000000_27;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bdinstall.Level;
import com.bytedance.caijing.sdk.biz.ccm.CJCcm;
import com.bytedance.caijing.sdk.biz.common.api.CJByteSync;
import com.bytedance.caijing.sdk.infra.base.api.bytesync.ByteSyncData;
import com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService;
import com.bytedance.caijing.sdk.infra.base.api.trip.bytesync.ITripByteSync;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.classroom.service_api.api.IClassroomOuterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.crash.Ensure;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.ConfigItem;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.ies.abmock.sync.IConfigSyncCallback;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.iesgurd.IESGurdKit;
import com.bytedance.iesgurd.IESGurdUpdatePriority;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.model.DeploymentsData;
import com.bytedance.iesgurd.model.RequestBodyUpdate;
import com.bytedance.iesgurd.request.UpdateRequest;
import com.bytedance.iesgurd.statistic.model.CleanStrategy;
import com.bytedance.iesgurd.sync.SyncChannelModel;
import com.bytedance.iesgurd.sync.SyncCleanModel;
import com.bytedance.iesgurd.sync.SyncCleanPolicy;
import com.bytedance.iesgurd.sync.SyncDataModel;
import com.bytedance.iesgurd.sync.SyncMsgModel;
import com.bytedance.iesgurd.sync.SyncUpdateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.mt.dataguard.cacheinvalidate.CacheInvalidateBean;
import com.bytedance.mt.dataguard.cacheinvalidate.Log;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.ICommonParamProvider;
import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.SyncSDK;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.IWsService;
import com.bytedance.sync.interfaze.IWsStatusChangedListener;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import com.bytedance.ttcjpaysdk.code.common.securitylock.CJSecurityLock;
import com.bytedance.ttcjpaysdk.code.fkm.CJFkm;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.window.WindowData;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.commerce.experiment.MallMessageSplitExperiment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgServiceImpl;
import com.ss.android.ugc.aweme.homepage.syncmsg.IHomeSyncMsgService;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachService;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.ISettingsByteSync;
import com.ss.android.ugc.aweme.legoImp.task.ByteSyncInitTask;
import com.ss.android.ugc.aweme.legoImp.task.abclone.ABCloneApi;
import com.ss.android.ugc.aweme.legoImp.task.abclone.ABCloneResponse;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppPlatformServiceImpl;
import com.ss.android.ugc.aweme.notice.api.DouyinNoticeManager;
import com.ss.android.ugc.aweme.notice.api.list.NoticeListService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedMiddlePagePoiToastOptimizationInfoExp;
import com.ss.android.ugc.aweme.setting.SettingsByteSyncImpl;
import com.ss.android.ugc.aweme.settings.FeedbackByteSyncInitEnable;
import com.ss.android.ugc.aweme.specact.common.ByteSyncRegister;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class ByteSyncInitTask implements LegoTask {
    public static volatile boolean d;
    public static final Object e = new Object();
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static final C156I g = new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.156I
        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
        public final void onDidLoadLocally(boolean z) {
            C156F.LIZ();
        }

        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
        public final void onDeviceRegistrationInfoChanged(String str, String str2) {
            C156F.LIZ();
        }

        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
        public final void onRemoteConfigUpdate(boolean z, boolean z2) {
            C156F.LIZ();
        }
    };
    public long b;
    public final long a = 143;
    public final Lazy c = LazyKt__LazyJVMKt.lazy((ByteSyncInitTask$bizId$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.legoImp.task.ByteSyncInitTask$bizId$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Long] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = 65L;
            }
            return (Long) callScope.getCallResult().value;
        }
    });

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
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    public static void LIZJ(final int i) {
        SyncBiz.Builder builder = new SyncBiz.Builder(i);
        builder.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0g1d
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerLuckyDogBusiness() 回调数据，businessId = ");
                sb.append(i);
                ALog.i("ByteSyncInitTask", StringBuilderCache.release(sb));
                if (data.data != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("registerLuckyDogBusiness() 数据不为空，businessId = ");
                    sb2.append(i);
                    sb2.append("，uid = ");
                    sb2.append(data.LIZIZ);
                    sb2.append(", did = ");
                    sb2.append(data.LIZ);
                    sb2.append(", data: ");
                    sb2.append(data.data);
                    ALog.i("ByteSyncInitTask", StringBuilderCache.release(sb2));
                    final WindowData windowData = new WindowData();
                    windowData.data = data.data;
                    windowData.uid = data.LIZIZ;
                    windowData.did = data.LIZ;
                    ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
                    if (iLuckyDogServiceProviderLJIILJJIL != null) {
                        iLuckyDogServiceProviderLJIILJJIL.LJIIIIZZ(new InterfaceC779850Ubk() { // from class: X.0g1e
                            @Override // X.InterfaceC779850Ubk
                            public final void onFailed() {
                                LuckyDogLogger.i("ByteSyncInitTask", "registerLuckyDogBusiness() 插件加载失败, 兜底也将数据给sdk");
                                LuckyDogSDK.onSyncDataUpdate(windowData);
                            }

                            @Override // X.InterfaceC779850Ubk
                            public final void onSuccess() {
                                LuckyDogLogger.i("ByteSyncInitTask", "registerLuckyDogBusiness() 插件加载成功，数据传给Dog");
                                LuckyDogSDK.onSyncDataUpdate(windowData);
                            }
                        });
                    }
                }
            }
        });
        SyncSDK.registerBusiness(builder.build());
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!d) {
            synchronized (e) {
                if (!d) {
                    LIZ(context);
                    d = true;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v171, types: [T, com.bytedance.sync.interfaze.ISyncClient] */
    /* JADX WARN: Type inference failed for: r0v180, types: [X.14vt] */
    /* JADX WARN: Type inference failed for: r0v216, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v67, types: [X.14aL] */
    /* JADX WARN: Type inference failed for: r0v71, types: [X.14aM] */
    /* JADX WARN: Type inference failed for: r1v16, types: [X.14w3] */
    public final void LIZ(Context context) {
        String str;
        int i;
        int i2;
        final long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        InterfaceC20340614bh interfaceC20340614bh;
        long j7;
        long j8;
        int i3;
        C815690VsS.LIZ(IaC.INSTANCE).LIZIZ().getClass();
        String strValueOf = String.valueOf(1128);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (BoeUtils.inst().isEnableBoe()) {
                i3 = 20036;
            } else {
                i3 = 20065;
            }
            callResult.value = Integer.valueOf(i3);
        }
        Configuration.Builder builder = new Configuration.Builder(strValueOf, 1239108, ((Number) callScope.getCallResult().value).intValue());
        if (BoeUtils.inst().isEnableBoe()) {
            str = "https://boe.aweme.snssdk.com";
        } else {
            str = "https://aweme.snssdk.com";
        }
        builder.host(str);
        builder.monitorHost("https://mon.snssdk.com");
        builder.commonParam(new ICommonParamProvider() { // from class: X.0HnD
            @Override // com.bytedance.sync.ICommonParamProvider
            public final Map<String, String> getCommonParams() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                NetworkCommonParams.loadTo$default(linkedHashMap, "/v2/pipeline", "aweme.snssdk.com", true, Level.L0, null, 32, null);
                return linkedHashMap;
            }
        });
        builder.wsService(new IWsService() { // from class: X.1D5Z
            @Override // com.bytedance.sync.interfaze.IWsService
            public final boolean isConnect() {
                return WsServiceManager.INSTANCE.getWsChannelBridgeService().isWsConnected();
            }

            @Override // com.bytedance.sync.interfaze.IWsService
            public final void send(WsChannelMsg wsMsg) {
                Intrinsics.checkNotNullParameter(wsMsg, "wsMsg");
                WsServiceManager.INSTANCE.getWsChannelBridgeService().sendMsg(wsMsg);
            }

            @Override // com.bytedance.sync.interfaze.IWsService
            public final void registerOnWsStatusChangedListener(final IWsStatusChangedListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
                wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(20032, 1), new WsDataReceiveListener() { // from class: X.1D5b
                    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
                    public final void onReceiveMsg(WsDataHolder wsDataHolder) {
                        Intrinsics.checkNotNullParameter(wsDataHolder, "wsDataHolder");
                        SyncSDK.onReceiveWsEvent(wsDataHolder.getWsChannelMsg());
                    }
                });
                wsServiceManager.getWsChannelBridgeService().registerConnectStateListener(new WsStateListener() { // from class: X.1D5a
                    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
                    public final void onReceiveConnectEvent(WsConnectState wsConnectState) {
                        Intrinsics.checkNotNullParameter(wsConnectState, "wsConnectState");
                        listener.onReceiveConnectEvent(wsConnectState.getConnectEvent());
                    }
                });
            }
        });
        builder.LJIILJJIL = new InterfaceC20329714Zw() { // from class: X.14u3
            @Override // X.InterfaceC20329714Zw
            public final Pair getRequestTagHeader(final boolean z) {
                Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.legoImp.task.ByteSyncInitTask$initByteSyncSdk$configuration$3$getRequestTagHeader$tag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return !z ? 1 : 0;
                    }
                });
                if (pairBuildBDNetworkTag != null && !TextUtils.isEmpty((CharSequence) pairBuildBDNetworkTag.first)) {
                    return new Pair(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
                }
                return null;
            }
        };
        SyncSDK.init(context, builder.build());
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(g);
        C156F.LIZ();
        if (LocalTest.get().enableBoe()) {
            i = 72;
        } else {
            i = 10;
        }
        SyncBiz.Builder builder2 = new SyncBiz.Builder(i);
        builder2.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.02KH
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                if (C610102Jk.LIZIZ().LIZ.LIZ() != null) {
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    try {
                        JSONObject jSONObject = new JSONObject(new String(data2, Charsets.UTF_8));
                        C02KI c02ki = C02KJ.LIZ.get(Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "task_type")));
                        if (c02ki != null) {
                            c02ki.LIZ(jSONObject);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.abm.sy.ConfigSyncDecoder", "dec", "java/lang/Exception", ProfileManager.VERSION);
                        System.out.print(e2);
                        e2.getMessage();
                    }
                }
            }
        });
        SyncBiz syncBizBuild = builder2.build();
        ConfigSyncRequestManager.INSTANCE.registerConfigSyncCallback(new IConfigSyncCallback() { // from class: X.02y1
            @Override // com.bytedance.ies.abmock.sync.IConfigSyncCallback
            public final void onConfigSync() {
                ISettingsByteSync iSettingsByteSyncCreateISettingsByteSyncbyMonsterPlugin = SettingsByteSyncImpl.createISettingsByteSyncbyMonsterPlugin(false);
                if (iSettingsByteSyncCreateISettingsByteSyncbyMonsterPlugin != null) {
                    iSettingsByteSyncCreateISettingsByteSyncbyMonsterPlugin.onUpdate();
                }
            }
        });
        SyncSDK.registerBusiness(syncBizBuild);
        SyncBiz.Builder builder3 = new SyncBiz.Builder(50L);
        builder3.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0a81
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) throws JSONException {
                JSONObject jSONObject;
                byte[] bArr = data.data;
                if (bArr != null) {
                    ABCloneApi aBCloneApi = C916200ZqB.LIZ;
                    if (ComplianceServiceProvider.businessService().isGuestMode()) {
                        ALog.i(C916200ZqB.LJ, "do not upload abid in base mode");
                        return;
                    }
                    Object objFromJson = GsonProtectorUtils.fromJson(C345870DaQ.LIZIZ.LIZ, new String(bArr, Charsets.UTF_8), (Class<Object>) C777370UUq.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    C777370UUq c777370UUq = (C777370UUq) objFromJson;
                    String strLIZ = c777370UUq.LIZ();
                    if (strLIZ == null) {
                        return;
                    }
                    String lowerCase = strLIZ.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) lowerCase, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    if (listSplit$default == null) {
                        return;
                    }
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next(), C916200ZqB.LIZIZ)) {
                            Integer numLIZIZ = c777370UUq.LIZIZ();
                            JSONArray jSONArray = new JSONArray();
                            Map<String, ConfigItem> mapLJIL = AnonymousClass0000.LJIL();
                            Intrinsics.checkNotNull(mapLJIL);
                            HashMap map = (HashMap) mapLJIL;
                            for (Map.Entry entry : map.entrySet()) {
                                ConfigItem configItem = (ConfigItem) entry.getValue();
                                if (configItem != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("abKey", entry.getKey());
                                    jSONObject2.put("filedTypedName", configItem.type.toString());
                                    Object valueByKey = ConfigCenter.getInstance().getValueByKey((String) entry.getKey());
                                    if (valueByKey == null || jSONObject2.put("value", valueByKey.toString()) == null) {
                                        jSONObject2.put("value", "null");
                                    }
                                    jSONArray.put(jSONObject2);
                                }
                            }
                            JSONArray jSONArray2 = new JSONArray();
                            AppContextManager appContextManager = AppContextManager.INSTANCE;
                            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "av_ab_vesdk_panel.xml", 0);
                            JSONObject jSONObject3 = new JSONObject();
                            Gson gson = new Gson();
                            jSONObject3.put("abKey", "av_ab_vesdk_panel");
                            jSONObject3.put("value", GsonProtectorUtils.toJson(gson, sharedPreferences.getAll()));
                            jSONObject3.put("filedTypedName", "");
                            jSONObject3.put("className", "");
                            jSONObject3.put("businessName", "tools-vesdk-panel");
                            jSONArray2.put(jSONObject3);
                            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "av_ab_vesdk.xml", 0);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("abKey", "av_ab_vesdk");
                            jSONObject4.put("value", GsonProtectorUtils.toJson(gson, sharedPreferences2.getAll()));
                            jSONObject4.put("filedTypedName", "");
                            jSONObject4.put("className", "");
                            jSONObject4.put("businessName", "tools-vesdk");
                            jSONArray2.put(jSONObject4);
                            int length = jSONArray2.length();
                            for (int i4 = 0; i4 < length; i4++) {
                                jSONArray.put(jSONArray2.get(i4));
                            }
                            if (!map.isEmpty() && jSONArray.length() != 0) {
                                jSONObject = new JSONObject();
                                jSONObject.put("task_id", numLIZIZ);
                                jSONObject.put("task_status", C916200ZqB.LIZLLL);
                                jSONObject.put("data", jSONArray.toString());
                            } else {
                                jSONObject = new JSONObject();
                                jSONObject.put("task_id", numLIZIZ);
                                jSONObject.put("task_status", C916200ZqB.LIZJ);
                            }
                            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            ABCloneApi aBCloneApi2 = C916200ZqB.LIZ;
                            Intrinsics.checkNotNull(requestBodyCreate);
                            Call<ABCloneResponse> callUpload = aBCloneApi2.upload(requestBodyCreate);
                            if (callUpload != null) {
                                callUpload.enqueue(new Callback<ABCloneResponse>() { // from class: X.0ZSU
                                    @Override // com.bytedance.retrofit2.Callback
                                    public final void onFailure(Call<ABCloneResponse> call, Throwable t2) {
                                        Intrinsics.checkNotNullParameter(call, "call");
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                        ALog.i(C916200ZqB.LJ, "upload failed");
                                    }

                                    @Override // com.bytedance.retrofit2.Callback
                                    public final void onResponse(Call<ABCloneResponse> call, SsResponse<ABCloneResponse> response) {
                                        Intrinsics.checkNotNullParameter(call, "call");
                                        Intrinsics.checkNotNullParameter(response, "response");
                                        ALog.i(C916200ZqB.LJ, "upload suc");
                                    }
                                });
                            }
                        } else {
                            ALog.i(C916200ZqB.LJ, "config param not support");
                        }
                    }
                }
            }
        });
        SyncSDK.registerBusiness(builder3.build());
        DouyinNoticeManager.LIZ.getClass();
        Object value = DouyinNoticeManager.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1056660dUj.LIZIZ(BusinessType.IM_NOTICE, ((NoticeListService) value).register());
        Log.LIZ = new InterfaceC20341114bm() { // from class: X.156G
            @Override // X.InterfaceC20341114bm
            public final void LIZ(Throwable th) {
                Ensure.ensureNotReachHere(th, "CacheInvalidateBean解析失败");
            }

            @Override // X.InterfaceC20341114bm
            public final void e(String str2, String str3) {
                ALog.e(str2, str3);
            }

            @Override // X.InterfaceC20341114bm
            public final void i(String str2, String str3) {
                ALog.i(str2, str3);
            }
        };
        SyncBiz.Builder builder4 = new SyncBiz.Builder(11L);
        builder4.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.14bl
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                if (data.data != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("byteSync data=");
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    sb.append(new String(data2, Charsets.UTF_8));
                    ALog.i("CacheInvalidate", StringBuilderCache.release(sb));
                    byte[] bArr = data.data;
                    synchronized (C1056660dUj.class) {
                        if (C1056660dUj.LIZ == null) {
                            C1056660dUj.LIZ = new Gson();
                        }
                        try {
                            CacheInvalidateBean cacheInvalidateBean = (CacheInvalidateBean) C1056660dUj.LIZ.fromJson(new String(bArr), CacheInvalidateBean.class);
                            Log.LIZ("CacheInvalidate", "byteSync bean=" + cacheInvalidateBean);
                            if (cacheInvalidateBean != null) {
                                C1056660dUj.LIZJ = cacheInvalidateBean;
                            }
                            C1056660dUj.LIZ(cacheInvalidateBean);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.mt.dataguard.cac12.CacheInvalidateManager", "onByteSyncDataCallback", "java/lang/Throwable", ProfileManager.VERSION);
                            Log.e("CacheInvalidate", "byteSync bean decode fail");
                            InterfaceC20341114bm interfaceC20341114bm = Log.LIZ;
                            if (interfaceC20341114bm != null) {
                                interfaceC20341114bm.LIZ(th);
                            }
                        }
                    }
                }
            }
        });
        SyncSDK.registerBusiness(builder4.build());
        SyncBiz.Builder builder5 = new SyncBiz.Builder(47L);
        builder5.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.02KE
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                final C02KG c02k9;
                if (data.data != null) {
                    C2370751HkU c2370751HkULIZIZ = C2370751HkU.LIZIZ();
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    String str2 = new String(data2, Charsets.UTF_8);
                    c2370751HkULIZIZ.getClass();
                    JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), str2);
                    if (jsonElement.isJsonObject()) {
                        JsonObject asJsonObject = jsonElement.getAsJsonObject();
                        if (asJsonObject.has("urgent_cmds") && asJsonObject.get("urgent_cmds").isJsonArray()) {
                            JsonArray asJsonArray = asJsonObject.get("urgent_cmds").getAsJsonArray();
                            for (int i4 = 0; i4 < asJsonArray.size(); i4++) {
                                JsonElement jsonElement2 = asJsonArray.get(i4);
                                if (jsonElement2.isJsonObject()) {
                                    Context context2 = c2370751HkULIZIZ.LJFF;
                                    JsonObject asJsonObject2 = jsonElement2.getAsJsonObject();
                                    if (context2 != null && asJsonObject2 != null) {
                                        String asString = asJsonObject2.get("cmd").getAsString();
                                        String[] strArrSplit = asString.split(" ");
                                        try {
                                            if (asString.startsWith("delete innerData")) {
                                                c02k9 = new C02KC(context2, asJsonObject2, C02KD.LIZ(context2, strArrSplit[2], false));
                                            } else if (asString.startsWith("delete outerData")) {
                                                c02k9 = new C02KC(context2, asJsonObject2, C02KD.LIZ(context2, strArrSplit[2], true));
                                            } else if (!asString.startsWith("set keva") && !asString.startsWith("delete keva")) {
                                                if (!asString.startsWith("set sp") && !asString.startsWith("delete sp")) {
                                                    c02k9 = new C02K9(context2, "unsupport cmd");
                                                } else {
                                                    c02k9 = C02KB.LIZJ(context2, asJsonObject2);
                                                }
                                            } else {
                                                c02k9 = C02K8.LIZJ(context2, asJsonObject2);
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.ie.sa.cm.exe1", "cinn", "java/lang/Exception", ProfileManager.VERSION);
                                            StringWriter stringWriter = new StringWriter();
                                            e2.printStackTrace(new PrintWriter(stringWriter));
                                            c02k9 = new C02K9(context2, stringWriter.toString());
                                        }
                                    } else {
                                        c02k9 = new C02K9(context2, "invalid params");
                                    }
                                    new C02KA(c02k9) { // from class: X.02KF
                                        public final C02KA LIZ;

                                        @Override // X.C02KA
                                        public final Object execute() {
                                            if (this.LIZ != null) {
                                                JSONObject jSONObject = new JSONObject();
                                                Object objExecute = this.LIZ.execute();
                                                try {
                                                    jSONObject.put("cmd", this.LIZ.toString());
                                                    jSONObject.put("result", objExecute.toString());
                                                } catch (JSONException e3) {
                                                    CatcherTrace.reportThrowable(e3, "c.b.ie.sa.cm.saf22", "exe", "org/json/JSONException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                                }
                                                C2370781HkX.LJIJI.LIZIZ.report("SafeModeCmd", jSONObject);
                                                return null;
                                            }
                                            return null;
                                        }

                                        {
                                            this.LIZ = c02k9;
                                        }
                                    }.execute();
                                }
                            }
                        }
                    }
                }
            }
        });
        SyncSDK.registerBusiness(builder5.build());
        if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe()) {
            i2 = 57;
        } else {
            i2 = 8;
        }
        SyncBiz.Builder builder6 = new SyncBiz.Builder(i2);
        builder6.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0qaF
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                SyncUpdateModel checkUpdateInfo;
                Map<String, SyncChannelModel> config;
                Map<String, SyncCleanModel> cleanInfo;
                List<SyncCleanPolicy> specifiedClean;
                String str2;
                if (data.data != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("byteSync data=");
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    sb.append(new String(data2, Charsets.UTF_8));
                    ALog.i("gecko-debug-tag", StringBuilderCache.release(sb));
                    Map<String, InterfaceC1557390qWM> map = IESGurdKit.LIZ;
                    byte[] bArr = data.data;
                    if (bArr != null && C1560200qat.LIZJ.get()) {
                        try {
                            Charset charsetForName = Charset.forName("utf-8");
                            Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
                            String str3 = new String(bArr, charsetForName);
                            GeckoLogger.LIZ("[sync]handle message: ".concat(str3));
                            SyncMsgModel syncMsgModel = (SyncMsgModel) C345870DaQ.LIZIZ.LIZ.fromJson(str3, SyncMsgModel.class);
                            if (syncMsgModel.getTimestamp() < C1560200qat.LJII) {
                                GeckoLogger.LIZ("[sync]return because messageTime < initTime");
                                C1559810qaG.LIZ(syncMsgModel, false);
                                return;
                            }
                            int msgType = syncMsgModel.getMsgType();
                            int i4 = 1;
                            if (msgType != 1) {
                                int i5 = 2;
                                if (msgType != 2) {
                                    GeckoLogger.LIZ("[sync]unexpected message type: " + syncMsgModel.getMsgType());
                                    return;
                                }
                                SyncDataModel data3 = syncMsgModel.getData();
                                if (data3 != null && (cleanInfo = data3.getCleanInfo()) != null && !cleanInfo.isEmpty()) {
                                    GeckoLogger.LIZ("[sync]handle sync message");
                                    C1559810qaG.LIZ(syncMsgModel, true);
                                    for (Map.Entry<String, SyncCleanModel> entry : cleanInfo.entrySet()) {
                                        String key = entry.getKey();
                                        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
                                        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
                                        String str4 = geckoGlobalManagerInst.getAccessKeyDirs().get(key);
                                        if (str4 != null && str4.length() != 0) {
                                            File file = new File(str4, key);
                                            if (file.isDirectory() && (specifiedClean = entry.getValue().getSpecifiedClean()) != null) {
                                                for (SyncCleanPolicy syncCleanPolicy : specifiedClean) {
                                                    String channel = syncCleanPolicy.getChannel();
                                                    if (channel != null) {
                                                        int cleanType = syncCleanPolicy.getCleanType();
                                                        List<Long> versions = syncCleanPolicy.getVersions();
                                                        if (cleanType != i4) {
                                                            if (cleanType != i5) {
                                                                if (cleanType == 3) {
                                                                    C1557370qWK.LIZJ(key, channel, 0L, CleanStrategy.PUSH, 3);
                                                                }
                                                            } else if (versions != null && !versions.isEmpty()) {
                                                                File[] fileArrListFiles = new File(file, channel).listFiles(new FileFilter() { // from class: X.0qaH
                                                                    @Override // java.io.FileFilter
                                                                    public final boolean accept(File file2) {
                                                                        return file2.isDirectory();
                                                                    }
                                                                });
                                                                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    for (File file2 : fileArrListFiles) {
                                                                        try {
                                                                            arrayList.add(Long.valueOf(Long.valueOf(file2.getName()).longValue()));
                                                                        } catch (Exception e2) {
                                                                            CatcherTrace.reportThrowable(e2, "c.b.gec5.ut.ResVersionUtils", "getAllVersion", "java/lang/Exception", ProfileManager.VERSION);
                                                                        }
                                                                    }
                                                                    Iterator it = arrayList.iterator();
                                                                    while (it.hasNext()) {
                                                                        Long version = (Long) it.next();
                                                                        long jLongValue = versions.get(0).longValue();
                                                                        Intrinsics.checkExpressionValueIsNotNull(version, "version");
                                                                        if (jLongValue > version.longValue()) {
                                                                            str2 = channel;
                                                                            C1557370qWK.LIZJ(key, str2, version.longValue(), CleanStrategy.PUSH, 2);
                                                                        } else {
                                                                            str2 = channel;
                                                                        }
                                                                        channel = str2;
                                                                    }
                                                                }
                                                                C1557370qWK.LIZIZ(key, channel);
                                                            }
                                                        } else {
                                                            if (versions != null) {
                                                                Iterator<T> it2 = versions.iterator();
                                                                while (it2.hasNext()) {
                                                                    C1557370qWK.LIZJ(key, channel, ((Number) it2.next()).longValue(), CleanStrategy.PUSH, 1);
                                                                }
                                                            }
                                                            C1557370qWK.LIZIZ(key, channel);
                                                        }
                                                    }
                                                    i4 = 1;
                                                    i5 = 2;
                                                }
                                            }
                                        }
                                    }
                                    C1557550qWc.LIZIZ();
                                    return;
                                }
                                GeckoLogger.LIZ("[sync]return because clean info error");
                                C1559810qaG.LIZ(syncMsgModel, false);
                                return;
                            }
                            GeckoGlobalManager geckoGlobalManagerInst2 = GeckoGlobalManager.inst();
                            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst2, "GeckoGlobalManager.inst()");
                            if (!geckoGlobalManagerInst2.isGeckoEnable()) {
                                GeckoLogger.LIZ("[sync]return because gecko disable");
                                C1559810qaG.LIZ(syncMsgModel, false);
                                return;
                            }
                            SyncDataModel data4 = syncMsgModel.getData();
                            if (data4 != null && (checkUpdateInfo = data4.getCheckUpdateInfo()) != null && (config = checkUpdateInfo.getConfig()) != null && !config.isEmpty()) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry<String, SyncChannelModel> entry2 : config.entrySet()) {
                                    String key2 = entry2.getKey();
                                    GeckoGlobalManager geckoGlobalManagerInst3 = GeckoGlobalManager.inst();
                                    Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst3, "GeckoGlobalManager.inst()");
                                    if (!geckoGlobalManagerInst3.getAccessKeyDirs().containsKey(key2)) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("[sync]");
                                        sb2.append(key2);
                                        sb2.append(" not register");
                                        GeckoLogger.LIZ(StringBuilderCache.release(sb2));
                                    } else {
                                        List<String> channels = entry2.getValue().getChannels();
                                        if (channels != null && !channels.isEmpty()) {
                                            linkedHashMap.put(key2, new DeploymentsData(null, entry2.getValue().getChannels()));
                                        } else {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("[sync]");
                                            sb3.append(key2);
                                            sb3.append(" config is empty");
                                            GeckoLogger.LIZ(StringBuilderCache.release(sb3));
                                        }
                                    }
                                }
                                if (linkedHashMap.isEmpty()) {
                                    GeckoLogger.LIZ("[sync]return because deployments is empty");
                                    C1559810qaG.LIZ(syncMsgModel, false);
                                    return;
                                }
                                GeckoLogger.LIZ("[sync]handle check update message");
                                C1559810qaG.LIZ(syncMsgModel, true);
                                RequestBodyUpdate requestBodyUpdate = new RequestBodyUpdate(ReqType.BYTESYNC);
                                requestBodyUpdate.setDeployments(linkedHashMap);
                                requestBodyUpdate.initCustom(CollectionsKt___CollectionsKt.toList(linkedHashMap.keySet()));
                                requestBodyUpdate.getReqInfo().setSyncTaskId(syncMsgModel.getSyncTaskId());
                                requestBodyUpdate.initLocalVersionByDeployments();
                                C1559740qa9 c1559740qa9 = new C1559740qa9("", null, null, null, false, IESGurdUpdatePriority.HIGH, null, false, 990);
                                c1559740qa9.LIZ = false;
                                new UpdateRequest(requestBodyUpdate, c1559740qa9).LJFF();
                                return;
                            }
                            GeckoLogger.LIZ("[sync]return because config error");
                            C1559810qaG.LIZ(syncMsgModel, false);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.iesgurd.sy.SyncManager", "hme", "java/lang/Exception", ProfileManager.VERSION);
                            GeckoLogger.LIZ("[sync]message exception: " + e3.getMessage());
                        }
                    }
                }
            }
        });
        SyncSDK.registerBusiness(builder6.build());
        SyncBiz.Builder builder7 = new SyncBiz.Builder(((Number) this.c.getValue()).longValue());
        builder7.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.02Ma
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                Object objCreateFailure;
                ByteSyncInitTask byteSyncInitTask = this.a;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", System.currentTimeMillis() - byteSyncInitTask.b);
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_mall_get_bubble_data_duration", jSONObject, "com.ss.android.ugc.aweme.legoImp.task.ByteSyncInitTask", "com.ss.android.ugc.aweme.legoImp.task.ByteSyncInitTask$registerMallByteSync$mallBubbleBiz$1", "onDataUpdate", "(Lcom/bytedance/sync/interfaze/ISyncClient$Data;)V", "0");
                    C2209631BTi c2209631BTi = C2209631BTi.LIZIZ;
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    c2209631BTi.LJ(((Number) byteSyncInitTask.c.getValue()).longValue(), new String(data2, Charsets.UTF_8));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ByteSyncInitTask$registerMallByteSync$mallBubbleBiz$1", "odu", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                ByteSyncInitTask byteSyncInitTask2 = this.a;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALog.e("mall_message", "byteSync " + ((Number) byteSyncInitTask2.c.getValue()).longValue() + ' ' + thM1869exceptionOrNullimpl.getMessage());
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }
        });
        SyncSDK.registerBusiness(builder7.build());
        SyncBiz.Builder builder8 = new SyncBiz.Builder(64L);
        builder8.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.02MZ
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                Object objCreateFailure;
                try {
                    MallMessageSplitExperiment.LIZ.getClass();
                    if (MallMessageSplitExperiment.LIZ()) {
                        C2209631BTi c2209631BTi = C2209631BTi.LIZIZ;
                        byte[] data2 = data.data;
                        Intrinsics.checkNotNullExpressionValue(data2, "data");
                        c2209631BTi.LIZIZ(64L, new String(data2, Charsets.UTF_8));
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ByteSyncInitTask$registerMallByteSync$mallMessageBiz$1", "odu", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("byteSync ");
                    sb.append(64L);
                    sb.append(' ');
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    ALog.e("mall_message", StringBuilderCache.release(sb));
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }
        });
        SyncSDK.registerBusiness(builder8.build());
        WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
        if (wsServiceManager.getWsChannelBridgeService().isWsConnected()) {
            this.b = System.currentTimeMillis();
            C2209631BTi.LIZIZ.LIZ();
        } else {
            wsServiceManager.getWsChannelBridgeService().registerConnectStateListener(new WsStateListener() { // from class: X.11KK
                @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
                public void onReceiveConnectEvent(WsConnectState state) {
                    ConnectionState connectionState;
                    Intrinsics.checkNotNullParameter(state, "state");
                    ConnectEvent connectEvent = state.getConnectEvent();
                    if (connectEvent != null) {
                        connectionState = connectEvent.connectionState;
                    } else {
                        connectionState = null;
                    }
                    if (connectionState == ConnectionState.CONNECTED) {
                        this.a.b = System.currentTimeMillis();
                        C2209631BTi.LIZIZ.LIZ();
                        WsServiceManager.INSTANCE.getWsChannelBridgeService().unRegisterConnectStateListener(this);
                    }
                }
            });
        }
        if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe()) {
            j = 895;
        } else {
            j = 27;
        }
        SyncBiz.Builder builder9 = new SyncBiz.Builder(j);
        builder9.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.156M
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("byteSync data = ");
                sb.append(data.data);
                sb.append(", id = ");
                sb.append(j);
                CrashlyticsWrapper.log("nearbySync", StringBuilderCache.release(sb));
                C2401111IsM.LIZIZ.LLJI(data.data, new NearbySyncData(data.LJ, data.LIZJ, data.LIZLLL, System.currentTimeMillis()));
            }
        });
        final ISyncClient iSyncClientRegisterBusiness = SyncSDK.registerBusiness(builder9.build());
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        c2401111IsM.LLIIJI(new InterfaceC1005860cAn() { // from class: X.14aL
            @Override // X.InterfaceC1005860cAn
            public final boolean LIZ(Context context2, byte[] bArr) {
                C14ZY c14zyLIZ;
                if (context2 == null || (c14zyLIZ = iSyncClientRegisterBusiness.LIZ(context2, bArr)) == null) {
                    return false;
                }
                return c14zyLIZ.LIZ;
            }
        });
        SyncBiz.Builder builder10 = new SyncBiz.Builder(79L);
        builder10.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.156O
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("byteSync data = ");
                sb.append(data.data);
                sb.append(", id = ");
                sb.append(79L);
                CrashlyticsWrapper.log("nearbySync", StringBuilderCache.release(sb));
                C2401111IsM.LIZIZ.LLJI(data.data, new NearbySyncData(data.LJ, data.LIZJ, data.LIZLLL, System.currentTimeMillis()));
            }
        });
        final ISyncClient iSyncClientRegisterBusiness2 = SyncSDK.registerBusiness(builder10.build());
        c2401111IsM.LLLIIIL(new InterfaceC1005860cAn() { // from class: X.14aM
            @Override // X.InterfaceC1005860cAn
            public final boolean LIZ(Context context2, byte[] bArr) {
                C14ZY c14zyLIZ;
                if (context2 == null || (c14zyLIZ = iSyncClientRegisterBusiness2.LIZ(context2, bArr)) == null) {
                    return false;
                }
                return c14zyLIZ.LIZ;
            }
        });
        SyncBiz.Builder builder11 = new SyncBiz.Builder(81L);
        builder11.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.156N
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("byteSync data = ");
                sb.append(data.data);
                sb.append(", id = ");
                sb.append(81L);
                CrashlyticsWrapper.log("nearbySync", StringBuilderCache.release(sb));
                C2401111IsM.LIZIZ.LLJI(data.data, new NearbySyncData(data.LJ, data.LIZJ, data.LIZLLL, System.currentTimeMillis()));
            }
        });
        SyncSDK.registerBusiness(builder11.build());
        c2401111IsM.LLIIIZ();
        ByteSyncRegister.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_specact_common_ByteSyncRegister = MonsterSingleTon.com_ss_android_ugc_aweme_specact_common_ByteSyncRegister(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_specact_common_ByteSyncRegister, "ServiceManager.get().getServices(T::class.java)");
        Iterator it = CollectionsKt___CollectionsKt.toList(setCom_ss_android_ugc_aweme_specact_common_ByteSyncRegister).iterator();
        while (it.hasNext()) {
            SyncBiz syncBizLIZ = ((ByteSyncRegister) it.next()).LIZ();
            if (syncBizLIZ != null) {
                SyncSDK.registerBusiness(syncBizLIZ);
            }
        }
        SyncBiz.Builder builder12 = new SyncBiz.Builder(34L);
        builder12.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.156Q
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                IExternalUtilService utilService = IMProxy.get().getUtilService();
                byte[] data2 = data.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                String did = data.LIZ;
                Intrinsics.checkNotNullExpressionValue(did, "did");
                String uid = data.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(uid, "uid");
                utilService.LJ(data2, did, uid);
            }
        });
        SyncSDK.registerBusiness(builder12.build());
        if (C1855070yGU.LIZIZ.LIZJ().LJIIZILJ()) {
            SyncBiz.Builder builder13 = new SyncBiz.Builder(95L);
            builder13.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.14c3
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    InterfaceC1743910vNC interfaceC1743910vNCLJIIIIZZ = C1855070yGU.LIZIZ.LJIIIIZZ();
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    String did = data.LIZ;
                    Intrinsics.checkNotNullExpressionValue(did, "did");
                    String uid = data.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(uid, "uid");
                    interfaceC1743910vNCLJIIIIZZ.LJJIJ(data2, did, uid, data.LIZJ);
                }
            });
            SyncSDK.registerBusiness(builder13.build());
        }
        if (IMSecurityUtils.LIZIZ().LJFF()) {
            List<Integer> list = C814402zz.LIZ;
            if (LocalTest.get().enableBoe()) {
                j8 = 901;
            } else {
                j8 = 30;
            }
            SyncBiz.Builder builder14 = new SyncBiz.Builder(j8);
            builder14.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.156J
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    boolean z;
                    byte[] bArr = data.data;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("byteSync data = ");
                    if (bArr != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    CrashlyticsWrapper.log("skyEyeSync", StringBuilderCache.release(sb));
                    if (bArr != null) {
                        Lazy lazy = IMSecurityUtils.LIZ;
                        String str2 = data.LIZIZ;
                        if (str2 != null) {
                            IMSecurityUtils.LIZIZ().LJII(str2, bArr);
                        }
                    }
                }
            });
            SyncSDK.registerBusiness(builder14.build());
            IMSecurityUtils.LIZIZ().LIZIZ();
        }
        if (((Boolean) FeedbackByteSyncInitEnable.LIZ.getValue()).booleanValue()) {
            if (LocalTest.get().enableBoe()) {
                j7 = 1585;
            } else {
                j7 = 78;
            }
            SyncBiz.Builder builder15 = new SyncBiz.Builder(j7);
            builder15.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0j9k
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    boolean z;
                    byte[] bArr = data.data;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("byteSync data = ");
                    if (bArr != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    CrashlyticsWrapper.log("FeedbackSync", StringBuilderCache.release(sb));
                    if (bArr != null) {
                        C1260090imq.LIZ(data.LIZIZ, bArr);
                    }
                }
            });
            SyncSDK.registerBusiness(builder15.build());
        }
        if (LocalTest.get().enableBoe()) {
            ALog.i("ByteSyncInitTask", "init() 为boe, 注入boe的id");
            LIZJ(134);
            LIZJ(135);
        } else {
            ALog.i("ByteSyncInitTask", "init() 为线上online模式，注入online正常id");
            LIZJ(15);
            LIZJ(16);
        }
        C20466214vx c20466214vx = new C20466214vx("newcjpaysdk", new InterfaceC20466414vz() { // from class: X.14vw
            @Override // X.InterfaceC20466414vz
            public final void LIZ(C20466014vv data) {
                Intrinsics.checkNotNullParameter(data, "data");
                CJByteSync.LIZ.onReceiveGeneralByteSyncEvent(data.LIZ, data.LIZIZ, data.LIZJ, data.LIZLLL, data.LJ, data.LJFF);
            }
        });
        C20465914vu.LJI.getClass();
        C20465914vu.LIZ(c20466214vx);
        C20465914vu.LIZIZ = LocalTest.get().enableBoe();
        C20465914vu.LIZ = new C20340214bd();
        C20465914vu.LIZJ = new C20466614w1(new InterfaceC20466714w2() { // from class: X.14w3
            @Override // X.InterfaceC20466714w2
            public final void LIZ(JSONObject category, JSONObject metric, JSONObject extra) {
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(metric, "metric");
                Intrinsics.checkNotNullParameter(extra, "extra");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("category = ");
                sb.append(category);
                sb.append(", metric = ");
                sb.append(metric);
                sb.append(", extra = ");
                sb.append(extra);
                ALog.d("GenPushChl", StringBuilderCache.release(sb));
                ApmAgent.monitorEvent("common_push", category, metric, extra);
            }
        });
        if (!C20465914vu.LJFF && (interfaceC20340614bh = C20465914vu.LIZ) != 0) {
            interfaceC20340614bh.LIZ(C20465914vu.LIZIZ, new InterfaceC20340414bf() { // from class: X.14vt
                /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00fe  */
                /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
                @Override // X.InterfaceC20340414bf
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(X.C20340714bi r24) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 398
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20465814vt.LIZ(X.14bi):void");
                }
            });
            C20465914vu.LJFF = true;
        }
        final IMiniAppPlatformService iMiniAppPlatformServiceLIZ = MiniAppPlatformServiceImpl.LIZ();
        if (LocalTest.get().enableBoe()) {
            j2 = 907;
        } else {
            j2 = 43;
        }
        SyncBiz.Builder builder16 = new SyncBiz.Builder(j2);
        builder16.LIZIZ = new ICommonParamProvider() { // from class: X.14TT
            @Override // com.bytedance.sync.ICommonParamProvider
            public final Map<String, String> getCommonParams() {
                return iMiniAppPlatformServiceLIZ.getByteSyncCommonParams();
            }
        };
        builder16.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.14Th
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                iMiniAppPlatformServiceLIZ.handleByteSyncData(data);
            }
        });
        SyncSDK.registerBusiness(builder16.build());
        SyncBiz.Builder builder17 = new SyncBiz.Builder(48L);
        builder17.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0WQp
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                byte[] data2 = data.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                EventBusWrapper.post(new C470510IQk(new String(data2, Charsets.UTF_8)));
            }
        });
        SyncSDK.registerBusiness(builder17.build());
        SyncBiz.Builder builder18 = new SyncBiz.Builder(66L);
        builder18.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0WFP
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                try {
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    JSONObject jSONObject = new JSONObject(new String(data2, Charsets.UTF_8));
                    AccountProxyService.loginService().LIZ(jSONObject.optString("open_url"), jSONObject.optString("token"));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.ByteSyncInitTask$initByteSyncSdk$pushVerifyBiz$1", "odu", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        SyncSDK.registerBusiness(builder18.build());
        SyncBiz.Builder builder19 = new SyncBiz.Builder(71L);
        builder19.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0aCb
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                byte[] data2 = data.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                String str2 = new String(data2, Charsets.UTF_8);
                if (C013F.LIZ) {
                    ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
                    if (iSearchServiceLIZ != null) {
                        iSearchServiceLIZ.LLIILII(str2);
                        return;
                    }
                    return;
                }
                EventBusWrapper.post(new C470520IQl(str2));
            }
        });
        SyncSDK.registerBusiness(builder19.build());
        SyncBiz.Builder builder20 = new SyncBiz.Builder(60L);
        builder20.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.02MR
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                C1IUN c1iun = C1IUN.LIZJ;
                byte[] data2 = data.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                c1iun.LLJLL(new String(data2, Charsets.UTF_8));
            }
        });
        SyncSDK.registerBusiness(builder20.build());
        if (!SearchFeedMiddlePagePoiToastOptimizationInfoExp.INSTANCE.getConfig().getEnable() || ComplianceServiceProvider.businessService().isGuestMode()) {
            SyncBiz.Builder builder21 = new SyncBiz.Builder(70L);
            builder21.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0hcG
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    C1169150gQA.LIZ(new String(data2, Charsets.UTF_8), false);
                }
            });
            SyncSDK.registerBusiness(builder21.build());
        }
        if (MsgReachFrameConfigAB.LIZ()) {
            SyncBiz.Builder builder22 = new SyncBiz.Builder(120L);
            builder22.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.156U
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    C2248621Csz c2248621Csz = IMsgReachService.l1;
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    c2248621Csz.LJ(new String(data2, Charsets.UTF_8));
                }
            });
            SyncSDK.registerBusiness(builder22.build());
            SyncBiz.Builder builder23 = new SyncBiz.Builder(121L);
            builder23.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.156V
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    C2248621Csz c2248621Csz = IMsgReachService.l1;
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    c2248621Csz.LJ(new String(data2, Charsets.UTF_8));
                }
            });
            SyncSDK.registerBusiness(builder23.build());
        }
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            if (LocalTest.get().enableBoe()) {
                j6 = 981;
            } else {
                j6 = 46;
            }
            SyncBiz.Builder builder24 = new SyncBiz.Builder(j6);
            builder24.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.156T
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    Hive.INSTANCE.getClass();
                    IClassroomOuterService iClassroomOuterService = (IClassroomOuterService) Hive.LIZIZ(IClassroomOuterService.class);
                    if (iClassroomOuterService != null) {
                        byte[] bArr = data.data;
                        String did = data.LIZ;
                        Intrinsics.checkNotNullExpressionValue(did, "did");
                        String uid = data.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(uid, "uid");
                        iClassroomOuterService.handleByteSyncMessage(bArr, did, uid, data.LIZJ);
                    }
                }
            });
            callResult2.value = SyncSDK.registerBusiness(builder24.build());
        }
        callScope2.getCallResult();
        final InterfaceC20341614br profileSyncHelper = ProfileServiceImpl.LIZ().getProfileSyncHelper();
        if (profileSyncHelper != null) {
            profileSyncHelper.LIZIZ();
            SyncBiz.Builder builder25 = new SyncBiz.Builder(1648L);
            builder25.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.14bq
                @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                public final void onDataUpdate(ISyncClient.Data data) {
                    InterfaceC20341614br interfaceC20341614br = profileSyncHelper;
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    interfaceC20341614br.LIZ(new String(data2, Charsets.UTF_8));
                }
            });
            SyncSDK.registerBusiness(builder25.build());
        }
        SyncBiz.Builder builder26 = new SyncBiz.Builder(86L);
        builder26.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0j9j
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                byte[] data2 = data.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                C0ITO.LIZ.LIZ().post(new ARunnableS41S1000000_27(new String(data2, Charsets.UTF_8), 4));
            }
        });
        SyncSDK.registerBusiness(builder26.build());
        if (HomeSyncMsgServiceImpl.LJ().LIZIZ()) {
            Map<String, InterfaceC852610XQa> mapLIZJ = HomeSyncMsgServiceImpl.LJ().LIZJ();
            ArrayList arrayList = new ArrayList(mapLIZJ.size());
            Iterator<Map.Entry<String, InterfaceC852610XQa>> it2 = mapLIZJ.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().getValue());
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                final InterfaceC852610XQa interfaceC852610XQa = (InterfaceC852610XQa) it3.next();
                SyncBiz.Builder builder27 = new SyncBiz.Builder(interfaceC852610XQa.LIZ());
                builder27.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0XSs
                    @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
                    public final void onDataUpdate(ISyncClient.Data data) {
                        Object objCreateFailure;
                        InterfaceC852610XQa interfaceC852610XQa2 = interfaceC852610XQa;
                        try {
                            IHomeSyncMsgService iHomeSyncMsgServiceLJ = HomeSyncMsgServiceImpl.LJ();
                            byte[] data2 = data.data;
                            Intrinsics.checkNotNullExpressionValue(data2, "data");
                            iHomeSyncMsgServiceLJ.LIZ(interfaceC852610XQa2, new String(data2, Charsets.UTF_8));
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ByteSyncInitTask$registerHomepageBusiness$2$homepageBiz$1", "odu", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            ALog.e("Home-ByteSync-ReceiveMsg", thM1869exceptionOrNullimpl);
                            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "HomeByteSyncMsg");
                        }
                    }
                });
                SyncSDK.registerBusiness(builder27.build());
            }
        }
        final C561650Ltg c561650Ltg = C561650Ltg.LIZIZ;
        SyncBiz.Builder builder28 = new SyncBiz.Builder(c561650Ltg.LIZ());
        builder28.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0WFO
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                C561650Ltg c561650Ltg2 = c561650Ltg;
                byte[] data2 = data.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                c561650Ltg2.LIZLLL(new String(data2, Charsets.UTF_8));
            }
        });
        SyncSDK.registerBusiness(builder28.build());
        if (LocalTest.get().enableBoe()) {
            j3 = 2631;
        } else {
            j3 = 96;
        }
        SyncBiz.Builder builder29 = new SyncBiz.Builder(j3);
        builder29.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.14ab
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                CJCcm cJCcm = CJCcm.INSTANCE;
                byte[] data2 = data.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                cJCcm.onReceiveByteSyncEvent(new String(data2, Charsets.UTF_8), data.LIZJ, data.LIZLLL, data.LJ, data.LJFF);
            }
        });
        SyncSDK.registerBusiness(builder29.build());
        if (LocalTest.get().enableBoe()) {
            j4 = 3008;
        } else {
            j4 = 115;
        }
        SyncBiz.Builder builder30 = new SyncBiz.Builder(j4);
        builder30.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.14ac
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                CJFkm cJFkm = CJFkm.INSTANCE;
                byte[] data2 = data.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                cJFkm.onReceiveByteSyncEvent(new String(data2, Charsets.UTF_8), data.LIZJ, data.LIZLLL, data.LJ, data.LJFF);
            }
        });
        SyncSDK.registerBusiness(builder30.build());
        if (LocalTest.get().enableBoe()) {
            j5 = 3019;
        } else {
            j5 = 123;
        }
        SyncBiz.Builder builder31 = new SyncBiz.Builder(j5);
        builder31.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.14bj
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                CJSecurityLock cJSecurityLock = CJSecurityLock.INSTANCE;
                byte[] data2 = data.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                cJSecurityLock.onReceiveByteSyncEvent(new String(data2, Charsets.UTF_8), data.LIZJ, data.LIZLLL, data.LJ, data.LJFF);
            }
        });
        SyncSDK.registerBusiness(builder31.build());
        SyncBiz.Builder builder32 = new SyncBiz.Builder(this.a);
        builder32.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.156W
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                ITripByteSync tripByteSync;
                ICJTripService iCJTripService = (ICJTripService) CJServiceManagerKt.getCJService(ICJTripService.class);
                if (iCJTripService != null) {
                    tripByteSync = iCJTripService.getTripByteSync();
                } else {
                    tripByteSync = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tripByteSync = ");
                sb.append(tripByteSync);
                ALog.i("ByteSyncInitTask", StringBuilderCache.release(sb));
                if (tripByteSync != null) {
                    ByteSyncData byteSyncData = new ByteSyncData();
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    byteSyncData.setData(data2);
                    byteSyncData.setDid(data.LIZ);
                    byteSyncData.setUid(data.LIZIZ);
                    byteSyncData.setPublishTimeStamp(data.LIZJ);
                    byteSyncData.setReceiveTimeStamp(data.LIZLLL);
                    byteSyncData.setCursor(data.LJ);
                    byteSyncData.setTopic(data.LJFF);
                    byteSyncData.setMsgId(data.LJI);
                    tripByteSync.onDataUpdate(byteSyncData);
                }
            }
        });
        SyncSDK.registerBusiness(builder32.build());
    }
}
