package com.ss.android.ugc.aweme.commerce.sdk.scanhandler;

import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "商品来源", owner = "liushaocong@bytedance.com", priority = 2147483646, regexFlag = 32, uri = {".*"})
/* loaded from: classes26.dex */
public final class ShoppingScanSourceHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "e-commerce";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        IECAnchorV3Service anchorV3Service;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (anchorV3Service = iEShoppingService.getAnchorV3Service()) != null) {
            return anchorV3Service.checkQrcodePromotionSource(AppMonitor.INSTANCE.getCurrentActivity(), scanResult.getResult());
        }
        return false;
    }
}
