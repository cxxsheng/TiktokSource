package com.tt.miniapphost.ad.ctrl.banner;

import android.content.Context;
import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.ad.callback.AdRequestCallback;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapphost.ad.ModuleManager;

/* loaded from: classes43.dex */
public class AdViewCtrl extends IAdViewService {
    public volatile IAdViewService mImpl;

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public boolean canRefreshAd() {
        if (this.mImpl == null) {
            return false;
        }
        return this.mImpl.canRefreshAd();
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void onEnterScreen() {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.onEnterScreen();
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void onLeaveScreen() {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.onLeaveScreen();
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void onPauseAdView() {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.onPauseAdView();
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public View onCreateAdView(Context context) {
        if (this.mImpl == null) {
            return null;
        }
        return this.mImpl.onCreateAdView(context);
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void requestAd(AdRequestCallback adRequestCallback) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.requestAd(adRequestCallback);
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void setAdViewVisible(boolean z) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.setAdViewVisible(z);
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void updateAdViewVisible(boolean z) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.updateAdViewVisible(z);
    }

    public AdViewCtrl(AdViewManager.Callback callback) {
        super(callback);
        this.mImpl = ModuleManager.newAdViewService(callback);
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null == mImpl?");
        sb.append(this.mImpl == null);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MP.ad.Ctrl.AppView", objArr);
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager
    public void onCreatePangleAdView(Context context, AdViewManager.CreateAdViewCallback createAdViewCallback) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.onCreatePangleAdView(context, createAdViewCallback);
    }
}
