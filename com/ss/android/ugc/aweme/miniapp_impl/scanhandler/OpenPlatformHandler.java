package com.ss.android.ugc.aweme.miniapp_impl.scanhandler;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "【开发者模式】开放平台开发者模式扫码授权", owner = "liaohaicong@bytedance.com", priority = 23000, uri = {".*://openplatform.sandbox.*", ".*://openplatform.bind_debug_device.*"})
/* loaded from: classes16.dex */
public final class OpenPlatformHandler extends AbstractScanResultHandler {
    public static final a Companion = new a();

    public static final class a {
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "OpenPlatform";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        String path;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null) {
            Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = AppContextManager.INSTANCE.getApplicationContext();
            }
            Uri uri = Uri.parse(result);
            String path2 = uri.getPath();
            if ((path2 != null && path2.equals("/sandbox/auth")) || ((path = uri.getPath()) != null && path.equals("/bind_debug_device/auth"))) {
                SmartRouter.buildRoute(currentActivity, result).open();
                return true;
            }
        }
        return false;
    }
}
