package com.ss.android.ugc.aweme.miniapp.ad;

import android.content.Context;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.RouterParams;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend;
import com.tt.miniapphost.ad.ipc.AdIpcActivity;
import com.tt.miniapphost.ad.support.AdDownloadListener;

/* loaded from: classes40.dex */
public final class RewardedAdMiniAppProcessDepend implements IMiniAppProcessDepend {
    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend
    public final Object getLiveService() {
        return RewardedAdLiveServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend
    public final Object getDownloadListener() {
        return new AdDownloadListener();
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend
    public final void enableMobClickCombinerIpc(boolean z) {
        MiniAppService.inst().getMobClickCombinerIpcService().enable(z);
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend
    public final boolean router(Context context, Object obj) {
        if (obj instanceof RouterParams) {
            RouterParams routerParams = (RouterParams) obj;
            BaseAd baseAd = routerParams.getBaseAd();
            routerParams.setBaseAd(null);
            AdIpcActivity.openWebUrl(context, "flag_custom_router", routerParams.toJson(), null, null, baseAd);
            return true;
        }
        return false;
    }
}
