package com.tt.miniapphost.ad.manager.impl;

import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService;
import com.tt.miniapphost.ad.ctrl.interstitial.InterstitialAdCtrl;
import com.tt.miniapphost.ad.ctrl.video.IVideoService;
import com.tt.miniapphost.ad.ctrl.video.VideoAdCtrl;

/* loaded from: classes43.dex */
public class MiniAppAdManagerImpl extends MiniAppAdManager {
    public IInterstitialService mInterstitialAdService;
    public IVideoService mVideoAdService;

    @Override // com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void onCreateActivity() {
    }

    public boolean isShowingInterstitialAd() {
        return this.mInterstitialAdService.isShowingInterstitialAd();
    }

    @Override // com.tt.miniapp.ad.manager.IMiniAppAdManager
    public boolean isShowingVideoAd() {
        return this.mVideoAdService.isShowingVideoAd();
    }

    @Override // com.tt.miniapp.ad.manager.IMiniAppAdManager
    public boolean onBackPressed() {
        return this.mVideoAdService.onBackPressed();
    }

    @Override // com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void onDestroyActivity() {
        this.mInterstitialAdService.onDestroyActivity();
    }

    @Override // com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void onPauseActivity() {
        this.mInterstitialAdService.onPauseActivity();
    }

    @Override // com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void onResumeActivity() {
        this.mInterstitialAdService.onResumeActivity();
    }

    public void updateInterstitialAdTime() {
        this.mInterstitialAdService.updateInterstitialAdTime();
    }

    public MiniAppAdManagerImpl(MiniAppAdManager.Callback callback) {
        super(callback);
        this.mVideoAdService = new VideoAdCtrl(this, callback);
        this.mInterstitialAdService = new InterstitialAdCtrl(this, callback);
    }

    @Override // com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void createVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        this.mVideoAdService.createVideoAd(miniAppAdModel, adCallback);
    }

    @Override // com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void operateInterstitialAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        this.mInterstitialAdService.operateInterstitialAd(miniAppAdModel, adCallback);
    }

    @Override // com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void operateVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        this.mVideoAdService.operateVideoAd(miniAppAdModel, adCallback);
    }
}
