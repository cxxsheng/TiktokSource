package com.bytedance.timon.network.hook.webview;

import X.C0W9P;
import X.InterfaceC1248910iUo;
import X.InterfaceC1255900ig5;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.ITimonWebViewHookService;
import com.bytedance.timonbase.TimonIgnoreToken;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes14.dex */
public final class WebViewHookServiceImpl implements InterfaceC1248910iUo {
    public final Lazy entryService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(144));
    public final String ignoreFlag = "WLI";

    private final ITimonWebViewHookService getEntryService() {
        return (ITimonWebViewHookService) this.entryService$delegate.getValue();
    }

    @Override // X.InterfaceC1248930iUq
    public Object addInterceptor(Object obj, InterfaceC1255900ig5 interfaceC1255900ig5) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1248910iUo
    public Object addHookLoadUrl(Object obj, Object[] objArr, InterfaceC1255900ig5 interfaceC1255900ig5) {
        Object obj2;
        Object objCreateFailure;
        String name;
        if (!(obj instanceof WebView)) {
            obj = null;
        }
        WebView webView = (WebView) obj;
        if (webView != null) {
            if (objArr != null) {
                obj2 = objArr[0];
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            if (obj2 != null) {
                try {
                    name = webView.getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "webView.javaClass.name");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.we.WebViewHookServiceImpl", "addHookLoadUrl", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (StringsKt__StringsJVMKt.endsWith$default(name, "SSWebView", false, 2, null) || getEntryService().LIZ(webView)) {
                    return null;
                }
                ConcurrentHashMap<WebView, String> concurrentHashMap = C0W9P.LIZ;
                if (!concurrentHashMap.contains(webView)) {
                    webView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0W9O
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                            if ((view instanceof WebView) && view != null) {
                                C0W9P.LIZ.remove(view);
                            }
                        }
                    });
                }
                concurrentHashMap.put(webView, obj2);
                if (!Intrinsics.areEqual(webView.getWebViewClient().getClass(), WebViewClient.class)) {
                    String name2 = webView.getWebViewClient().getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name2, "webView.webViewClient.javaClass.name");
                    if (!StringsKt__StringsJVMKt.endsWith$default(name2, "WebViewClientWrapper", false, 2, null)) {
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                            TimonIgnoreToken.remove(String.valueOf(8400104));
                        }
                        return Boolean.FALSE;
                    }
                }
                TimonIgnoreToken.add(String.valueOf(8400104), this.ignoreFlag);
                WebViewClient webViewClient = webView.getWebViewClient();
                Intrinsics.checkExpressionValueIsNotNull(webViewClient, "webView.webViewClient");
                GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new TimonWebViewClientProxy(webViewClient));
                TimonIgnoreToken.remove(String.valueOf(8400104));
                return Boolean.TRUE;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1248910iUo
    public Object addSetWebViewClient(Object obj, Object[] objArr, InterfaceC1255900ig5 interfaceC1255900ig5) {
        Object obj2;
        Object objCreateFailure;
        String name;
        if (!(obj instanceof WebView)) {
            obj = null;
        }
        WebView webView = (WebView) obj;
        if (webView != null) {
            boolean z = false;
            if (objArr != null) {
                obj2 = objArr[0];
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof WebViewClient)) {
                obj2 = null;
            }
            WebViewClient webViewClient = (WebViewClient) obj2;
            if (webViewClient != null) {
                try {
                    name = webView.getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "webView.javaClass.name");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.we.WebViewHookServiceImpl", "addSetWebViewClient", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (StringsKt__StringsJVMKt.endsWith$default(name, "SSWebView", false, 2, null) || getEntryService().LIZ(webView)) {
                    return null;
                }
                Lazy lazy = TimonWebViewClientProxy.LIZIZ;
                if (!Intrinsics.areEqual(webViewClient.getClass(), TimonWebViewClientProxy.class)) {
                    String name2 = webViewClient.getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name2, "client.javaClass.getName()");
                    if (!StringsKt__StringsJVMKt.endsWith$default(name2, "WebViewClientWrapper", false, 2, null)) {
                        z = true;
                    }
                }
                if (z) {
                    TimonIgnoreToken.add(String.valueOf(8400105), this.ignoreFlag);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new TimonWebViewClientProxy(webViewClient));
                    TimonIgnoreToken.remove(String.valueOf(8400105));
                    return Boolean.TRUE;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    TimonIgnoreToken.remove(String.valueOf(8400105));
                }
                return Boolean.FALSE;
            }
        }
        return null;
    }
}
