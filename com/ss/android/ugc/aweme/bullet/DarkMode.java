package com.ss.android.ugc.aweme.bullet;

import Y.ACallableS407S0100000_20;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import bolts.Task;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DarkMode {
    public final String LIZ;
    public final WeakReference<WebView> LIZIZ;

    @JavascriptInterface
    public final void didInject() {
        Task.call(new ACallableS407S0100000_20(this, 3), Task.UI_THREAD_EXECUTOR);
    }

    public DarkMode(SSWebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.LIZ = str;
        this.LIZIZ = new WeakReference<>(webView);
    }
}
