package com.ss.android.ugc.aweme.qrcode.handler;

import X.C2077007y9;
import X.C942790aX4;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ScanHandler(desc = "移动端视频主观评测", owner = "husiri@bytedance.com", priority = 16000, uri = {".*app_subjective_evaluation.*"})
/* loaded from: classes16.dex */
public final class OpenSubjectiveEvaluationHandler extends AbstractScanResultHandler {
    public static final C942790aX4 Companion = new Object() { // from class: X.0aX4
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "subjective_evaluation";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result == null || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) result, "app_subjective_evaluation", 0, false, 6, (Object) null)) < 0) {
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            C2077007y9.LIZ(0L, AFLambdaS320S0000000_22.get$arr$(974));
            return true;
        }
        String paramValue = getParamValue(result, "resultUrl");
        if (paramValue == null) {
            paramValue = result.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(paramValue, "substring(...)");
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "aweme://subjectiveevaluation/videoquality");
        smartRouteBuildRoute.withParam("taskUrl", result);
        smartRouteBuildRoute.withParam("resultUrl", paramValue);
        smartRouteBuildRoute.open();
        return true;
    }

    private final String getParamValue(String str, String str2) {
        try {
            return Uri.parse(str).getQueryParameter(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ha.ope98", "gparva", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
