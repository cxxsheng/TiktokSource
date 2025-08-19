package com.huawei.secure.android.common.webview;

import android.webkit.WebView;
import com.huawei.secure.android.common.util.b;
import com.huawei.secure.android.common.util.c;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
public class SafeGetUrl {
    public String a;
    public WebView b;

    public SafeGetUrl() {
    }

    public WebView getWebView() {
        return this.b;
    }

    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ CountDownLatch a;

        @Override // java.lang.Runnable
        public void run() {
            SafeGetUrl safeGetUrl = SafeGetUrl.this;
            safeGetUrl.setUrl(safeGetUrl.b.getUrl());
            this.a.countDown();
        }

        public a(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }
    }

    public String getUrlMethod() throws InterruptedException {
        if (this.b == null) {
            return "";
        }
        if (b.a()) {
            return this.b.getUrl();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        c.a(new a(countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
        }
        return this.a;
    }

    public void setUrl(String str) {
        this.a = str;
    }

    public void setWebView(WebView webView) {
        this.b = webView;
    }

    public SafeGetUrl(WebView webView) {
        this.b = webView;
    }
}
