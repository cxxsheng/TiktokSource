package com.ss.android.ugc.aweme.qrcode.handler;

import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "处理精准测试跳转协议", owner = "tanzijing@bytedance.com", priority = 25000, uri = {"precise.*"})
/* loaded from: classes16.dex */
public final class StarkPrecisePageHandler extends AbstractScanResultHandler {
    public String url;

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "others";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        return true;
    }
}
