package com.bytedance.ies.argus.aspect;

import X.C1523860peH;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ArgusWebDefaultDelegateKt {
    public static void LIZ(ArgusWebDelegate argusWebDelegate, final String url) {
        Intrinsics.checkNotNullParameter(argusWebDelegate, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!Intrinsics.areEqual(argusWebDelegate.LIZIZ.LJIIIZ, url)) {
            C1523860peH c1523860peH = argusWebDelegate.LIZIZ;
            c1523860peH.LJIIIZ = url;
            final WebView webViewLJIIIZ = c1523860peH.LJIIIZ();
            if (webViewLJIIIZ != null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ArgusWebDefaultDelegateKt_reloadMiddlePageInMain");
                final Map map = null;
                transmitHandler.post(new Runnable() { // from class: X.0Vvl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        webViewLJIIIZ.stopLoading();
                        if (map == null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webViewLJIIIZ, url);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webViewLJIIIZ, url, map);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.jvm.functions.Function0<java.lang.String> LIZIZ(com.bytedance.ies.argus.api.ArgusWebDelegate r11, com.bytedance.ies.argus.bean.AspectContext<X.C1523870peI, X.C1524050pea> r12) {
        /*
            java.lang.String r0 = "<this>"
            r9 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "context"
            r7 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.ies.argus.plugin.SecLinkPluginHandler r4 = r9.LJI()
            r3 = 6
            r2 = 0
            if (r4 != 0) goto L1e
            X.0peY r1 = r7.LIZIZ()
            com.bytedance.ies.argus.bean.ArgusWebLoadVerifyReason r0 = com.bytedance.ies.argus.bean.ArgusWebLoadVerifyReason.SEC_LINK_HANDLER_IS_NULL
            X.C1524030peY.LJ(r1, r0, r2, r3)
        L1d:
            return r2
        L1e:
            PARAMS extends com.bytedance.ies.argus.api.params.BaseAspectParams<REWRITE_PAYLOAD> r1 = r7.LIZIZ
            X.0peI r1 = (X.C1523870peI) r1
            kotlin.Lazy r0 = r1.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0pe0 r0 = (X.AbstractC1523690pe0) r0
            X.0pea r0 = (X.C1524050pea) r0
            if (r0 == 0) goto L34
            java.lang.String r6 = r0.LJI()
            if (r6 != 0) goto L3a
        L34:
            java.lang.String r6 = r1.LIZLLL
            if (r6 != 0) goto L3a
            java.lang.String r6 = r4.LIZJ
        L3a:
            r10 = 0
            if (r6 == 0) goto Lb6
            kotlin.Lazy r0 = r1.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0pe0 r0 = (X.AbstractC1523690pe0) r0
            if (r0 == 0) goto Lae
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.LIZ
            java.lang.String r0 = "sec_link_mode"
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto Lae
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto Lae
            int r0 = r1.intValue()
            X.0peo r1 = new X.0peo
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r0)
        L66:
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r1, r6)
        L6b:
            java.lang.Object r8 = r5.getFirst()
            X.0peo r8 = (X.C1524190peo) r8
            java.lang.Object r11 = r5.getSecond()
            java.lang.String r11 = (java.lang.String) r11
            boolean r0 = r8.LIZ
            if (r0 == 0) goto Lc7
            boolean r0 = r7.LJ
            if (r0 != 0) goto L95
            X.0pf7 r1 = r7.LIZ
            java.lang.String r0 = "aspect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.bytedance.ies.argus.bean.ArgusWebViewAspect r0 = com.bytedance.ies.argus.bean.ArgusWebViewAspect.LOAD_URL
            if (r1 != r0) goto La1
            X.0pem r0 = r4.LIZ()
            boolean r0 = r0.LIZLLL()
        L92:
            if (r0 == 0) goto L95
            r10 = 1
        L95:
            kotlin.jvm.internal.ALambdaS8S1310000_31 r6 = new kotlin.jvm.internal.ALambdaS8S1310000_31
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            if (r10 == 0) goto Le1
            r6.invoke()
            return r2
        La1:
            com.bytedance.ies.argus.bean.ArgusWebViewAspect r0 = com.bytedance.ies.argus.bean.ArgusWebViewAspect.WEB_REDIRECT
            if (r1 != r0) goto L95
            X.0pem r0 = r4.LIZ()
            boolean r0 = r0.LJFF()
            goto L92
        Lae:
            X.0peo r1 = new X.0peo
            java.lang.Integer r0 = r4.LIZLLL
            r1.<init>(r0)
            goto L66
        Lb6:
            kotlin.Pair r5 = new kotlin.Pair
            X.0peo r1 = new X.0peo
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r1.<init>(r0)
            java.lang.String r0 = ""
            r5.<init>(r1, r0)
            goto L6b
        Lc7:
            PARAMS extends com.bytedance.ies.argus.api.params.BaseAspectParams<REWRITE_PAYLOAD> r0 = r7.LIZIZ
            X.0peI r0 = (X.C1523870peI) r0
            java.lang.String r1 = r0.LJIIIIZZ()
            java.lang.String r0 = "white_inner"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L1d
            X.0peY r1 = r7.LIZIZ()
            com.bytedance.ies.argus.bean.ArgusWebLoadVerifyReason r0 = com.bytedance.ies.argus.bean.ArgusWebLoadVerifyReason.SEC_LINK_VERIFY_MODE_NOT_ENABLE
            X.C1524030peY.LJ(r1, r0, r2, r3)
            return r2
        Le1:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.argus.aspect.ArgusWebDefaultDelegateKt.LIZIZ(com.bytedance.ies.argus.api.ArgusWebDelegate, com.bytedance.ies.argus.bean.AspectContext):kotlin.jvm.functions.Function0");
    }
}
