package com.ss.android.ugc.aweme.scanhandler;

import X.C022H;
import X.C1281480jLL;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ScanHandler(desc = "扫码新增授权跳转第三方应用", owner = "zhengqinggang@bytedance.com", priority = 22000, uri = {"aweme://openplatform.*"})
/* loaded from: classes21.dex */
public final class OpenDYJumpThirdHandler extends AbstractScanResultHandler {
    public static final C1281480jLL Companion = new Object() { // from class: X.0jLL
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "authorize_jump_third_app";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result == null || !StringsKt__StringsJVMKt.startsWith$default(result, "aweme://openplatform", false, 2, null)) {
            return false;
        }
        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (C022H.LIZIZ(result, "client_key") == null) {
            ALog.i("auth_OpenDYJumpThirdHandler", "schema client_key is null");
            return false;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, result);
        smartRouteBuildRoute.withParam("auth_qrcode_type", true);
        smartRouteBuildRoute.withParam("client_key", C022H.LIZIZ(result, "client_key"));
        smartRouteBuildRoute.withParam("android_identity", C022H.LIZIZ(result, "android_identity"));
        smartRouteBuildRoute.withParam("token", C022H.LIZIZ(result, "token"));
        smartRouteBuildRoute.open();
        return true;
    }
}
