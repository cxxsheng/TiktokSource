package com.ss.android.ugc.aweme.commerce.sdk.scanhandler;

import com.bytedance.android.ec.host.api.core.api.IECLynxCardService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ScanHandler(desc = "ECLynxCard调试页面", owner = "zhangyuanhang.1@bytedance.com", priority = LivePhotoEditExperiments.DEFAULT, uri = {"sslocal://.*"})
/* loaded from: classes16.dex */
public final class ECLynxCardScanHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "test";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null && StringsKt__StringsJVMKt.startsWith$default(result, "sslocal://ec_lynx_card", false, 2, null)) {
            IECLynxCardService iECLynxCardService = (IECLynxCardService) ECSdk.INSTANCE.getService(IECLynxCardService.class);
            if (iECLynxCardService != null) {
                iECLynxCardService.openLynxCardPage(AppContextManager.INSTANCE.getApplicationContext(), String.valueOf(scanResult.getResult()), scanResult.LJIIJJI);
            }
            return true;
        }
        return false;
    }
}
