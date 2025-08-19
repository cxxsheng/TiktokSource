package com.ss.android.ugc.aweme.qrcode.handler;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.qrcode.ab.ScanMVDetailPageConfig;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "处理DeepLink 挑战模版详情页", owner = "chenqian.io@bytedance.com", priority = 20000, uri = {"sslocal://mv/detail.*"})
/* loaded from: classes16.dex */
public final class MvDetailPageHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "mv_detail_page";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) throws NumberFormatException {
        int i;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        if (!((Boolean) ScanMVDetailPageConfig.LIZ.getValue()).booleanValue()) {
            return false;
        }
        try {
            Uri uri = Uri.parse(scanResult.getResult());
            String queryParameter = uri.getQueryParameter("mv_id");
            String str = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("enter_from");
            if (queryParameter2 != null) {
                str = queryParameter2;
            }
            String queryParameter3 = uri.getQueryParameter("mv_type");
            if (queryParameter3 != null) {
                i = Integer.parseInt(queryParameter3);
            } else {
                i = -1;
            }
            if (queryParameter.length() <= 0 || str.length() <= 0 || i == -1) {
                return false;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "//movie/detail");
            smartRouteBuildRoute.withParam("mv_id", queryParameter);
            smartRouteBuildRoute.withParam("enter_from", str);
            smartRouteBuildRoute.withParam("type", i);
            smartRouteBuildRoute.withParam("enter_from_scan", ProfileManager.VERSION);
            smartRouteBuildRoute.open();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ha.mvd2", "doh", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
