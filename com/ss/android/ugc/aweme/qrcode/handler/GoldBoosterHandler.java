package com.ss.android.ugc.aweme.qrcode.handler;

import X.C022H;
import X.C1281490jLM;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "金币活动", owner = "pengweitao@bytedance.com", priority = 3000, uri = {".*schema_type=32.*"})
/* loaded from: classes21.dex */
public final class GoldBoosterHandler extends AbstractScanResultHandler {
    public static final C1281490jLM Companion = new Object() { // from class: X.0jLM
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "lucky_lite";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        IGoldBoosterService iGoldBoosterServiceLIZ;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null && (iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ()) != null && iGoldBoosterServiceLIZ.isLuckyCatEnable() && iGoldBoosterServiceLIZ.checkAndTryInit() && iGoldBoosterServiceLIZ.isPolarisUrl(result) && TextUtils.equals("32", C022H.LIZIZ(result, "schema_type"))) {
            return iGoldBoosterServiceLIZ.startPolaris(result);
        }
        return false;
    }
}
