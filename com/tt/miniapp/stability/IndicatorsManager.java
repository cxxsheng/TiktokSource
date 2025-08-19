package com.tt.miniapp.stability;

import X.C474410IcG;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.monitor.WebViewBlankDetector;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.PictureService;
import java.lang.ref.SoftReference;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class IndicatorsManager {
    public static SoftReference<DelayedReportData> referDelayedReportData;
    public static final IndicatorsManager INSTANCE = new IndicatorsManager();
    public static final Object lock = new Object();
    public static final ConcurrentHashMap<String, AtomicInteger> quotaReqCountMap = new ConcurrentHashMap<>();
    public static final Set<String> videoEventSets = SetsKt__SetsKt.setOf((Object[]) new String[]{"mp_video_error", "mp_industry_playlet_error", "mp_component_error"});
    public static final Lazy evidenceConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(618));

    private final String getIndicatorTypeStr(int i, String str) {
        switch (i) {
            case 5:
                if (str == null) {
                }
                break;
        }
        return "";
    }

    public static final class DelayedReportData {
        public final MiniAppContext appContext;
        public final Bitmap bitmap;
        public final boolean isConfirmed;
        public final boolean isTunnel;
        public final IBdpScreenshotFeedbackService.VoucherParams params;

        public final MiniAppContext getAppContext() {
            return this.appContext;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final IBdpScreenshotFeedbackService.VoucherParams getParams() {
            return this.params;
        }

        public final boolean isConfirmed() {
            return this.isConfirmed;
        }

        public final boolean isTunnel() {
            return this.isTunnel;
        }

        public DelayedReportData(MiniAppContext appContext, Bitmap bitmap, boolean z, boolean z2, IBdpScreenshotFeedbackService.VoucherParams params) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(params, "params");
            this.appContext = appContext;
            this.bitmap = bitmap;
            this.isTunnel = z;
            this.isConfirmed = z2;
            this.params = params;
        }
    }

    private final JSONObject getEvidenceConfig() {
        return (JSONObject) evidenceConfig$delegate.getValue();
    }

    public final int getPopupDetectionDuration() {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_evidence_config");
        if (settings == null) {
            return 10;
        }
        return settings.optInt("popup_detection_duraiton", 10);
    }

    public final IBdpScreenshotFeedbackService.NetFilterConfig getNetFilterConfig() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject evidenceConfig = getEvidenceConfig();
        JSONObject jSONObjectOptJSONObject3 = null;
        if (evidenceConfig != null) {
            jSONObjectOptJSONObject = evidenceConfig.optJSONObject("http_path");
        } else {
            jSONObjectOptJSONObject = null;
        }
        JSONObject evidenceConfig2 = getEvidenceConfig();
        if (evidenceConfig2 != null) {
            jSONObjectOptJSONObject2 = evidenceConfig2.optJSONObject("http_response");
        } else {
            jSONObjectOptJSONObject2 = null;
        }
        JSONObject evidenceConfig3 = getEvidenceConfig();
        if (evidenceConfig3 != null) {
            jSONObjectOptJSONObject3 = evidenceConfig3.optJSONObject("http_status_code");
        }
        return new IBdpScreenshotFeedbackService.NetFilterConfig(jSONObjectOptJSONObject, jSONObjectOptJSONObject2, jSONObjectOptJSONObject3);
    }

    private final void updateTakingScreenshots(BdpAppContext bdpAppContext) {
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId != null) {
            new StabilityStorageHelper(appId, bdpAppContext).putLong("stability_dialog_last_show", Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final boolean checkInSilence(BdpAppContext bdpAppContext) {
        JSONObject evidenceConfig = getEvidenceConfig();
        if (evidenceConfig != null) {
            String appId = bdpAppContext.getAppInfo().getAppId();
            if (appId != null) {
                long j = new StabilityStorageHelper(appId, bdpAppContext).getLong("stability_dialog_last_show", 0L);
                int iOptInt = evidenceConfig.optInt("quota_cache_duration", 604800);
                if (j <= 0 || System.currentTimeMillis() - j > iOptInt * 1000) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final boolean freePopupScreenshotVoucher(int i) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_evidence_config");
        if (settings == null || !settings.optBoolean("enable", false) || (jSONObjectOptJSONObject = settings.optJSONObject("indicator_tunnel_map")) == null || !jSONObjectOptJSONObject.optBoolean(String.valueOf(i), false)) {
            return false;
        }
        return true;
    }

    public final boolean checkReqCountLimit(BdpAppContext bdpAppContext) {
        AtomicInteger atomicInteger;
        int iOptInt;
        JSONObject evidenceConfig = getEvidenceConfig();
        if (evidenceConfig == null) {
            return true;
        }
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId != null && (atomicInteger = quotaReqCountMap.get(appId)) != null && atomicInteger.get() >= (iOptInt = evidenceConfig.optInt("quota_req_limit", 5))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("quota req limit, count = ");
            sb.append(iOptInt);
            BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final void doRenderExceptionCheck(MiniAppContext appContext, String cachePath) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        WebViewBlankDetector.Companion.detectBlankView(appContext).map(new ALambdaS230S1100000_11(appContext, cachePath, 114)).certain(AFLambdaS473S0000000_11.get$arr$(33)).start();
    }

    public final Chain<Bitmap> currentPageScreenShotFilePath(MiniAppContext miniAppContext, int i) {
        PictureService.Companion.getTitleBarAndBottomBarHeight(miniAppContext, new int[]{0, 0});
        return WebViewBlankDetector.Companion.getScreenshotFromMainThread(miniAppContext, new BlankViewUtil.DetectResult(false, false, false, false, "", null, null, null, null, null, "", -1L, -1L, -1L, -1L, -1L, false, -1, null)).certain((AnonymousClass1) new Function3<Flow, Bitmap, Throwable, Bitmap>() { // from class: com.tt.miniapp.stability.IndicatorsManager.currentPageScreenShotFilePath.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Bitmap invoke(Flow flow, Bitmap bitmap, Throwable th) throws Event {
                Flow certain = flow;
                Bitmap bitmap2 = bitmap;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th2 == null) {
                    return bitmap2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get current page screenshot error: ");
                sb.append(th2.getMessage());
                throw new Event(StringBuilderCache.release(sb));
            }
        });
    }

    public final void sendDelayedReportData(String str, String str2) {
        SoftReference<DelayedReportData> softReference;
        DelayedReportData delayedReportData;
        BdpLogger.d("IndicatorsManager", "sendDelayedReportData begin ");
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && (softReference = referDelayedReportData) != null && (delayedReportData = softReference.get()) != null && Intrinsics.areEqual(delayedReportData.getAppContext().getAppInfo().getAppId(), str) && Intrinsics.areEqual(delayedReportData.getParams().getPagePath(), str2)) {
            submitScreenShot(delayedReportData.getAppContext(), delayedReportData.getBitmap(), delayedReportData.isTunnel(), delayedReportData.isConfirmed(), delayedReportData.getParams());
            BdpLogger.d("IndicatorsManager", "sendDelayedReportData end");
            SoftReference<DelayedReportData> softReference2 = referDelayedReportData;
            if (softReference2 != null) {
                softReference2.clear();
            }
            referDelayedReportData = null;
        }
    }

    public final void checkRuntimeException(MiniAppContext appContext, IBdpScreenshotFeedbackService.VoucherParams params) {
        String currentPagePath;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!enableScreenshots(appContext, params.getType())) {
            return;
        }
        String pagePath = params.getPagePath();
        if (pagePath != null && pagePath.length() != 0) {
            currentPagePath = params.getPagePath();
        } else {
            currentPagePath = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
            if (currentPagePath == null) {
                return;
            }
        }
        params.setPagePath(currentPagePath);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRuntimeException = ");
        sb.append(params);
        BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb));
        if (params.getType() == 4) {
            Chain map = Chain.Companion.create().join(new ALambdaS587S0200000_11(appContext, params, 253)).map(new ALambdaS587S0200000_11(appContext, params, 254));
            final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(219);
            map.catchJava(Exception.class, new ICnCall() { // from class: com.tt.miniapp.stability.IndicatorsManager$checkRuntimeException$$inlined$catch$1
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final R call(Exception param, Flow flow) {
                    Function2 function2 = aFLambdaS424S0000000_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return (R) function2.invoke(flow, param);
                }
            }).start();
            return;
        }
        requestStabilityAuthorizeQuota(appContext, null, params);
    }

    public final boolean enableScreenshots(BdpAppContext appContext, int i) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        JSONObject evidenceConfig = getEvidenceConfig();
        if (evidenceConfig == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type ");
            sb.append(i);
            sb.append(" evidence config is null");
            BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb));
            return false;
        }
        if (!evidenceConfig.optBoolean("enable", false)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("type ");
            sb2.append(i);
            sb2.append(" evidence enable false");
            BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb2));
            return false;
        }
        JSONObject jSONObjectOptJSONObject2 = evidenceConfig.optJSONObject("indicator_switch_map");
        if (jSONObjectOptJSONObject2 != null && !jSONObjectOptJSONObject2.optBoolean(String.valueOf(i), false)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("type ");
            sb3.append(i);
            sb3.append(" switch off");
            BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb3));
            return false;
        }
        String appId = appContext.getAppInfo().getAppId();
        if (appId != null && (jSONObjectOptJSONObject = evidenceConfig.optJSONObject("mp_switch_close_map")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(appId)) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (Intrinsics.areEqual(jSONArrayOptJSONArray.optString(i2), String.valueOf(i))) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("type ");
                    sb4.append(i);
                    sb4.append(" close_indicators ");
                    sb4.append(jSONArrayOptJSONArray);
                    sb4.append("@apply");
                    BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb4));
                    return false;
                }
            }
        }
        if (checkInSilence(appContext)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("type ");
            sb5.append(i);
            sb5.append(" in silence");
            BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb5));
            return false;
        }
        if (checkReqCountLimit(appContext)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("type ");
            sb6.append(i);
            sb6.append(" quota req limit");
            BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb6));
            return false;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("type ");
        sb7.append(i);
        sb7.append(" enable screenshot");
        BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb7));
        return true;
    }

    private final boolean jsonArrayContainsString(JSONArray jSONArray, String str, boolean z) {
        if (jSONArray != null && jSONArray.length() != 0 && str != null && str.length() != 0) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object objOpt = jSONArray.opt(i);
                if ((objOpt instanceof String) && (Intrinsics.areEqual(objOpt, str) || (z && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) objOpt, false, 2, (Object) null)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void showConfirmationWindow(final MiniAppContext miniAppContext, final Bitmap bitmap, final IBdpScreenshotFeedbackService.VoucherParams voucherParams) {
        FragmentActivity currentActivity = miniAppContext.getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing() && bitmap != null) {
            BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
            builder.setTitleSize(17);
            builder.setTitle("是否同意使用小程序截图并上传");
            builder.setContentSize(14);
            builder.setContent("系统检测到小程序运行异常；是否允许平台对当前页面进行截图，并上传截图作为补充信息帮助平台进行问题分析。");
            builder.showCancel(true);
            builder.setCancelText("不同意");
            builder.setCancelColor("#161823BF");
            builder.setConfirmText("同意上传");
            builder.setConfirmColor("#161823BF");
            builder.setImageBitmap(bitmap);
            ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(currentActivity, builder.build(), new BdpShowModalCallback() { // from class: com.tt.miniapp.stability.IndicatorsManager.showConfirmationWindow.1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onCancelClick() {
                    IndicatorsManager indicatorsManager = IndicatorsManager.INSTANCE;
                    MiniAppContext miniAppContext2 = miniAppContext;
                    int type = voucherParams.getType();
                    String pagePath = voucherParams.getPagePath();
                    if (pagePath == null) {
                        pagePath = "";
                    }
                    indicatorsManager.sendEvent(miniAppContext2, type, pagePath, false, false, false, voucherParams.getVideoEvent());
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClick() {
                    if (voucherParams.getType() != 1 && voucherParams.getType() != 2) {
                        IndicatorsManager.INSTANCE.submitScreenShot(miniAppContext, bitmap, false, true, voucherParams);
                    } else {
                        IndicatorsManager indicatorsManager = IndicatorsManager.INSTANCE;
                        IndicatorsManager.referDelayedReportData = new SoftReference<>(new DelayedReportData(miniAppContext, bitmap, false, true, voucherParams));
                    }
                }
            });
            updateTakingScreenshots(miniAppContext);
        }
    }

    public final void requestStabilityAuthorizeQuota(MiniAppContext miniAppContext, Bitmap bitmap, IBdpScreenshotFeedbackService.VoucherParams voucherParams) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestStabilityAuthorizeQuota: path:");
        sb.append(voucherParams.getPagePath());
        sb.append(" type:");
        sb.append(voucherParams.getType());
        BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb));
        if (!((LaunchScheduler) miniAppContext.getService(LaunchScheduler.class)).isDOMReady()) {
            BdpLogger.i("IndicatorsManager", "requestStabilityAuthorizeQuota: isDomReady:false");
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Object obj = lock;
        chainCreate.lock(obj);
        Chain map = chainCreate.join(new ALambdaS587S0200000_11(miniAppContext, voucherParams, 255)).map(new ALambdaS948S0100000_11(bitmap, 618)).nullJoin(new ALambdaS587S0200000_11(miniAppContext, voucherParams, 256)).map(new ALambdaS587S0200000_11(miniAppContext, voucherParams, 257));
        map.postOnMain();
        Chain chainCertain = map.map(new ALambdaS587S0200000_11(miniAppContext, voucherParams, 258)).certain((AnonymousClass6) new Function3() { // from class: com.tt.miniapp.stability.IndicatorsManager.requestStabilityAuthorizeQuota.6
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) throws Event {
                Flow certain = (Flow) obj2;
                Throwable th = (Throwable) obj4;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th == null) {
                    return null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestStabilityAuthorizeQuota ");
                sb2.append(th.getMessage());
                sb2.append(' ');
                throw new Event(StringBuilderCache.release(sb2));
            }
        });
        chainCertain.unlock(obj);
        chainCertain.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleVideoException(com.bytedance.bdp.appbase.context.BdpAppContext r29, java.lang.String r30, org.json.JSONObject r31) {
        /*
            Method dump skipped, instructions count: 1268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.stability.IndicatorsManager.handleVideoException(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String, org.json.JSONObject):void");
    }

    public final void submitScreenShot(final MiniAppContext miniAppContext, Bitmap bitmap, final boolean z, final boolean z2, final IBdpScreenshotFeedbackService.VoucherParams voucherParams) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.join(new ALambdaS331S0300000_11(miniAppContext, bitmap, voucherParams, 168)).join(new ALambdaS587S0200000_11(miniAppContext, voucherParams, 259)).certain(new Function3<Flow, NetResult<C474410IcG>, Throwable, Object>() { // from class: com.tt.miniapp.stability.IndicatorsManager.submitScreenShot.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Object invoke(com.bytedance.bdp.appbase.chain.Flow r19, com.bytedance.bdp.appbase.netapi.base.NetResult<X.C474410IcG> r20, java.lang.Throwable r21) {
                /*
                    Method dump skipped, instructions count: 237
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.stability.IndicatorsManager.AnonymousClass3.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).start();
    }

    public final void sendEvent(BdpAppContext bdpAppContext, int i, String str, boolean z, boolean z2, boolean z3, String str2) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_evidence_collect", bdpAppContext.getAppInfo());
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        builder.kv("mp_id", appId);
        builder.kv("page_path", str);
        builder.kv("indicator_type", getIndicatorTypeStr(i, str2));
        builder.kv("is_confirmed", Integer.valueOf(z2 ? 1 : 0));
        builder.kv("is_submit", Integer.valueOf(z3 ? 1 : 0));
        builder.kv("is_tunnel", Integer.valueOf(z ? 1 : 0));
        builder.build().flush();
    }
}
