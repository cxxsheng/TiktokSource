package com.bytedance.ies.web.jsbridge2;

import X.AbstractC1520010pY4;
import X.C1516120pRn;
import X.C1519920pXv;
import X.C1519960pXz;
import X.C1520190pYM;
import X.InterfaceC1506280pBv;
import X.InterfaceC1520440pYl;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class JsBridge2IESSupport implements InterfaceC1506280pBv, InterfaceC1520440pYl {
    public final AbstractBridge LIZ;
    public final IESJsBridge LIZIZ;
    public final C1516120pRn LIZJ;
    public final Map<String, AbstractC1520010pY4> LIZLLL = new ConcurrentHashMap();
    public final Set<String> LJ;

    public IESJsBridge getLegacyJsBridge() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1520440pYl
    public final void LIZ(String str) {
        ((CopyOnWriteArraySet) this.LJ).add(str);
        ((ConcurrentHashMap) this.LIZLLL).remove(str);
    }

    @Override // X.InterfaceC1520440pYl
    public final void LIZIZ(String str) {
        ((CopyOnWriteArraySet) this.LJ).remove(str);
        C1516120pRn c1516120pRn = this.LIZJ;
        if (c1516120pRn != null) {
            this.LIZIZ.registerJavaMethod(str, c1516120pRn);
        }
    }

    @Override // X.InterfaceC1520440pYl
    public final void LIZJ(InterfaceC1520440pYl interfaceC1520440pYl) {
        if (interfaceC1520440pYl instanceof JsBridge2IESSupport) {
            JsBridge2IESSupport jsBridge2IESSupport = (JsBridge2IESSupport) interfaceC1520440pYl;
            ((ConcurrentHashMap) this.LIZLLL).putAll(jsBridge2IESSupport.LIZLLL);
            ((CopyOnWriteArraySet) this.LJ).addAll(jsBridge2IESSupport.LJ);
        }
    }

    public static JsBridge2IESSupport from(WebView webView, JsBridge2 jsBridge2) {
        return new JsBridge2IESSupport(webView, jsBridge2);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0pRn] */
    public JsBridge2IESSupport(WebView webView, JsBridge2 jsBridge2) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.LJ = copyOnWriteArraySet;
        AbstractBridge abstractBridge = jsBridge2.LIZ;
        this.LIZ = abstractBridge;
        IESJsBridge iESJsBridgeCreate = IESJsBridge.create(webView);
        iESJsBridgeCreate.disablePermissionCheck();
        this.LIZIZ = iESJsBridgeCreate;
        if (abstractBridge instanceof C1519920pXv) {
            final C1519920pXv c1519920pXv = (C1519920pXv) abstractBridge;
            this.LIZJ = new IJavaMethod(c1519920pXv, copyOnWriteArraySet) { // from class: X.0pRn
                public final Set<String> a;
                public final C1519920pXv b;

                {
                    this.a = copyOnWriteArraySet;
                    this.b = c1519920pXv;
                }

                @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
                public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                    if (this.a.contains(jsMsg.func)) {
                        jSONObject.put("code", GeckoXAdapter.INVALID_BUCKET_ID);
                        return;
                    }
                    jsMsg.needCallback = false;
                    Js2JavaCall.Builder builder = Js2JavaCall.builder();
                    builder.setMethodName(jsMsg.func);
                    builder.setType(jsMsg.type);
                    builder.setParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsMsg.params));
                    builder.setCallbackId(jsMsg.callback_id);
                    builder.setVersion(String.valueOf(jsMsg.version));
                    builder.setNamespace(jsMsg.LIZ);
                    builder.setIFrameUrl(jsMsg.iFrameUrl);
                    builder.LJII = jsMsg.LIZIZ;
                    this.b.LJIILJJIL(builder.build());
                }
            };
        } else {
            this.LIZJ = null;
        }
    }

    public JsBridge2IESSupport registerJavaMethod(String str, IJavaMethod iJavaMethod) {
        C1516120pRn c1516120pRn = this.LIZJ;
        if (c1516120pRn != null) {
            this.LIZIZ.registerJavaMethod(str, c1516120pRn);
        }
        C1519960pXz c1519960pXz = new C1519960pXz(iJavaMethod);
        C1520190pYM c1520190pYM = this.LIZ.LJII;
        c1520190pYM.getClass();
        c1519960pXz.setName(str);
        ((ConcurrentHashMap) c1520190pYM.LIZJ).put(str, c1519960pXz);
        ((ConcurrentHashMap) this.LIZLLL).put(str, c1519960pXz);
        return this;
    }

    @Override // X.InterfaceC1506280pBv
    public final void onUpdate(List<String> list, JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        this.LIZIZ.onUpdate(list, jsMsg, jSONObject);
    }

    public JsBridge2IESSupport registerJavaMethod(String str, IJavaMethod iJavaMethod, PermissionGroup permissionGroup) {
        C1516120pRn c1516120pRn = this.LIZJ;
        if (c1516120pRn != null) {
            this.LIZIZ.registerJavaMethod(str, c1516120pRn);
        }
        C1519960pXz c1519960pXz = new C1519960pXz(iJavaMethod);
        c1519960pXz.a = permissionGroup;
        C1520190pYM c1520190pYM = this.LIZ.LJII;
        c1520190pYM.getClass();
        c1519960pXz.setName(str);
        ((ConcurrentHashMap) c1520190pYM.LIZJ).put(str, c1519960pXz);
        ((ConcurrentHashMap) this.LIZLLL).put(str, c1519960pXz);
        return this;
    }
}
