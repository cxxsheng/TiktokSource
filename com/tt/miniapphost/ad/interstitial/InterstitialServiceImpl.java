package com.tt.miniapphost.ad.interstitial;

import X.C19BT;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.excitingvideo.InsertScreenView;
import com.ss.android.excitingvideo.interstitial.IInterstitialAd;
import com.ss.android.excitingvideo.interstitial.InterstitialAdFactory;
import com.ss.android.excitingvideo.interstitial.InterstitialAdLoadCallback;
import com.ss.android.excitingvideo.interstitial.InterstitialAdParams;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapphost.ad.ctrl.AbsMiniAppAdService;
import com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerImpl;
import com.tt.miniapphost.ad.util.BdpAdOptUtil;
import com.tt.miniapphost.ad.util.TTAdUtils;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.util.TimeMeter;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class InterstitialServiceImpl extends AbsMiniAppAdService implements IInterstitialService {
    public static final long TIME_GAP_CREATE = 15000;
    public static final long TIME_GAP_LAST_SHOWN = 30000;
    public static volatile long mLastAdTime = -1;
    public final ConcurrentHashMap<String, InterstitialAdView> mAdViews;
    public final long mCreateTime;
    public volatile IInterstitialAd mShownView;

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void onPauseActivity() {
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void onResumeActivity() {
    }

    public AdType getAdType() {
        return AdType.APP_INTERSTITIAL;
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public boolean isShowingInterstitialAd() {
        if (this.mShownView != null) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapphost.ad.ctrl.AbsMiniAppAdService
    public String getAdFrom() {
        if (TTAdUtils.flavorIsDouyin()) {
            return "applet_insert_screen";
        }
        return "insert_screen";
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void onDestroyActivity() {
        IInterstitialAd iInterstitialAd = this.mShownView;
        if (iInterstitialAd != null) {
            iInterstitialAd.hide();
            iInterstitialAd.release();
        }
        Set<String> setKeySet = this.mAdViews.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        Iterator<String> it = setKeySet.iterator();
        while (it.hasNext()) {
            realDestroy(this.mAdViews.remove(it.next()));
        }
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void updateInterstitialAdTime() {
        mLastAdTime = TimeMeter.currentMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLastAdTime:");
        sb.append(mLastAdTime);
        BdpLogger.d("G_Ad.Interstitial.Impl", StringBuilderCache.release(sb));
    }

    private void realDestroy(InterstitialAdView interstitialAdView) {
        if (interstitialAdView.view == null) {
            return;
        }
        interstitialAdView.view.hide();
        interstitialAdView.view.release();
    }

    public InterstitialAdView getAdInst(String str) {
        if (str == null) {
            return null;
        }
        return this.mAdViews.get(str);
    }

    public boolean isInvalidShow(AdCallback adCallback) {
        if (TimeMeter.nowDiff(this.mCreateTime) <= TIME_GAP_CREATE) {
            adCallback.onFailure(2001, "Just started the app, can't show now!", 3, "D");
            return true;
        }
        if (mLastAdTime > 0 && TimeMeter.nowDiff(mLastAdTime) <= TIME_GAP_LAST_SHOWN) {
            adCallback.onFailure(2002, "Just shown an Ad, can't show now!", 3, "D");
            return true;
        }
        if (this.mMiniAppAdManager.isShowingVideoAd()) {
            adCallback.onFailure(2003, "Reward vodeo ad is playing, can't show now!", 3, "D");
            return true;
        }
        if (isShowingInterstitialAd()) {
            adCallback.onFailure(2003, "Interstitial Ad is showing, can't show now!", 3, "D");
            return true;
        }
        return false;
    }

    private void realCreate(final MiniAppAdModel miniAppAdModel) {
        AdEventServiceImpl.appInterstitialAdRequestStart(getAppContext(), miniAppAdModel.adUnitId);
        if (this.mAdViews.get(miniAppAdModel.adUnitId) != null) {
            BdpLogger.e("G_Ad.Interstitial.Impl", "create: repeat！");
            AdEventServiceImpl.appInterstitialAdRequestFail(getAppContext(), miniAppAdModel.adUnitId, -1, "create: repeat！");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create: ");
        sb.append(miniAppAdModel.adUnitId);
        BdpLogger.d("G_Ad.Interstitial.Impl", StringBuilderCache.release(sb));
        final InterstitialAdView interstitialAdView = new InterstitialAdView(miniAppAdModel.adUnitId);
        boolean z = !getAppContext().getAppInfo().isLandScape();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isVertical=");
        sb2.append(z);
        BdpLogger.d("yangchao.orci_debug", StringBuilderCache.release(sb2));
        InsertScreenView.IViewShowListener iViewShowListener = new InsertScreenView.IViewShowListener() { // from class: com.tt.miniapphost.ad.interstitial.InterstitialServiceImpl.1
            @Override // com.ss.android.excitingvideo.InsertScreenView.IViewShowListener
            public void onShow() {
                InterstitialServiceImpl.this.updateShownView(true, interstitialAdView);
            }
        };
        InsertScreenView.IViewDismissListenerV2 iViewDismissListenerV2 = new InsertScreenView.IViewDismissListenerV2() { // from class: com.tt.miniapphost.ad.interstitial.InterstitialServiceImpl.2
            @Override // com.ss.android.excitingvideo.InsertScreenView.IViewDismissListenerV2
            public void onDismiss(String str) {
                InterstitialServiceImpl.this.updateShownView(false, interstitialAdView);
                miniAppAdModel.onAdStateChanged("close", new JSONObject());
                AdEventServiceImpl.appInterstitialAdShowOver(InterstitialServiceImpl.this.getAppContext(), miniAppAdModel.adUnitId);
            }
        };
        InsertScreenView.IToastListener iToastListener = new InsertScreenView.IToastListener() { // from class: com.tt.miniapphost.ad.interstitial.InterstitialServiceImpl.3
            @Override // com.ss.android.excitingvideo.InsertScreenView.IToastListener
            public void show(String str) {
                ((BasicUiService) InterstitialServiceImpl.this.getAppContext().getService(BasicUiService.class)).showToast(str, 0L);
            }
        };
        this.mAdViews.put(miniAppAdModel.adUnitId, interstitialAdView);
        C19BT c19bt = new C19BT();
        c19bt.LIZ.setAdFrom(getAdFrom());
        c19bt.LIZ.setCreatorId(getAppContext().getAppInfo().getTtId());
        c19bt.LIZ.setMpParamsDataMap(getAdContextService().getMpParamsDataMap(miniAppAdModel.adUnitId));
        c19bt.LIZ.setGroupId(getAdContextService().getGroupId());
        InterstitialAdParams interstitialAdParams = new InterstitialAdParams(c19bt.LIZ.build(), z, iViewDismissListenerV2, iViewShowListener, iToastListener);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterstitialAdFactory.INSTANCE.create(getActivity(), interstitialAdParams, new InterstitialAdLoadCallback() { // from class: com.tt.miniapphost.ad.interstitial.InterstitialServiceImpl.4
            @Override // com.ss.android.excitingvideo.interstitial.InterstitialAdLoadCallback
            public void onSuccess(IInterstitialAd iInterstitialAd) {
                interstitialAdView.view = iInterstitialAd;
                interstitialAdView.errCode = 0;
                miniAppAdModel.onAdStateChanged("loaded", new JSONObject());
                AdEventServiceImpl.appInterstitialAdRequestSuccess(InterstitialServiceImpl.this.getAppContext(), miniAppAdModel.adUnitId, jElapsedRealtime);
                InterstitialServiceImpl.this.getAdContextService().recordAdShowForRevisitGuide();
            }

            @Override // com.ss.android.excitingvideo.interstitial.InterstitialAdLoadCallback
            public void onError(int i, String str) throws JSONException {
                BdpLogger.w("G_Ad.Interstitial.Impl", "request: load error");
                AdResultModel adResultModelConvertError = TTAdUtils.convertError(i, str);
                interstitialAdView.errCode = adResultModelConvertError.code;
                miniAppAdModel.onAdError(adResultModelConvertError.code, adResultModelConvertError.message, adResultModelConvertError.errorCode, adResultModelConvertError.errType);
                AdEventServiceImpl.appInterstitialAdRequestFail(InterstitialServiceImpl.this.getAppContext(), miniAppAdModel.adUnitId, adResultModelConvertError.errorCode, adResultModelConvertError.message, jElapsedRealtime);
            }
        });
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void operateInterstitialAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        doOperateInterstitialAd(miniAppAdModel, adCallback);
    }

    public InterstitialServiceImpl(MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        super(miniAppAdManagerImpl, callback);
        this.mAdViews = new ConcurrentHashMap<>();
        this.mCreateTime = TimeMeter.currentMillis();
    }

    private boolean operateCreate(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        InterstitialAdView interstitialAdView = this.mAdViews.get(miniAppAdModel.adUnitId);
        if (interstitialAdView != null) {
            if (interstitialAdView.errCode == -1) {
                adCallback.onFailure(1003, "Create repeated", 4, "D");
                return false;
            }
            if (interstitialAdView.errCode == 0 && !interstitialAdView.shown) {
                adCallback.onFailure(1003, "A usable ad already exists", 4, "D");
                return false;
            }
            realDestroy(this.mAdViews.remove(interstitialAdView.adUnitId));
            BdpLogger.i("G_Ad.Interstitial.Impl", "create: destroy first");
        }
        realCreate(miniAppAdModel);
        adCallback.onSuccess(null);
        return true;
    }

    private boolean operateDestroy(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        InterstitialAdView interstitialAdView = this.mAdViews.get(miniAppAdModel.adUnitId);
        if (interstitialAdView == null) {
            BdpLogger.e("G_Ad.Interstitial.Impl", "destroy: null obj");
            adCallback.onFailure(2005, "There is no ad object to destroy!", 8, "D");
            return false;
        }
        if (interstitialAdView.errCode == 0 && !interstitialAdView.shown) {
            BdpLogger.e("G_Ad.Interstitial.Impl", "destroy: ad not shown");
            adCallback.onFailure(2005, "Can't destroy a NOT shown ad!", 8, "D");
            return false;
        }
        realDestroy(this.mAdViews.remove(miniAppAdModel.adUnitId));
        adCallback.onSuccess(null);
        return true;
    }

    private boolean operateLoad(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        InterstitialAdView interstitialAdView = this.mAdViews.get(miniAppAdModel.adUnitId);
        if (interstitialAdView == null) {
            BdpLogger.e("G_Ad.Interstitial.Impl", "load: no object");
            adCallback.onFailure(2005, "There is no ad object to reload!", 7, "F");
            return false;
        }
        if ((interstitialAdView.errCode != 0 || interstitialAdView.shown) && -1 != interstitialAdView.errCode) {
            realDestroy(this.mAdViews.remove(miniAppAdModel.adUnitId));
            realCreate(miniAppAdModel);
            adCallback.onSuccess();
            return true;
        }
        if (interstitialAdView.errCode == 0 && !interstitialAdView.shown && BdpAdOptUtil.INSTANCE.isInsertScreenReuseOptEnable()) {
            BdpLogger.i("G_Ad.Interstitial.Impl", "load: need not, can reuse");
            miniAppAdModel.onAdStateChanged("loaded", null);
            adCallback.onSuccess();
            return true;
        }
        BdpLogger.i("G_Ad.Interstitial.Impl", "load: need not");
        adCallback.onFailure(1003, "Needn't load again!", 8, "D");
        return false;
    }

    private boolean operateShow(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (isInvalidShow(adCallback)) {
            return false;
        }
        InterstitialAdView interstitialAdView = this.mAdViews.get(miniAppAdModel.adUnitId);
        if (interstitialAdView != null && interstitialAdView.view != null && interstitialAdView.errCode == 0) {
            if (interstitialAdView.shown) {
                adCallback.onFailure(2005, "An ad can only be displayed once!", 8, "D");
                return false;
            }
            if (BdpAdOptUtil.INSTANCE.isInsertScreenBackgroundOptEnable() && ((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).isBackground()) {
                interstitialAdView.shown = true;
                adCallback.onFailure(10501, "app in background", 94, "U");
                return false;
            }
            interstitialAdView.view.show();
            adCallback.onSuccess();
            return true;
        }
        adCallback.onFailure(2005, "There is no Ad to show!", 7, "D");
        return false;
    }

    public void updateShownView(boolean z, InterstitialAdView interstitialAdView) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateShownView: ");
        if (z) {
            str = "shown";
        } else {
            str = "hidden";
        }
        sb.append(str);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.d("G_Ad.Interstitial.Impl", objArr);
        if (z) {
            this.mShownView = interstitialAdView.view;
            interstitialAdView.shown = true;
            ((AudioCrossServiceImpl) getAppContext().getService(AudioCrossServiceImpl.class)).onAdStateChange("interstitial-ad", 0, AudioStatus.AudioStatusState.PLAYING);
        } else {
            this.mShownView = null;
            ((AudioCrossServiceImpl) getAppContext().getService(AudioCrossServiceImpl.class)).onAdStateChange("interstitial-ad", 0, AudioStatus.AudioStatusState.PAUSE);
        }
        updateInterstitialAdTime();
    }

    private boolean doOperateInterstitialAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) throws JSONException {
        AdResultModel adResultModelCheckAdUnitId = getAdContextService().checkAdUnitId(miniAppAdModel.adUnitId, getAdType());
        if (!adResultModelCheckAdUnitId.isValid) {
            miniAppAdModel.onAdError(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            adCallback.onFailure(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            return false;
        }
        BdpLogger.d("G_Ad.Interstitial.Impl", "operateInterstitialAd", "adUnitId", miniAppAdModel.adUnitId, "type", miniAppAdModel.type);
        if ("create".equals(miniAppAdModel.type)) {
            return operateCreate(miniAppAdModel, adCallback);
        }
        if (TrackLoadSettingsAtom.TYPE.equals(miniAppAdModel.type)) {
            return operateLoad(miniAppAdModel, adCallback);
        }
        if ("show".equals(miniAppAdModel.type)) {
            boolean zOperateShow = operateShow(miniAppAdModel, adCallback);
            if (zOperateShow) {
                ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).pauseFeedPlayerAndCancelPlayTiming();
            }
            return zOperateShow;
        }
        if ("destroy".equals(miniAppAdModel.type)) {
            return operateDestroy(miniAppAdModel, adCallback);
        }
        adCallback.onFailure(1001, "operate type is invalid", 9, "F");
        return false;
    }
}
