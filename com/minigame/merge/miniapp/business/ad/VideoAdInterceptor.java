package com.minigame.merge.miniapp.business.ad;

import X.C0IZ9;
import X.C0JJ3;
import X.C1805440wyR;
import X.C472780IZd;
import X.C473260IaP;
import X.C473590Iaw;
import X.C482310Ip0;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.minigame.merge.miniapp.business.ad.VideoAdInterceptor;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.tt.miniapphost.AppBrandLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS154S0400000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VideoAdInterceptor extends ContextService<BdpAppContext> {
    public static final C1805440wyR Companion = new Object() { // from class: X.0wyR
    };
    public final JSONObject a;
    public AtomicBoolean b;
    public AtomicBoolean c;
    public AtomicBoolean mIsShowCard;

    public final AtomicBoolean getMAdCreated() {
        return this.c;
    }

    public final AtomicBoolean getMIsNeedShowVideoAd() {
        return this.b;
    }

    public boolean interceptor() {
        if (!getAppContext().getAppInfo().isGame()) {
            AppBrandLogger.d("VideoAdInterceptorForIncentiveCard", "feature only support game");
            return false;
        }
        if (this.b.get()) {
            AppBrandLogger.d("VideoAdInterceptorForIncentiveCard", "don't intercept, need show video ad");
            return false;
        }
        if (!TextUtils.equals(getAppContext().getAppInfo().getLaunchFrom(), "friend_mp_center")) {
            return false;
        }
        if (((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).isApiInBlockList("__videoAd2card")) {
            AppBrandLogger.i("VideoAdInterceptorForIncentiveCard", "this game in blacklist");
            return false;
        }
        if (this.a.optInt("card", -1) == -1 || this.a.optInt("video_to_card") != 1) {
            return false;
        }
        C0JJ3 hostClientUserInfo = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
        if (!hostClientUserInfo.LJFF) {
            AppBrandLogger.i("VideoAdInterceptorForIncentiveCard", "user not login");
            return false;
        }
        String userId = hostClientUserInfo.LJI;
        if (TextUtils.isEmpty(userId)) {
            AppBrandLogger.i("VideoAdInterceptorForIncentiveCard", "userId is empty");
            return false;
        }
        if (this.mIsShowCard.get()) {
            AppBrandLogger.i("VideoAdInterceptorForIncentiveCard", "incentive card is showing, don't show this time");
            return true;
        }
        int iOptInt = this.a.optInt("show_count", 3);
        Intrinsics.checkNotNullExpressionValue(userId, "userId");
        String strLIZ = C473590Iaw.LIZ(userId);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getTodaySpData(VideoAdIn…nion.SP_KEY, userId, \"0\")");
        if (Integer.parseInt(strLIZ) < iOptInt) {
            return true;
        }
        AppBrandLogger.d("VideoAdInterceptorForIncentiveCard", "show times exceeds the limit");
        return false;
    }

    public final void setMAdCreated(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.c = atomicBoolean;
    }

    public final void setMIsNeedShowVideoAd(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.b = atomicBoolean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAdInterceptor(BdpAppContext appContext) throws JSONException {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("bdp_incentive_card");
        if (jSONObjectLIZIZ == null) {
            jSONObjectLIZIZ = new JSONObject();
            jSONObjectLIZIZ.putOpt("card", -1);
            jSONObjectLIZIZ.putOpt("show_count", 3);
            jSONObjectLIZIZ.putOpt("video_to_card", 0);
        }
        this.a = jSONObjectLIZIZ;
        this.mIsShowCard = new AtomicBoolean(false);
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
    }

    public final void addShowCount(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                AppBrandLogger.i("VideoAdInterceptorForIncentiveCard", "userId is empty");
                return;
            }
            String strLIZ = C473590Iaw.LIZ(str);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getTodaySpData(VideoAdIn…nion.SP_KEY, userId, \"0\")");
            int i = Integer.parseInt(strLIZ) + 1;
            C473590Iaw.LIZJ(str, String.valueOf(i));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show incentive card ");
            sb.append(i);
            sb.append(" times");
            AppBrandLogger.i("VideoAdInterceptorForIncentiveCard", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ad.vid180", "ascou", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("VideoAdInterceptorForIncentiveCard", e);
        }
    }

    public boolean interceptCreateVideoAd(GameAdModel adModel, AdCallback<?> adCallback) {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        if (interceptor()) {
            if (adCallback != null) {
                adCallback.onSuccess();
            }
            adModel.onAdStateChanged("loaded", new JSONObject());
            return true;
        }
        return false;
    }

    public void showVideoAd(final GameAdModel showAdModel, final AdCallback<?> showAdCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(showAdModel, "showAdModel");
        Intrinsics.checkNotNullParameter(showAdCallback, "showAdCallback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("adUnitId", showAdModel.adUnitId);
        jSONObject.putOpt("type", "");
        jSONObject.putOpt("multiton", Boolean.valueOf(showAdModel.multiMode));
        jSONObject.putOpt("multitonRewardedMsg", showAdModel.multiRewardMsg);
        jSONObject.putOpt("rewardAgainTimes", Integer.valueOf(showAdModel.rewardAgainTimes));
        AdCallback<Object> adCallback = new AdCallback<Object>() { // from class: X.0wyP
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onSuccess(Object obj) {
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onContextException() {
                this.LIZ.getMIsNeedShowVideoAd().set(false);
                showAdCallback.onContextException();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onNotSupported() {
                this.LIZ.getMIsNeedShowVideoAd().set(false);
                showAdCallback.onNotSupported();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String errorType, String str, Throwable th) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                this.LIZ.getMIsNeedShowVideoAd().set(false);
                showAdCallback.onFailure(i, i2, errorType, str, th);
            }
        };
        final GameAdModel gameAdModel = new GameAdModel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        gameAdModel.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: com.minigame.merge.miniapp.business.ad.VideoAdInterceptor.showVideoAd.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public final void onAdStateChange(String str, String str2, JSONObject jSONObject2) {
                if (TextUtils.equals(str2, "loaded")) {
                    this.getMAdCreated().set(true);
                    BdpPool.execute(new ALambdaS154S0400000_35(gameAdModel, (GameAdModel) this, (VideoAdInterceptor) showAdCallback, (AdCallback<?>) showAdModel, (GameAdModel) 2));
                } else {
                    showAdModel.onAdStateChanged(str2, jSONObject2);
                    this.getMIsNeedShowVideoAd().set(false);
                }
            }
        });
        this.b.set(true);
        if (!this.c.get()) {
            ((AdApiService) getAppContext().getService(AdApiService.class)).createVideoAd(gameAdModel, adCallback);
        } else {
            gameAdModel.type = TrackLoadSettingsAtom.TYPE;
            ((AdApiService) getAppContext().getService(AdApiService.class)).operateVideoAd(gameAdModel, adCallback);
        }
    }

    public boolean interceptOperateVideoAd(final GameAdModel adModel, final AdCallback<?> adCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tyep:");
        sb.append(adModel.type);
        AppBrandLogger.d("VideoAdInterceptorForIncentiveCard", StringBuilderCache.release(sb));
        if (!interceptor()) {
            return false;
        }
        String str = adModel.type;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 3327206) {
                if (iHashCode != 3529469) {
                    if (iHashCode == 1557372922 && str.equals("destroy")) {
                        if (this.c.get()) {
                            this.c.set(false);
                            return false;
                        }
                        adCallback.onSuccess();
                        return true;
                    }
                } else if (str.equals("show")) {
                    BdpAppContext appContext = getAppContext();
                    int i = C482310Ip0.LIZIZ;
                    C473260IaP c473260IaP = new C473260IaP("mp_follow_card_api", appContext, null, null);
                    c473260IaP.LIZ.kv("request_type", "game_request");
                    c473260IaP.LIZ();
                    if (this.mIsShowCard.get()) {
                        AppBrandLogger.i("VideoAdInterceptorForIncentiveCard", "incentive card is showing");
                        adModel.onAdError(1003, 7, "D", "incentive card show now");
                        adCallback.onFailure(1003, 7, "D", "incentive card show now", null);
                        return true;
                    }
                    if (this.b.get()) {
                        AppBrandLogger.i("VideoAdInterceptorForIncentiveCard", "Video Ad is showing");
                        adModel.onAdError(1003, 8, "F", "Video Ad show now");
                        adCallback.onFailure(1003, 8, "F", "Video Ad show now", null);
                        return true;
                    }
                    if (getAppContext().getCurrentActivity() == null) {
                        adModel.onAdError(1003, 1, "F", "activity is null");
                        adCallback.onFailure(1003, 1, "F", "activity is null");
                        return false;
                    }
                    this.mIsShowCard.set(true);
                    C0IZ9.LIZ("mp_follow_card_show", getAppContext(), null, null).LIZ();
                    BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
                    BdpAppContext appContext2 = getAppContext();
                    Activity currentActivity = getAppContext().getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    bdpMiniAppService.showIncentiveCard(appContext2, (FragmentActivity) currentActivity, this.a.optInt("card"), new BdpMiniAppService.BdpIncentiveCardResultListener() { // from class: X.0wyO
                        @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.BdpIncentiveCardResultListener
                        public final void onResult(int i2, int i3) throws JSONException {
                            int i4;
                            this.LIZ.mIsShowCard.set(false);
                            if (i2 != 0 && i2 != 1) {
                                C482310Ip0.LJIJJLI(i3, "0", this.LIZ.getAppContext());
                                this.LIZ.showVideoAd(adModel, adCallback);
                                return;
                            }
                            VideoAdInterceptor videoAdInterceptor = this.LIZ;
                            String str2 = ((UserInfoManager) videoAdInterceptor.getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJI;
                            if (str2 == null) {
                                str2 = "";
                            }
                            videoAdInterceptor.addShowCount(str2);
                            JSONObject jSONObject = new JSONObject();
                            if (i3 > 0) {
                                i4 = 1;
                            } else {
                                i4 = 0;
                            }
                            try {
                                jSONObject.putOpt("count", Integer.valueOf(i4));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ad.VideoAdInterceptor$showIncentiveCard$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                                AppBrandLogger.e("VideoAdInterceptorForIncentiveCard", e.getMessage());
                            }
                            adCallback.onSuccess();
                            adModel.onAdStateChanged("close", jSONObject);
                            C482310Ip0.LJIJJLI(i3, ProfileManager.VERSION, this.LIZ.getAppContext());
                        }
                    });
                    return true;
                }
            } else if (str.equals(TrackLoadSettingsAtom.TYPE)) {
                adCallback.onSuccess();
                adModel.onAdStateChanged("loaded", new JSONObject());
            }
        }
        return true;
    }
}
