package com.tt.miniapphost.ad.banner;

import X.C19BT;
import X.C2220641Box;
import android.content.Context;
import com.ss.android.excitingvideo.BannerAdListener;
import com.ss.android.excitingvideo.model.FeedAdRequestModel;
import com.ss.android.excitingvideo.sdk.IBannerCloseListener;
import com.tt.miniapp.ad.callback.AdRequestCallback;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdViewModel;
import com.tt.miniapphost.ad.util.TTAdUtils;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public class MicroAppFeedAdView extends AdView<C2220641Box> {
    public boolean isAdRequested;
    public List<FeedAdRequestModel> mFeedAdList;

    @Override // com.tt.miniapphost.ad.banner.AdView
    public boolean canRefreshAd() {
        return false;
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void onEnterScreen() {
        reportShowEvent();
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void onLeaveScreen() {
        reportShowOverEvent();
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void hide() {
        T t2 = this.mView;
        if (t2 != 0) {
            t2.getClass();
        }
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void show() {
        T t2 = this.mView;
        if (t2 != 0) {
            t2.getClass();
        }
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void reportShowEvent() {
        T t2 = this.mView;
        if (t2 != 0 && this.isAdRequested) {
            ((C2220641Box) t2).getAdEventListener().getClass();
            AdViewModel adViewModel = this.mCallback.getAdViewModel();
            if (adViewModel != null) {
                AdEventServiceImpl.appAdShow(getAppContext(), adViewModel.getType(), adViewModel.unitId, Boolean.FALSE);
            }
        }
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void reportShowOverEvent() {
        T t2 = this.mView;
        if (t2 != 0 && this.isAdRequested) {
            ((C2220641Box) t2).getAdEventListener().getClass();
            AdViewModel adViewModel = this.mCallback.getAdViewModel();
            if (adViewModel != null) {
                AdEventServiceImpl.appAdShowOver(getAppContext(), adViewModel.getType(), adViewModel.unitId, Boolean.FALSE);
            }
        }
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public C2220641Box createAdView(Context context) {
        if (this.mView == 0) {
            C2220641Box c2220641Box = new C2220641Box(context);
            this.mView = c2220641Box;
            c2220641Box.setBannerCloseListener(new IBannerCloseListener() { // from class: com.tt.miniapphost.ad.banner.MicroAppFeedAdView.1
                @Override // com.ss.android.excitingvideo.sdk.IBannerCloseListener
                public void close() {
                    MicroAppFeedAdView.this.mCallback.onCloseAdContainer();
                }
            });
        }
        return (C2220641Box) this.mView;
    }

    public static List<FeedAdRequestModel> formatToFeedAdRequestList(List<AdViewModel.Feed> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AdViewModel.Feed> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                arrayList.add(new FeedAdRequestModel());
            }
        }
        return arrayList;
    }

    public MicroAppFeedAdView(AdViewManager.Callback callback, List<FeedAdRequestModel> list) {
        super(callback);
        this.mFeedAdList = list;
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void requestAd(final AdRequestCallback adRequestCallback, boolean z) {
        AdViewModel adViewModel = this.mCallback.getAdViewModel();
        if (adViewModel == null) {
            AdEventServiceImpl.appAdRequestFail(getAppContext(), null, null, 1003, "adViewModel is null", Boolean.FALSE);
            return;
        }
        C19BT c19bt = new C19BT();
        c19bt.LIZ.setGroupId(getAdContextService().getGroupId());
        c19bt.LIZ.isNeedHide(z);
        c19bt.LIZ.setFeedAdRequestModelList(this.mFeedAdList);
        c19bt.LIZ.setAdFrom("applet_feed");
        c19bt.LIZ.setMpParamsDataMap(getAdContextService().getMpParamsDataMap(adViewModel.unitId));
        c19bt.LIZ.setCreatorId(getAppContext().getAppInfo().getTtId());
        c19bt.LIZ.build();
        T t2 = this.mView;
        new BannerAdListener() { // from class: com.tt.miniapphost.ad.banner.MicroAppFeedAdView.2
            @Override // com.ss.android.excitingvideo.BannerAdListener
            public void success(int i, int i2) {
                MicroAppFeedAdView.this.isAdRequested = true;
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
        };
        t2.getClass();
    }
}
