package com.tt.miniapphost.ad.banner;

import X.C19BT;
import android.content.Context;
import com.ss.android.excitingvideo.BannerAdListener;
import com.ss.android.excitingvideo.BannerAdView;
import com.ss.android.excitingvideo.FeedBannerAdView;
import com.ss.android.excitingvideo.sdk.IBannerCloseListener;
import com.tt.miniapp.ad.callback.AdRequestCallback;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdViewModel;
import com.tt.miniapphost.ad.util.TTAdUtils;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;

/* loaded from: classes43.dex */
public class MicroAppBannerAdView extends AdView<FeedBannerAdView> {
    @Override // com.tt.miniapphost.ad.banner.AdView
    public boolean canRefreshAd() {
        return true;
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void hide() {
        T t2 = this.mView;
        if (t2 != 0) {
            ((BannerAdView) t2).hide();
        }
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void show() {
        T t2 = this.mView;
        if (t2 != 0) {
            ((BannerAdView) t2).show();
            AdViewModel adViewModel = this.mCallback.getAdViewModel();
            if (adViewModel != null) {
                AdEventServiceImpl.appAdShow(getAppContext(), adViewModel.getType(), adViewModel.unitId, Boolean.FALSE);
            }
        }
    }

    public MicroAppBannerAdView(AdViewManager.Callback callback) {
        super(callback);
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public FeedBannerAdView createAdView(Context context) {
        if (this.mView == 0) {
            FeedBannerAdView feedBannerAdView = new FeedBannerAdView(context);
            this.mView = feedBannerAdView;
            feedBannerAdView.setBannerCloseListener(new IBannerCloseListener() { // from class: com.tt.miniapphost.ad.banner.MicroAppBannerAdView.1
                @Override // com.ss.android.excitingvideo.sdk.IBannerCloseListener
                public void close() {
                    MicroAppBannerAdView.this.mCallback.onCloseAdContainer();
                }
            });
        }
        AdViewModel adViewModel = this.mCallback.getAdViewModel();
        if (adViewModel != null) {
            ((BannerAdView) this.mView).setWidth(adViewModel.width);
        }
        return (FeedBannerAdView) this.mView;
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void requestAd(final AdRequestCallback adRequestCallback, boolean z) {
        AdViewModel adViewModel = this.mCallback.getAdViewModel();
        if (adViewModel == null) {
            return;
        }
        C19BT c19bt = new C19BT();
        c19bt.LIZ.setMpParamsDataMap(getAdContextService().getMpParamsDataMap(adViewModel.unitId));
        c19bt.LIZ.setGroupId(getAdContextService().getGroupId());
        c19bt.LIZ.setCreatorId(getAppContext().getAppInfo().getTtId());
        c19bt.LIZ.setAdFrom(getAdFrom());
        c19bt.LIZ.isNeedHide(z);
        ((BannerAdView) this.mView).createBannerAd(c19bt.LIZ.build(), new BannerAdListener() { // from class: com.tt.miniapphost.ad.banner.MicroAppBannerAdView.2
            @Override // com.ss.android.excitingvideo.BannerAdListener
            public void success(int i, int i2) {
                AdRequestCallback adRequestCallback2 = adRequestCallback;
                if (adRequestCallback2 != null) {
                    adRequestCallback2.onSuccess(i, i2);
                }
            }

            @Override // com.ss.android.excitingvideo.BannerAdListener
            public void error(int i, String str) {
                AdResultModel adResultModelConvertError = TTAdUtils.convertError(i, str);
                AdRequestCallback adRequestCallback2 = adRequestCallback;
                if (adRequestCallback2 != null) {
                    adRequestCallback2.onFailure(adResultModelConvertError.code, adResultModelConvertError.message, adResultModelConvertError.errorCode, adResultModelConvertError.errType);
                }
            }
        });
    }
}
