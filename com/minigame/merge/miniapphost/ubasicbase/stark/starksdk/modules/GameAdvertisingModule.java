package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C1799500wor;
import X.C1805180wy1;
import X.C472370IXo;
import X.InterfaceC493050JFc;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.SCAdFree;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GameAdvertisingModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class GameAdvertisingModule implements IBridgeModule {
    public UNBridgeContext LIZ;
    public UNBridgeContext LIZIZ;
    public String LIZJ = "";
    public boolean LIZLLL;
    public JSONObject LJ;
    public boolean LJFF;
    public final BdpAppContext LJI;
    public InterfaceC493050JFc LJII;

    public void removeCallbackInternal() {
        this.LJII = null;
    }

    @UNBridgeMethod
    public void CreateExcitingVideoAd() throws JSONException {
        createVideoAd(null, this.LIZJ, null);
    }

    @UNBridgeMethod
    public void InitGameAdvertising() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        this.LIZJ = (String) C472370IXo.LIZ("video_ad_id", "");
    }

    @UNBridgeMethod
    public void LoadExcitingVideoAd() throws JSONException {
        BdpLogger.i("GameAdvertisingModule", "LoadExcitingVideoAd");
        operateVideoAd(this.LIZJ, TrackLoadSettingsAtom.TYPE);
    }

    @UNBridgeMethod
    public void ShowExcitingVideoAd() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowExcitingVideoAd: mLastAdid = ");
        sb.append(this.LIZJ);
        BdpLogger.d("GameAdvertisingModule", StringBuilderCache.release(sb));
        operateVideoAd(this.LIZJ, "show");
    }

    public void setCallbackInternal(InterfaceC493050JFc interfaceC493050JFc) {
        this.LJII = interfaceC493050JFc;
    }

    public GameAdvertisingModule(BdpAppContext bdpAppContext) {
        this.LJI = bdpAppContext;
    }

    @UNBridgeMethod
    public void CreateExcitingVideoAdWithAdid(@UNBridgeParam("VideoAdId") String str) throws JSONException {
        if (!TextUtils.isEmpty(this.LIZJ) && !this.LIZJ.equals(str)) {
            operateVideoAd(this.LIZJ, "destroy");
        }
        this.LIZJ = str;
        createVideoAd(null, str, null);
    }

    @UNBridgeMethod
    public void LoadExcitingVideoAdWithCallback(@UNBridgeParam UNBridgeContext uNBridgeContext) throws JSONException {
        BdpLogger.i("GameAdvertisingModule", "LoadExcitingVideoAdWithCallback");
        operateVideoAd(this.LIZJ, TrackLoadSettingsAtom.TYPE);
    }

    public static void LIZ(UNBridgeContext uNBridgeContext, C1799500wor c1799500wor) {
        if (uNBridgeContext != null) {
            uNBridgeContext.callBackFailed(c1799500wor.LIZ, c1799500wor.LIZIZ);
        }
    }

    @UNBridgeMethod
    public void CreateExcitingVideoAdWithAdidV2(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("adJson") JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("VideoAdId");
        boolean zOptBoolean = jSONObject.optBoolean("multiton", false);
        if (!TextUtils.isEmpty(this.LIZJ) && (!this.LIZJ.equals(strOptString) || zOptBoolean || this.LIZLLL)) {
            operateVideoAd(strOptString, "destroy");
        }
        this.LIZLLL = zOptBoolean;
        this.LJ = jSONObject;
        this.LIZJ = strOptString;
        createVideoAd(uNBridgeContext, strOptString, jSONObject);
    }

    @UNBridgeMethod
    public void CreateBannerView(@UNBridgeParam final UNBridgeContext uNBridgeContext, @UNBridgeParam("adJson") JSONObject jSONObject) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateBannerView : ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpLogger.i("GameAdvertisingModule", StringBuilderCache.release(sb));
        String strOptString = jSONObject.optString("adUnitId");
        if (((SCAdFree) this.LJI.getService(SCAdFree.class)).getIsAdFreeWithReport(SCAdFree.AdType.BANNER, false, strOptString)) {
            BdpLogger.d("GameAdvertisingModule", "createBannerAd intercepted");
            HashMap map = new HashMap();
            map.put("event", "onBannerAdStateChange");
            map.put("adUnitId", strOptString);
            map.put("state", "loaded");
            UNBridge.call("onAdStateChanged", map);
            uNBridgeContext.callBackResult(map);
            return;
        }
        GameAdModel gameAdModel = new GameAdModel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        this.LIZ = uNBridgeContext;
        gameAdModel.setOnAdStateChangeListener(new C1805180wy1(this, "onBannerAdStateChange"));
        ((AdApiService) this.LJI.getService(AdApiService.class)).createBannerAd(gameAdModel, new AdCallback() { // from class: X.0wsu
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onSuccess(Object obj) {
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onContextException() {
                GameAdvertisingModule gameAdvertisingModule = this.LIZIZ;
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                C1799500wor c1799500wor = C1799500wor.LJIILL;
                gameAdvertisingModule.getClass();
                GameAdvertisingModule.LIZ(uNBridgeContext2, c1799500wor);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onNotSupported() {
                GameAdvertisingModule gameAdvertisingModule = this.LIZIZ;
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                C1799500wor c1799500wor = C1799500wor.LJIILIIL;
                gameAdvertisingModule.getClass();
                GameAdvertisingModule.LIZ(uNBridgeContext2, c1799500wor);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str, String str2, Throwable th) {
                GameAdvertisingModule gameAdvertisingModule = this.LIZIZ;
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                C1799500wor c1799500wor = new C1799500wor(i, str2);
                gameAdvertisingModule.getClass();
                GameAdvertisingModule.LIZ(uNBridgeContext2, c1799500wor);
            }
        });
    }

    @UNBridgeMethod
    public void OperateBannerView(@UNBridgeParam final UNBridgeContext uNBridgeContext, @UNBridgeParam("adJson") JSONObject jSONObject) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperateBannerView : ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpLogger.i("GameAdvertisingModule", StringBuilderCache.release(sb));
        if (uNBridgeContext == null) {
            BdpLogger.e("GameAdvertisingModule", "context is null");
            return;
        }
        BdpLogger.d("GameAdvertisingModule", "operateBannerView:", jSONObject);
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("adUnitId");
        if (((SCAdFree) this.LJI.getService(SCAdFree.class)).getIsAdFreeWithReport(SCAdFree.AdType.BANNER, "show".equals(strOptString), strOptString2)) {
            BdpLogger.d("GameAdvertisingModule", "operateBannerAd intercepted");
            if ("show".equals(strOptString) || "hide".equals(strOptString)) {
                HashMap map = new HashMap();
                map.put("state", "close");
                map.put("event", "onBannerAdStateChange");
                map.put("adUnitId", strOptString2);
                uNBridgeContext.callBackResult(map);
                UNBridge.call("onAdStateChanged", map);
                UNBridge.call("BannerAdCallBack", map);
                return;
            }
            return;
        }
        GameAdModel gameAdModel = new GameAdModel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        gameAdModel.setOnAdStateChangeListener(new C1805180wy1(this, "onBannerAdStateChange"));
        ((AdApiService) this.LJI.getService(AdApiService.class)).operateBannerAd(gameAdModel, new AdCallback() { // from class: X.0wsv
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onSuccess(Object obj) {
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onContextException() {
                GameAdvertisingModule gameAdvertisingModule = this.LIZIZ;
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                C1799500wor c1799500wor = C1799500wor.LJIILL;
                gameAdvertisingModule.getClass();
                GameAdvertisingModule.LIZ(uNBridgeContext2, c1799500wor);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onNotSupported() {
                GameAdvertisingModule gameAdvertisingModule = this.LIZIZ;
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                C1799500wor c1799500wor = C1799500wor.LJIILIIL;
                gameAdvertisingModule.getClass();
                GameAdvertisingModule.LIZ(uNBridgeContext2, c1799500wor);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str, String str2, Throwable th) {
                GameAdvertisingModule gameAdvertisingModule = this.LIZIZ;
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                C1799500wor c1799500wor = new C1799500wor(i, str2);
                gameAdvertisingModule.getClass();
                GameAdvertisingModule.LIZ(uNBridgeContext2, c1799500wor);
            }
        });
    }

    @UNBridgeMethod
    public void OperateInterstitialAd(@UNBridgeParam final UNBridgeContext uNBridgeContext, @UNBridgeParam("adJson") final JSONObject jSONObject) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperateInterstitialAd : ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpLogger.i("GameAdvertisingModule", StringBuilderCache.release(sb));
        String strOptString = jSONObject.optString("adUnitId");
        String strOptString2 = jSONObject.optString("type");
        if (((SCAdFree) this.LJI.getService(SCAdFree.class)).getIsAdFreeWithReport(SCAdFree.AdType.INTERSTITIAL, "show".equals(strOptString2), strOptString)) {
            BdpLogger.d("GameAdvertisingModule", "operateInterstitialAd intercepted");
            HashMap map = new HashMap();
            map.put("event", "onInterstitialAdStateChange");
            map.put("adUnitId", strOptString);
            if (!"create".equals(strOptString2) && !TrackLoadSettingsAtom.TYPE.equals(strOptString2)) {
                if ("show".equals(strOptString2)) {
                    map.put("state", "close");
                    uNBridgeContext.callBackResult(map);
                    return;
                }
                return;
            }
            map.put("state", "loaded");
            uNBridgeContext.callBackResult(map);
            return;
        }
        GameAdModel gameAdModel = new GameAdModel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        this.LIZIZ = uNBridgeContext;
        gameAdModel.setOnAdStateChangeListener(new C1805180wy1(this, "onInterstitialAdStateChange"));
        ((AdApiService) this.LJI.getService(AdApiService.class)).operateInterstitialAd(gameAdModel, new AdCallback() { // from class: X.0wst
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onContextException() {
                GameAdvertisingModule gameAdvertisingModule = this.LIZJ;
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                C1799500wor c1799500wor = C1799500wor.LJIILL;
                gameAdvertisingModule.getClass();
                GameAdvertisingModule.LIZ(uNBridgeContext2, c1799500wor);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onNotSupported() {
                GameAdvertisingModule gameAdvertisingModule = this.LIZJ;
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                C1799500wor c1799500wor = C1799500wor.LJIILIIL;
                gameAdvertisingModule.getClass();
                GameAdvertisingModule.LIZ(uNBridgeContext2, c1799500wor);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onSuccess(Object obj) throws JSONException {
                HashMap map2 = new HashMap();
                map2.put("errCode", 0);
                String strOptString3 = jSONObject.optString("type");
                if ("show".equals(strOptString3)) {
                    map2.put("state", "show");
                } else if ("destroy".equals(strOptString3)) {
                    map2.put("state", "destroy");
                } else {
                    map2.put("state", "");
                }
                uNBridgeContext.callBackResult(map2);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str, String str2, Throwable th) {
                GameAdvertisingModule gameAdvertisingModule = this.LIZJ;
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                C1799500wor c1799500wor = new C1799500wor(i, str2);
                gameAdvertisingModule.getClass();
                GameAdvertisingModule.LIZ(uNBridgeContext2, c1799500wor);
            }
        });
    }

    public void operateVideoAd(String str, String str2) throws JSONException {
        if (((SCAdFree) this.LJI.getService(SCAdFree.class)).getIsAdFreeWithReport(SCAdFree.AdType.VIDEO, "show".equals(str2), str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createVideoAd intercepted, type=");
            sb.append(str2);
            sb.append(", lastVideoAdJson = ");
            sb.append(this.LJ);
            BdpLogger.d("GameAdvertisingModule", StringBuilderCache.release(sb));
            if ("show".equals(str2)) {
                HashMap map = new HashMap();
                map.put("event", "onVideoAdStateChange");
                map.put("state", "close");
                map.put("adUnitId", str);
                map.put("errCode", 0);
                map.put("duration", 30);
                map.put("watchedTime", 30);
                map.put("effectiveTime", 25);
                JSONObject jSONObject = this.LJ;
                if (jSONObject == null) {
                    map.put("count", 1);
                } else {
                    map.put("count", Integer.valueOf(jSONObject.optInt("multitonRewardTimes", 1)));
                }
                UNBridge.call("onAdStateChanged", map);
                return;
            }
            if (TrackLoadSettingsAtom.TYPE.equals(str2)) {
                HashMap map2 = new HashMap();
                map2.put("event", "onVideoAdStateChange");
                map2.put("state", "loaded");
                map2.put("adUnitId", str);
                map2.put("errCode", 0);
                UNBridge.call("onAdStateChanged", map2);
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("adUnitId", str);
            jSONObject2.put("type", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.gam70", "opeviad", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        final GameAdModel gameAdModel = new GameAdModel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        gameAdModel.setOnAdStateChangeListener(new C1805180wy1(this, "onVideoAdStateChange"));
        ((AdApiService) this.LJI.getService(AdApiService.class)).operateVideoAd(gameAdModel, new AdCallback() { // from class: X.0wy2
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onContextException() {
                BdpLogger.d("GameAdvertisingModule", "onContextException() called");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onNotSupported() throws JSONException {
                BdpLogger.d("GameAdvertisingModule", "onNotSupported() called");
                gameAdModel.onAdError(1003, 87, "D", "feature is not supported in app");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onSuccess(Object obj) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onSuccess() called with: result = [");
                sb2.append(obj);
                sb2.append("]");
                BdpLogger.d("GameAdvertisingModule", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str3, String str4, Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFailure() called with: code = [");
                sb2.append(i);
                sb2.append("], message = [");
                sb2.append(str4);
                sb2.append("], t = [");
                sb2.append(th);
                sb2.append("]");
                BdpLogger.d("GameAdvertisingModule", StringBuilderCache.release(sb2));
            }
        });
    }

    public void createVideoAd(@UNBridgeParam final UNBridgeContext uNBridgeContext, String str, JSONObject jSONObject) throws JSONException {
        boolean z = false;
        if (((SCAdFree) this.LJI.getService(SCAdFree.class)).getIsAdFreeWithReport(SCAdFree.AdType.VIDEO, false, str)) {
            BdpLogger.d("GameAdvertisingModule", "createVideoAd intercepted");
            HashMap map = new HashMap();
            map.put("event", "onVideoAdStateChange");
            map.put("state", "loaded");
            map.put("adUnitId", str);
            map.put("errCode", 0);
            UNBridge.call("onAdStateChanged", map);
            if (uNBridgeContext != null) {
                uNBridgeContext.callBackResult(new JSONObject());
                return;
            }
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("adUnitId", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.gam70", "cviad", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        final GameAdModel gameAdModel = new GameAdModel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Map<String, Boolean> map2 = VideoInspireManager.LJIIIZ.LIZ().LJIIIIZZ;
        String str2 = gameAdModel.adUnitId;
        if (gameAdModel.multiMode || !gameAdModel.shareInspire) {
            z = true;
        }
        ((ConcurrentHashMap) map2).put(str2, Boolean.valueOf(z));
        gameAdModel.setOnAdStateChangeListener(new C1805180wy1(this, "onVideoAdStateChange"));
        ((AdApiService) this.LJI.getService(AdApiService.class)).createVideoAd(gameAdModel, new AdCallback() { // from class: X.0wy3
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onContextException() {
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                if (uNBridgeContext2 != null) {
                    uNBridgeContext2.callBackFailed(-2, "internal exception");
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onNotSupported() throws JSONException {
                gameAdModel.onAdError(1003, 87, "D", "feature is not supported in app");
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                if (uNBridgeContext2 != null) {
                    uNBridgeContext2.callBackFailed(-1, "not support");
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onSuccess(Object obj) {
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                if (uNBridgeContext2 != null) {
                    uNBridgeContext2.callBackResult(new JSONObject());
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str3, String str4, Throwable th) {
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                if (uNBridgeContext2 != null) {
                    uNBridgeContext2.callBackFailed(i, str4);
                }
            }
        });
    }
}
