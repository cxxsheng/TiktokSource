package com.ss.android.ugc.aweme.miniapp.ad;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback;
import com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService;

/* loaded from: classes35.dex */
public final class BdpPangleAdServiceImpl$initInCurrentProcess$1 implements PangolinAdSdkServiceInitCallback {
    public final /* synthetic */ BdpPangleAdService.PangleInitCallback LIZ;

    @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
    public final void onSuccess() {
        BdpLogger.i("BdpPangleAdServiceImpl", "initPangleSdk in current process success");
        this.LIZ.onSuccess();
    }

    public BdpPangleAdServiceImpl$initInCurrentProcess$1(BdpPangleAdService.PangleInitCallback pangleInitCallback) {
        this.LIZ = pangleInitCallback;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
    public final void onFail(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPangleSdk in current process failed, code: ");
        sb.append(i);
        sb.append(", msg: ");
        sb.append(str);
        BdpLogger.e("BdpPangleAdServiceImpl", StringBuilderCache.release(sb));
        BdpPangleAdService.PangleInitCallback pangleInitCallback = this.LIZ;
        if (str == null) {
            str = "unexpected error: no msg";
        }
        pangleInitCallback.onFailed(i, str);
    }
}
