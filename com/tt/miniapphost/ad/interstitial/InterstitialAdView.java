package com.tt.miniapphost.ad.interstitial;

import com.ss.android.excitingvideo.interstitial.IInterstitialAd;

/* loaded from: classes43.dex */
public class InterstitialAdView {
    public final String adUnitId;
    public volatile int errCode = -1;
    public volatile boolean shown;
    public volatile IInterstitialAd view;

    public InterstitialAdView(String str) {
        this.adUnitId = str;
    }
}
