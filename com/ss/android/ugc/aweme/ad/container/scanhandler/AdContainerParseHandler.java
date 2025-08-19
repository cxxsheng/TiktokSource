package com.ss.android.ugc.aweme.ad.container.scanhandler;

import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "广告落地页", owner = "cuiweicong@bytedance.com", priority = 18000, uri = {"aweme://webview.*?isAds.*", "snssdk1128://webview.*?isAds.*", "https://tv.snssdk.com.*?isAds.*"})
/* loaded from: classes26.dex */
public final class AdContainerParseHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public void afterHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "Ad";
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
