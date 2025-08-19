package com.ss.android.ugc.aweme.cjpay;

import X.C19856112fk;
import android.app.Activity;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.CodeScanData;
import com.bytedance.ttcjpaysdk.code.skm.api.bean.CodeVerifyData;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "C项目扫码处理器：Native支付、收款码等", owner = "zhangdongxu@bytedance.com", priority = 300, uri = {"https://qr.douyinpay.com/.*", "https://tp-pay.snssdk.com/.*", "https://api.doupay.com/.*"})
/* loaded from: classes35.dex */
public final class CJScanResultHandler extends AbstractScanResultHandler {
    public static final C19856112fk Companion = new Object() { // from class: X.12fk
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "cj_skm";
    }

    private final CodeVerifyData assembleCodeVerifyData(ScanResult scanResult) {
        String result = scanResult.getResult();
        if (result == null) {
            result = "";
        }
        return new CodeVerifyData(result, new CodeScanData(scanResult.LIZJ.getSourceType(), scanResult.LIZIZ, scanResult.LJII));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scanResult=");
        sb.append(scanResult);
        aLogServiceLIZJ.i("CJCodePayScanResultHandler", StringBuilderCache.release(sb));
        String result = scanResult.getResult();
        if (result == null || result.length() == 0) {
            return false;
        }
        CodeVerifyData codeVerifyDataAssembleCodeVerifyData = assembleCodeVerifyData(scanResult);
        ICJApiService iCJApiServiceLJIIJ = CJApiServiceImpl.LJIIJ();
        if (iCJApiServiceLJIIJ == null) {
            return false;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        return iCJApiServiceLJIIJ.LIZIZ(topActivity, codeVerifyDataAssembleCodeVerifyData);
    }
}
