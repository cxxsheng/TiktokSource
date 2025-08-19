package com.tt.miniapphost.ad.ctrl.video;

import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;

/* loaded from: classes43.dex */
public interface IVideoService {
    void createVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback);

    boolean isShowingVideoAd();

    boolean onBackPressed();

    void operateVideoAd(MiniAppAdModel miniAppAdModel, AdCallback adCallback);
}
