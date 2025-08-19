package com.tt.miniapphost.ad.ctrl.patch;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.ad.manager.VideoPatchAdManager;
import com.tt.miniapp.ad.manager.VideoPatchAdView;
import com.tt.miniapphost.ad.ModuleManager;

/* loaded from: classes43.dex */
public class VideoPatchAdCtrl extends IVideoPatchService {
    public volatile IVideoPatchService mImpl;

    @Override // com.tt.miniapp.ad.manager.VideoPatchAdManager
    public VideoPatchAdView createVideoPatchAdView(VideoPatchAdView.Callback callback) {
        if (this.mImpl == null) {
            return null;
        }
        return this.mImpl.createVideoPatchAdView(callback);
    }

    public VideoPatchAdCtrl(VideoPatchAdManager.Callback callback) {
        super(callback);
        this.mImpl = ModuleManager.newVideoPatchService(callback);
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null == mImpl?");
        sb.append(this.mImpl == null);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MP.ad.Ctrl.VideoPatch", objArr);
    }

    @Override // com.tt.miniapp.ad.manager.VideoPatchAdManager
    public void preloadPostRollAd(String str, VideoPatchAdManager.RequestCallback requestCallback) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.preloadPostRollAd(str, requestCallback);
    }

    @Override // com.tt.miniapp.ad.manager.VideoPatchAdManager
    public void preloadPreRollAd(String str, VideoPatchAdManager.RequestCallback requestCallback) {
        if (this.mImpl == null) {
            return;
        }
        this.mImpl.preloadPreRollAd(str, requestCallback);
    }
}
