package com.ss.android.ugc.aweme.account.scanhandler;

import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "抖音实名认证或者活体检测流程", owner = "yangcihang.ych@bytedance.com", priority = 28000, uri = {"aweme://aweme/cert/verify.*"})
/* loaded from: classes35.dex */
public final class CertHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "user_verify";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null && CertServiceImpl.LJII().LIZ(result)) {
            return true;
        }
        return false;
    }
}
