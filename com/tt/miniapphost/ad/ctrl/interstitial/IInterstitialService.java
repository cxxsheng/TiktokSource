package com.tt.miniapphost.ad.ctrl.interstitial;

import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;

/* loaded from: classes43.dex */
public interface IInterstitialService {
    boolean isShowingInterstitialAd();

    void onDestroyActivity();

    void onPauseActivity();

    void onResumeActivity();

    void operateInterstitialAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback);

    void updateInterstitialAdTime();
}
