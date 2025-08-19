package com.ss.android.ugc.aweme.miniapp.ad;

import X.InterfaceC21472918tw;
import Y.ARunnableS10S0210000_39;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.MigrateSifConfig;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.RouterParams;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.rewarded_ad.router.RewardedAdRouterUtils;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdUtilsKt;

/* loaded from: classes40.dex */
public class RewardedAdVideoOpenWebImpl implements InterfaceC21472918tw {
    @Override // com.ss.android.excitingvideo.IOpenWebListener
    public final void openWebUrl(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
        boolean z;
        String json;
        MigrateSifConfig migrateSifCong;
        AdInfo adInfo = RewardedAdUtilsKt.toAdInfo(baseAd);
        if (adInfo == null) {
            return;
        }
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        String json2 = null;
        if (bDARSettingsManager.getSettings() != null && (migrateSifCong = bDARSettingsManager.getSettings().getMigrateSifCong()) != null && migrateSifCong.getEnableSifH5()) {
            z = true;
        } else {
            z = false;
        }
        if (context != null && TextUtils.equals(str, "flag_custom_router") && str2 != null && str3 == null && str4 == null && baseAd != null) {
            RouterParams routerParamsFromJson = RouterParams.fromJson(str2);
            if (routerParamsFromJson == null) {
                return;
            }
            adInfo.setAdRouting(routerParamsFromJson.isAdRouting());
            adInfo.setOpenUrl(routerParamsFromJson.getOpenUrl());
            adInfo.setWebUrl(routerParamsFromJson.getWebUrl());
            adInfo.setWebTitle(routerParamsFromJson.getWebTitle());
            adInfo.setMpUrl(routerParamsFromJson.getMicroAppUrl());
            if (routerParamsFromJson.getNativeSiteConfig() != null) {
                json = routerParamsFromJson.getNativeSiteConfig().toJson();
            } else {
                json = null;
            }
            adInfo.setNativeSiteConfig(json);
            adInfo.setNativeSiteAdInfo(routerParamsFromJson.getNativeSiteAdInfo());
            adInfo.setAppData(routerParamsFromJson.getAppData());
            adInfo.setSiteId(routerParamsFromJson.getSiteId());
            adInfo.setTrackParams(routerParamsFromJson.getTrackParams());
            if (routerParamsFromJson.getWeChatMiniAppInfo() != null) {
                json2 = routerParamsFromJson.getWeChatMiniAppInfo().toJson();
            }
            adInfo.setWeChatMiniAppInfo(json2);
            Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
            if ((activityByContext != null && RewardedAdRouterUtils.openCommonPage(activityByContext, adInfo)) || RewardedAdSdkService.LIZ().openWechatForMiniApp(context, adInfo, new ARunnableS10S0210000_39(context, adInfo, z, 0))) {
                return;
            }
            MiniAppAdOpenUtils.LIZJ(context, adInfo, Boolean.valueOf(z));
            return;
        }
        adInfo.setOpenUrl(str);
        adInfo.setWebUrl(str2);
        adInfo.setWebTitle(null);
        adInfo.setMpUrl(str3);
        adInfo.setQuickAppUrl(str4);
        MiniAppAdOpenUtils.LIZJ(context, adInfo, Boolean.valueOf(z));
    }
}
