package com.ss.android.ugc.aweme.rewarded_ad.api;

import X.C18PI;
import X.C19761912Dm;
import X.C21455918rC;
import X.InterfaceC1149120ftr;
import X.InterfaceC21456618rJ;
import X.InterfaceC21457118rO;
import X.InterfaceC21471818tl;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdDependParams;
import com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.rewarded_ad.model.RewardInfo;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IRewardedAdSdkService {
    void ensureInitialized(Context context);

    void init(Application application, RewardedAdDependParams rewardedAdDependParams, boolean z);

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "loadRewardVideoAdV2 & showRewardVideoAdV2", imports = {}))
    boolean loadAndShowRewardedVideoAd(Context context, String str, String str2, JSONObject jSONObject, RewardedVideoAdListener rewardedVideoAdListener);

    void loadRewardVideoAdV2(Activity activity, String str, String str2, int i, C19761912Dm c19761912Dm, InterfaceC21456618rJ interfaceC21456618rJ, JSONObject jSONObject, Integer num);

    boolean openAdLynxPage(Context context, AdInfo adInfo);

    boolean openSSLocalUrlForMiniApp(Context context, AdInfo adInfo);

    boolean openWechatForMiniApp(Context context, AdInfo adInfo, Runnable runnable);

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "loadRewardVideoAdV2 & showRewardVideoAdV2", imports = {}))
    void preloadRewardVideoAd(Activity activity, String str, String str2, RewardInfo rewardInfo, JSONObject jSONObject, InterfaceC21456618rJ interfaceC21456618rJ, boolean z);

    void sendAppBackLog(AdInfo adInfo, String str);

    @Deprecated(message = "已废弃，后续不再直接提供")
    void setDialogInfoListener(InterfaceC21471818tl interfaceC21471818tl);

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "loadRewardVideoAdV2 & showRewardVideoAdV2", imports = {}))
    void showPreloadedRewardVideoAd(Activity activity, String str, String str2, RewardInfo rewardInfo, JSONObject jSONObject, InterfaceC21457118rO interfaceC21457118rO, C18PI c18pi, boolean z, boolean z2);

    void showRewardVideoAdV2(Activity activity, String str, String str2, int i, C19761912Dm c19761912Dm, InterfaceC21457118rO interfaceC21457118rO, InterfaceC1149120ftr interfaceC1149120ftr, JSONObject jSONObject, C21455918rC c21455918rC);
}
