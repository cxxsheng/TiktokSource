package com.ss.android.ugc.aweme.promotion.campaign.router;

import O.O;
import X.AnonymousClass1190;
import X.C1105550ela;
import X.C2250671CwI;
import X.C2250681CwJ;
import X.C2264311DdC;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS222S1100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes44.dex */
public final class SnackBarRoute implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "SnackBarRoute";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    public final Activity getMActivity() {
        return ActivityStack.getTopActivity();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        if (routeIntent == null) {
            return false;
        }
        Uri uri = routeIntent.getUri();
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual(host, "snackbar");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) throws NumberFormatException {
        Uri uri;
        long j;
        if (routeIntent == null || (uri = Uri.parse(routeIntent.getUrl())) == null) {
            return false;
        }
        String queryParameter = uri.getQueryParameter(MiPushMessage.KEY_TITLE);
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("btn_title");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("schema");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        String queryParameter4 = uri.getQueryParameter("buriedInfo");
        if (queryParameter4 != null) {
            str = queryParameter4;
        }
        try {
            String queryParameter5 = uri.getQueryParameter("duration");
            if (queryParameter5 == null) {
                queryParameter5 = "5000";
            }
            j = Long.parseLong(queryParameter5);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro17.cam.ro.sna4", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
            j = 5000;
        }
        C1105550ela.LIZ(StringsKt__IndentKt.trimIndent(O.C("\n            SnackBarRoute.onInterceptRoute:\n            title=", queryParameter, "\n            btnTitle=", queryParameter2, "\n            schema=", queryParameter3, "\n            buriedInfo=", str, "\n            duration=", Long.valueOf(j), "\n        ")));
        AnonymousClass1190 anonymousClass1190LJIILLIIL = C2264311DdC.LIZIZ.LJIILLIIL();
        C2250671CwI c2250671CwI = new C2250671CwI();
        c2250671CwI.LIZ = queryParameter;
        c2250671CwI.LIZIZ = queryParameter2;
        c2250671CwI.LIZJ = new ALambdaS222S1100000_48(this, queryParameter3, 7);
        c2250671CwI.LIZLLL = j;
        c2250671CwI.LJ = str;
        anonymousClass1190LJIILLIIL.LIZ(new C2250681CwJ(c2250671CwI));
        return true;
    }
}
