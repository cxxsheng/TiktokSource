package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C1GBK;
import X.C1GCT;
import X.C1GCU;
import X.C2332391GBm;
import Y.ARunnableS181S0200000_50;
import Y.ARunnableS386S0100000_50;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.pia.core.bridge.channel.WebViewPort;
import com.bytedance.pia.core.utils.ThreadUtil;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes47.dex */
public class BridgePlugin extends AbstractC2332661GCn {
    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "pia_bridge";
    }

    @Override // X.AbstractC2332661GCn
    public final void LJFF() {
        WebView webView;
        WebViewPort.JSInterface jSInterface;
        C1GCU<String> andSet;
        View viewLJI = this.LIZIZ.LJI();
        if ((viewLJI instanceof WebView) && (webView = (WebView) viewLJI) != null && (jSInterface = WebViewPort.JSInterface.LIZJ.get(webView)) != null) {
            AtomicReference<C1GCU<String>> atomicReference = jSInterface.LIZ;
            C1GCU<String> c1gcu = new C1GCU<>();
            while (true) {
                if (atomicReference.compareAndSet(null, c1gcu)) {
                    andSet = jSInterface.LIZ.get();
                    break;
                } else if (atomicReference.get() != null) {
                    andSet = jSInterface.LIZ.getAndSet(null);
                    break;
                }
            }
            if (andSet != null) {
                WebViewPort webViewPort = new WebViewPort(webView, andSet);
                C1GCT c1gct = this.LIZIZ.LJJI;
                c1gct.getClass();
                ThreadUtil.LIZJ(new ARunnableS181S0200000_50(c1gct, webViewPort, 7));
                ThreadUtil.LIZIZ(new ARunnableS181S0200000_50(webViewPort, this.LIZIZ.LJI, 9));
                C1GBK.LJFF("[Bridge] start render bridge success.");
                return;
            }
        }
        C1GBK.LIZIZ("[Bridge] start render bridge failed!");
    }

    public BridgePlugin(C2332391GBm c2332391GBm) {
        super(c2332391GBm);
    }

    @Override // X.AbstractC2332661GCn
    public final void LJ(View view) {
        if (view instanceof WebView) {
            ThreadUtil.LIZIZ(new ARunnableS386S0100000_50((WebView) view, 11));
        }
    }
}
