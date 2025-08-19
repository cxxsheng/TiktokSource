package com.tt.miniapphost.ad.ctrl.interstitial;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapphost.ad.ModuleManager;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerImpl;

/* loaded from: classes43.dex */
public class InterstitialAdCtrl implements IInterstitialService {
    public volatile IInterstitialService mImpl;

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public boolean isShowingInterstitialAd() {
        return this.mImpl.isShowingInterstitialAd();
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void onDestroyActivity() {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.onDestroyActivity();
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void onPauseActivity() {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.onPauseActivity();
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void onResumeActivity() {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.onResumeActivity();
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void updateInterstitialAdTime() {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.updateInterstitialAdTime();
    }

    @Override // com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService
    public void operateInterstitialAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (this.mImpl == null) {
            adCallback.onNotSupported();
        } else {
            this.mImpl.operateInterstitialAd(miniAppAdModel, adCallback);
        }
    }

    public InterstitialAdCtrl(MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        this.mImpl = ModuleManager.newInterstitialService(miniAppAdManagerImpl, callback);
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null == mImpl?");
        sb.append(this.mImpl == null);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MP.ad.Ctrl.Interstitial", objArr);
    }
}
