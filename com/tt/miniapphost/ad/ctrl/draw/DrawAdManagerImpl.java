package com.tt.miniapphost.ad.ctrl.draw;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.manager.DrawAdManager;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.model.DrawAdViewModel;
import com.tt.miniapp.util.GsonUtil;
import com.tt.miniapphost.ad.mannor.AbsDrawAdInfoRequester;
import com.tt.miniapphost.ad.mannor.GetDrawInfoModel;
import com.tt.miniapphost.ad.mannor.GetDrawInfoObj;
import com.tt.miniapphost.ad.mannor.GetDrawInfoParams;
import com.tt.miniapphost.ad.mannor.draw.MicroAppDrawAdView;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class DrawAdManagerImpl extends DrawAdManager {
    public MicroAppDrawAdView mAdView;

    @Override // com.tt.miniapp.ad.manager.DrawAdManager
    public void onDestroy() {
        MicroAppDrawAdView microAppDrawAdView = this.mAdView;
        if (microAppDrawAdView != null) {
            microAppDrawAdView.onDestroy();
        }
    }

    @Override // com.tt.miniapp.ad.manager.DrawAdManager
    public void onEnterScreen() {
        MicroAppDrawAdView microAppDrawAdView = this.mAdView;
        if (microAppDrawAdView != null) {
            microAppDrawAdView.onEnterScreen();
        }
    }

    @Override // com.tt.miniapp.ad.manager.DrawAdManager
    public void onLeaveScreen() {
        MicroAppDrawAdView microAppDrawAdView = this.mAdView;
        if (microAppDrawAdView != null) {
            microAppDrawAdView.onLeaveScreen();
        }
    }

    @Override // com.tt.miniapp.ad.manager.DrawAdManager
    public void onPageResume() {
        MicroAppDrawAdView microAppDrawAdView = this.mAdView;
        if (microAppDrawAdView != null) {
            microAppDrawAdView.onPageResume();
        }
    }

    @Override // com.tt.miniapp.ad.manager.DrawAdManager
    public void onPagePause(int i) {
        MicroAppDrawAdView microAppDrawAdView = this.mAdView;
        if (microAppDrawAdView != null) {
            microAppDrawAdView.onPagePause(i, null);
        }
    }

    public JSONObject getExtraJsonObject(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = null;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey())) {
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    try {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ct.dra3.dra16", "gexjob", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("DrawAdManagerImpl", e);
                    }
                }
            }
        }
        return jSONObject;
    }

    public AdInfoData analysisAdInfoData(JSONObject jSONObject) {
        AdData adData;
        Map<String, ComponentData> componentDataMap;
        String data;
        String data2;
        if (jSONObject == null) {
            return new AdInfoData("adInfoJson == null");
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_data");
            String strOptString = jSONObject.optString("log_extra");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("style_template");
            StyleTemplate styleTemplate = null;
            if (jSONObjectOptJSONObject != null) {
                adData = (AdData) GsonUtil.INSTANCE.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), AdData.class);
            } else {
                adData = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObjectOptJSONObject2 != null && (componentDataMap = (styleTemplate = (StyleTemplate) GsonUtil.INSTANCE.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2), StyleTemplate.class)).getComponentDataMap()) != null) {
                ComponentData componentData = componentDataMap.get("1439");
                if (componentData != null && (data2 = componentData.getData()) != null) {
                    jSONObject2 = new JSONObject(data2);
                }
                ComponentData componentData2 = componentDataMap.get("1275");
                if (componentData2 != null && (data = componentData2.getData()) != null) {
                    jSONObject3 = new JSONObject(data);
                }
            }
            return new AdInfoData(adData, strOptString, styleTemplate, jSONObject2, jSONObject3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ct.dra3.dra16", "anaadid", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("DrawAdManagerImpl", e);
            return new AdInfoData(e.getMessage());
        }
    }

    public DrawAdManagerImpl(DrawAdManager.Callback callback, int i) {
        super(callback, i);
    }

    @Override // com.tt.miniapp.ad.manager.DrawAdManager
    public void onCreateDrawAdView(DrawAdViewModel drawAdViewModel, DrawAdManager.CreateDrawAdCallback createDrawAdCallback) {
        MicroAppDrawAdView microAppDrawAdView = new MicroAppDrawAdView(this, drawAdViewModel, this.mCallback);
        this.mAdView = microAppDrawAdView;
        microAppDrawAdView.createDrawAdViewAsync(createDrawAdCallback);
    }

    @Override // com.tt.miniapp.ad.manager.DrawAdManager
    public void getDrawAdInfo(BdpAppContext bdpAppContext, DrawAdManager.DrawAdRequestCallback drawAdRequestCallback) {
        Object preloadDrawAdInfo = getAdContextService().getPreloadDrawAdInfo(true);
        if (preloadDrawAdInfo == null) {
            this.hasRequestCache = 0;
            this.hasPreloadCache = 0;
            requestDrawAd(bdpAppContext, false, drawAdRequestCallback);
        } else {
            String appId = bdpAppContext.getAppInfo().getAppId();
            if (!TextUtils.isEmpty(appId)) {
                removeIsRequest(appId);
            }
            this.hasRequestCache = 1;
            this.hasPreloadCache = getAdContextService().getAndResetIsPreload();
            drawAdRequestCallback.onSuccess(true, preloadDrawAdInfo);
        }
    }

    @Override // com.tt.miniapp.ad.manager.DrawAdManager
    public void requestDrawAd(BdpAppContext bdpAppContext, boolean z, final DrawAdManager.DrawAdRequestCallback drawAdRequestCallback) throws JSONException, InterruptedException {
        String firstValidAdUnitId;
        MicroAppDrawAdView microAppDrawAdView = this.mAdView;
        if (microAppDrawAdView != null) {
            firstValidAdUnitId = microAppDrawAdView.getDrawAdViewModel().unitId;
        } else {
            firstValidAdUnitId = getAdContextService().getFirstValidAdUnitId(AdType.APP_DRAW_AD);
        }
        AdEventServiceImpl.drawAdRequestStart(getAppContext(), firstValidAdUnitId, this.mComponentId);
        if (TextUtils.isEmpty(firstValidAdUnitId)) {
            if (drawAdRequestCallback != null) {
                drawAdRequestCallback.onFailure(2, "no valid unitId,prohibit preload", "D");
            }
            AdEventServiceImpl.drawAdRequestFail(getAppContext(), firstValidAdUnitId, this.mComponentId, 2, "no valid unitId,prohibit preload", 0L);
            return;
        }
        if (z) {
            try {
                final String appId = bdpAppContext.getAppInfo().getAppId();
                if (TextUtils.isEmpty(appId)) {
                    appId = "";
                }
                if (DrawAdManager.isRequest.putIfAbsent(appId, new CountDownLatch(1)) == null) {
                    doRequestDrawAd(bdpAppContext, true, firstValidAdUnitId, new DrawAdManager.DrawAdRequestCallback() { // from class: com.tt.miniapphost.ad.ctrl.draw.DrawAdManagerImpl.1
                        @Override // com.tt.miniapp.ad.manager.DrawAdManager.DrawAdRequestCallback
                        public void onSuccess(boolean z2, Object obj) {
                            drawAdRequestCallback.onSuccess(z2, obj);
                            DrawAdManager.isRequest.get(appId).countDown();
                        }

                        @Override // com.tt.miniapp.ad.manager.DrawAdManager.DrawAdRequestCallback
                        public void onFailure(int i, String str, String str2) {
                            drawAdRequestCallback.onFailure(i, str, str2);
                            DrawAdManager.isRequest.get(appId).countDown();
                        }
                    });
                    return;
                }
                DrawAdManager.isRequest.get(appId).await(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
                AdContextService adContextService = getAdContextService();
                Object preloadDrawAdInfo = adContextService.getPreloadDrawAdInfo(false);
                if (preloadDrawAdInfo != null) {
                    drawAdRequestCallback.onSuccess(false, preloadDrawAdInfo);
                    return;
                } else {
                    drawAdRequestCallback.onFailure(adContextService.responseCode, adContextService.responseMessage, "F");
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ct.dra3.dra16", "redraad", "java/lang/Exception", ProfileManager.VERSION);
                drawAdRequestCallback.onFailure(3, e.getMessage(), "F");
                BdpLogger.e("DrawAdManagerImpl", e);
                return;
            }
        }
        doRequestDrawAd(bdpAppContext, false, firstValidAdUnitId, drawAdRequestCallback);
    }

    public void doRequestDrawAd(BdpAppContext bdpAppContext, final boolean z, final String str, final DrawAdManager.DrawAdRequestCallback drawAdRequestCallback) throws JSONException {
        AdContextService adContextService = getAdContextService();
        JSONObject extraJsonObject = getExtraJsonObject(adContextService.getMpParamsDataMap(str));
        if (extraJsonObject == null) {
            extraJsonObject = new JSONObject();
        }
        try {
            extraJsonObject.put("ttid", bdpAppContext.getAppInfo().getTtId());
            extraJsonObject.put("gid", adContextService.getGroupId());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ct.dra3.dra16", "doredraad", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("DrawAdManagerImpl", e);
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Chain<NetResult<GetDrawInfoModel>> chainRequestGetDrawInfo = new AbsDrawAdInfoRequester(bdpAppContext).requestGetDrawInfo(new GetDrawInfoParams(new GetDrawInfoObj("draw", extraJsonObject)));
        chainRequestGetDrawInfo.runOnIO();
        chainRequestGetDrawInfo.map(new ICnCall() { // from class: X.1C1y
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                return this.LIZ.lambda$doRequestDrawAd$0(z, drawAdRequestCallback, str, jElapsedRealtime, (NetResult) obj, flow);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Object lambda$doRequestDrawAd$0(boolean z, DrawAdManager.DrawAdRequestCallback drawAdRequestCallback, String str, long j, NetResult netResult, Flow flow) {
        int i;
        int i2;
        String str2;
        if (z) {
            i = 5;
        } else {
            i = 1;
        }
        if (netResult != null) {
            T t2 = netResult.data;
            if (t2 != 0 && ((GetDrawInfoModel) t2).data != null) {
                AdInfoData adInfoDataAnalysisAdInfoData = analysisAdInfoData(((GetDrawInfoModel) t2).data.adinfo);
                if (TextUtils.isEmpty(adInfoDataAnalysisAdInfoData.errMsg)) {
                    drawAdRequestCallback.onSuccess(false, adInfoDataAnalysisAdInfoData);
                    AdEventServiceImpl.drawAdRequestSuccess(getAppContext(), str, adInfoDataAnalysisAdInfoData.type.getValue(), this.mComponentId, j);
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request ad data fail:");
                sb.append(adInfoDataAnalysisAdInfoData.errMsg);
                sb.append(",server code=-1");
                drawAdRequestCallback.onFailure(i, StringBuilderCache.release(sb), "F");
                BdpAppContext appContext = getAppContext();
                int i3 = this.mComponentId;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("request ad data fail:");
                sb2.append(adInfoDataAnalysisAdInfoData.errMsg);
                sb2.append(",server code=-1");
                AdEventServiceImpl.drawAdRequestFail(appContext, str, i3, i, StringBuilderCache.release(sb2), j);
                return null;
            }
            ErrorInfo errorInfo = netResult.errInfo;
            i2 = errorInfo.errCode;
            str2 = errorInfo.netMsg;
        } else {
            i2 = 2;
            str2 = "request fail";
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("request ad data fail:");
        sb3.append(str2);
        sb3.append(",server code=");
        sb3.append(i2);
        drawAdRequestCallback.onFailure(i, StringBuilderCache.release(sb3), "F");
        BdpAppContext appContext2 = getAppContext();
        int i4 = this.mComponentId;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("request ad data fail:");
        sb4.append(str2);
        sb4.append(",server code=");
        sb4.append(i2);
        AdEventServiceImpl.drawAdRequestFail(appContext2, str, i4, i, StringBuilderCache.release(sb4), j);
        return null;
    }
}
