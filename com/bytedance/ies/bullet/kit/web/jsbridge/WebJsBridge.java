package com.bytedance.ies.bullet.kit.web.jsbridge;

import X.C1517160pTT;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.JsBridge2IESSupport;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "XBridge3.0 is ready, XBridge2.0's Web Bridge Module is not recommended to continue to use", replaceWith = @ReplaceWith(expression = "WebBDXBridge", imports = {}))
/* loaded from: classes26.dex */
public final class WebJsBridge implements IWebJsBridge {
    public static final /* synthetic */ int LJIJI = 0;
    public final WebView LIZ;
    public WebViewClient LIZIZ;
    public WebChromeClient LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public final List<String> LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public IBridgePermissionConfigurator.PermissionCheckingListener LJIIJ;
    public IMethodInvocationListener LJIIJJI;
    public IESJsBridge LJIIL;
    public JsBridge2IESSupport LJIILIIL;
    public JsBridge2 LJIILJJIL;
    public Environment LJIILL;
    public Function2<? super String, ? super C1517160pTT, Unit> LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Map<String, C1517160pTT> LJIJ;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge
    public final WebView getWebView() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge
    public final boolean checkJsEventEnable(ValueCallback<Boolean> valueCallback) {
        IESJsBridge iESJsBridge = this.LJIIL;
        if (iESJsBridge != null) {
            Intrinsics.checkNotNull(iESJsBridge);
            return iESJsBridge.checkJsEventEnable(valueCallback);
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge
    public final boolean invokeJavaMethod(String str) {
        IESJsBridge iESJsBridge = this.LJIIL;
        if (iESJsBridge == null || !iESJsBridge.invokeJavaMethod(str)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge
    public final boolean isSafeHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        JsBridge2 jsBridge2 = this.LJIILJJIL;
        if (jsBridge2 != null) {
            Intrinsics.checkNotNull(jsBridge2);
            Intrinsics.checkNotNull(str);
            return jsBridge2.isSafeHost(str, null);
        }
        IESJsBridge iESJsBridge = this.LJIIL;
        if (iESJsBridge == null) {
            return false;
        }
        Intrinsics.checkNotNull(iESJsBridge);
        return iESJsBridge.isSafeHost(str);
    }

    public WebJsBridge(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.LIZ = webView;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        this.LJII = AnnieX.LJII();
        this.LJIIIIZZ = "ToutiaoJSBridge";
        this.LJIIIZ = "bytedance";
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(154));
        this.LJIJ = new LinkedHashMap();
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge
    public final void sendJsEvent(String str, JSONObject jSONObject) {
        IESJsBridge iESJsBridge = this.LJIIL;
        if (iESJsBridge != null) {
            iESJsBridge.sendJsEvent(str, jSONObject);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge
    public final void invokeJsMethod(String method, String... params) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        IESJsBridge iESJsBridge = this.LJIIL;
        if (iESJsBridge != null) {
            iESJsBridge.invokeJsMethod(method, (String[]) Arrays.copyOf(params, params.length));
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge
    public final void invokeJsCallback(IGenericBridgeMethod method, String str, JSONObject jSONObject) throws JSONException {
        C1517160pTT c1517160pTT;
        Intrinsics.checkNotNullParameter(method, "method");
        if (str != null) {
            c1517160pTT = (C1517160pTT) ((LinkedHashMap) this.LJIJ).get(str);
            if (c1517160pTT == null) {
                c1517160pTT = new C1517160pTT();
                this.LJIJ.put(str, c1517160pTT);
            }
            C1517160pTT.LIZIZ(c1517160pTT);
        } else {
            c1517160pTT = null;
        }
        IESJsBridge iESJsBridge = this.LJIIL;
        if (iESJsBridge != null) {
            iESJsBridge.invokeJsCallback(str, jSONObject);
        }
        if (c1517160pTT != null) {
            C1517160pTT.LIZJ(c1517160pTT);
            c1517160pTT.LJI = System.currentTimeMillis();
            if (c1517160pTT.LIZ()) {
                if (str != null) {
                    this.LJIJ.remove(str);
                }
                Function2<? super String, ? super C1517160pTT, Unit> function2 = this.LJIILLIIL;
                if (function2 != null) {
                    function2.invoke(method.getName(), c1517160pTT);
                }
            }
        }
    }
}
