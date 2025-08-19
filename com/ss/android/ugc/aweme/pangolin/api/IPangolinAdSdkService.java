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

/* loaded from: classes43.dex */
public interface IPangolinAdSdkService {

    public static final class DefaultImpls {
    }

    String getBiddingToken(String str);

    DownloadConfigureInterceptor getDownloadConfigureInterceptor();

    DownloadEventLogger getDownloadEventLogger();

    List<String> getMiraHookActivityResWhiteList();

    void init(Application application, PangolinAdSdkServiceInitCallback pangolinAdSdkServiceInitCallback);

    boolean isInitialized();

    void loadRewardVideoAd(Activity activity, String str, String str2, PangolinRewardVideoAdLoadListener pangolinRewardVideoAdLoadListener);

    void showRewardVideoAd(Activity activity, Object obj, RewardInfo rewardInfo, PangolinRewardVideoAdShowListener pangolinRewardVideoAdShowListener, PangolinRewardVideoAdRewardAgainListener pangolinRewardVideoAdRewardAgainListener);
}
