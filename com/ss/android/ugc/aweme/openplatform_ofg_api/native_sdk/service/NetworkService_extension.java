package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service;

import X.C1349110l6Q;
import android.webkit.CookieManager;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NetworkService_extension {
    public static final NetworkService_extension INSTANCE = new NetworkService_extension();

    @JvmStatic
    public static final String getCookieUnsafe(CookieManager cookieManager, String str, Cert cert, OfgToken ofgToken) {
        Intrinsics.checkNotNullParameter(cookieManager, "<this>");
        Intrinsics.checkNotNullParameter(ofgToken, "ofgToken");
        IOpenForGoodNativeService.LIZ.getClass();
        C1349110l6Q.LIZ().LIZ(ofgToken, "native.network.getCookie");
        return CookiesManagerEntry.Companion.getCookieUnsafe(cookieManager, str, cert);
    }
}
