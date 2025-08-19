package com.tt.miniapp.guide;

import X.C2227361Bzn;
import X.InterfaceC2227461Bzx;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.security.censor.InfoCensorService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.guide.RevisitGuideConstant;
import com.tt.miniapp.guide.entity.GuideComponentToastInfo;
import com.tt.miniapp.guide.entity.GuideCondition;
import com.tt.miniapp.guide.entity.GuideConditionResult;
import com.tt.miniapp.guide.entity.GuideConditionStore;
import com.tt.miniapp.guide.entity.GuidePopupInfo;
import com.tt.miniapp.guide.entity.GuideUploadUseInfoResult;
import com.tt.miniapp.guide.entity.RealTimeGuideConditionResult;
import com.tt.miniapp.guide.judgment.AdRequestJudgement;
import com.tt.miniapp.guide.judgment.CollectJudgment;
import com.tt.miniapp.guide.judgment.IConditionJudgment;
import com.tt.miniapp.guide.judgment.PaySuccessJudgement;
import com.tt.miniapp.guide.judgment.ServerJudgement;
import com.tt.miniapp.guide.judgment.SpecificSceneExitJudgement;
import com.tt.miniapp.guide.judgment.UseTimeJudgement;
import com.tt.miniapp.guide.requester.RevisitGuideRequester;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.userecord.UsedRecordContextService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class RevisitGuideHandlerV2 {
    public static final Companion Companion = new Companion();
    public static final Map<Integer, IConditionJudgment> judgementMap = MapsKt__MapsKt.mapOf(TuplesKt.to(1, new CollectJudgment()), TuplesKt.to(2, new UseTimeJudgement()), TuplesKt.to(3, new AdRequestJudgement()), TuplesKt.to(4, new ServerJudgement()), TuplesKt.to(5, new SpecificSceneExitJudgement()), TuplesKt.to(6, new PaySuccessJudgement()));
    public boolean alreadyPreloadLynx;
    public final BdpAppContext appContext;
    public final AtomicInteger conditionLoopTaskId;
    public final ConcurrentHashMap<String, GuideCondition> conditionMap;
    public final Lazy conditionStore$delegate;
    public final Map<String, Triple<String, String, String>> developerWindowInfoMap;
    public final AtomicInteger loopTaskId;
    public volatile CountDownLatch popupSchemaLatch;
    public final Lazy requester$delegate;
    public long showDialogTime;
    public final Lazy spV2$delegate;

    public static final class Companion {
    }

    public interface IpcRequestCallbackAdapter extends BdpRequestCallback, BdpResponseListener {
    }

    public final void updateCollectSuccess() {
        processPreloadLynx();
    }

    public final void updateGuideCondition() {
        queryAwemeSideMenuStatus();
    }

    private final void beforeUploadUseInfo() {
        RevisitGuideUtilV2.INSTANCE.isAwemeSideMenuInMainPage(new Function1<Boolean, Unit>() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2.beforeUploadUseInfo.1
            public void invoke(boolean z) {
                RevisitGuideHandlerV2.this.uploadUseInfoOld(z);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }
        });
    }

    private final RevisitGuideRequester getRequester() {
        return (RevisitGuideRequester) this.requester$delegate.getValue();
    }

    private final void onDestroy() {
        this.conditionMap.clear();
        this.developerWindowInfoMap.clear();
    }

    public final GuideConditionStore getConditionStore() {
        return (GuideConditionStore) this.conditionStore$delegate.getValue();
    }

    public final SharedPreferences getSpV2() {
        return (SharedPreferences) this.spV2$delegate.getValue();
    }

    public final void queryAwemeSideMenuStatus() {
        RevisitGuideUtilV2.INSTANCE.isAwemeSideMenuInMainPage(new Function1<Boolean, Unit>() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2.queryAwemeSideMenuStatus.1
            public void invoke(boolean z) {
                RevisitGuideHandlerV2.this.queryGuideCondition(z);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }
        });
    }

    public final void updatePaySuccessTimes() {
        getConditionStore().getPaySuccessTimes().getAndIncrement();
        processPreloadLynx();
    }

    public final void updateShowAdTimes() {
        getConditionStore().getShowedAdTimes().getAndIncrement();
        processPreloadLynx();
    }

    private final void clearLoopQuery() {
        if (this.loopTaskId.get() != 0) {
            BdpPool.cancelTask(this.loopTaskId.get());
            this.loopTaskId.set(0);
        }
    }

    private final String getUploadFromSource() {
        if (RevisitGuideUtil.INSTANCE.getShowCaptionLaunchFromList(this.appContext).contains(this.appContext.getAppInfo().getLaunchFrom())) {
            return "feed";
        }
        return "other";
    }

    private final int getFromSource() {
        String launchFrom = this.appContext.getAppInfo().getLaunchFrom();
        switch (launchFrom.hashCode()) {
            case -485371922:
                if (!launchFrom.equals("homepage")) {
                    return 0;
                }
                return 3;
            case 266639381:
                if (!launchFrom.equals("personal_homepage_mp")) {
                    return 0;
                }
                return 1;
            case 516718366:
                if (!launchFrom.equals("setting_page")) {
                    return 0;
                }
                return 2;
            case 1064821797:
                if (!launchFrom.equals("feed_card_landing_page")) {
                    return 0;
                }
                return 4;
            default:
                return 0;
        }
    }

    private final Map<String, String> getCommonRequestParams() throws JSONException {
        AppbrandSinglePage currentPage;
        HashMap map = new HashMap();
        String appId = this.appContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        map.put(Constants.APP_ID, appId);
        map.put("award_version", "true");
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(this.appContext.getAppInfo().getAppId());
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceI…ntext.appInfo.getAppId())");
        map.put("device_id", deviceId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("revisit_guidance_exp_param", "v5");
        int i = 1;
        jSONObject.put("interception_component", true);
        jSONObject.put("revisit_guide_version", 1);
        jSONObject.put("launch_from", this.appContext.getAppInfo().getLaunchFrom());
        jSONObject.put(Scene.SCENE_SERVICE, this.appContext.getAppInfo().getScene());
        jSONObject.put("entrance_from", this.appContext.getAppInfo().getEntranceForm());
        jSONObject.put("location", this.appContext.getAppInfo().getLocation());
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow == null || (currentPage = topNormalViewWindow.getCurrentPage()) == null || currentPage.getState() != -4) {
            i = -1;
        }
        jSONObject.put("x_screen_launch", i);
        jSONObject.put("start_timestamp", getConditionStore().getLaunchTimestamp().get() / 1000);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
        map.put("biz_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return map;
    }

    private final void processPreloadLynx() {
        if (!RevisitGuideUtil.INSTANCE.canPreloadLynx(this.appContext)) {
            BdpLogger.i("RevisitGuideHandlerV2", "canPreloadLynx fail");
            return;
        }
        if (this.alreadyPreloadLynx) {
            return;
        }
        if (getConditionStore().getConditionResult() == null) {
            BdpLogger.i("RevisitGuideHandlerV2", "processPreloadLynx:returned, condition result empty!");
            return;
        }
        GuideCondition guideConditionFirstMatchedAwardCondition = firstMatchedAwardCondition(false);
        if (guideConditionFirstMatchedAwardCondition == null) {
            BdpLogger.i("RevisitGuideHandlerV2", "processPreloadLynx:returned,no matched award condition!");
            return;
        }
        try {
            String extraData = guideConditionFirstMatchedAwardCondition.getExtraData();
            if (extraData == null) {
                extraData = "";
            }
            JSONObject jSONObject = new JSONObject(extraData);
            boolean zOptBoolean = jSONObject.optBoolean("use_lynx", false);
            String lynxSchema = jSONObject.optString("lynx_schema");
            if (zOptBoolean && !TextUtils.isEmpty(lynxSchema)) {
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processPreloadLynx, schema:");
                    sb.append(lynxSchema);
                    BdpLogger.d("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
                }
                IBdpService service = BdpManager.getInst().getService(BdpBulletService.class);
                Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(BdpBulletService::class.java)");
                Intrinsics.checkNotNullExpressionValue(lynxSchema, "lynxSchema");
                BdpBulletService.DefaultImpls.preloadAndPrefetch$default((BdpBulletService) service, "RevisitGuideHandlerV2", 0, lynxSchema, null, 10, null);
                this.alreadyPreloadLynx = true;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.rev6", "prprely", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shouldInterceptExit:json error, ");
            sb2.append(e);
            BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
        }
    }

    public final void processLaunchSchema() {
        String strOptString;
        JSONObject bdpLog;
        if (this.appContext.isDestroyed()) {
            BdpLogger.i("RevisitGuideHandlerV2", "processLaunchSchema:canceled, app destroyed!");
            return;
        }
        SchemaInfo schemeInfo = this.appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return;
        }
        List<String> popupSchemaLaunchFromList = RevisitGuideUtil.INSTANCE.getPopupSchemaLaunchFromList(this.appContext);
        if (!popupSchemaLaunchFromList.isEmpty() && popupSchemaLaunchFromList.contains(this.appContext.getAppInfo().getLaunchFrom())) {
            if (Intrinsics.areEqual(schemeInfo.getCustomField("bdp_launch_type", ""), "restart")) {
                BdpLogger.i("RevisitGuideHandlerV2", "processLaunchSchema:canceled, launchType invalid!");
                return;
            }
            final String customField = schemeInfo.getCustomField("popup_schema", "");
            if (StringsKt__StringsKt.isBlank(customField)) {
                BdpLogger.i("RevisitGuideHandlerV2", "processLaunchSchema:canceled, popupSchema empty!");
                return;
            }
            SchemaInfo schemeInfo2 = this.appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo2 != null && (bdpLog = schemeInfo2.getBdpLog()) != null) {
                strOptString = bdpLog.optString("mini_lynx_entry_from");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, "im_coupon")) {
                BdpLogger.i("RevisitGuideHandlerV2", "processLaunchSchema:canceled, im_coupon in big app version");
                return;
            }
            this.popupSchemaLatch = new CountDownLatch(1);
            if (this.appContext.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
                BdpLogger.i("RevisitGuideHandlerV2", "processLaunchSchema:canceled, app stopped!");
                try {
                    CountDownLatch countDownLatch = this.popupSchemaLatch;
                    if (countDownLatch != null) {
                        countDownLatch.await();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.rev6", "prlausc", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            RouterService routerService = (RouterService) this.appContext.getService(RouterService.class);
            Uri uri = Uri.parse(customField);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(popupSchema)");
            routerService.openSchema(new RouterService.OpenSchemaEntity(uri, true, true), new ExtendOperateListener<OpenSchemaError>() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2.processLaunchSchema.1
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public void onSuccess() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processLaunchSchema: openSchema success,");
                    sb.append(customField);
                    BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processLaunchSchema: openSchema fail, ");
                    sb.append(operateResult.getErrMsg());
                    BdpLogger.e("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                    onBusinessError((OpenSchemaError) r1, (ExtendOperateResult<OpenSchemaError>) extendOperateResult);
                }

                public void onBusinessError(OpenSchemaError failType, ExtendOperateResult<OpenSchemaError> operateResult) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processLaunchSchema: openSchema fail, ");
                    sb.append(failType);
                    sb.append(", ");
                    sb.append(operateResult.getErrMsg());
                    BdpLogger.e("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
                }
            });
            this.popupSchemaLatch = null;
            return;
        }
        BdpLogger.i("RevisitGuideHandlerV2", "processLaunchSchema:canceled, app launchFrom not matched!");
    }

    private final GuideCondition firstMatchedAwardCondition(boolean z) {
        return replaceDeveloperWindowInfo((GuideCondition) CollectionsKt___CollectionsKt.firstOrNull((List) matchedAwardConditions(z)));
    }

    public final void updateUseDuration(long j) {
        getConditionStore().getUseDuration().getAndAdd(j);
    }

    public final void dealGuidConditionResult(GuideConditionResult guideConditionResult) {
        if (guideConditionResult == null) {
            return;
        }
        getConditionStore().updateConditionResult(guideConditionResult);
        processPreloadLynx();
        loopQueryGuideCondition(guideConditionResult.getGuidanceInterval());
        loopQueryRealtimeGuideCondition(guideConditionResult.getRealTimeInterval());
    }

    public final void dealRealTimeGuidConditionResult(RealTimeGuideConditionResult realTimeGuideConditionResult) {
        if (realTimeGuideConditionResult == null) {
            return;
        }
        getConditionStore().updateRealTimeConditionResult(realTimeGuideConditionResult);
        loopQueryRealtimeGuideCondition(realTimeGuideConditionResult.getNextRequestInterval());
    }

    private final void loopQueryRealtimeGuideCondition(final long j) {
        if (this.appContext.isDestroyed()) {
            BdpLogger.i("RevisitGuideHandlerV2", "loopQueryRealtimeGuideInfo:canceled, app destroyed!");
            return;
        }
        clearLoopQuery();
        if (j <= 0) {
            BdpLogger.i("RevisitGuideHandlerV2", "loopQueryRealtimeGuideInfo:canceled, interval valid!");
        } else {
            this.loopTaskId.set(BdpPool.postLogic(j, new Runnable() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2.loopQueryRealtimeGuideCondition.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    RevisitGuideHandlerV2.this.delayQueryRealtimeGuideCondition(j);
                }
            }));
        }
    }

    public final void dealUploadUseInfoResult(GuideUploadUseInfoResult guideUploadUseInfoResult) {
        GuideComponentToastInfo componentToast;
        if (guideUploadUseInfoResult != null && (componentToast = guideUploadUseInfoResult.getComponentToast()) != null) {
            BdpLogger.i("RevisitGuideHandlerV2", "showAwemeSideMenuCaption: start");
            RevisitGuideUtilV2.INSTANCE.showAwemeSideMenuCaption(componentToast, new ALambdaS931S0100000_47(this, 118));
        }
    }

    public final boolean onLaunch(boolean z) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.nonCancel();
        builder.onCPU();
        builder.delayed(1500L, TimeUnit.MILLISECONDS);
        builder.runnable(new ALambdaS878S0100000_47(this, 296));
        builder.build().start();
        updateLaunchTimestamp(System.currentTimeMillis(), z);
        BdpPool.execute(new ALambdaS878S0100000_47(this, 297));
        return true;
    }

    public final void stateChanged(LifecycleOwner source) {
        CountDownLatch countDownLatch;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            onDestroy();
        }
        if (this.popupSchemaLatch != null && source.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            CountDownLatch countDownLatch2 = this.popupSchemaLatch;
            if ((countDownLatch2 != null && countDownLatch2.getCount() == 0) || (countDownLatch = this.popupSchemaLatch) == null) {
                return;
            }
            countDownLatch.countDown();
        }
    }

    public RevisitGuideHandlerV2(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.spV2$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 299));
        this.conditionStore$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS345S0000000_47.get$arr$(126));
        this.requester$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 298));
        this.conditionMap = new ConcurrentHashMap<>();
        this.developerWindowInfoMap = new LinkedHashMap();
        this.loopTaskId = new AtomicInteger();
        this.conditionLoopTaskId = new AtomicInteger();
    }

    public final void delayQueryRealtimeGuideCondition(long j) throws JSONException {
        if (this.appContext.isDestroyed()) {
            BdpLogger.i("RevisitGuideHandlerV2", "delayQueryRealtimeGuideCondition:canceled, app destroyed!");
            return;
        }
        if (this.appContext.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
            BdpLogger.i("RevisitGuideHandlerV2", "delayQueryRealtimeGuideCondition:canceled, app stopped, retry!");
            loopQueryRealtimeGuideCondition(j);
            return;
        }
        Map<String, String> commonRequestParams = getCommonRequestParams();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loopQueryRealtimeGuideInfo:data=");
        sb.append(commonRequestParams);
        BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
        doRequestGet("https://api.amemv.com/aweme/v2/microapp/revisit_guidance/real_time_condition/", commonRequestParams, new IpcRequestCallbackAdapter() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2$delayQueryRealtimeGuideCondition$callback$1
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onStart(int i) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loopQueryRealtimeGuideInfo:requestId=");
                sb2.append(i);
                BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public void onResponse(BdpResponse bdpResponse) {
                RealTimeGuideConditionResult realTimeGuideConditionResult = null;
                if (bdpResponse != null) {
                    try {
                        realTimeGuideConditionResult = (RealTimeGuideConditionResult) GsonProtectorUtils.fromJson(new Gson(), bdpResponse.getStringBody(), RealTimeGuideConditionResult.class);
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideHandlerV2$delayQueryRealtimeGuideCondition$callback$1", "ores1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loopQueryRealtimeGuideInfo: json error");
                        sb2.append(e.getMessage());
                        BdpLogger.e("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
                    }
                }
                this.this$0.dealRealTimeGuidConditionResult(realTimeGuideConditionResult);
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onCancel(int i, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loopQueryRealtimeGuideInfo:onCancel,requestId=");
                sb2.append(i);
                BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                RealTimeGuideConditionResult realTimeGuideConditionResult;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loopQueryRealtimeGuideInfo:onFinish=");
                sb2.append(i);
                BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
                try {
                    realTimeGuideConditionResult = (RealTimeGuideConditionResult) GsonProtectorUtils.fromJson(new Gson(), response.stringBody(), RealTimeGuideConditionResult.class);
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideHandlerV2$delayQueryRealtimeGuideCondition$callback$1", "ofin1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("loopQueryRealtimeGuideInfo: json error");
                    sb3.append(e.getMessage());
                    BdpLogger.e("RevisitGuideHandlerV2", StringBuilderCache.release(sb3));
                    realTimeGuideConditionResult = null;
                }
                this.this$0.dealRealTimeGuidConditionResult(realTimeGuideConditionResult);
            }
        });
    }

    public final void loopQueryGuideCondition(final long j) {
        if (this.appContext.isDestroyed()) {
            BdpLogger.i("RevisitGuideHandlerV2", "loopQueryGuideCondition:canceled, app destroyed!");
            return;
        }
        if (this.conditionLoopTaskId.get() != 0) {
            BdpPool.cancelTask(this.conditionLoopTaskId.get());
            this.conditionLoopTaskId.set(0);
        }
        if (j <= 0) {
            BdpLogger.i("RevisitGuideHandlerV2", "loopQueryGuideCondition:canceled, interval valid!");
        } else {
            this.conditionLoopTaskId.set(BdpPool.postLogic(j, new Runnable() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2.loopQueryGuideCondition.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (RevisitGuideHandlerV2.this.appContext.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
                        BdpLogger.i("RevisitGuideHandlerV2", "loopQueryGuideCondition:canceled, app stopped, retry!");
                        RevisitGuideHandlerV2.this.loopQueryGuideCondition(j);
                    } else {
                        RevisitGuideHandlerV2.this.queryAwemeSideMenuStatus();
                    }
                }
            }));
        }
    }

    public final void queryGuideCondition(boolean z) {
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(getCommonRequestParams());
        mutableMap.put("has_home_sidebar", String.valueOf(z));
        mutableMap.put("from_source", String.valueOf(getFromSource()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryRevisitGuideInfo:data=");
        sb.append(mutableMap);
        BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
        doRequestGet("https://api.amemv.com/aweme/v2/microapp/revisit_guidance/condition/", mutableMap, new IpcRequestCallbackAdapter() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2$queryGuideCondition$callback$1
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onStart(int i) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("queryRevisitGuideInfo:requestId=");
                sb2.append(i);
                BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public void onResponse(BdpResponse bdpResponse) {
                GuideConditionResult guideConditionResult = null;
                if (bdpResponse != null) {
                    try {
                        guideConditionResult = (GuideConditionResult) GsonProtectorUtils.fromJson(new Gson(), bdpResponse.getStringBody(), GuideConditionResult.class);
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideHandlerV2$queryGuideCondition$callback$1", "ores1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("queryRevisitGuideInfo: json error");
                        sb2.append(e.getMessage());
                        BdpLogger.e("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
                    }
                }
                this.this$0.dealGuidConditionResult(guideConditionResult);
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onCancel(int i, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("queryRevisitGuideInfo:onCancel,requestId=");
                sb2.append(i);
                BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                GuideConditionResult guideConditionResult;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.isSuccessful()) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("queryRevisitGuideInfo:onFinish=");
                sb2.append(i);
                BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
                try {
                    guideConditionResult = (GuideConditionResult) GsonProtectorUtils.fromJson(new Gson(), response.stringBody(), GuideConditionResult.class);
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideHandlerV2$queryGuideCondition$callback$1", "ofin1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("queryRevisitGuideInfo: json error");
                    sb3.append(e.getMessage());
                    BdpLogger.e("RevisitGuideHandlerV2", StringBuilderCache.release(sb3));
                    guideConditionResult = null;
                }
                this.this$0.dealGuidConditionResult(guideConditionResult);
            }
        });
    }

    private final GuideCondition replaceDeveloperWindowInfo(GuideCondition guideCondition) {
        Triple<String, String, String> triple;
        String currentPagePath = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
        if (guideCondition == null) {
            return null;
        }
        if (Intrinsics.areEqual(guideCondition.getName(), "credit_scene_exit") && currentPagePath != null && (triple = this.developerWindowInfoMap.get(currentPagePath)) != null) {
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("replace window info: ");
                sb.append(triple);
                BdpLogger.d("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
            }
            String first = triple.getFirst();
            if (first != null && (!StringsKt__StringsKt.isBlank(first))) {
                guideCondition.setImageUrl(first);
            }
            String second = triple.getSecond();
            if (second != null && (!StringsKt__StringsKt.isBlank(second))) {
                guideCondition.setTitle(second);
            }
            String third = triple.getThird();
            if (third != null && (!StringsKt__StringsKt.isBlank(third))) {
                guideCondition.setSubTitle(third);
            }
        }
        return guideCondition;
    }

    public final void uploadUseInfoOld(boolean z) {
        boolean z2;
        RevisitGuideUtil revisitGuideUtil = RevisitGuideUtil.INSTANCE;
        long showCaptionDayInterval = revisitGuideUtil.getShowCaptionDayInterval(this.appContext);
        long showCaptionDayTotalCnt = revisitGuideUtil.getShowCaptionDayTotalCnt(this.appContext);
        long showCaptionTotalCnt = revisitGuideUtil.getShowCaptionTotalCnt(this.appContext);
        RevisitGuideUtilV2 revisitGuideUtilV2 = RevisitGuideUtilV2.INSTANCE;
        if (revisitGuideUtilV2.isPassedSideBarCaptionDayInterval(getSpV2(), showCaptionDayInterval) && revisitGuideUtilV2.isReachedSideBarCaptionDayCnt(getSpV2(), showCaptionDayTotalCnt) && revisitGuideUtilV2.isReachedSideBarCaptionTotalCount(getSpV2(), showCaptionTotalCnt)) {
            z2 = true;
        } else {
            z2 = false;
        }
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(getCommonRequestParams());
        mutableMap.put("timestamp", String.valueOf(getConditionStore().getLaunchTimestamp().get() / 1000));
        mutableMap.put("use_duration", String.valueOf(getConditionStore().getUseDuration().get()));
        mutableMap.put("show_ad_times", String.valueOf(getConditionStore().getShowedAdTimes().get()));
        mutableMap.put("has_sidebar", String.valueOf(z));
        mutableMap.put("from_source", getUploadFromSource());
        mutableMap.put("need_component_toast", String.valueOf(z2));
        mutableMap.put("type", ProfileManager.VERSION);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadUseInfo:data=");
        sb.append(mutableMap);
        BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
        doRequestGet("https://api.amemv.com/aweme/v2/microapp/revisit_guidance/upload_using_info/", mutableMap, new IpcRequestCallbackAdapter() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2.uploadUseInfoOld.1
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onStart(int i) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadUseInfo:requestId=");
                sb2.append(i);
                BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public void onResponse(BdpResponse bdpResponse) {
                GuideUploadUseInfoResult guideUploadUseInfoResult = null;
                if (bdpResponse != null) {
                    try {
                        guideUploadUseInfoResult = (GuideUploadUseInfoResult) GsonProtectorUtils.fromJson(new Gson(), bdpResponse.getStringBody(), GuideUploadUseInfoResult.class);
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideHandlerV2$uploadUseInfoOld$1", "ores1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("uploadUseInfo: json error");
                        sb2.append(e.getMessage());
                        BdpLogger.e("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
                    }
                }
                RevisitGuideHandlerV2.this.dealUploadUseInfoResult(guideUploadUseInfoResult);
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onCancel(int i, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadUseInfo:onCancel,requestId=");
                sb2.append(i);
                BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                GuideUploadUseInfoResult guideUploadUseInfoResult;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadUseInfo:onFinish=");
                sb2.append(i);
                sb2.append(",response=");
                sb2.append(response.jsonBody());
                BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
                try {
                    guideUploadUseInfoResult = (GuideUploadUseInfoResult) GsonProtectorUtils.fromJson(new Gson(), response.stringBody(), GuideUploadUseInfoResult.class);
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideHandlerV2$uploadUseInfoOld$1", "ofin1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("uploadUseInfo: json error");
                    sb3.append(e.getMessage());
                    BdpLogger.e("RevisitGuideHandlerV2", StringBuilderCache.release(sb3));
                    guideUploadUseInfoResult = null;
                }
                RevisitGuideHandlerV2.this.dealUploadUseInfoResult(guideUploadUseInfoResult);
            }
        });
    }

    private final List<GuideCondition> matchedAwardConditions(boolean z) {
        List<GuideCondition> awardConditions;
        List<GuideCondition.TriggerConditionStruct> arrayList;
        JSONObject jSONObjectOptJSONObject;
        boolean z2;
        ArrayList arrayList2 = new ArrayList();
        GuideConditionResult conditionResult = getConditionStore().getConditionResult();
        if (conditionResult != null && (awardConditions = conditionResult.getAwardConditions()) != null) {
            RealTimeGuideConditionResult realTimeConditionResult = getConditionStore().getRealTimeConditionResult();
            if (realTimeConditionResult == null || (arrayList = realTimeConditionResult.getTriggerCheck()) == null) {
                arrayList = new ArrayList<>();
            }
            Iterator<GuideCondition.TriggerConditionStruct> it = arrayList.iterator();
            while (true) {
                int i = 1;
                char c = 0;
                if (!it.hasNext()) {
                    break;
                }
                GuideCondition.TriggerConditionStruct next = it.next();
                for (String str : next.getTriggerFor()) {
                    for (GuideCondition guideCondition : awardConditions) {
                        String extraData = guideCondition.getExtraData();
                        if (extraData == null) {
                            extraData = "";
                        }
                        if (Intrinsics.areEqual(new JSONObject(extraData).optString("guidance_type"), str)) {
                            if (guideCondition.getTriggerChecks() == null) {
                                GuideCondition.TriggerConditionStruct[] triggerConditionStructArr = new GuideCondition.TriggerConditionStruct[i];
                                triggerConditionStructArr[c] = next;
                                guideCondition.setTriggerChecks(CollectionsKt__CollectionsKt.mutableListOf(triggerConditionStructArr));
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                List<GuideCondition.TriggerConditionStruct> triggerChecks = guideCondition.getTriggerChecks();
                                Intrinsics.checkNotNull(triggerChecks);
                                boolean z3 = true;
                                for (GuideCondition.TriggerConditionStruct triggerConditionStruct : triggerChecks) {
                                    if (!Intrinsics.areEqual(next.getTriggerName(), "") && Intrinsics.areEqual(triggerConditionStruct.getTriggerName(), next.getTriggerName())) {
                                        arrayList3.add(next);
                                        z3 = false;
                                    } else {
                                        arrayList3.add(triggerConditionStruct);
                                    }
                                }
                                if (z3) {
                                    arrayList3.add(next);
                                }
                                guideCondition.setTriggerChecks(arrayList3);
                                i = 1;
                                c = 0;
                            }
                        }
                    }
                }
            }
            for (GuideCondition guideCondition2 : awardConditions) {
                List<GuideCondition.TriggerConditionStruct> triggerChecks2 = guideCondition2.getTriggerChecks();
                if (triggerChecks2 != null) {
                    CollectionsKt___CollectionsKt.sortedWith(triggerChecks2, new Comparator() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2$matchedAwardConditions$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((GuideCondition.TriggerConditionStruct) t2).getTriggerPriority()), Integer.valueOf(((GuideCondition.TriggerConditionStruct) t3).getTriggerPriority()));
                        }
                    });
                    Iterator<GuideCondition.TriggerConditionStruct> it2 = triggerChecks2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            GuideCondition.TriggerConditionStruct next2 = it2.next();
                            IConditionJudgment iConditionJudgment = judgementMap.get(Integer.valueOf(next2.getTriggerType()));
                            if (iConditionJudgment != null && iConditionJudgment.alreadyMatched(next2, this.appContext, getConditionStore())) {
                                arrayList2.add(guideCondition2);
                                guideCondition2.setSatisfiedTriggerCheck(next2);
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    if (z) {
                        if (!z2) {
                            RevisitGuideUtil revisitGuideUtil = RevisitGuideUtil.INSTANCE;
                            BdpAppContext bdpAppContext = this.appContext;
                            JsonUtils.Companion companion = JsonUtils.Companion;
                            String strOptString = companion.safeToJsonObj(guideCondition2.getExtraData()).optString("guidance_type");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "JsonUtils.safeToJsonObj(…ptString(\"guidance_type\")");
                            String name = guideCondition2.getName();
                            if (name == null) {
                                name = "";
                            }
                            revisitGuideUtil.mpGuidancePushResult(bdpAppContext, strOptString, name, companion.safeToJsonObj(companion.safeToJsonObj(guideCondition2.getExtraData()).optString("business_extra")), false, "client_condition");
                        } else {
                            RevisitGuideUtil revisitGuideUtil2 = RevisitGuideUtil.INSTANCE;
                            BdpAppContext bdpAppContext2 = this.appContext;
                            JsonUtils.Companion companion2 = JsonUtils.Companion;
                            String strOptString2 = companion2.safeToJsonObj(guideCondition2.getExtraData()).optString("guidance_type");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "JsonUtils.safeToJsonObj(…ptString(\"guidance_type\")");
                            String name2 = guideCondition2.getName();
                            if (name2 == null) {
                                name2 = "";
                            }
                            revisitGuideUtil2.mpGuidancePushResult(bdpAppContext2, strOptString2, name2, companion2.safeToJsonObj(companion2.safeToJsonObj(guideCondition2.getExtraData()).optString("business_extra")), true, "");
                        }
                    }
                }
            }
            if (z && (jSONObjectOptJSONObject = JsonUtils.Companion.safeToJsonObj(conditionResult.getBizExtra()).optJSONObject("trace_log")) != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    RevisitGuideUtil revisitGuideUtil3 = RevisitGuideUtil.INSTANCE;
                    BdpAppContext bdpAppContext3 = this.appContext;
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    String strOptString3 = jSONObjectOptJSONObject.optString(key);
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "it.optString(key)");
                    revisitGuideUtil3.mpGuidancePushResult(bdpAppContext3, key, "", null, false, strOptString3);
                }
            }
            return CollectionsKt___CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2$matchedAwardConditions$$inlined$sortedBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((GuideCondition) t2).getPriority()), Integer.valueOf(((GuideCondition) t3).getPriority()));
                }
            });
        }
        return arrayList2;
    }

    public final boolean shouldInterceptExit(Runnable exitRunnable) {
        Intrinsics.checkNotNullParameter(exitRunnable, "exitRunnable");
        if (!((UsedRecordContextService) this.appContext.getService(UsedRecordContextService.class)).getHasUpdateRecentlyUsedRecord()) {
            BdpLogger.i("RevisitGuideHandlerV2", "shouldInterceptExit:returned, no update recently used record");
            uploadUseInfo(false, null, 0, null);
            return false;
        }
        if (getConditionStore().getConditionResult() == null) {
            BdpLogger.i("RevisitGuideHandlerV2", "shouldInterceptExit:returned, condition result empty!");
            uploadUseInfo(false, null, 0, null);
            ((RevisitGuideService) this.appContext.getService(RevisitGuideService.class)).tryShowSideBarRevisitAnimGuide(0, "");
            return false;
        }
        GuideCondition guideConditionFirstMatchedAwardCondition = firstMatchedAwardCondition(true);
        if (guideConditionFirstMatchedAwardCondition == null) {
            BdpLogger.i("RevisitGuideHandlerV2", "shouldInterceptExit:returned,no matched award condition!");
            uploadUseInfo(false, null, 0, null);
            ((RevisitGuideService) this.appContext.getService(RevisitGuideService.class)).tryShowSideBarRevisitAnimGuide(0, "");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.showDialogTime) < 500) {
            this.showDialogTime = jCurrentTimeMillis;
            return true;
        }
        this.showDialogTime = jCurrentTimeMillis;
        if (getConditionStore().getRemainCount().get() < 1) {
            BdpLogger.i("RevisitGuideHandlerV2", "max popup count");
            uploadUseInfo(false, null, 0, null);
            ((RevisitGuideService) this.appContext.getService(RevisitGuideService.class)).tryShowSideBarRevisitAnimGuide(0, "");
            return false;
        }
        RevisitGuideService revisitGuideService = (RevisitGuideService) this.appContext.getService(RevisitGuideService.class);
        String extraData = guideConditionFirstMatchedAwardCondition.getExtraData();
        String str = "";
        if (extraData == null) {
            extraData = "";
        }
        String strOptString = new JSONObject(extraData).optString("guidance_type", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "JSONObject(awardConditio…ring(\"guidance_type\", \"\")");
        if (revisitGuideService.tryShowSideBarRevisitAnimGuide(1, strOptString)) {
            BdpLogger.i("RevisitGuideHandlerV2", "showSideBarRevisitGuide");
            uploadUseInfo(false, null, 0, null);
            return false;
        }
        try {
            String extraData2 = guideConditionFirstMatchedAwardCondition.getExtraData();
            if (extraData2 != null) {
                str = extraData2;
            }
            JSONObject jSONObject = new JSONObject(str);
            boolean zOptBoolean = jSONObject.optBoolean("use_lynx", false);
            String lynxSchema = jSONObject.optString("lynx_schema");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldInterceptExit, awardCondition:");
            sb.append(guideConditionFirstMatchedAwardCondition.getName());
            sb.append(", guidanceType:");
            sb.append(jSONObject.optString("guidance_type"));
            sb.append(", use_lynx:");
            sb.append(zOptBoolean);
            BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
            if (zOptBoolean) {
                if (lynxSchema != null && !StringsKt__StringsKt.isBlank(lynxSchema)) {
                    Intrinsics.checkNotNullExpressionValue(lynxSchema, "lynxSchema");
                    showLynxDialog(lynxSchema, guideConditionFirstMatchedAwardCondition, exitRunnable);
                    return true;
                }
                BdpLogger.e("RevisitGuideHandlerV2", "shouldInterceptExit, use_lynx=true, but lynx_schema is empty");
                uploadUseInfo(false, null, 0, null);
                ((RevisitGuideService) this.appContext.getService(RevisitGuideService.class)).tryShowSideBarRevisitAnimGuide(0, "");
                return false;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.rev6", "shointexi", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shouldInterceptExit:json error, ");
            sb2.append(e);
            BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb2));
        }
        getConditionStore().getRemainCount().getAndDecrement();
        showRevisitGuideDialog(guideConditionFirstMatchedAwardCondition, exitRunnable);
        return true;
    }

    private final void updateLaunchTimestamp(long j, boolean z) {
        getConditionStore().reset(z);
        clearLoopQuery();
        getConditionStore().getLaunchTimestamp().set(j);
        if (z) {
            getConditionStore().getColdLaunchTimestamp().set(j);
        }
    }

    private final void showRevisitGuideDialog(GuideCondition guideCondition, Runnable runnable) {
        String triggerName;
        int iOptInt;
        GuidePopupInfo guidePopupInfo = new GuidePopupInfo();
        guidePopupInfo.setVersion(GuidePopupInfo.GuideVersion.AWARD);
        GuideCondition.TriggerConditionStruct satisfiedTriggerCheck = guideCondition.getSatisfiedTriggerCheck();
        String str = "";
        if (satisfiedTriggerCheck == null || (triggerName = satisfiedTriggerCheck.getTriggerName()) == null) {
            triggerName = "";
        }
        guidePopupInfo.setConditionName(triggerName);
        String title = guideCondition.getTitle();
        if (title == null) {
            title = "";
        }
        guidePopupInfo.setMainTitle(title);
        String subTitle = guideCondition.getSubTitle();
        if (subTitle == null) {
            subTitle = "";
        }
        guidePopupInfo.setSubTitle(subTitle);
        String imageUrl = guideCondition.getImageUrl();
        if (imageUrl == null) {
            imageUrl = "";
        }
        guidePopupInfo.setImageUrl(imageUrl);
        String leftButton = guideCondition.getLeftButton();
        if (leftButton == null) {
            leftButton = "";
        }
        guidePopupInfo.setLeftButton(leftButton);
        String rightButton = guideCondition.getRightButton();
        if (rightButton == null) {
            rightButton = "";
        }
        guidePopupInfo.setRightButton(rightButton);
        String jumpSchema = guideCondition.getJumpSchema();
        if (jumpSchema == null) {
            jumpSchema = "";
        }
        guidePopupInfo.setJumpSchema(jumpSchema);
        String name = guideCondition.getName();
        if (name == null) {
            name = "";
        }
        guidePopupInfo.setAwardType(name);
        try {
            String extraData = guideCondition.getExtraData();
            if (extraData == null) {
                extraData = "";
            }
            JSONObject jSONObject = new JSONObject(extraData);
            String strOptString = jSONObject.optString("guidance_type", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "bizExtraObj.optString(\"guidance_type\", \"\")");
            guidePopupInfo.setGuideType(strOptString);
            String strOptString2 = jSONObject.optString("left_button_bury", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "bizExtraObj.optString(\"left_button_bury\", \"\")");
            guidePopupInfo.setLeftButtonDaKey(strOptString2);
            String strOptString3 = jSONObject.optString("right_button_bury", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "bizExtraObj.optString(\"right_button_bury\", \"\")");
            guidePopupInfo.setRightButtonDaKey(strOptString3);
            iOptInt = jSONObject.optInt("image_style", 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.rev6", "srev1gudi", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldInterceptExit:json error, ");
            sb.append(e);
            BdpLogger.i("RevisitGuideHandlerV2", StringBuilderCache.release(sb));
            iOptInt = 0;
        }
        String extraData2 = guideCondition.getExtraData();
        if (extraData2 != null) {
            str = extraData2;
        }
        guidePopupInfo.setExtra(str);
        BdpLogger.i("RevisitGuideHandlerV2", "shouldInterceptExit:show dialog, version=" + guidePopupInfo.getVersion() + ",condition=" + guidePopupInfo.getConditionName() + '!');
        if (iOptInt == 1) {
            RevisitGuideUtilV2.INSTANCE.showRevisitGuideDialogNew(this.appContext, null, runnable, guidePopupInfo);
        } else {
            RevisitGuideUtilV2.INSTANCE.showRevisitGuideDialog(this.appContext, null, runnable, guidePopupInfo);
        }
    }

    private final int doRequestGet(String str, Map<String, String> map, IpcRequestCallbackAdapter ipcRequestCallbackAdapter) {
        if (this.appContext.isDestroyed()) {
            BdpLogger.i("RevisitGuideHandlerV2", "doRequestGet:canceled, app destroyed!");
            return 0;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.build().toString()");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(this.appContext, string, BdpFromSource.bdp);
        builder.requestLibType(BdpRequestType.HOST);
        builder.get();
        builder.addHostCommonParams(true);
        return BdpNetworkManager.Companion.with(this.appContext.getApplicationContext()).queueRequest(builder.build(), ipcRequestCallbackAdapter);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void showLynxDialog(java.lang.String r18, final com.tt.miniapp.guide.entity.GuideCondition r19, final java.lang.Runnable r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.guide.RevisitGuideHandlerV2.showLynxDialog(java.lang.String, com.tt.miniapp.guide.entity.GuideCondition, java.lang.Runnable):void");
    }

    public final void uploadUseInfo(boolean z, String str, int i, C2227361Bzn c2227361Bzn) {
        GuideCondition guideCondition;
        String name;
        Long l;
        if (!z || i != 1 || str == null || StringsKt__StringsKt.isBlank(str) || (guideCondition = this.conditionMap.get(str)) == null || (name = guideCondition.getName()) == null || !name.equals("credit_scene_exit") || c2227361Bzn == null || (l = c2227361Bzn.LIZLLL) == null || !l.equals(0L)) {
            beforeUploadUseInfo();
        }
        uploadUseInfoNew(z, str, i, c2227361Bzn);
    }

    private final void uploadUseInfoNew(boolean z, String str, int i, C2227361Bzn c2227361Bzn) {
        String triggerName;
        String name;
        String extraData;
        String extraData2;
        String imageUrl;
        String title;
        GuideCondition.TriggerConditionStruct satisfiedTriggerCheck;
        if (z && i == 1) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                GuideCondition guideConditionRemove = this.conditionMap.remove(str);
                if (c2227361Bzn != null) {
                    String subTitle = null;
                    if (guideConditionRemove != null && (satisfiedTriggerCheck = guideConditionRemove.getSatisfiedTriggerCheck()) != null) {
                        triggerName = satisfiedTriggerCheck.getTriggerName();
                    } else {
                        triggerName = null;
                    }
                    c2227361Bzn.LIZJ = triggerName;
                    if (guideConditionRemove != null) {
                        name = guideConditionRemove.getName();
                    } else {
                        name = null;
                    }
                    c2227361Bzn.LIZIZ = name;
                    JsonUtils.Companion companion = JsonUtils.Companion;
                    if (guideConditionRemove != null) {
                        extraData = guideConditionRemove.getExtraData();
                    } else {
                        extraData = null;
                    }
                    c2227361Bzn.LIZ = companion.safeToJsonObj(extraData).optString("guidance_type");
                    if (guideConditionRemove != null) {
                        extraData2 = guideConditionRemove.getExtraData();
                    } else {
                        extraData2 = null;
                    }
                    c2227361Bzn.LJ = extraData2;
                    if (guideConditionRemove != null) {
                        imageUrl = guideConditionRemove.getImageUrl();
                    } else {
                        imageUrl = null;
                    }
                    c2227361Bzn.LJI = imageUrl;
                    if (guideConditionRemove != null) {
                        title = guideConditionRemove.getTitle();
                    } else {
                        title = null;
                    }
                    c2227361Bzn.LJII = title;
                    if (guideConditionRemove != null) {
                        subTitle = guideConditionRemove.getSubTitle();
                    }
                    c2227361Bzn.LJIIIIZZ = subTitle;
                }
            } else {
                BdpLogger.e("RevisitGuideHandlerV2", "lynx window close without containerId");
            }
        }
        getRequester().uploadUseInfo(i, c2227361Bzn).map(AFLambdaS424S0000000_11.get$arr$(186)).start();
    }

    public final void updateWindowInfo(String windowType, String imageUrl, String title, String subTitle, final Function1<? super String, Unit> onSuccess, final Function4<? super RevisitGuideConstant.UpdateWindowError, ? super String, ? super String, ? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(windowType, "windowType");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (Intrinsics.areEqual(windowType, "credit_scene_exit")) {
            final String currentPagePath = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
            if (currentPagePath != null) {
                ((InfoCensorService) this.appContext.getService(InfoCensorService.class)).censorInfo(InfoCensorService.Companion.CensorScene.ExitGuideWindowInfo, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{title, subTitle}), CollectionsKt__CollectionsJVMKt.listOf(imageUrl), new InterfaceC2227461Bzx() { // from class: com.tt.miniapp.guide.RevisitGuideHandlerV2.updateWindowInfo.1
                    @Override // X.InterfaceC2227461Bzx
                    public void onCensorError(String str) {
                        onFail.invoke(RevisitGuideConstant.UpdateWindowError.CENSOR_SERVER_ERROR, str, "", "");
                    }

                    @Override // X.InterfaceC2227461Bzx
                    public void onFail(String str) {
                        onFail.invoke(RevisitGuideConstant.UpdateWindowError.WINDOW_INFO_INVALID, str, "", "");
                    }

                    @Override // X.InterfaceC2227461Bzx
                    public void onServerError(ErrorInfo errorInfo, String str) {
                        String str2;
                        String string;
                        Integer numValueOf = null;
                        if (errorInfo != null) {
                            numValueOf = Integer.valueOf(errorInfo.errCode);
                        }
                        int i = DefLocalErrorCode.netNotAvailableError.code;
                        String str3 = "";
                        if (numValueOf != null && numValueOf.intValue() == i) {
                            onFail.invoke(RevisitGuideConstant.UpdateWindowError.NETWORK_NOT_AVAILABLE, str, "", "");
                            return;
                        }
                        int i2 = DefLocalErrorCode.netError.code;
                        if (numValueOf != null && numValueOf.intValue() == i2) {
                            Function4<RevisitGuideConstant.UpdateWindowError, String, String, String, Unit> function4 = onFail;
                            RevisitGuideConstant.UpdateWindowError updateWindowError = RevisitGuideConstant.UpdateWindowError.SERVER_ERROR;
                            String str4 = errorInfo.netMsg;
                            if (str4 != null) {
                                str3 = str4;
                            }
                            function4.invoke(updateWindowError, str, str3, String.valueOf(errorInfo.netCode));
                            return;
                        }
                        Function4<RevisitGuideConstant.UpdateWindowError, String, String, String, Unit> function42 = onFail;
                        RevisitGuideConstant.UpdateWindowError updateWindowError2 = RevisitGuideConstant.UpdateWindowError.SERVER_ERROR;
                        if (errorInfo == null || (str2 = errorInfo.msg) == null) {
                            str2 = "";
                        }
                        if (errorInfo != null && (string = Integer.valueOf(errorInfo.errCode).toString()) != null) {
                            str3 = string;
                        }
                        function42.invoke(updateWindowError2, str, str2, str3);
                    }

                    @Override // X.InterfaceC2227461Bzx
                    public void onSuccess(List<String> list, List<String> list2, String str) {
                        Object orNull;
                        Object orNull2;
                        Map<String, Triple<String, String, String>> map = RevisitGuideHandlerV2.this.developerWindowInfoMap;
                        String str2 = currentPagePath;
                        Object orNull3 = null;
                        if (list2 != null) {
                            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                        } else {
                            orNull = null;
                        }
                        if (list != null) {
                            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                            orNull3 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                        } else {
                            orNull2 = null;
                        }
                        map.put(str2, new Triple<>(orNull, orNull2, orNull3));
                        onSuccess.invoke(str);
                    }
                });
                return;
            } else {
                onFail.invoke(RevisitGuideConstant.UpdateWindowError.INTERNAL_ERROR, null, "get current path fail", "");
                return;
            }
        }
        onFail.invoke(RevisitGuideConstant.UpdateWindowError.WINDOW_TYPE_NOT_SUPPORT, null, "", "");
    }
}
