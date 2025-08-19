package com.bytedance.sdk.xbridge.cn.platform.web;

import O.O;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.entity.JSBError;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeCall;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeProtocol;
import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthUrlSourceType;
import com.bytedance.sdk.xbridge.cn.protocol.auth.ISafeAuthWebView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class WebBridgeProtocol {
    public final Lazy LIZ;
    public WebView LIZIZ;
    public WebBDXBridge LIZJ;
    public final TransmitHandler LIZLLL;
    public volatile boolean LJ;
    public final String LJFF;
    public String LJI;
    public AuthUrlSourceType LJII;

    public abstract WebBridgeCall LIZ(String str);

    public abstract String LIZIZ(WebBridgeCall webBridgeCall, JSONObject jSONObject);

    public void LJIIJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public abstract void LJIIJJI(WebView webView);

    public abstract void LJIIL(String str, JSONObject jSONObject);

    public boolean LJIILIIL(String str) {
        return false;
    }

    public final WebBDXBridge LJ() {
        WebBDXBridge webBDXBridge = this.LIZJ;
        if (webBDXBridge != null) {
            return webBDXBridge;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bdxBridge");
        return null;
    }

    public final WebView LJI() {
        WebView webView = this.LIZIZ;
        if (webView != null) {
            return webView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webView");
        return null;
    }

    public final String LJFF() {
        ViewParent viewParentLJI = LJI();
        if (viewParentLJI instanceof ISafeAuthWebView) {
            ISafeAuthWebView iSafeAuthWebView = (ISafeAuthWebView) viewParentLJI;
            if (iSafeAuthWebView.isEnableSafeAuth()) {
                if (!this.LJ && this.LIZIZ != null) {
                    String xSafeUrl = iSafeAuthWebView.getXSafeUrl();
                    this.LJII = iSafeAuthWebView.getAuthUrlSourceType();
                    if (!TextUtils.isEmpty(xSafeUrl)) {
                        return xSafeUrl;
                    }
                    WebView webViewLJI = LJI();
                    if (webViewLJI == null) {
                        return null;
                    }
                    return webViewLJI.getUrl();
                }
                XBridge.LIZ("webview已销毁或未初始化，无法获取");
                return "unknown:destroyed or not initialize";
            }
        }
        return null;
    }

    public final String LJII() {
        String strLJFF;
        try {
            if (!TextUtils.isEmpty(this.LJI)) {
                XBridge.LIZ("GetWebViewUrlSync: from V1 protocol, " + this.LJI + ' ');
                strLJFF = this.LJI;
            } else {
                strLJFF = LJFF();
            }
            if (strLJFF == null) {
                if (!this.LJ && this.LIZIZ != null) {
                    WebView webViewLJI = LJI();
                    if (webViewLJI != null) {
                        return webViewLJI.getUrl();
                    }
                    return null;
                }
                return "unknown:destroyed or not initialize";
            }
            return strLJFF;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pla.web.web20", "gwevursy", "java/lang/Throwable", ProfileManager.VERSION);
            XBridge.LIZ("get url failed: " + th.getMessage());
            return "unknown: exception: " + th.getMessage();
        }
    }

    public static String LJIILJJIL(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        if (Intrinsics.areEqual("host", namespace)) {
            return "";
        }
        return namespace;
    }

    public WebBridgeProtocol(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(210));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WebBridgeProtocol_<init>_mainHandler");
        this.LIZLLL = transmitHandler;
        this.LJFF = namespace;
        this.LJII = AuthUrlSourceType.DisableSafeAuthInXBridge3;
    }

    public final void LJIIIIZZ(final String str) {
        if (this.LJ) {
            XBridge.LIZ("webview已销毁，handleJSMessage未执行");
        } else if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LJIIIZ(str);
        } else {
            this.LIZLLL.post(new Runnable() { // from class: X.0pWW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIZ(str);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(String str) {
        String str2;
        if (str == null) {
            str2 = "{}";
        } else {
            str2 = str;
        }
        final WebBridgeCall webBridgeCallLIZ = LIZ(str2);
        BridgeResultCallback<JSONObject> bridgeResultCallback = new BridgeResultCallback<JSONObject>(this) { // from class: X.0pWE
            public final /* synthetic */ WebBridgeProtocol LIZLLL;

            @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
            public final JSONObject convertDataToJSONObject() {
                return super.convertDataToJSONObject();
            }

            @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
            public final void dispatchPlatformInvoke(JSONObject jSONObject) throws InterruptedException {
                long jElapsedRealtime;
                JSONObject data = jSONObject;
                Intrinsics.checkNotNullParameter(data, "data");
                String strOptString = null;
                this.LIZLLL.LIZJ(null, this.LIZLLL.LIZIZ(this.LIZJ, data));
                WebBridgeProtocol webBridgeProtocol = this.LIZLLL;
                WebBridgeCall webBridgeCall = this.LIZJ;
                webBridgeProtocol.getClass();
                if (webBridgeCall.getCode() == 1) {
                    IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
                    WebView webViewLJI = webBridgeProtocol.LJI();
                    C1519810pXk c1519810pXk = new C1519810pXk();
                    c1519810pXk.LIZ = webBridgeCall.getMethodName();
                    c1519810pXk.LIZIZ = 0;
                    c1519810pXk.LJ = System.currentTimeMillis() - webBridgeCall.getNativeCallStartTime();
                    c1519810pXk.LJFF = SystemClock.elapsedRealtime() - (System.currentTimeMillis() - webBridgeCall.getNativeCallStartTime());
                    if (webBridgeCall.LJIIIIZZ != webBridgeCall.getNativeCallStartTime()) {
                        jElapsedRealtime = SystemClock.elapsedRealtime() - (System.currentTimeMillis() - webBridgeCall.LJIIIIZZ);
                    } else {
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    c1519810pXk.LJI = jElapsedRealtime;
                    if (Intrinsics.areEqual(c1519810pXk.LIZ, "x.request")) {
                        JSONObject jSONObject2 = webBridgeCall.LJJIJL;
                        if (jSONObject2 != null) {
                            strOptString = jSONObject2.optString("url");
                        }
                        c1519810pXk.LJII = strOptString;
                    }
                    c1519810pXk.LIZLLL = webBridgeCall.LJJJI;
                    webViewMonitorHelper.handleJSBInfo(webViewLJI, c1519810pXk);
                    SLAnnieXMonitor sLAnnieXMonitorLIZ = C1547190qFu.LIZ.LIZ(webBridgeProtocol.LJ().LIZJ());
                    C1518850pWC c1518850pWC = new C1518850pWC();
                    C1518860pWD c1518860pWD = new C1518860pWD();
                    String methodName = webBridgeCall.getMethodName();
                    Intrinsics.checkNotNullParameter(methodName, "<set-?>");
                    c1518860pWD.LIZ = methodName;
                    c1518860pWD.LIZIZ = Integer.parseInt(webBridgeCall.LJJJI);
                    c1518850pWC.LIZ = c1518860pWD;
                    C1518880pWF c1518880pWF = new C1518880pWF();
                    c1518880pWF.LIZ = System.currentTimeMillis() - webBridgeCall.getNativeCallStartTime();
                    c1518850pWC.LIZIZ = c1518880pWF;
                    sLAnnieXMonitorLIZ.LJIILL(c1518850pWC);
                    return;
                }
                if (IConditionCallKt.enableAnnieXIgnoreJSB2Failure() && webBridgeCall.LJJIJ) {
                    C1518950pWM.LIZ(webBridgeProtocol.LJI(), webBridgeCall.getMethodName(), webBridgeCall.LJJIJLIJ, webBridgeCall.getMessage());
                    return;
                }
                IWebViewMonitorHelper webViewMonitorHelper2 = WebViewMonitorHelper.getInstance();
                WebView webViewLJI2 = webBridgeProtocol.LJI();
                JSBError jSBError = new JSBError();
                jSBError.bridgeName = webBridgeCall.getMethodName();
                jSBError.errorCode = webBridgeCall.getCode();
                String message = webBridgeCall.getMessage();
                try {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().putOpt("message", message).putOpt("code", Integer.valueOf(webBridgeCall.getCode())));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject()\n           …              .toString()");
                    message = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pla.web.web20", "com9erme", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                jSBError.errorMessage = message;
                webViewMonitorHelper2.handleJSBError(webViewLJI2, jSBError);
                SLAnnieXMonitor sLAnnieXMonitorLIZ2 = C1547190qFu.LIZ.LIZ(webBridgeProtocol.LJ().LIZJ());
                C1518840pWB c1518840pWB = new C1518840pWB();
                c1518840pWB.LIZIZ = System.currentTimeMillis();
                String methodName2 = webBridgeCall.getMethodName();
                Intrinsics.checkNotNullParameter(methodName2, "<set-?>");
                c1518840pWB.LIZJ = methodName2;
                c1518840pWB.LIZLLL = webBridgeCall.getCode();
                String message2 = webBridgeCall.getMessage();
                Intrinsics.checkNotNullParameter(message2, "<set-?>");
                c1518840pWB.LIZ = message2;
                try {
                    if (IConditionCallKt.enableSLMonitorJSBErrorParams()) {
                        c1518840pWB.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(webBridgeCall.LJJIJL);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sd.xb.cn.pla.web.web20", "reportToMonitor", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                sLAnnieXMonitorLIZ2.LJIILJJIL(c1518840pWB);
                SLAnnieXMonitor sLAnnieXMonitorLIZ3 = C1547190qFu.LIZ.LIZ(webBridgeProtocol.LJ().LIZJ());
                C1518850pWC c1518850pWC2 = new C1518850pWC();
                C1518860pWD c1518860pWD2 = new C1518860pWD();
                String methodName3 = webBridgeCall.getMethodName();
                Intrinsics.checkNotNullParameter(methodName3, "<set-?>");
                c1518860pWD2.LIZ = methodName3;
                c1518860pWD2.LIZIZ = Integer.parseInt(webBridgeCall.LJJJI);
                c1518850pWC2.LIZ = c1518860pWD2;
                C1518880pWF c1518880pWF2 = new C1518880pWF();
                c1518880pWF2.LIZ = -1L;
                c1518850pWC2.LIZIZ = c1518880pWF2;
                sLAnnieXMonitorLIZ3.LJIILL(c1518850pWC2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LIZJ);
                this.LIZLLL = this;
            }
        };
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "{}")) {
            if (Intrinsics.areEqual(LJ().LJIJJ, Boolean.TRUE)) {
                LJ().handleCallV2(webBridgeCallLIZ, bridgeResultCallback);
                return;
            } else {
                LJ().handleCall(webBridgeCallLIZ, bridgeResultCallback);
                return;
            }
        }
        bridgeResultCallback.invoke(((BaseBridgeHandler) this.LIZ.getValue()).LIZ(webBridgeCallLIZ, 0, "invoke msg is empty"));
    }

    public final void LIZJ(final ValueCallback valueCallback, final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZLLL(valueCallback, url);
        } else {
            this.LIZLLL.post(new Runnable() { // from class: X.0pWU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(valueCallback, url);
                }
            });
        }
    }

    public final void LIZLLL(ValueCallback valueCallback, String str) {
        if (this.LJ) {
            XBridge.LIZ(O.C("webview已销毁，evaluateJavaScriptInternal未执行，url: ", str));
            return;
        }
        if (this.LIZIZ == null) {
            XBridge.LIZ("webview对象未初始化，evaluateJavaScriptInternal未执行");
            return;
        }
        try {
            LJI().evaluateJavascript(str, valueCallback);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pla.web.web20", "evajascr2int1", "java/lang/Throwable", ProfileManager.VERSION);
            XBridge.LIZ(O.C("webview.evaluateJavascript失败：", th.getMessage()));
        }
    }
}
