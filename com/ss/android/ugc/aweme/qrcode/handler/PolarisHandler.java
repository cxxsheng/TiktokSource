package com.ss.android.ugc.aweme.qrcode.handler;

import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "激励活动polaris触发的扫一扫", owner = "pengweitao@bytedance.com", priority = ReportExperiment.REPORT_RANDOM_MAX, uri = {".*://luckydog/union.*", ".*://polaris.*"})
/* loaded from: classes21.dex */
public final class PolarisHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "lucky_lite";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            return iLuckyDogServiceProviderLJIILJJIL.LJIIIZ(scanResult);
        }
        return false;
    }
}
