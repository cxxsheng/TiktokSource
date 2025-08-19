package com.ss.android.ugc.aweme.compliance.protection.scanhandler;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "通过扫一扫进入未成年人模式开启页面", owner = "yuzhaoxin.fisher@bytedance.com", priority = 27000, uri = {".*://.*teen_protection?type=teen_mode.*"})
/* loaded from: classes21.dex */
public final class TeenagerManagerHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "teen_mode";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        return ComplianceServiceProvider.parentalService().isTeenageModeQRCode(scanResult.getResult());
    }
}
