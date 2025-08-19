package com.ss.android.ugc.aweme.miniapp_impl.scanhandler;

import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "schema短链跳转小程序处理器", owner = "liaohaicong", priority = 17000, uri = {".*://miniapp.*"})
/* loaded from: classes21.dex */
public final class MiniAppShortSchemaHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "mini_app";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null) {
            return MiniAppServiceProxy.inst().getService().handleMiniAppShortSchema(result);
        }
        return false;
    }
}
