package com.ss.android.ugc.aweme.pangolin.api;

import android.app.Activity;
import android.app.Application;
import com.ss.android.download.api.config.DownloadConfigureInterceptor;
import com.ss.android.download.api.config.DownloadEventLogger;
import com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdLoadListener;
import com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdRewardAgainListener;
import com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdShowListener;
import com.ss.android.ugc.aweme.rewarded_ad.model.RewardInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class PangolinAdSdkServiceDowngrade implements IPangolinAdSdkService {
    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public DownloadConfigureInterceptor getDownloadConfigureInterceptor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public DownloadEventLogger getDownloadEventLogger() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public List<String> getMiraHookActivityResWhiteList() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public boolean isInitialized() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public String getBiddingToken(String codeId) {
        Intrinsics.checkNotNullParameter(codeId, "codeId");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public void init(Application application, PangolinAdSdkServiceInitCallback pangolinAdSdkServiceInitCallback) {
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public void loadRewardVideoAd(Activity activity, String codeId, String str, PangolinRewardVideoAdLoadListener pangolinRewardVideoAdLoadListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(codeId, "codeId");
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService
    public void showRewardVideoAd(Activity activity, Object ad, RewardInfo rewardInfo, PangolinRewardVideoAdShowListener pangolinRewardVideoAdShowListener, PangolinRewardVideoAdRewardAgainListener pangolinRewardVideoAdRewardAgainListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
    }
}
