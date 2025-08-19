package com.tt.miniapphost.ad.banner;

import X.C2220641Box;
import android.content.Context;
import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.excitingvideo.BannerAdView;
import com.ss.android.excitingvideo.model.FeedAdRequestModel;
import com.tt.miniapp.ad.callback.AdRequestCallback;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.model.AdViewModel;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapphost.ad.banner.pangle.MicroAppPangleBannerView;
import com.tt.miniapphost.ad.ctrl.banner.IAdViewService;
import com.tt.miniapphost.ad.util.TTAdUtils;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import java.util.List;

/* loaded from: classes43.dex */
public class AdViewServiceImpl extends IAdViewService {
    public AdView mAdView;

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void onEnterScreen() {
        AdView adView = this.mAdView;
        if (adView != null) {
            adView.onEnterScreen();
        }
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void onLeaveScreen() {
        AdView adView = this.mAdView;
        if (adView != null) {
            adView.onLeaveScreen();
        }
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public boolean canRefreshAd() {
        AdView adView = this.mAdView;
        if (adView != null && adView.canRefreshAd()) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void onPauseAdView() {
        View adView;
        AdView adView2 = this.mAdView;
        if (adView2 != null) {
            adView = adView2.getAdView();
        } else {
            adView = null;
        }
        if (adView instanceof BannerAdView) {
            ((BannerAdView) adView).onPause();
        } else {
            if (!(adView instanceof C2220641Box)) {
                return;
            }
            ((C2220641Box) adView).getAdEventListener();
        }
    }

    public AdViewServiceImpl(AdViewManager.Callback callback) {
        super(callback);
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void setAdViewVisible(boolean z) {
        AdView adView = this.mAdView;
        if (adView == null) {
            return;
        }
        if (z) {
            adView.show();
        } else {
            adView.hide();
        }
    }

    private AdType getAdType(AdViewModel adViewModel) {
        if (!TTAdUtils.flavorIsDouyin() && adViewModel.isFeed()) {
            return AdType.APP_FEED;
        }
        return AdType.APP_BANNER;
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void updateAdViewVisible(boolean z) {
        AdView adView = this.mAdView;
        if (adView == null) {
            return;
        }
        int visibility = adView.getVisibility();
        if (z) {
            if (visibility != 0) {
                this.mAdView.show();
            }
        } else {
            if (visibility == 8) {
                return;
            }
            this.mAdView.hide();
        }
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public View onCreateAdView(Context context) {
        AdViewModel adViewModel;
        if (this.mAdView == null) {
            if (!TTAdUtils.flavorIsDouyin() && (adViewModel = this.mCallback.getAdViewModel()) != null && adViewModel.isFeed()) {
                List<FeedAdRequestModel> toFeedAdRequestList = MicroAppFeedAdView.formatToFeedAdRequestList(adViewModel.feedList);
                if (((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), AdType.APP_FEED)) {
                    this.mAdView = new MicroAppFeedAdView(this.mCallback, toFeedAdRequestList);
                }
            } else if (((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), AdType.APP_BANNER)) {
                this.mAdView = new MicroAppBannerAdView(this.mCallback);
            }
        }
        AdView adView = this.mAdView;
        if (adView == null) {
            return null;
        }
        return adView.createAdView(context);
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void requestAd(final AdRequestCallback adRequestCallback) {
        final AdViewModel adViewModel = this.mCallback.getAdViewModel();
        boolean z = false;
        if (adViewModel.isPangleBanner()) {
            BdpLogger.d("AdViewServiceImpl", "pangle ads do not request here");
            return;
        }
        BdpAppContext appContext = getAppContext();
        String type = adViewModel.getType();
        String str = adViewModel.unitId;
        Boolean bool = Boolean.FALSE;
        AdEventServiceImpl.appAdRequest(appContext, type, str, bool);
        if (this.mAdView == null) {
            AdEventServiceImpl.appAdRequestFail(getAppContext(), adViewModel.getType(), adViewModel.unitId, 1003, "mAdView is null", bool);
            return;
        }
        AdResultModel adResultModelCheckAdUnitId = getAdContextService().checkAdUnitId(adViewModel.unitId, getAdType(adViewModel));
        if (!adResultModelCheckAdUnitId.isValid) {
            if (adRequestCallback != null) {
                adRequestCallback.onFailure(adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            }
            AdEventServiceImpl.appAdRequestFail(getAppContext(), adViewModel.getType(), adViewModel.unitId, adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, bool);
        } else {
            AdView adView = this.mAdView;
            AdRequestCallback adRequestCallback2 = new AdRequestCallback() { // from class: com.tt.miniapphost.ad.banner.AdViewServiceImpl.1
                @Override // com.tt.miniapp.ad.callback.AdRequestCallback
                public void onSuccess(int i, int i2) {
                    int[] iArrMeasure = AdViewServiceImpl.this.mAdView.measure(i, i2);
                    int i3 = iArrMeasure[0];
                    int i4 = iArrMeasure[1];
                    AdViewServiceImpl.this.mCallback.onUpdateAdContainer(i3, i4);
                    AdRequestCallback adRequestCallback3 = adRequestCallback;
                    if (adRequestCallback3 == null) {
                        if (AdViewServiceImpl.this.mAdView.getVisibility() == 0) {
                            AdViewServiceImpl.this.mAdView.show();
                            if (AdViewServiceImpl.this.mAdView.isShowInScreen()) {
                                AdViewServiceImpl.this.mAdView.reportShowEvent();
                            }
                        }
                    } else {
                        adRequestCallback3.onSuccess(i3, i4);
                        AdViewServiceImpl.this.setAdViewVisible(!adViewModel.isHide);
                    }
                    AdEventServiceImpl.appAdRequestSuccess(AdViewServiceImpl.this.getAppContext(), adViewModel.getType(), adViewModel.unitId, Boolean.FALSE);
                    if (adViewModel.getType() == "banner") {
                        AdViewServiceImpl.this.getAdContextService().recordAdShowForRevisitGuide();
                    }
                }

                @Override // com.tt.miniapp.ad.callback.AdRequestCallback
                public void onFailure(int i, String str2, int i2, String str3) {
                    AdRequestCallback adRequestCallback3 = adRequestCallback;
                    if (adRequestCallback3 != null) {
                        adRequestCallback3.onFailure(i, str2, i2, str3);
                    }
                    AdEventServiceImpl.appAdRequestFail(AdViewServiceImpl.this.getAppContext(), adViewModel.getType(), adViewModel.unitId, i, str2, Boolean.FALSE);
                }
            };
            if (adRequestCallback != null) {
                z = true;
            }
            adView.requestAd(adRequestCallback2, z);
        }
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void onCreatePangleAdView(Context context, AdViewManager.CreateAdViewCallback createAdViewCallback) {
        MicroAppPangleBannerView microAppPangleBannerView = new MicroAppPangleBannerView(this.mCallback);
        this.mAdView = microAppPangleBannerView;
        microAppPangleBannerView.createAdViewAsync(context, createAdViewCallback);
    }
}
