package com.ss.android.ugc.aweme.scanhandler;

import X.C022H;
import X.C1HK9;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.openplatform.api.model.VerifyObject;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ScanHandler(desc = "扫码授权", owner = "zhanglei.ss@bytedance.com", priority = 21000, uri = {"aweme://authorizedy.*"})
/* loaded from: classes48.dex */
public final class OpenDYAuthorizeHandler extends AbstractScanResultHandler {
    public static final C1HK9 Companion = new Object() { // from class: X.1HK9
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "authorize";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null && StringsKt__StringsJVMKt.startsWith$default(result, "aweme://authorizedy", false, 2, null)) {
            Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = AppContextManager.INSTANCE.getApplicationContext();
            }
            if (C022H.LIZIZ(result, "client_key") != null && C022H.LIZIZ(result, "scopes") != null) {
                AuthorizationRequest authorizationRequest = new AuthorizationRequest();
                authorizationRequest.clientKey = C022H.LIZIZ(result, "client_key");
                authorizationRequest.scope = C022H.LIZIZ(result, "scopes");
                authorizationRequest.optionalScope0 = C022H.LIZIZ(result, "optional_scope_uncheck");
                authorizationRequest.optionalScope1 = C022H.LIZIZ(result, "optional_scope_check");
                VerifyObject verifyObject = new VerifyObject();
                verifyObject.setVerifyTic(C022H.LIZIZ(result, "ticket"));
                verifyObject.setVerifyScope(C022H.LIZIZ(result, "certification_scope"));
                verifyObject.setVerifyOpenId(C022H.LIZIZ(result, "openid"));
                authorizationRequest.LIZIZ = verifyObject;
                Bundle bundle = new Bundle();
                authorizationRequest.toBundle(bundle);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, result);
                smartRouteBuildRoute.withParam("token", C022H.LIZIZ(result, "token"));
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
                return true;
            }
        }
        return false;
    }
}
