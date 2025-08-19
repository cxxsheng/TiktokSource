package kotlin.jvm.internal;

import X.C1C0D;
import X.C1C2J;
import X.C1C2L;
import X.C2217211BjQ;
import X.C2217301BjZ;
import X.C2218291BlA;
import X.C2227351Bzm;
import X.C2227441Bzv;
import X.C2227861C1l;
import X.C2227871C1m;
import X.C2227881C1n;
import X.C2227931C1s;
import X.C2227961C1v;
import X.C2229341C7d;
import X.C2229401C7j;
import X.C480050IlM;
import X.C601602Gd;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsCanComment;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsQueryTaskTemplatesByAppid;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRevisitGuideRequester;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFacialVerifyRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.FacialGetTicketModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.FacialGetTicketObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.FacialGetTicketParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.FacialWrapResModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.FacialWrapResObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.FacialWrapResParams;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.rank.RankListRequester;
import com.minigame.merge.miniapp.business.rank.RankServiceImpl;
import com.minigame.merge.miniapp.business.rank.ResultType;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.ad.manager.DrawAdManager;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapphost.ad.banner.pangle.MicroAppPangleBannerView;
import com.tt.miniapphost.ad.banner.pangle.MicroAppPangleHelper;
import com.tt.miniapphost.ad.banner.pangle.MiniAppPangleService;
import com.tt.miniapphost.ad.banner.pangle.PangleRitIdRequester;
import com.tt.miniapphost.ad.ctrl.draw.AdInfoData;
import com.tt.miniapphost.ad.mannor.AbsDrawAdInfoRequester;
import com.tt.miniapphost.ad.mannor.GetDrawInfoModel;
import com.tt.miniapphost.ad.mannor.GetDrawInfoObj;
import com.tt.miniapphost.ad.mannor.GetDrawInfoParams;
import com.tt.miniapphost.ad.mannor.MicroAppMannorHelper;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import com.tt.miniapphost.ad.util.TimeLineHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS356S0300000_47 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(C2217301BjZ c2217301BjZ, FragmentActivity fragmentActivity, SearchNovelHelper searchNovelHelper, int i) {
        super(2);
        this.$t = i;
        this.l1 = c2217301BjZ;
        this.l0 = fragmentActivity;
        this.l2 = searchNovelHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(C1C2J c1c2j, RankServiceImpl rankServiceImpl, RankListDataCallback rankListDataCallback, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1c2j;
        this.l2 = rankServiceImpl;
        this.l0 = rankListDataCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(AbsRevisitGuideRequester absRevisitGuideRequester, ReqInfoCollect reqInfoCollect, C2227441Bzv c2227441Bzv, int i) {
        super(2);
        this.$t = i;
        this.l2 = absRevisitGuideRequester;
        this.l0 = reqInfoCollect;
        this.l1 = c2227441Bzv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(RankServiceImpl rankServiceImpl, C1C2L c1c2l, RankListDataCallback rankListDataCallback, int i) {
        super(2);
        this.$t = i;
        this.l2 = rankServiceImpl;
        this.l1 = c1c2l;
        this.l0 = rankListDataCallback;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((RankServiceImpl) aLambdaS356S0300000_47.l2).getRankListContent((C1C2L) aLambdaS356S0300000_47.l1, (RankListDataCallback) aLambdaS356S0300000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MicroAppMannorHelper.Companion.InitResult initResultInitMannorSdk = MicroAppMannorHelper.Companion.initMannorSdk(((MicroAppDrawAdView) aLambdaS356S0300000_47.l2).getAppContext());
        if (!initResultInitMannorSdk.getSuccess()) {
            BdpLogger.e("MicroAppDrawAdView", "init MannorSDK failed, stop creating view!");
            DrawAdManager.CreateDrawAdCallback createDrawAdCallback = (DrawAdManager.CreateDrawAdCallback) aLambdaS356S0300000_47.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init MannorSDK failed, ");
            sb.append(initResultInitMannorSdk.getFailReason());
            createDrawAdCallback.onError(4, StringBuilderCache.release(sb));
            return null;
        }
        ((TimeLineHelper) aLambdaS356S0300000_47.l1).initSdkSuccess();
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        DrawAdManager drawAdManager = ((MicroAppDrawAdView) aLambdaS356S0300000_47.l2).getDrawAdManager();
        BdpAppContext appContext = ((MicroAppDrawAdView) aLambdaS356S0300000_47.l2).getAppContext();
        final TimeLineHelper timeLineHelper = (TimeLineHelper) aLambdaS356S0300000_47.l1;
        final DrawAdManager.CreateDrawAdCallback createDrawAdCallback2 = (DrawAdManager.CreateDrawAdCallback) aLambdaS356S0300000_47.l0;
        drawAdManager.getDrawAdInfo(appContext, new DrawAdManager.DrawAdRequestCallback() { // from class: com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView$createDrawAdViewAsync$1$1
            @Override // com.tt.miniapp.ad.manager.DrawAdManager.DrawAdRequestCallback
            public void onSuccess(boolean z, Object obj3) {
                timeLineHelper.requestSuccess(z);
                puppetValueSuspendChain.resume(obj3);
            }

            @Override // com.tt.miniapp.ad.manager.DrawAdManager.DrawAdRequestCallback
            public void onFailure(int i, String message, String errType) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(errType, "errType");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("request ad failed:");
                sb2.append(message);
                sb2.append(", serverCode=");
                sb2.append(i);
                BdpLogger.e("MicroAppDrawAdView", StringBuilderCache.release(sb2));
                DrawAdManager.CreateDrawAdCallback createDrawAdCallback3 = createDrawAdCallback2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request ad failed:");
                sb3.append(message);
                sb3.append(", serverCode=");
                sb3.append(i);
                createDrawAdCallback3.onError(5, StringBuilderCache.release(sb3));
                puppetValueSuspendChain.resume(null);
            }
        });
        return puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        AdInfoData adInfoData;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!(obj2 instanceof AdInfoData) || (adInfoData = (AdInfoData) obj2) == null) {
            return null;
        }
        MicroAppDrawAdView microAppDrawAdView = (MicroAppDrawAdView) aLambdaS356S0300000_47.l2;
        DrawAdManager.CreateDrawAdCallback createDrawAdCallback = (DrawAdManager.CreateDrawAdCallback) aLambdaS356S0300000_47.l0;
        TimeLineHelper timeLineHelper = (TimeLineHelper) aLambdaS356S0300000_47.l1;
        MicroAppMannorHelper.Companion.InitResult initResultInitComponentAndParams = microAppDrawAdView.initComponentAndParams(adInfoData);
        if (initResultInitComponentAndParams.getSuccess()) {
            MicroAppMannorHelper.Companion companion = MicroAppMannorHelper.Companion;
            BdpAppContext appContext = microAppDrawAdView.getDrawAdManager().getAppContext();
            Intrinsics.checkNotNullExpressionValue(appContext, "drawAdManager.appContext");
            int i = microAppDrawAdView.webviewId;
            FrameLayout frameLayout = microAppDrawAdView.mRootView;
            NativeComponentService.NativeComponent nativeComponent = microAppDrawAdView.componentType;
            Intrinsics.checkNotNull(nativeComponent);
            ParamsProvider jsonParamsProvider = microAppDrawAdView.componentParamsProvider;
            if (jsonParamsProvider == null) {
                jsonParamsProvider = new ParamsProvider.JsonParamsProvider(new JSONObject());
            }
            microAppDrawAdView.setComponentInfo(companion.renderBizComponentAndMannor(appContext, microAppDrawAdView, adInfoData, i, frameLayout, nativeComponent, jsonParamsProvider));
            if (microAppDrawAdView.componentInfo != null) {
                microAppDrawAdView.addComponentStatusListener(adInfoData);
                createDrawAdCallback.onViewCreated(microAppDrawAdView.mRootView, adInfoData.type.getValue());
                timeLineHelper.renderAdSuccess();
            } else {
                createDrawAdCallback.onError(6, "componentInfo is null");
            }
        } else {
            createDrawAdCallback.onError(6, initResultInitComponentAndParams.getFailReason());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        Object objCreateFailure;
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request /rank/get end, relationType:");
        sb.append(((C1C2J) aLambdaS356S0300000_47.l1).LIZ);
        sb.append(" errNo:");
        sb.append(netResult.errInfo.errCode);
        sb.append(" errMsg:");
        sb.append(netResult.errInfo.msg);
        BdpLogger.i("RankService", StringBuilderCache.release(sb));
        RankListRequester netRequester = ((RankServiceImpl) aLambdaS356S0300000_47.l2).getNetRequester();
        int i = netResult.errInfo.errCode;
        netRequester.getClass();
        ResultType resultTypeLIZIZ = RankListRequester.LIZIZ(i);
        ResultType resultType = ResultType.SUCCESS;
        if (resultTypeLIZIZ == resultType && netResult.data != 0) {
            RankListDataCallback rankListDataCallback = (RankListDataCallback) aLambdaS356S0300000_47.l0;
            JSONObject jSONObject = new JSONObject();
            try {
                objCreateFailure = FastJSONObject.anyToJSONObject(netResult.data);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.bu.ra.RankServiceImpl$rankListGetData$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = jSONObject2;
            }
            rankListDataCallback.onSuccess(jSONObject.put("data", objCreateFailure));
        } else {
            RankListDataCallback rankListDataCallback2 = (RankListDataCallback) aLambdaS356S0300000_47.l0;
            if (resultTypeLIZIZ == resultType) {
                resultTypeLIZIZ = ResultType.NETWORK_ERROR;
            }
            rankListDataCallback2.onFail(resultTypeLIZIZ, netResult.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        String strLIZ;
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String strLIZJ = ((C2217301BjZ) aLambdaS356S0300000_47.l1).LIZJ();
        String strLIZ2 = null;
        if (strLIZJ != null && (strLIZ = C601602Gd.LIZ(strLIZJ, "aweme_prev_page", "web_reader")) != null) {
            strLIZ2 = C601602Gd.LIZ(strLIZ, "click_time", String.valueOf(System.currentTimeMillis()));
        }
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS356S0300000_47.l0;
        if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null) {
            searchSynthesisBulletActivity.Y4(strLIZ2, ((SearchNovelHelper) aLambdaS356S0300000_47.l2).LJIIJJI);
        }
        C2217211BjQ c2217211BjQLIZJ = ((SearchNovelHelper) aLambdaS356S0300000_47.l2).LIZJ.LIZJ();
        if (c2217211BjQLIZJ != null) {
            c2217211BjQLIZJ.LJIILIIL(((C2217301BjZ) aLambdaS356S0300000_47.l1).LIZIZ());
        }
        C2217211BjQ c2217211BjQLIZJ2 = ((SearchNovelHelper) aLambdaS356S0300000_47.l2).LIZJ.LIZJ();
        if (c2217211BjQLIZJ2 != null) {
            c2217211BjQLIZJ2.LJIILJJIL(((C2217301BjZ) aLambdaS356S0300000_47.l1).LIZ());
        }
        C2217211BjQ c2217211BjQLIZJ3 = ((SearchNovelHelper) aLambdaS356S0300000_47.l2).LIZJ.LIZJ();
        if (c2217211BjQLIZJ3 != null) {
            c2217211BjQLIZJ3.LJIILL(((C2217301BjZ) aLambdaS356S0300000_47.l1).LIZJ());
        }
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = ((SearchNovelHelper) aLambdaS356S0300000_47.l2).LJIIJ;
        c2218291BlA.getClass();
        C2218291BlA.LJIJJLI(iSchemaData, "history", "last_read");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MicroAppPangleHelper.Companion.InitResult initResultInitTTAdSdk = MicroAppPangleHelper.Companion.initTTAdSdk(((MicroAppPangleBannerView) aLambdaS356S0300000_47.l2).getAppContext().getApplicationContext());
        if (!initResultInitTTAdSdk.getSuccess()) {
            BdpLogger.e("MicroAppTTAdBannerView", "init TTAdSDK failed, stop creating view!");
            AdViewManager.CreateAdViewCallback createAdViewCallback = (AdViewManager.CreateAdViewCallback) aLambdaS356S0300000_47.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init TTAdSDK failed, ");
            sb.append(initResultInitTTAdSdk.getFailReason());
            createAdViewCallback.onError(1003, StringBuilderCache.release(sb));
            return null;
        }
        ((TimeLineHelper) aLambdaS356S0300000_47.l1).initSdkSuccess();
        if (MicroAppPangleBannerView.enableCacheRitId) {
            MiniAppPangleService miniAppPangleService = (MiniAppPangleService) ((MicroAppPangleBannerView) aLambdaS356S0300000_47.l2).getAppContext().getService(MiniAppPangleService.class);
            String str = ((MicroAppPangleBannerView) aLambdaS356S0300000_47.l2).mCallback.getAdViewModel().unitId;
            Intrinsics.checkNotNullExpressionValue(str, "mCallback.adViewModel.unitId");
            PangleRitIdRequester.PangleRitIdCallback.PangleAdData ritIdCache = miniAppPangleService.getRitIdCache(str, MicroAppPangleBannerView.cacheValidTime);
            if (ritIdCache != null) {
                ((TimeLineHelper) aLambdaS356S0300000_47.l1).requestSuccess(true);
                return ritIdCache;
            }
        }
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        BdpAppContext appContext = ((MicroAppPangleBannerView) aLambdaS356S0300000_47.l2).getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        PangleRitIdRequester pangleRitIdRequester = new PangleRitIdRequester(appContext);
        String str2 = ((MicroAppPangleBannerView) aLambdaS356S0300000_47.l2).mCallback.getAdViewModel().unitId;
        Intrinsics.checkNotNullExpressionValue(str2, "mCallback.adViewModel.unitId");
        final MicroAppPangleBannerView microAppPangleBannerView = (MicroAppPangleBannerView) aLambdaS356S0300000_47.l2;
        final TimeLineHelper timeLineHelper = (TimeLineHelper) aLambdaS356S0300000_47.l1;
        final AdViewManager.CreateAdViewCallback createAdViewCallback2 = (AdViewManager.CreateAdViewCallback) aLambdaS356S0300000_47.l0;
        pangleRitIdRequester.requestGetPangleRitId(str2, new PangleRitIdRequester.PangleRitIdCallback() { // from class: com.tt.miniapphost.ad.banner.pangle.MicroAppPangleBannerView$createAdViewAsync$1$2
            @Override // com.tt.miniapphost.ad.banner.pangle.PangleRitIdRequester.PangleRitIdCallback
            public void onSuccess(PangleRitIdRequester.PangleRitIdCallback.PangleAdData data) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                if (MicroAppPangleBannerView.enableCacheRitId) {
                    MiniAppPangleService miniAppPangleService2 = (MiniAppPangleService) microAppPangleBannerView.getAppContext().getService(MiniAppPangleService.class);
                    String str3 = microAppPangleBannerView.mCallback.getAdViewModel().unitId;
                    Intrinsics.checkNotNullExpressionValue(str3, "mCallback.adViewModel.unitId");
                    miniAppPangleService2.updateRitIdCache(str3, data);
                }
                timeLineHelper.requestSuccess(false);
                puppetValueSuspendChain.resume(data);
            }

            @Override // com.tt.miniapphost.ad.banner.pangle.PangleRitIdRequester.PangleRitIdCallback
            public void onFailed(int i, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestGetPangleRitId failed: ");
                sb2.append(i);
                sb2.append(", ");
                sb2.append(message);
                BdpLogger.e("MicroAppTTAdBannerView", StringBuilderCache.release(sb2));
                if (i == 28001017) {
                    createAdViewCallback2.onError(1001, message);
                } else {
                    createAdViewCallback2.onError(1003, message);
                }
                puppetValueSuspendChain.resume(null);
            }
        });
        return (PangleRitIdRequester.PangleRitIdCallback.PangleAdData) puppetValueSuspendChain.suspend();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsCanComment) aLambdaS356S0300000_47.l2).getNewHostUrl("canComment");
            ((AbsCanComment) aLambdaS356S0300000_47.l2).stageStartUp((ReqInfoCollect) aLambdaS356S0300000_47.l0, newHostUrl, "/api/comment/check/can_comment");
            ((C2227881C1n) aLambdaS356S0300000_47.l1).LIZ.getClass();
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/comment/check/can_comment");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            C2227871C1m c2227871C1m = ((C2227881C1n) aLambdaS356S0300000_47.l1).LIZ;
            c2227871C1m.getClass();
            JSONObject jSONObject = new JSONObject();
            String str = c2227871C1m.LIZ;
            if (str != null) {
                jSONObject.put("out_order_no", str);
            }
            String str2 = c2227871C1m.LIZIZ;
            if (str2 != null) {
                jSONObject.put(Constants.APP_ID, str2);
            }
            Long l = c2227871C1m.LIZJ;
            if (l != null) {
                jSONObject.put("user_id", l.longValue());
            }
            bdpRequest.setData(((AbsCanComment) aLambdaS356S0300000_47.l2).postJsonToBytes(jSONObject, bdpRequest));
            AbsCanComment absCanComment = (AbsCanComment) aLambdaS356S0300000_47.l2;
            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
            absCanComment.getClass();
            ((AbsCanComment) aLambdaS356S0300000_47.l2).stageRequest((ReqInfoCollect) aLambdaS356S0300000_47.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsCanComment) aLambdaS356S0300000_47.l2).doRequest("canComment", bdpRequest);
            ((AbsCanComment) aLambdaS356S0300000_47.l2).stageResponse((ReqInfoCollect) aLambdaS356S0300000_47.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    C2227961C1v data = C2227931C1s.LIZ(jSONObject2);
                    AbsCanComment absCanComment2 = (AbsCanComment) aLambdaS356S0300000_47.l2;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    absCanComment2.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(data, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsCanComment) aLambdaS356S0300000_47.l2).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsCanComment absCanComment3 = (AbsCanComment) aLambdaS356S0300000_47.l2;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absCanComment3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsCanComment) aLambdaS356S0300000_47.l2).stageFinish((ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsCanComment) aLambdaS356S0300000_47.l2).stageFinish((ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079 A[Catch: all -> 0x01ba, TryCatch #1 {all -> 0x01ba, blocks: (B:3:0x0010, B:6:0x0036, B:11:0x0054, B:12:0x0069, B:13:0x006a, B:15:0x0079, B:16:0x007e, B:18:0x0088, B:19:0x008d, B:20:0x00a1, B:22:0x00a7, B:23:0x00bd, B:25:0x013c, B:27:0x014d, B:28:0x017d, B:29:0x0199, B:32:0x01a8, B:7:0x0047), top: B:42:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088 A[Catch: all -> 0x01ba, TryCatch #1 {all -> 0x01ba, blocks: (B:3:0x0010, B:6:0x0036, B:11:0x0054, B:12:0x0069, B:13:0x006a, B:15:0x0079, B:16:0x007e, B:18:0x0088, B:19:0x008d, B:20:0x00a1, B:22:0x00a7, B:23:0x00bd, B:25:0x013c, B:27:0x014d, B:28:0x017d, B:29:0x0199, B:32:0x01a8, B:7:0x0047), top: B:42:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7 A[Catch: all -> 0x01ba, LOOP:0: B:20:0x00a1->B:22:0x00a7, LOOP_END, TryCatch #1 {all -> 0x01ba, blocks: (B:3:0x0010, B:6:0x0036, B:11:0x0054, B:12:0x0069, B:13:0x006a, B:15:0x0079, B:16:0x007e, B:18:0x0088, B:19:0x008d, B:20:0x00a1, B:22:0x00a7, B:23:0x00bd, B:25:0x013c, B:27:0x014d, B:28:0x017d, B:29:0x0199, B:32:0x01a8, B:7:0x0047), top: B:42:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013c A[Catch: all -> 0x01ba, TryCatch #1 {all -> 0x01ba, blocks: (B:3:0x0010, B:6:0x0036, B:11:0x0054, B:12:0x0069, B:13:0x006a, B:15:0x0079, B:16:0x007e, B:18:0x0088, B:19:0x008d, B:20:0x00a1, B:22:0x00a7, B:23:0x00bd, B:25:0x013c, B:27:0x014d, B:28:0x017d, B:29:0x0199, B:32:0x01a8, B:7:0x0047), top: B:42:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0199 A[Catch: all -> 0x01ba, TryCatch #1 {all -> 0x01ba, blocks: (B:3:0x0010, B:6:0x0036, B:11:0x0054, B:12:0x0069, B:13:0x006a, B:15:0x0079, B:16:0x007e, B:18:0x0088, B:19:0x008d, B:20:0x00a1, B:22:0x00a7, B:23:0x00bd, B:25:0x013c, B:27:0x014d, B:28:0x017d, B:29:0x0199, B:32:0x01a8, B:7:0x0047), top: B:42:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS356S0300000_47 r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS356S0300000_47.invoke$1(kotlin.jvm.internal.ALambdaS356S0300000_47, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        NetResult<?> netResult;
        String strParamErrMsg;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            ((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).stageStartUp((ReqInfoCollect) aLambdaS356S0300000_47.l0, "https://ma.zijieapi.com", "/api/apps/v1/ad/get_draw_info");
            strParamErrMsg = ((GetDrawInfoParams) aLambdaS356S0300000_47.l1).paramErrMsg();
        } finally {
            try {
                ((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).stageFinish((ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        if (strParamErrMsg == null) {
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse("https://ma.zijieapi.com").buildUpon().path("/api/apps/v1/ad/get_draw_info");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.setNeedAddCommonParam(true);
            bdpRequest.addHeader("Content-Type", "application/json");
            GetDrawInfoObj getDrawInfoObj = ((GetDrawInfoParams) aLambdaS356S0300000_47.l1).postData;
            JSONObject json = getDrawInfoObj.toJSON();
            json.put("aid", ((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).getAidParam());
            json.put("appid", ((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).getAppIdParam());
            bdpRequest.setData(((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).postJsonToBytes(json, bdpRequest));
            AbsDrawAdInfoRequester absDrawAdInfoRequester = (AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absDrawAdInfoRequester.check_GetDrawInfo_RequestValidOrThrow(map2, headers, getDrawInfoObj);
            ((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).stageRequest((ReqInfoCollect) aLambdaS356S0300000_47.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).doRequest("GetDrawInfo", bdpRequest);
            ((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).stageResponse((ReqInfoCollect) aLambdaS356S0300000_47.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject.getInt("err_no");
                if (i == 0) {
                    GetDrawInfoModel model = GetDrawInfoModel.Companion.parseModel(jSONObject);
                    AbsDrawAdInfoRequester absDrawAdInfoRequester2 = (AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absDrawAdInfoRequester2.check_GetDrawInfo_ResultValidOrThrow(model, headers2, map2, headers3, getDrawInfoObj);
                    ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(model, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), null, null));
                }
            } else {
                AbsDrawAdInfoRequester absDrawAdInfoRequester3 = (AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absDrawAdInfoRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            ((AbsDrawAdInfoRequester) aLambdaS356S0300000_47.l2).stageFinish((ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult, "");
            return netResult;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("API : GetDrawInfo request param ");
        sb.append(strParamErrMsg);
        throw new ReqParamError(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.1C1j, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).getNewHostUrl("uploadUsingInfo");
            ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).stageStartUp((ReqInfoCollect) aLambdaS356S0300000_47.l0, newHostUrl, "/api/apps/exit_window/upload_info");
            ((C2227441Bzv) aLambdaS356S0300000_47.l1).LIZ.getClass();
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/exit_window/upload_info");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.setNeedAddCommonParam(true);
            bdpRequest.addHeader("Content-Type", "application/json");
            C2227351Bzm c2227351Bzm = ((C2227441Bzv) aLambdaS356S0300000_47.l1).LIZ;
            JSONObject jSONObjectLIZ = c2227351Bzm.LIZ();
            jSONObjectLIZ.put(Constants.APP_ID, ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).getAppIdParam());
            jSONObjectLIZ.put("timestamp", ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).getTimestampParam());
            jSONObjectLIZ.put("use_duration", ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).getUseDurationParam());
            jSONObjectLIZ.put("show_ad_times", ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).getShowAdTimesParam());
            String infoBizExtraParam = ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).getInfoBizExtraParam();
            if (infoBizExtraParam != null) {
                jSONObjectLIZ.put("biz_extra", infoBizExtraParam);
            }
            jSONObjectLIZ.put("page_path", ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).getPagePathParam());
            bdpRequest.setData(((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).postJsonToBytes(jSONObjectLIZ, bdpRequest));
            AbsRevisitGuideRequester absRevisitGuideRequester = (AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absRevisitGuideRequester.check_UploadUsingInfo_RequestValidOrThrow(map2, headers, c2227351Bzm);
            ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).stageRequest((ReqInfoCollect) aLambdaS356S0300000_47.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).doRequest("uploadUsingInfo", bdpRequest);
            ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).stageResponse((ReqInfoCollect) aLambdaS356S0300000_47.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                final JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject.getInt("err_no");
                if (i == 0) {
                    ?? r9 = new Object(jSONObject) { // from class: X.1C1j
                        public static final /* synthetic */ int LIZ = 0;

                        {
                            Intrinsics.checkNotNullParameter(jSONObject, "_rawJson_");
                        }
                    };
                    if (jSONObject.has("data")) {
                        JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                    }
                    AbsRevisitGuideRequester absRevisitGuideRequester2 = (AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absRevisitGuideRequester2.check_UploadUsingInfo_ResultValidOrThrow(r9, headers2, map2, headers3, c2227351Bzm);
                    ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(r9, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_msg"), null, null));
                }
            } else {
                AbsRevisitGuideRequester absRevisitGuideRequester3 = (AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absRevisitGuideRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).stageFinish((ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsRevisitGuideRequester) aLambdaS356S0300000_47.l2).stageFinish((ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult, "");
        return netResult;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getNewHostUrl("FacialGetTicket");
            ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).stageStartUp((ReqInfoCollect) aLambdaS356S0300000_47.l0, newHostUrl, "/api/apps/facial_recognition/v2/get_ticket");
            String strParamErrMsg = ((FacialGetTicketParams) aLambdaS356S0300000_47.l1).paramErrMsg();
            if (strParamErrMsg == null) {
                HashMap map2 = new HashMap();
                Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/facial_recognition/v2/get_ticket");
                for (Map.Entry entry : map2.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("POST");
                bdpRequest.addHeader("Content-Type", "application/json");
                FacialGetTicketObj facialGetTicketObj = ((FacialGetTicketParams) aLambdaS356S0300000_47.l1).postData;
                JSONObject json = facialGetTicketObj.toJSON();
                json.put("aid", ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getAidParam());
                json.put(Constants.APP_ID, ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getEncryptAppIdParam());
                json.put("host_version", ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getHostVersionParam());
                json.put("ttcode", ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getTtCodeParam());
                bdpRequest.setData(((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).postJsonToBytes(json, bdpRequest));
                AbsFacialVerifyRequester absFacialVerifyRequester = (AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2;
                Map<String, String> headers = bdpRequest.getHeaders();
                Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                absFacialVerifyRequester.check_FacialGetTicket_RequestValidOrThrow(map2, headers, facialGetTicketObj);
                ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).stageRequest((ReqInfoCollect) aLambdaS356S0300000_47.l0, map2, bdpRequest);
                BdpResponse bdpResponseDoRequest = ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).doRequest("FacialGetTicket", bdpRequest);
                ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).stageResponse((ReqInfoCollect) aLambdaS356S0300000_47.l0, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                    int i = jSONObject.getInt("err_no");
                    if (i == 0) {
                        FacialGetTicketModel model = FacialGetTicketModel.Companion.parseModel(jSONObject);
                        AbsFacialVerifyRequester absFacialVerifyRequester2 = (AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2;
                        Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                        Map<String, String> headers3 = bdpRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                        absFacialVerifyRequester2.check_FacialGetTicket_ResultValidOrThrow(model, headers2, map2, headers3, facialGetTicketObj);
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult(model, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        netResult = new NetResult(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), null, null));
                    }
                } else {
                    AbsFacialVerifyRequester absFacialVerifyRequester3 = (AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absFacialVerifyRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                AbsNetRequester.stageFinish$default((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2, (ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult, null, 4, null);
                return netResult;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("API : FacialGetTicket request param ");
            sb.append(strParamErrMsg);
            throw new ReqParamError(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsFacialVerifyRequester$requestFacialGetTicket$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2, (ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                AbsFacialVerifyRequester absFacialVerifyRequester4 = (AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS356S0300000_47.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absFacialVerifyRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x01ab: IGET (r0 I:java.lang.Object) = (r2 I:kotlin.jvm.internal.ALambdaS356S0300000_47) A[Catch: all -> 0x01cc] (LINE:50790827) kotlin.jvm.internal.ALambdaS356S0300000_47.l2 java.lang.Object, block:B:24:0x01a0 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x01cd: IGET (r1 I:java.lang.Object) = (r2 I:kotlin.jvm.internal.ALambdaS356S0300000_47) (LINE:50790861) kotlin.jvm.internal.ALambdaS356S0300000_47.l2 java.lang.Object, block:B:28:0x01cd */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS356S0300000_47] */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.jvm.internal.ALambdaS356S0300000_47] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        ?? r2;
        ?? r22;
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getNewHostUrl("FacialWrapRes");
            ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).stageStartUp((ReqInfoCollect) aLambdaS356S0300000_47.l0, newHostUrl, "/api/apps/facial_recognition/v2/wrap_res");
            String strParamErrMsg = ((FacialWrapResParams) aLambdaS356S0300000_47.l1).paramErrMsg();
            if (strParamErrMsg == null) {
                HashMap map2 = new HashMap();
                Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/facial_recognition/v2/wrap_res");
                for (Map.Entry entry : map2.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("POST");
                bdpRequest.addHeader("Content-Type", "application/json");
                FacialWrapResObj facialWrapResObj = ((FacialWrapResParams) aLambdaS356S0300000_47.l1).postData;
                JSONObject json = facialWrapResObj.toJSON();
                json.put("aid", ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getAidParam());
                json.put("type", ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getTypeParam());
                json.put(Constants.APP_ID, ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getEncryptAppIdParam());
                json.put("ttcode", ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).getTtCodeParam());
                bdpRequest.setData(((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).postJsonToBytes(json, bdpRequest));
                AbsFacialVerifyRequester absFacialVerifyRequester = (AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2;
                Map<String, String> headers = bdpRequest.getHeaders();
                Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                absFacialVerifyRequester.check_FacialWrapRes_RequestValidOrThrow(map2, headers, facialWrapResObj);
                ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).stageRequest((ReqInfoCollect) aLambdaS356S0300000_47.l0, map2, bdpRequest);
                BdpResponse bdpResponseDoRequest = ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).doRequest("FacialWrapRes", bdpRequest);
                ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).stageResponse((ReqInfoCollect) aLambdaS356S0300000_47.l0, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                    int i = jSONObject.getInt("err_no");
                    if (i == 0) {
                        FacialWrapResModel model = FacialWrapResModel.Companion.parseModel(jSONObject);
                        AbsFacialVerifyRequester absFacialVerifyRequester2 = (AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2;
                        Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                        Map<String, String> headers3 = bdpRequest.getHeaders();
                        Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                        absFacialVerifyRequester2.check_FacialWrapRes_ResultValidOrThrow(model, headers2, map2, headers3, facialWrapResObj);
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult(model, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        netResult = new NetResult(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), null, null));
                    }
                } else {
                    AbsFacialVerifyRequester absFacialVerifyRequester3 = (AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absFacialVerifyRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                AbsNetRequester.stageFinish$default((AbsFacialVerifyRequester) aLambdaS356S0300000_47.l2, (ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult, null, 4, null);
                return netResult;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("API : FacialWrapRes request param ");
            sb.append(strParamErrMsg);
            throw new ReqParamError(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsFacialVerifyRequester$requestFacialWrapRes$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((AbsFacialVerifyRequester) r22.l2).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((AbsFacialVerifyRequester) r22.l2, (ReqInfoCollect) r22.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                AbsFacialVerifyRequester absFacialVerifyRequester4 = (AbsFacialVerifyRequester) r2.l2;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) r2.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absFacialVerifyRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS356S0300000_47 aLambdaS356S0300000_47, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            ((C480050IlM) aLambdaS356S0300000_47.l2).stageStartUp((ReqInfoCollect) aLambdaS356S0300000_47.l0, "https://minigame.zijieapi.com", "/mgplatform/api/apps/data/rank/get");
            String strLIZ = ((C2227861C1l) aLambdaS356S0300000_47.l1).LIZ();
            if (strLIZ == null) {
                HashMap map2 = new HashMap();
                map2.put("mp_id", ((C480050IlM) aLambdaS356S0300000_47.l2).getAppIdParam());
                map2.put("session", ((C480050IlM) aLambdaS356S0300000_47.l2).getPlatformSessionParam());
                map2.put("aid", ((C480050IlM) aLambdaS356S0300000_47.l2).getAidParam());
                map2.put("data_type", ((C2227861C1l) aLambdaS356S0300000_47.l1).LIZ);
                map2.put("rank_type", ((C2227861C1l) aLambdaS356S0300000_47.l1).LIZIZ);
                map2.put("relation_type", ((C2227861C1l) aLambdaS356S0300000_47.l1).LIZJ);
                map2.put("page_num", ((C2227861C1l) aLambdaS356S0300000_47.l1).LIZLLL);
                map2.put("page_size", ((C2227861C1l) aLambdaS356S0300000_47.l1).LJ);
                String str = ((C2227861C1l) aLambdaS356S0300000_47.l1).LJI;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                map2.put("zone_id", str);
                Uri.Builder builderPath = Uri.parse("https://minigame.zijieapi.com").buildUpon().path("/mgplatform/api/apps/data/rank/get");
                for (Map.Entry entry : map2.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("GET");
                bdpRequest.addHeader("Content-Type", ((C2227861C1l) aLambdaS356S0300000_47.l1).LJII);
                bdpRequest.setConnectTimeOut(Long.parseLong(((C2227861C1l) aLambdaS356S0300000_47.l1).LJFF));
                bdpRequest.setReadTimeOut(Long.parseLong(((C2227861C1l) aLambdaS356S0300000_47.l1).LJFF));
                bdpRequest.setWriteTimeOut(Long.parseLong(((C2227861C1l) aLambdaS356S0300000_47.l1).LJFF));
                C480050IlM c480050IlM = (C480050IlM) aLambdaS356S0300000_47.l2;
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                c480050IlM.getClass();
                ((C480050IlM) aLambdaS356S0300000_47.l2).stageRequest((ReqInfoCollect) aLambdaS356S0300000_47.l0, map2, bdpRequest);
                BdpResponse bdpResponseDoRequest = ((C480050IlM) aLambdaS356S0300000_47.l2).doRequest("requestRankListData", bdpRequest);
                ((C480050IlM) aLambdaS356S0300000_47.l2).stageResponse((ReqInfoCollect) aLambdaS356S0300000_47.l0, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                    int i = jSONObject.getInt("err_no");
                    if (i == 0) {
                        C2229401C7j data = C2229341C7d.LIZ(jSONObject);
                        C480050IlM c480050IlM2 = (C480050IlM) aLambdaS356S0300000_47.l2;
                        Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                        Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                        c480050IlM2.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult(data, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        netResult = new NetResult(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((C480050IlM) aLambdaS356S0300000_47.l2).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_msg"), null, null));
                    }
                } else {
                    C480050IlM c480050IlM3 = (C480050IlM) aLambdaS356S0300000_47.l2;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message != null) {
                        str2 = message;
                    }
                    netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), c480050IlM3.createNetErrorInfo(code, str2, bdpResponseDoRequest.getThrowable()));
                }
                AbsNetRequester.stageFinish$default((C480050IlM) aLambdaS356S0300000_47.l2, (ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult, null, 4, null);
                return netResult;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("API : requestRankListData request param ");
            sb.append(strLIZ);
            throw new ReqParamError(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.bu.ra.AbsRankListRequester$requestRankListData$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((C480050IlM) aLambdaS356S0300000_47.l2).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((C480050IlM) aLambdaS356S0300000_47.l2, (ReqInfoCollect) aLambdaS356S0300000_47.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                C480050IlM c480050IlM4 = (C480050IlM) aLambdaS356S0300000_47.l2;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS356S0300000_47.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(c480050IlM4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(AbsDrawAdInfoRequester absDrawAdInfoRequester, ReqInfoCollect reqInfoCollect, GetDrawInfoParams getDrawInfoParams, int i) {
        super(2);
        this.$t = i;
        this.l2 = absDrawAdInfoRequester;
        this.l0 = reqInfoCollect;
        this.l1 = getDrawInfoParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(MicroAppPangleBannerView microAppPangleBannerView, AdViewManager.CreateAdViewCallback createAdViewCallback, TimeLineHelper timeLineHelper, int i) {
        super(2);
        this.$t = i;
        this.l2 = microAppPangleBannerView;
        this.l0 = createAdViewCallback;
        this.l1 = timeLineHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(MicroAppDrawAdView microAppDrawAdView, DrawAdManager.CreateDrawAdCallback createDrawAdCallback, TimeLineHelper timeLineHelper, int i) {
        super(2);
        this.$t = i;
        this.l2 = microAppDrawAdView;
        this.l0 = createDrawAdCallback;
        this.l1 = timeLineHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(AbsCanComment absCanComment, ReqInfoCollect reqInfoCollect, C2227881C1n c2227881C1n, int i) {
        super(2);
        this.$t = i;
        this.l2 = absCanComment;
        this.l0 = reqInfoCollect;
        this.l1 = c2227881C1n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(C480050IlM c480050IlM, ReqInfoCollect reqInfoCollect, C2227861C1l c2227861C1l, int i) {
        super(2);
        this.$t = i;
        this.l2 = c480050IlM;
        this.l0 = reqInfoCollect;
        this.l1 = c2227861C1l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(AbsQueryTaskTemplatesByAppid absQueryTaskTemplatesByAppid, ReqInfoCollect reqInfoCollect, C1C0D c1c0d, int i) {
        super(2);
        this.$t = i;
        this.l2 = absQueryTaskTemplatesByAppid;
        this.l0 = reqInfoCollect;
        this.l1 = c1c0d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(AbsFacialVerifyRequester absFacialVerifyRequester, ReqInfoCollect reqInfoCollect, FacialGetTicketParams facialGetTicketParams, int i) {
        super(2);
        this.$t = i;
        this.l2 = absFacialVerifyRequester;
        this.l0 = reqInfoCollect;
        this.l1 = facialGetTicketParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS356S0300000_47(AbsFacialVerifyRequester absFacialVerifyRequester, ReqInfoCollect reqInfoCollect, FacialWrapResParams facialWrapResParams, int i) {
        super(2);
        this.$t = i;
        this.l2 = absFacialVerifyRequester;
        this.l0 = reqInfoCollect;
        this.l1 = facialWrapResParams;
    }
}
