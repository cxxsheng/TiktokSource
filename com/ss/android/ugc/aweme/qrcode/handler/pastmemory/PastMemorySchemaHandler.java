package com.ss.android.ugc.aweme.qrcode.handler.pastmemory;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@ScanHandler(desc = "工具线memories", owner = "qiubo.chel@bytedance.com", priority = 23100, uri = {"aweme://video/flashback.*"})
/* loaded from: classes16.dex */
public final class PastMemorySchemaHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "memories_player";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public void afterHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        EventBus.getDefault().post(new HandleSuccessEvent(3, 0, null, 6, null));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        if (AccountProxyService.userService().isLogin() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), scanResult.getResult()).open();
            return true;
        }
        return false;
    }
}
