package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service;

import X.C1349110l6Q;
import android.content.Context;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class RouterService_extension {
    public static final RouterService_extension INSTANCE = new RouterService_extension();

    @JvmStatic
    public static final void open(SmartRoute smartRoute, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(smartRoute, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.router.route");
        smartRoute.open();
    }

    @JvmStatic
    public static final void open(SmartRoute smartRoute, int i, OnActivityResultCallback onActivityResultCallback, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(smartRoute, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.router.route");
        smartRoute.open(i, onActivityResultCallback);
    }

    @JvmStatic
    public static final boolean startAdsAppActivity(IAdsUriJumperService iAdsUriJumperService, Context context, String str, String str2, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(iAdsUriJumperService, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.router.route");
        return iAdsUriJumperService.startAdsAppActivity(context, str, str2);
    }
}
