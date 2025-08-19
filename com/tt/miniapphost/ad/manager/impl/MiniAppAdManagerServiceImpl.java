package com.tt.miniapphost.ad.manager.impl;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.ad.MiniAppAdManagerService;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.ad.service.BdpAdDependService;

/* loaded from: classes43.dex */
public class MiniAppAdManagerServiceImpl extends MiniAppAdManagerService {
    public MiniAppAdManager mMiniAppAdManager;
    public boolean swipeEnableBefore;

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService
    public boolean isSwipeEnableBefore() {
        return this.swipeEnableBefore;
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService, com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void onCreateActivity() {
        MiniAppAdManager miniAppAdManager = this.mMiniAppAdManager;
        if (miniAppAdManager != null) {
            miniAppAdManager.onCreateActivity();
        }
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService, com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void onDestroyActivity() {
        MiniAppAdManager miniAppAdManager = this.mMiniAppAdManager;
        if (miniAppAdManager != null) {
            miniAppAdManager.onDestroyActivity();
        }
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService, com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void onPauseActivity() {
        MiniAppAdManager miniAppAdManager = this.mMiniAppAdManager;
        if (miniAppAdManager != null) {
            miniAppAdManager.onPauseActivity();
        }
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService, com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void onResumeActivity() {
        MiniAppAdManager miniAppAdManager = this.mMiniAppAdManager;
        if (miniAppAdManager != null) {
            miniAppAdManager.onResumeActivity();
        }
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService, com.tt.miniapp.ad.manager.IMiniAppAdManager
    public boolean isShowingVideoAd() {
        MiniAppAdManager miniAppAdManager = this.mMiniAppAdManager;
        if (miniAppAdManager != null && miniAppAdManager.isShowingVideoAd()) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService, com.tt.miniapp.ad.manager.IMiniAppAdManager
    public boolean onBackPressed() {
        MiniAppAdManager miniAppAdManager = this.mMiniAppAdManager;
        if (miniAppAdManager != null && miniAppAdManager.onBackPressed()) {
            return true;
        }
        return false;
    }

    public MiniAppAdManagerServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService
    public void setSwipeEnableBefore(boolean z) {
        this.swipeEnableBefore = z;
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService
    public void bindManager(MiniAppAdManager.Callback callback) {
        this.mMiniAppAdManager = ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).createMiniAppAdManager(callback);
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService, com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void createVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        MiniAppAdManager miniAppAdManager = this.mMiniAppAdManager;
        if (miniAppAdManager == null) {
            adCallback.onNotSupported();
        } else {
            miniAppAdManager.createVideoAd(miniAppAdModel, adCallback);
        }
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService, com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void operateInterstitialAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        MiniAppAdManager miniAppAdManager = this.mMiniAppAdManager;
        if (miniAppAdManager == null) {
            adCallback.onNotSupported();
        } else {
            miniAppAdManager.operateInterstitialAd(miniAppAdModel, adCallback);
        }
    }

    @Override // com.tt.miniapp.ad.MiniAppAdManagerService, com.tt.miniapp.ad.manager.IMiniAppAdManager
    public void operateVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        MiniAppAdManager miniAppAdManager = this.mMiniAppAdManager;
        if (miniAppAdManager == null) {
            adCallback.onNotSupported("mMiniAppAdManager == null");
        } else {
            miniAppAdManager.operateVideoAd(miniAppAdModel, adCallback);
        }
    }
}
