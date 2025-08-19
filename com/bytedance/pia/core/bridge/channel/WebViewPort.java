package com.bytedance.pia.core.bridge.channel;

import X.C1GCU;
import X.C1GD4;
import X.InterfaceC1508420pFN;
import X.InterfaceC2332831GDe;
import Y.ARunnableS386S0100000_50;
import Y.ARunnableS47S1200000_50;
import android.webkit.JavascriptInterface;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.bytedance.pia.core.bridge.channel.WebViewPort;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.google.gson.JsonObject;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes47.dex */
public final class WebViewPort implements InterfaceC2332831GDe {
    public final C1GCU<JsonObject> LIZ = new C1GCU<>();
    public final C1GCU<String> LIZIZ;
    public WebMessagePort LIZJ;
    public final WeakReference<WebView> LIZLLL;

    @Override // X.InterfaceC2332831GDe
    public final void close() {
        C1GCU<JsonObject> c1gcu = this.LIZ;
        c1gcu.LIZLLL = true;
        c1gcu.LIZIZ();
        c1gcu.LIZ.set(null);
        C1GCU<String> c1gcu2 = this.LIZIZ;
        c1gcu2.LIZLLL = true;
        c1gcu2.LIZIZ();
        c1gcu2.LIZ.set(null);
        ThreadUtil.LIZJ(new ARunnableS386S0100000_50(this, 10));
    }

    @Override // X.InterfaceC2332831GDe
    public final void LIZIZ(JsonObject jsonObject) {
        this.LIZ.LIZ(jsonObject);
    }

    @Override // X.InterfaceC2332831GDe
    public final void LIZ(final C1GD4 c1gd4) {
        this.LIZIZ.LIZJ(new InterfaceC1508420pFN() { // from class: X.1GD6
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                WebViewPort webViewPort = this.LIZ;
                InterfaceC1508420pFN interfaceC1508420pFN = c1gd4;
                webViewPort.getClass();
                ThreadUtil.LIZJ(new ARunnableS47S1200000_50(webViewPort, (String) obj, interfaceC1508420pFN, 3));
            }
        });
    }

    public static class JSInterface {
        public static final WeakHashMap<WebView, JSInterface> LIZJ = new WeakHashMap<>();
        public final AtomicReference<C1GCU<String>> LIZ = new AtomicReference<>(null);
        public C1GCU<String> LIZIZ = null;

        @JavascriptInterface
        public void postMessage(String str) {
            if ("__port_init__".equals(str) || "__port_init_next__".equals(str)) {
                AtomicReference<C1GCU<String>> atomicReference = this.LIZ;
                C1GCU<String> c1gcu = new C1GCU<>();
                while (true) {
                    if (atomicReference.compareAndSet(null, c1gcu)) {
                        this.LIZIZ = this.LIZ.get();
                        break;
                    } else if (atomicReference.get() != null) {
                        this.LIZIZ = this.LIZ.getAndSet(null);
                        break;
                    }
                }
            }
            C1GCU<String> c1gcu2 = this.LIZIZ;
            if (c1gcu2 != null) {
                c1gcu2.LIZ(str);
            }
        }
    }

    public WebViewPort(WebView webView, C1GCU<String> c1gcu) {
        this.LIZIZ = c1gcu;
        this.LIZLLL = new WeakReference<>(webView);
    }
}
