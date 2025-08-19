package com.tt.miniapp.view.webcore.webclient;

import android.webkit.WebResourceResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InterceptorResult {
    public String errMsg;
    public final WebResourceResponse result;

    public InterceptorResult(WebResourceResponse result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }
}
