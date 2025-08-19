package com.ss.android.ugc.aweme.scanhandler;

import X.C022H;
import X.C1HK8;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ScanHandler(desc = "扫码授权", owner = "zhanglei.ss@bytedance.com", priority = 20000, uri = {"aweme://authorize.*"})
/* loaded from: classes48.dex */
public final class OpenAuthorizeParseHandler extends AbstractScanResultHandler {
    public static final C1HK8 Companion = new Object() { // from class: X.1HK8
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "authorize";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null && StringsKt__StringsJVMKt.startsWith$default(result, "aweme://authorize", false, 2, null)) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Bundle bundle = new Bundle();
            if (C022H.LIZIZ(result, "client_key") != null && C022H.LIZIZ(result, "token") != null) {
                if (C022H.LIZIZ(result, "authType") != null) {
                    String strLIZIZ = C022H.LIZIZ(result, "authType");
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getQueryParameter(...)");
                    bundle.putInt("authType", Integer.parseInt(strLIZIZ));
                }
                AuthorizationRequest authorizationRequest = new AuthorizationRequest();
                authorizationRequest.clientKey = C022H.LIZIZ(result, "client_key");
                authorizationRequest.scope = C022H.LIZIZ(result, "scope");
                authorizationRequest.extras = bundle;
                Bundle bundle2 = new Bundle();
                authorizationRequest.toBundle(bundle2);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(applicationContext, result);
                smartRouteBuildRoute.withParam("key_qrcode_token", C022H.LIZIZ(result, "token"));
                smartRouteBuildRoute.withParam(bundle2);
                smartRouteBuildRoute.open();
                return true;
            }
        }
        return false;
    }
}
