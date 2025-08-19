package com.minigame.merge.miniapp.ad;

import X.C1805230wy6;
import X.C1805250wy8;
import X.C1805290wyC;
import X.C1805400wyN;
import X.C1CDW;
import X.C477550IhK;
import X.C496360JRv;
import X.InterfaceC1805310wyE;
import android.app.Activity;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.BannerAdShowFrequencyController;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd;
import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;
import com.minigame.merge.miniapp.ad.model.AdModel;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.business.ad.VideoAdInterceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AdApiServiceImpl extends AdApiService {
    public ProtectNewUserForAd a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public InterfaceC1805310wyE getGameAdManager() {
        return (InterfaceC1805310wyE) getAppContext().getService(GameAdManagerService.class);
    }

    public boolean isMicroGame() {
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo != null && appInfo.isGame()) {
            return true;
        }
        return false;
    }

    public boolean isSupportECommerceAd() {
        if (isMicroGame() && LIZ(AdType.GAME_ECOMMERCE)) {
            return true;
        }
        return false;
    }

    public boolean isSupportGameBannerAd() {
        if (isMicroGame() && LIZ(AdType.GAME_BANNER)) {
            return true;
        }
        return false;
    }

    public boolean isSupportInterstitialAd() {
        if (isMicroGame()) {
            return LIZ(AdType.GAME_INTERSTITIAL);
        }
        return LIZ(AdType.APP_INTERSTITIAL);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService
    public Boolean isNewUser() {
        ProtectNewUserForAd protectNewUserForAd = this.a;
        String appId = getAppContext().getAppInfo().getAppId();
        if (protectNewUserForAd != null && appId != null && !TextUtils.isEmpty(appId)) {
            return Boolean.valueOf(ProtectNewUserForAd.LIZLLL(appId));
        }
        return null;
    }

    public boolean isSupportExcitingVideoAd() {
        if (!(getAppContext().getCurrentActivity() instanceof FragmentActivity)) {
            return false;
        }
        if (isMicroGame()) {
            return LIZ(AdType.GAME_EXCITING_VIDEO);
        }
        return LIZ(AdType.APP_EXCITING_VIDEO);
    }

    public AdApiServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public final boolean LIZ(AdType adType) {
        return ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), adType);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService
    public void createBannerAd(final GameAdModel gameAdModel, final AdCallback adCallback) {
        if (!isSupportGameBannerAd()) {
            adCallback.onNotSupported();
            return;
        }
        final InterfaceC1805310wyE gameAdManager = getGameAdManager();
        if (gameAdManager != null) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wyF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    gameAdManager.createBannerView(gameAdModel, adCallback);
                }
            });
        } else {
            adCallback.onContextException();
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService
    public void operateInterstitialAd(final GameAdModel gameAdModel, final AdCallback adCallback) {
        if (!isSupportInterstitialAd()) {
            adCallback.onNotSupported();
            return;
        }
        final InterfaceC1805310wyE gameAdManager = getGameAdManager();
        if (gameAdManager != null) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wyI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    gameAdManager.operateInterstitialAd(gameAdModel, adCallback);
                }
            });
        } else {
            adCallback.onContextException();
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService
    public void operateBannerAd(final GameAdModel gameAdModel, final AdCallback adCallback) {
        if (!isSupportGameBannerAd()) {
            adCallback.onNotSupported();
            return;
        }
        if (gameAdModel.type.equals("show") && !BannerAdShowFrequencyController.Companion.checkAdFrequencyIsAvailable()) {
            adCallback.onFailure(2002, 7, "D", "Just shown an Ad, can't show now!");
            return;
        }
        final InterfaceC1805310wyE gameAdManager = getGameAdManager();
        if (gameAdManager != null) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wyH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    gameAdManager.operateBannerView(gameAdModel, adCallback);
                }
            });
        } else {
            adCallback.onContextException();
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (this.a == null && event.ordinal() >= Lifecycle.Event.ON_CREATE.ordinal() && event.ordinal() < Lifecycle.Event.ON_DESTROY.ordinal()) {
            this.a = new ProtectNewUserForAd(getAppContext());
        } else {
            if (event != Lifecycle.Event.ON_DESTROY) {
                return;
            }
            this.a = null;
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService
    public void updateBannerAd(final GameAdModel gameAdModel, final AdCallback adCallback) {
        if (!isSupportGameBannerAd()) {
            adCallback.onNotSupported();
            return;
        }
        if (gameAdModel.type.equals("show") && !BannerAdShowFrequencyController.Companion.checkAdFrequencyIsAvailable()) {
            adCallback.onFailure(2002, 7, "D", "Just shown an Ad, can't show now!");
            return;
        }
        final InterfaceC1805310wyE gameAdManager = getGameAdManager();
        if (gameAdManager != null) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wyG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    gameAdManager.updateBannerView(gameAdModel, adCallback);
                }
            });
        } else {
            adCallback.onContextException();
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService
    public void createVideoAd(GameAdModel gameAdModel, AdCallback adCallback) {
        AdType adType;
        if (((VideoAdInterceptor) getAppContext().getService(VideoAdInterceptor.class)).interceptCreateVideoAd(gameAdModel, adCallback)) {
            return;
        }
        if (!isSupportExcitingVideoAd()) {
            adCallback.onNotSupported();
            return;
        }
        ProtectNewUserForAd protectNewUserForAd = this.a;
        if (protectNewUserForAd != null && isMicroGame()) {
            AdContextService adContextService = (AdContextService) getAppContext().getService(AdContextService.class);
            String str = gameAdModel.adUnitId;
            if (isMicroGame()) {
                adType = AdType.GAME_EXCITING_VIDEO;
            } else {
                adType = AdType.APP_EXCITING_VIDEO;
            }
            if (adContextService.checkAdUnitId(str, adType).LIZIZ == 1007 || protectNewUserForAd.LJ(gameAdModel)) {
                gameAdModel.onAdStateChanged("loaded", new JSONObject());
                adCallback.onSuccess();
                return;
            }
        }
        BdpAppContext appContext = getAppContext();
        C1805230wy6 c1805230wy6 = new C1805230wy6(appContext);
        C1805290wyC c1805290wyC = new C1805290wyC(this, c1805230wy6, gameAdModel, adCallback);
        if (c1805230wy6.LIZIZ != null && c1805230wy6.LIZ != null) {
            ((ShortcutService) appContext.getService(ShortcutService.class)).isPangolinEnabled(c1805290wyC);
        } else {
            c1805290wyC.onResult(false);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService
    public void operateVideoAd(final GameAdModel gameAdModel, AdCallback adCallback) {
        AdType adType;
        AdType adType2;
        AdModel adModel;
        if (((VideoAdInterceptor) getAppContext().getService(VideoAdInterceptor.class)).interceptOperateVideoAd(gameAdModel, adCallback)) {
            return;
        }
        if (!isSupportExcitingVideoAd()) {
            adCallback.onNotSupported();
            return;
        }
        if ("destroy".equals(gameAdModel.type)) {
            ((ConcurrentHashMap) VideoInspireManager.LJIIIZ.LIZ().LJIIIIZZ).remove(gameAdModel.adUnitId);
        }
        final ProtectNewUserForAd protectNewUserForAd = this.a;
        if (protectNewUserForAd != null && isMicroGame()) {
            AdContextService adContextService = (AdContextService) getAppContext().getService(AdContextService.class);
            String str = gameAdModel.adUnitId;
            if (isMicroGame()) {
                adType = AdType.GAME_EXCITING_VIDEO;
            } else {
                adType = AdType.APP_EXCITING_VIDEO;
            }
            C1CDW c1cdwCheckAdUnitId = adContextService.checkAdUnitId(str, adType);
            if (TextUtils.equals(gameAdModel.type, TrackLoadSettingsAtom.TYPE)) {
                if (c1cdwCheckAdUnitId.LIZIZ == 1007 || protectNewUserForAd.LJ(gameAdModel)) {
                    gameAdModel.onAdStateChanged("loaded", new JSONObject());
                    adCallback.onSuccess();
                    return;
                }
            } else {
                if (c1cdwCheckAdUnitId.LIZIZ == 1007) {
                    if (TextUtils.equals(gameAdModel.type, "show")) {
                        C477550IhK c477550IhK = new C477550IhK();
                        ((ArrayMap) c477550IhK.LIZIZ).put("count", 1);
                        gameAdModel.onAdStateChanged("close", c477550IhK.LIZ());
                    }
                    adCallback.onSuccess();
                    return;
                }
                if (protectNewUserForAd.LIZ.getAppInfo().isGame()) {
                    AdContextService adContextService2 = (AdContextService) protectNewUserForAd.LIZ.getService(AdContextService.class);
                    String str2 = gameAdModel.adUnitId;
                    if (protectNewUserForAd.LIZ.getAppInfo().isGame()) {
                        adType2 = AdType.GAME_EXCITING_VIDEO;
                    } else {
                        adType2 = AdType.APP_EXCITING_VIDEO;
                    }
                    C1CDW c1cdwCheckAdUnitId2 = adContextService2.checkAdUnitId(str2, adType2);
                    Intrinsics.checkNotNullExpressionValue(c1cdwCheckAdUnitId2, "adContextService.checkAd…ontext.appInfo.isGame()))");
                    if (c1cdwCheckAdUnitId2.LIZ && (adModel = c1cdwCheckAdUnitId2.LJFF) != null) {
                        if (adModel.d) {
                            if (TextUtils.equals(gameAdModel.type, "show")) {
                                BdpLogger.d(protectNewUserForAd.LIZIZ, "showProtectDialog");
                                String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f1159c2);
                                Activity currentActivity = protectNewUserForAd.LIZ.getCurrentActivity();
                                if (currentActivity != null) {
                                    BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                                    builder.setParams("");
                                    builder.setTitle(C496360JRv.LJIIJJI(R.string.__res_0x7f1159c4));
                                    builder.setContent(strLJIIJJI);
                                    builder.showCancel(true);
                                    builder.setCancelText(C496360JRv.LJIIJJI(R.string.__res_0x7f1159c1));
                                    builder.setCancelColor("");
                                    builder.setConfirmText(C496360JRv.LJIIJJI(R.string.__res_0x7f1159c3));
                                    builder.setConfirmColor("");
                                    ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(currentActivity, builder.build(), new BdpShowModalCallback() { // from class: X.0wyJ
                                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                        public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                                            BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                                        }

                                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                        public final /* synthetic */ void onShow() {
                                            BdpShowModalCallback.CC.$default$onShow(this);
                                        }

                                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                        public final void onCancelClick() throws JSONException {
                                            BdpLogger.d(protectNewUserForAd.LIZIZ, "onCancelClick");
                                            GameAdModel gameAdModel2 = gameAdModel;
                                            C477550IhK c477550IhK2 = new C477550IhK();
                                            ((ArrayMap) c477550IhK2.LIZIZ).put("count", 0);
                                            gameAdModel2.onAdStateChanged("close", c477550IhK2.LIZ());
                                            C1808370x3A.LIZ(protectNewUserForAd.LIZ, Boolean.FALSE);
                                        }

                                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                        public final void onConfirmClick() throws JSONException {
                                            BdpLogger.d(protectNewUserForAd.LIZIZ, "onConfirmClick");
                                            GameAdModel gameAdModel2 = gameAdModel;
                                            C477550IhK c477550IhK2 = new C477550IhK();
                                            ((ArrayMap) c477550IhK2.LIZIZ).put("count", 1);
                                            gameAdModel2.onAdStateChanged("close", c477550IhK2.LIZ());
                                            C1808370x3A.LIZ(protectNewUserForAd.LIZ, Boolean.TRUE);
                                        }
                                    });
                                    C1805400wyN c1805400wyN = new C1805400wyN(protectNewUserForAd.LIZ);
                                    c1805400wyN.LIZIZ = "mp_ads_skipbanner_show";
                                    c1805400wyN.LIZ();
                                }
                            }
                            adCallback.onSuccess();
                            return;
                        }
                    } else {
                        String str3 = protectNewUserForAd.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hasProtectFlagMark appId:");
                        sb.append(protectNewUserForAd.LIZ.getAppInfo().getAppId());
                        sb.append(" hasMark:");
                        sb.append(false);
                        BdpLogger.d(str3, StringBuilderCache.release(sb));
                    }
                }
            }
        }
        BdpAppContext appContext = getAppContext();
        C1805230wy6 c1805230wy6 = new C1805230wy6(appContext);
        C1805250wy8 c1805250wy8 = new C1805250wy8(this, c1805230wy6, gameAdModel, adCallback);
        if (c1805230wy6.LIZIZ != null && c1805230wy6.LIZ != null) {
            ((ShortcutService) appContext.getService(ShortcutService.class)).isPangolinEnabled(c1805250wy8);
        } else {
            c1805250wy8.onResult(false);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService
    public void showECommerceAd(final String str, final int i, final JSONObject jSONObject, final AdCallback adCallback) {
        if (!isSupportECommerceAd()) {
            adCallback.onNotSupported();
            return;
        }
        final InterfaceC1805310wyE gameAdManager = getGameAdManager();
        if (gameAdManager != null) {
            if (!getAppContext().getAppInfo().isInnerApp()) {
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wyK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        gameAdManager.showECommerceAd(str, 1, jSONObject, adCallback);
                    }
                });
                return;
            } else {
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wyL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        gameAdManager.showECommerceAd(str, i, jSONObject, adCallback);
                    }
                });
                return;
            }
        }
        adCallback.onContextException();
    }
}
