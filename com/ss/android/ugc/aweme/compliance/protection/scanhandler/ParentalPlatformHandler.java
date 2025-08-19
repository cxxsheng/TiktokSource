package com.ss.android.ugc.aweme.compliance.protection.scanhandler;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "跳转到亲子平台", owner = "yuzhaoxin.fisher@bytedance.com", priority = 10000, uri = {".*/falcon/rn/guardian_child.*"})
/* loaded from: classes21.dex */
public final class ParentalPlatformHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "kid_platform";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        return ComplianceServiceProvider.parentalService().interceptQRCode(scanResult.getResult());
    }
}
