package com.bytedance.livesdk.impl.scanhandler;

import X.C019Y;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "VS 节目中心", owner = "jiashuai.dy@bytedance.com", priority = 14000, uri = {".*://.*/webcast/reflow/vs_video_center/.*"})
/* loaded from: classes16.dex */
public final class VSShowCenterParseHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "live";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String strLIZIZ = C019Y.LIZ().LIZIZ();
        if (TextUtils.isEmpty(strLIZIZ)) {
            return false;
        }
        SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), strLIZIZ).open();
        return true;
    }
}
