package com.ss.android.ugc.aweme.playable.feed.scanhandler;

import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "【直出互动】素材自测", owner = "wangchuanping@bytedance.com", priority = 18500, uri = {".*/playable/feed-preview/.*"})
/* loaded from: classes26.dex */
public final class AdPlayablePreviewJumpHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "ad_playable";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ == null) {
            return false;
        }
        String result = scanResult.getResult();
        if (result == null) {
            result = "";
        }
        if (!iAdContainerServiceLIZIZ.LIZIZ(result)) {
            return false;
        }
        return true;
    }
}
