package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C0I8K;
import X.C1510430pIc;
import X.C1GCR;
import X.C2332391GBm;
import X.InterfaceC2332971GDs;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pia.core.utils.GsonUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class PiaPropsPlugin extends AbstractC2332661GCn {
    public final JsonObject LIZJ;

    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "pia_props";
    }

    @Override // X.AbstractC2332661GCn
    public final void LIZIZ() {
        this.LIZJ.add("getPageConfig", new JsonPrimitive(GsonProtectorUtils.toJson(GsonUtils.LIZIZ(), this.LIZIZ.LIZLLL)));
        this.LIZJ.add("getManifest", new JsonPrimitive("{}"));
    }

    @Override // X.AbstractC2332661GCn
    public final void LJFF() {
        View viewLJI = this.LIZIZ.LJI();
        if (!(viewLJI instanceof WebView)) {
            return;
        }
        StringBuilder sb = new StringBuilder("(function(n){var r={},o=JSON.parse(n);for(var i in o)r[i]=function(n){return function(){return o[n]}}(i);window.pia_props=r})");
        C0I8K.LIZ(this.LIZJ.toString(), sb);
        WebView webView = (WebView) viewLJI;
        String script = sb.toString();
        Intrinsics.checkNotNullParameter(script, "script");
        if (webView != null) {
            webView.evaluateJavascript(script, new C1510430pIc(null));
        }
    }

    public PiaPropsPlugin(C2332391GBm c2332391GBm) {
        super(c2332391GBm);
        this.LIZJ = new JsonObject();
    }

    @Override // X.AbstractC2332661GCn
    public final void LJ(View view) {
        if (!(view instanceof WebView)) {
            return;
        }
        WebView webView = (WebView) view;
        InterfaceC2332971GDs interfaceC2332971GDs = this.LIZIZ.LJJIJ;
        if (interfaceC2332971GDs == null || (interfaceC2332971GDs.get("ctx-pia-props-jsi") instanceof C1GCR)) {
            return;
        }
        interfaceC2332971GDs.LIZ(new C1GCR(interfaceC2332971GDs, webView), "ctx-pia-props-jsi");
    }
}
