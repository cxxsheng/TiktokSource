package com.tt.miniapphost.ad.support;

import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.ad.manager.DrawAdManager;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.ad.manager.VideoPatchAdManager;
import com.tt.miniapp.ad.model.AdViewModel;

/* loaded from: classes40.dex */
public class MockAdContext implements MiniAppAdManager.Callback, AdViewManager.Callback, VideoPatchAdManager.Callback, DrawAdManager.Callback {
    @Override // com.tt.miniapp.ad.manager.AdViewManager.Callback
    public AdViewModel getAdViewModel() {
        return null;
    }

    @Override // com.tt.miniapp.ad.context.AdContext
    public BdpAppContext getAppContext() {
        return null;
    }

    @Override // com.tt.miniapp.ad.manager.MiniAppAdManager.Callback
    public ViewGroup getVideoAdContainer() {
        return null;
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager.Callback
    public void onCloseAdContainer() {
    }

    @Override // com.tt.miniapp.ad.manager.MiniAppAdManager.Callback
    public void onCloseVideoAd() {
    }

    @Override // com.tt.miniapp.ad.manager.DrawAdManager.Callback
    public void onDrawAdStateChange(String str, int i, String str2, String str3) {
    }

    @Override // com.tt.miniapp.ad.manager.MiniAppAdManager.Callback
    public void onShowVideoAd() {
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager.Callback
    public void onUpdateAdContainer(int i, int i2) {
    }
}
