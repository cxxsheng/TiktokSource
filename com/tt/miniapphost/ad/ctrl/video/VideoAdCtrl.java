package com.tt.miniapphost.ad.ctrl.video;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapphost.ad.ModuleManager;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerImpl;

/* loaded from: classes43.dex */
public class VideoAdCtrl implements IVideoService {
    public volatile IVideoService mImpl;

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public boolean isShowingVideoAd() {
        if (this.mImpl == null) {
            return false;
        }
        return this.mImpl.isShowingVideoAd();
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public boolean onBackPressed() {
        if (this.mImpl == null) {
            return false;
        }
        return this.mImpl.onBackPressed();
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public void createVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (this.mImpl == null) {
            adCallback.onNotSupported();
        } else {
            this.mImpl.createVideoAd(miniAppAdModel, adCallback);
        }
    }

    @Override // com.tt.miniapphost.ad.ctrl.video.IVideoService
    public void operateVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback) {
        if (this.mImpl == null) {
            adCallback.onNotSupported("null == mImpl");
        } else {
            this.mImpl.operateVideoAd(miniAppAdModel, adCallback);
        }
    }

    public VideoAdCtrl(MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        this.mImpl = ModuleManager.newVideoService(miniAppAdManagerImpl, callback);
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null == mImpl?");
        sb.append(this.mImpl == null);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MP.ad.Ctrl.Video", objArr);
    }
}
