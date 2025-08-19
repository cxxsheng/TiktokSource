package com.ss.android.ugc.aweme.lancet.network;

import X.C826310WMw;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;

/* loaded from: classes14.dex */
public class SetCookieCallbackLancet {
    public static void setCookie(String str, String str2, final ValueCallback<Boolean> valueCallback) {
        CookieManager.getInstance().setCookie(str, str2, new ValueCallback<Boolean>() { // from class: com.ss.android.ugc.aweme.lancet.network.SetCookieCallbackLancet.1
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(Boolean bool) {
                ValueCallback valueCallback2 = valueCallback;
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(bool);
                }
                String cookie = CookieManager.getInstance().getCookie(C826310WMw.LIZ);
                if (cookie != null && !cookie.equals(C826310WMw.LIZ())) {
                    C826310WMw.LIZIZ(cookie);
                }
            }
        });
    }
}
