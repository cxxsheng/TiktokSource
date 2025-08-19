package kotlin.jvm.internal;

import X.C1C58;
import X.C2228851C5g;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CallContainerApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudUploadFileApiHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCloudUploadFileApiHandler;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdLoadType;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.cloud.CallContainerService;
import com.tt.miniapp.cloud.CloudRequest;
import com.tt.miniapphost.ad.banner.pangle.MicroAppPangleBannerView;
import com.tt.miniapphost.ad.banner.pangle.MicroAppPangleHelper;
import com.tt.miniapphost.ad.banner.pangle.PangleRitIdRequester;
import com.tt.miniapphost.ad.util.TimeLineHelper;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS184S0400000_47 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS184S0400000_47 aLambdaS184S0400000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpNetResponse second = ((CallContainerService) ((CallContainerApiHandler) aLambdaS184S0400000_47.l3).LIZLLL.getValue()).queryPrefetchResult((CloudRequest) aLambdaS184S0400000_47.l0).getSecond();
        if (second != null) {
            ((CallContainerApiHandler) aLambdaS184S0400000_47.l3).LIZIZ((CloudRequest) aLambdaS184S0400000_47.l0, second, "refreshSid");
        } else {
            CallContainerApiHandler callContainerApiHandler = (CallContainerApiHandler) aLambdaS184S0400000_47.l3;
            C1C58 c1c58 = (C1C58) aLambdaS184S0400000_47.l2;
            String strOptString = ((JSONObject) aLambdaS184S0400000_47.l1).optString("sid");
            Intrinsics.checkNotNullExpressionValue(strOptString, "extra.optString(AwemeCloudConstant.Extra.SID)");
            callContainerApiHandler.LIZJ(c1c58, strOptString, (CloudRequest) aLambdaS184S0400000_47.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS184S0400000_47 aLambdaS184S0400000_47, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MicroAppPangleHelper.Companion.InitResult initResultInitTTAdSdk = MicroAppPangleHelper.Companion.initTTAdSdk((Application) aLambdaS184S0400000_47.l0);
        if (!initResultInitTTAdSdk.getSuccess()) {
            BdpLogger.e("MicroAppPangleHelper", "init TTAdSDK failed, stop creating view!");
            MiniAppAdModel miniAppAdModel = (MiniAppAdModel) aLambdaS184S0400000_47.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init TTAdSDK failed, ");
            sb.append(initResultInitTTAdSdk.getFailReason());
            miniAppAdModel.onAdError(1003, StringBuilderCache.release(sb), 1, "F");
            AdCallback adCallback = (AdCallback) aLambdaS184S0400000_47.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init TTAdSDK failed, ");
            sb2.append(initResultInitTTAdSdk.getFailReason());
            adCallback.onFailure(1003, StringBuilderCache.release(sb2), 1, "F");
            return null;
        }
        ((TimeLineHelper) aLambdaS184S0400000_47.l3).initSdkSuccess();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS184S0400000_47 aLambdaS184S0400000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PangleRitIdRequester.PangleRitIdCallback.PangleAdData pangleAdData = (PangleRitIdRequester.PangleRitIdCallback.PangleAdData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (pangleAdData == null) {
            return null;
        }
        MicroAppPangleBannerView microAppPangleBannerView = (MicroAppPangleBannerView) aLambdaS184S0400000_47.l3;
        final int[] correctedSize = microAppPangleBannerView.parseCorrectedSize(microAppPangleBannerView.mCallback.getAdViewModel().width, pangleAdData.getWidth(), pangleAdData.getHeight());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parseCorrectedSize: ");
        sb.append(correctedSize[0]);
        sb.append(", ");
        sb.append(correctedSize[1]);
        BdpLogger.i("MicroAppTTAdBannerView", StringBuilderCache.release(sb));
        AdSlot.Builder builder = new AdSlot.Builder();
        builder.setCodeId(pangleAdData.getRitId());
        builder.setSupportDeepLink(true);
        builder.setAdCount(1);
        builder.setExpressViewAcceptedSize(UIUtils.px2dip((Context) aLambdaS184S0400000_47.l1, correctedSize[0]), UIUtils.px2dip((Context) aLambdaS184S0400000_47.l1, correctedSize[1]));
        builder.setAdLoadType(TTAdLoadType.PRELOAD);
        builder.setUserData(((MicroAppPangleBannerView) aLambdaS184S0400000_47.l3).buildUserDataJsonString());
        AdSlot adSlotBuild = builder.build();
        AdEventServiceImpl.appAdRequest(((MicroAppPangleBannerView) aLambdaS184S0400000_47.l3).getAppContext(), ((MicroAppPangleBannerView) aLambdaS184S0400000_47.l3).mCallback.getAdViewModel().getType(), ((MicroAppPangleBannerView) aLambdaS184S0400000_47.l3).mCallback.getAdViewModel().unitId, Boolean.TRUE);
        TTAdManager adManager = TTAdSdk.getAdManager();
        Context currentActivity = ((MicroAppPangleBannerView) aLambdaS184S0400000_47.l3).getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = (Context) aLambdaS184S0400000_47.l1;
        }
        TTAdNative tTAdNativeCreateAdNative = adManager.createAdNative(currentActivity);
        final AdViewManager.CreateAdViewCallback createAdViewCallback = (AdViewManager.CreateAdViewCallback) aLambdaS184S0400000_47.l0;
        final MicroAppPangleBannerView microAppPangleBannerView2 = (MicroAppPangleBannerView) aLambdaS184S0400000_47.l3;
        final TimeLineHelper timeLineHelper = (TimeLineHelper) aLambdaS184S0400000_47.l2;
        tTAdNativeCreateAdNative.loadBannerExpressAd(adSlotBuild, new TTAdNative.NativeExpressAdListener() { // from class: com.tt.miniapphost.ad.banner.pangle.MicroAppPangleBannerView$createAdViewAsync$2$1
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
            public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onNativeExpressAdLoad: ");
                sb2.append(list);
                BdpLogger.d("MicroAppTTAdBannerView", StringBuilderCache.release(sb2));
                if (list != null && !list.isEmpty()) {
                    timeLineHelper.requestAdSuccess();
                    TTNativeExpressAd tTNativeExpressAd = list.get(0);
                    final MicroAppPangleBannerView microAppPangleBannerView3 = microAppPangleBannerView2;
                    final AdViewManager.CreateAdViewCallback createAdViewCallback2 = createAdViewCallback;
                    final int[] iArr = correctedSize;
                    final TimeLineHelper timeLineHelper2 = timeLineHelper;
                    tTNativeExpressAd.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.tt.miniapphost.ad.banner.pangle.MicroAppPangleBannerView$createAdViewAsync$2$1$onNativeExpressAdLoad$1
                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onAdClicked(View view, int i) {
                            BdpLogger.d("MicroAppTTAdBannerView", "onAdClicked");
                            AdEventServiceImpl.appAdClick(microAppPangleBannerView3.getAppContext(), microAppPangleBannerView3.mCallback.getAdViewModel().getType(), microAppPangleBannerView3.mCallback.getAdViewModel().unitId, Boolean.TRUE);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onAdShow(View view, int i) {
                            BdpLogger.d("MicroAppTTAdBannerView", "onAdShow");
                            AdEventServiceImpl.appAdShow(microAppPangleBannerView3.getAppContext(), microAppPangleBannerView3.mCallback.getAdViewModel().getType(), microAppPangleBannerView3.mCallback.getAdViewModel().unitId, Boolean.TRUE);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onRenderFail(View view, String str, int i) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onRenderFail: code: ");
                            sb3.append(i);
                            sb3.append(", msg: ");
                            sb3.append(str);
                            BdpLogger.e("MicroAppTTAdBannerView", StringBuilderCache.release(sb3));
                            AdViewManager.CreateAdViewCallback createAdViewCallback3 = createAdViewCallback2;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("render error, ");
                            sb4.append(str);
                            createAdViewCallback3.onError(1003, StringBuilderCache.release(sb4));
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onRenderSuccess(View view, float f, float f2) {
                            BdpLogger.i("MicroAppTTAdBannerView", "onRenderSuccess");
                            microAppPangleBannerView3.mView = view;
                            AdViewManager.CreateAdViewCallback createAdViewCallback3 = createAdViewCallback2;
                            int[] iArr2 = iArr;
                            createAdViewCallback3.onViewCreated(view, iArr2[0], iArr2[1]);
                            timeLineHelper2.renderAdSuccess();
                        }
                    });
                    TTNativeExpressAd tTNativeExpressAd2 = list.get(0);
                    Activity currentActivity2 = microAppPangleBannerView2.getAppContext().getCurrentActivity();
                    final MicroAppPangleBannerView microAppPangleBannerView4 = microAppPangleBannerView2;
                    tTNativeExpressAd2.setDislikeCallback(currentActivity2, new TTAdDislike.DislikeInteractionCallback() { // from class: com.tt.miniapphost.ad.banner.pangle.MicroAppPangleBannerView$createAdViewAsync$2$1$onNativeExpressAdLoad$2
                        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                        public void onCancel() {
                            BdpLogger.i("MicroAppTTAdBannerView", "onCancel");
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                        public void onShow() {
                            BdpLogger.i("MicroAppTTAdBannerView", "onShow");
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                        public void onSelected(int i, String str, boolean z) {
                            BdpLogger.i("MicroAppTTAdBannerView", "onSelected");
                            microAppPangleBannerView4.mCallback.onCloseAdContainer();
                        }
                    });
                    list.get(0).render();
                    AdEventServiceImpl.appAdRequestSuccess(microAppPangleBannerView2.getAppContext(), microAppPangleBannerView2.mCallback.getAdViewModel().getType(), microAppPangleBannerView2.mCallback.getAdViewModel().unitId, Boolean.TRUE);
                    return;
                }
                createAdViewCallback.onError(1003, "ad load success but ad list is empty");
                AdEventServiceImpl.appAdRequestFail(microAppPangleBannerView2.getAppContext(), microAppPangleBannerView2.mCallback.getAdViewModel().getType(), microAppPangleBannerView2.mCallback.getAdViewModel().unitId, 1003, "ad load success but ad list is empty", Boolean.TRUE);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
            public void onError(int i, String str) {
                int iMapToBannerAdErrCode = MicroAppPangleHelper.Companion.mapToBannerAdErrCode(i);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("on loadBannerExpressAd error: ");
                sb2.append(i);
                sb2.append(", ");
                sb2.append(str);
                sb2.append(", mappedCode: ");
                sb2.append(iMapToBannerAdErrCode);
                BdpLogger.e("MicroAppTTAdBannerView", StringBuilderCache.release(sb2));
                AdViewManager.CreateAdViewCallback createAdViewCallback2 = createAdViewCallback;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request ad failed:");
                sb3.append(str);
                sb3.append(", serverCode=");
                sb3.append(i);
                createAdViewCallback2.onError(iMapToBannerAdErrCode, StringBuilderCache.release(sb3));
                AdEventServiceImpl.appAdRequestFail(microAppPangleBannerView2.getAppContext(), microAppPangleBannerView2.mCallback.getAdViewModel().getType(), microAppPangleBannerView2.mCallback.getAdViewModel().unitId, iMapToBannerAdErrCode, str, Boolean.TRUE);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS184S0400000_47 r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS184S0400000_47.invoke$1(kotlin.jvm.internal.ALambdaS184S0400000_47, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS184S0400000_47 r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS184S0400000_47.invoke$2(kotlin.jvm.internal.ALambdaS184S0400000_47, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0400000_47(CloudUploadFileApiHandler cloudUploadFileApiHandler, C2228851C5g c2228851C5g, File file, ApiInvokeInfo apiInvokeInfo, int i) {
        super(2);
        this.$t = i;
        this.l3 = cloudUploadFileApiHandler;
        this.l2 = c2228851C5g;
        this.l1 = file;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0400000_47(Application application, MiniAppAdModel miniAppAdModel, AdCallback adCallback, TimeLineHelper timeLineHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = application;
        this.l2 = miniAppAdModel;
        this.l1 = adCallback;
        this.l3 = timeLineHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0400000_47(CallContainerApiHandler callContainerApiHandler, CloudRequest cloudRequest, C1C58 c1c58, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l3 = callContainerApiHandler;
        this.l0 = cloudRequest;
        this.l2 = c1c58;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0400000_47(com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler cloudUploadFileApiHandler, AbsCloudUploadFileApiHandler.ParamParser paramParser, File file, ApiInvokeInfo apiInvokeInfo, int i) {
        super(2);
        this.$t = i;
        this.l3 = cloudUploadFileApiHandler;
        this.l2 = paramParser;
        this.l1 = file;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS184S0400000_47(MicroAppPangleBannerView microAppPangleBannerView, Context context, AdViewManager.CreateAdViewCallback createAdViewCallback, TimeLineHelper timeLineHelper, int i) {
        super(2);
        this.$t = i;
        this.l3 = microAppPangleBannerView;
        this.l1 = context;
        this.l0 = createAdViewCallback;
        this.l2 = timeLineHelper;
    }
}
