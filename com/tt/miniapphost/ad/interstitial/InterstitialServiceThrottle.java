package com.tt.miniapphost.ad.interstitial;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.ad.ctrl.AbsMiniAppAdService;
import com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class InterstitialServiceThrottle extends AbsMiniAppAdService implements IInterstitialService {
    public final InterstitialServiceImpl mServiceImpl;

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public boolean isShowingInterstitialAd() {
        return this.mServiceImpl.isShowingInterstitialAd();
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void onDestroyActivity() {
        this.mServiceImpl.onDestroyActivity();
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void onPauseActivity() {
        this.mServiceImpl.onPauseActivity();
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void onResumeActivity() {
        this.mServiceImpl.onResumeActivity();
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void updateInterstitialAdTime() {
        this.mServiceImpl.updateInterstitialAdTime();
    }

    public static IInterstitialService newInterstitialAdService(MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        boolean z;
        BdpAppContext appContext;
        if (callback != null && (appContext = callback.getAppContext()) != null && SettingsDAO.getInt(appContext.getApplicationContext(), 1, Settings.BDP_AD_REQUEST_BIND, Settings.BdpAdRequestBind.INTERSTITIAL) == 0) {
            z = false;
        } else {
            z = true;
        }
        InterstitialServiceImpl interstitialServiceImpl = new InterstitialServiceImpl(miniAppAdManagerImpl, callback);
        if (!z) {
            return interstitialServiceImpl;
        }
        BdpLogger.i("G_Ad.Interstitial.Throttle", "InterstitialAdService use Throttle");
        return new InterstitialServiceThrottle(interstitialServiceImpl, miniAppAdManagerImpl, callback);
    }

    private void showAfterRequest(final MiniAppAdModel miniAppAdModel, final AdCallback adCallback) {
        if (this.mServiceImpl.isInvalidShow(adCallback)) {
            BdpLogger.e("G_Ad.Interstitial.Throttle", "showAfterRequest: invalid show call filtered");
            return;
        }
        final MiniAppAdModel miniAppAdModel2 = new MiniAppAdModel(miniAppAdModel);
        miniAppAdModel2.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: com.tt.miniapphost.ad.interstitial.InterstitialServiceThrottle.1
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public void onAdStateChange(String str, String str2, JSONObject jSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAdStateChange adUnitId=");
                sb.append(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("state=");
                sb2.append(str2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("data=");
                sb3.append(jSONObject);
                BdpLogger.i("G_Ad.Interstitial.Throttle", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
                if ("loaded".equals(str2)) {
                    InterstitialServiceThrottle.this.mServiceImpl.operateInterstitialAd(miniAppAdModel, adCallback);
                    return;
                }
                if ("error".equals(str2)) {
                    JSONObject json = new SandboxJsonObject(jSONObject).toJson();
                    adCallback.onFailure(json.optInt("errCode", 1003), json.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "no ad data"), json.optInt("errorCode", 7), json.optString("errorType", "F"));
                }
                miniAppAdModel.onAdStateChanged(str2, jSONObject);
            }
        });
        InterstitialAdView adInst = this.mServiceImpl.getAdInst(miniAppAdModel.adUnitId);
        if (adInst == null) {
            miniAppAdModel2.type = "create";
        } else {
            if (adInst.errCode == 0 && !adInst.shown) {
                miniAppAdModel2.onAdStateChanged("loaded", null);
                return;
            }
            miniAppAdModel2.type = TrackLoadSettingsAtom.TYPE;
        }
        this.mServiceImpl.operateInterstitialAd(miniAppAdModel2, new AdCallback.AdCallbackProxy(adCallback) { // from class: com.tt.miniapphost.ad.interstitial.InterstitialServiceThrottle.2
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onSuccess(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show trigger ");
                sb.append(miniAppAdModel2.type);
                sb.append("/request success");
                BdpLogger.i("G_Ad.Interstitial.Throttle", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void operateInterstitialAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) throws JSONException {
        AdResultModel adResultModelCheckAdUnitId = getAdContextService().checkAdUnitId(miniAppAdModel.adUnitId, this.mServiceImpl.getAdType());
        if (!adResultModelCheckAdUnitId.isValid) {
            miniAppAdModel.onAdError(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            adCallback.onFailure(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            if ("create".equals(miniAppAdModel.type) && adResultModelCheckAdUnitId.code != 1006) {
                ((AdEventService) BdpManager.getInst().getService(AdEventService.class)).invalidAdUnitid(getAppContext(), this.mServiceImpl.getAdType().getStrType(), miniAppAdModel.adUnitId, adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message);
                return;
            }
            return;
        }
        if (!"create".equals(miniAppAdModel.type) && !TrackLoadSettingsAtom.TYPE.equals(miniAppAdModel.type)) {
            if ("show".equals(miniAppAdModel.type)) {
                showAfterRequest(miniAppAdModel, adCallback);
                return;
            } else {
                this.mServiceImpl.operateInterstitialAd(miniAppAdModel, adCallback);
                return;
            }
        }
        adCallback.onSuccess();
        miniAppAdModel.onAdStateChanged("loaded", new JSONObject());
    }

    public InterstitialServiceThrottle(InterstitialServiceImpl interstitialServiceImpl, MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        super(miniAppAdManagerImpl, callback);
        this.mServiceImpl = interstitialServiceImpl;
    }
}
