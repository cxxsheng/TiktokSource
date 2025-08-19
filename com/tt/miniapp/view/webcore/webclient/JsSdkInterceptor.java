package com.tt.miniapp.view.webcore.webclient;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JsSdkInterceptor implements BaseWebInterceptor {
    public final String TAG;
    public final BaseBundleInfo baseBundleInfo;

    public JsSdkInterceptor(BaseBundleInfo baseBundleInfo) {
        Intrinsics.checkNotNullParameter(baseBundleInfo, "baseBundleInfo");
        this.baseBundleInfo = baseBundleInfo;
        this.TAG = "JsSdkInterceptor";
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019e  */
    @Override // com.tt.miniapp.view.webcore.webclient.BaseWebInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.tt.miniapp.view.webcore.webclient.InterceptorResult handleRequest(android.webkit.WebView r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.webcore.webclient.JsSdkInterceptor.handleRequest(android.webkit.WebView, java.lang.String):com.tt.miniapp.view.webcore.webclient.InterceptorResult");
    }
}
