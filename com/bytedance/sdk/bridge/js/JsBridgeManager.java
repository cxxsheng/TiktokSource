package com.bytedance.sdk.bridge.js;

import O.O;
import X.C0JY1;
import X.C0WAL;
import X.C1516070pRi;
import X.C1517660pUH;
import X.C1517670pUI;
import X.C1517690pUK;
import X.C1517700pUL;
import X.C1517730pUO;
import X.C1517740pUP;
import X.InterfaceC1517760pUR;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.AbsBridgeLifeCycleModule;
import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.IBridgeAuthenticator;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.SubscriberInfo;
import com.bytedance.sdk.bridge.api.BridgeService;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.monitor.BridgeMonitor;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class JsBridgeManager {
    public static final JsBridgeManager INSTANCE = new JsBridgeManager();
    public static final BridgeService bridgeService = (BridgeService) ServiceManager.getService(BridgeService.class);
    public static InterfaceC1517760pUR flutterInterceptorListener;
    public static IBridgeAuthenticator<String> jsBridgeAuthenticator;
    public static C0JY1 jsBridgeMessageHandler;

    public final InterfaceC1517760pUR getFlutterInterceptorListener() {
        return null;
    }

    public final C0JY1 getJsBridgeMessageHandler() {
        return null;
    }

    public final void setFlutterInterceptorListener(InterfaceC1517760pUR interfaceC1517760pUR) {
    }

    public final void setJsBridgeMessageHandler(C0JY1 c0jy1) {
    }

    public final IBridgeAuthenticator<String> getJsBridgeAuthenticator() {
        return jsBridgeAuthenticator;
    }

    public final void setJsBridgeAuthenticator(IBridgeAuthenticator<String> iBridgeAuthenticator) {
        jsBridgeAuthenticator = iBridgeAuthenticator;
    }

    public final void delegateJavaScriptInterface(WebView webView) {
        delegateJavaScriptInterface(webView, (Lifecycle) null);
    }

    public final void registerJsGlobalBridge(Object obj) {
        C1517690pUK.LJIIIIZZ(obj, null);
    }

    public final void delegateJavaScriptInterface(IWebView iWebView) {
        delegateJavaScriptInterface(iWebView, (Lifecycle) null);
    }

    public final void unregisterJsBridgeWithWebView(IWebView iWebView) {
        C1517690pUK.LJIIIZ(iWebView);
        C1517690pUK.LJII();
    }

    public final boolean canHandleUrl(String str) {
        String str2 = C1517670pUI.LIZ;
        if (!StringsKt__StringsJVMKt.startsWith$default(str, C1517670pUI.LIZ, false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, C1517670pUI.LIZIZ, false, 2, null)) {
            return false;
        }
        return true;
    }

    @Deprecated(message = "Naming is not standardized, please refer to repalceWith.", replaceWith = @ReplaceWith(expression = "unregisterJsBridgeWithWebView(webView: IWebView)", imports = {}))
    public final void unregisterJsBridgeWithWebView(Object obj, IWebView iWebView) throws JSONException {
        C1517690pUK.LJIIJ(obj, iWebView);
    }

    public final boolean delegateMessage(IWebView iWebView, String str) {
        return delegateMessage(iWebView, str, (Lifecycle) null);
    }

    public final boolean delegateRequest(C1516070pRi c1516070pRi, JsBridgeContext jsBridgeContext) {
        return delegateRequest(c1516070pRi, jsBridgeContext, null);
    }

    public final void delegateWebView(WebView webView, WebViewClient webViewClient) {
        delegateWebView(webView, webViewClient, null);
    }

    public final void unregisterJsBridgeWithWebView(Object obj, WebView webView) {
        C1517690pUK.LJIIJ(obj, webView);
    }

    public final boolean delegateMessage(WebView webView, String str) {
        return delegateMessage(webView, str, (Lifecycle) null);
    }

    public final void registerJsBridgeWithWebView(Object obj, WebView webView) {
        C1517690pUK.LIZJ(webView, true);
        C1517690pUK.LJFF(webView, obj, true);
        C1517670pUI.LJ.size();
    }

    public final void registerJsBridgeWithWebView(Object obj, IWebView iWebView) {
        C1517690pUK.LIZJ(iWebView, true);
        C1517690pUK.LJFF(iWebView, obj, true);
        C1517670pUI.LJ.size();
    }

    public final void registerJsEvent(String str, String str2) {
        ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = C1517690pUK.LIZ;
        C1517690pUK.LIZJ.put(str, new BridgeMethodInfo(null, str, str2, "ASYNC", null));
    }

    public final void delegateJavaScriptInterface(WebView webView, Lifecycle lifecycle) {
        try {
            String str = C1517670pUI.LIZ;
            C0WAL c0walLIZ = C1517670pUI.LIZ(webView);
            C1517700pUL.LIZLLL();
            c0walLIZ.addJavascriptInterface(new C1517660pUH(c0walLIZ, lifecycle), "JS2NativeBridge");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.JsBridgeManager", "delegateJavaScriptInterface", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String stackTraceString = Log.getStackTraceString(e);
            BridgeService bridgeService2 = bridgeService;
            if (bridgeService2 != null) {
                bridgeService2.reportErrorInfo("JsBridgeManager", O.C("delegateJavaScriptInterface = ", stackTraceString));
            }
        }
    }

    public final void registerJsBridgeWithLifeCycle(final Object obj, final Lifecycle lifecycle) {
        ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = C1517690pUK.LIZ;
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" registerJsBridgeWithLifeCycle ");
        sb.append(obj.getClass().getSimpleName());
        logger.d("JsBridgeRegistry", StringBuilderCache.release(sb));
        lifecycle.addObserver(new ByteXGenericLifecycleObserver(obj, lifecycle) { // from class: X.0pUM
            public final Object a;
            public final Lifecycle b;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
                onAny();
                if (event == Lifecycle.Event.ON_START) {
                    onStart();
                    return;
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                    return;
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestory$js_bridge_release();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
            public final void onAny() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onAny();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onStart();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onStop();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onPause();
                }
                ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap2 = C1517690pUK.LIZ;
                Object obj3 = this.a;
                Lifecycle lifecycle2 = this.b;
                Logger logger2 = Logger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" disableJsBridgeMethods ");
                sb2.append(obj3.getClass().getSimpleName());
                logger2.d("JsBridgeRegistry", StringBuilderCache.release(sb2));
                SubscriberInfo subscriberInfoLIZIZ = C1512260pLZ.LIZIZ(obj3.getClass());
                if (subscriberInfoLIZIZ != null) {
                    for (BridgeMethodInfo methodInfo : subscriberInfoLIZIZ.getMethodInfos()) {
                        Intrinsics.checkExpressionValueIsNotNull(methodInfo, "methodInfo");
                        String bridgeMethodName = methodInfo.getBridgeMethodName();
                        ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> concurrentHashMap3 = C1517700pUL.LIZ;
                        C1517730pUO c1517730pUOLIZIZ = C1517700pUL.LIZIZ(C1517690pUK.LIZ.get(bridgeMethodName), lifecycle2);
                        if (c1517730pUOLIZIZ != null) {
                            c1517730pUOLIZIZ.LIZJ = false;
                        }
                        Logger logger3 = Logger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" disable  ");
                        sb3.append(bridgeMethodName);
                        sb3.append('\n');
                        logger3.d("JsBridgeRegistry", StringBuilderCache.release(sb3));
                    }
                }
                if (obj3 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj3).onUnActive();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onResume();
                }
                ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap2 = C1517690pUK.LIZ;
                Object obj3 = this.a;
                Lifecycle lifecycle2 = this.b;
                Logger logger2 = Logger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" enableJsBridgeMethods ");
                sb2.append(obj3.getClass().getSimpleName());
                logger2.d("JsBridgeRegistry", StringBuilderCache.release(sb2));
                SubscriberInfo subscriberInfoLIZIZ = C1512260pLZ.LIZIZ(obj3.getClass());
                if (subscriberInfoLIZIZ != null) {
                    for (BridgeMethodInfo methodInfo : subscriberInfoLIZIZ.getMethodInfos()) {
                        Intrinsics.checkExpressionValueIsNotNull(methodInfo, "methodInfo");
                        String bridgeMethodName = methodInfo.getBridgeMethodName();
                        ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> concurrentHashMap3 = C1517700pUL.LIZ;
                        C1517730pUO c1517730pUOLIZIZ = C1517700pUL.LIZIZ(C1517690pUK.LIZ.get(bridgeMethodName), lifecycle2);
                        if (c1517730pUOLIZIZ != null) {
                            c1517730pUOLIZIZ.LIZJ = true;
                        }
                        Logger logger3 = Logger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" enable  ");
                        sb3.append(bridgeMethodName);
                        sb3.append('\n');
                        logger3.d("JsBridgeRegistry", StringBuilderCache.release(sb3));
                    }
                }
                if (obj3 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj3).onActive();
                }
                C1517670pUI.LJ.size();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestory$js_bridge_release() throws JSONException {
                Object obj2 = this.a;
                if (obj2 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj2).onDestroy();
                }
                ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap2 = C1517690pUK.LIZ;
                Object obj3 = this.a;
                Lifecycle lifecycle2 = this.b;
                Logger logger2 = Logger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" unregister ");
                sb2.append(obj3.getClass().getSimpleName());
                logger2.d("JsBridgeRegistry", StringBuilderCache.release(sb2));
                SubscriberInfo subscriberInfoLIZIZ = C1512260pLZ.LIZIZ(obj3.getClass());
                if (subscriberInfoLIZIZ != null) {
                    try {
                        for (BridgeMethodInfo methodInfo : subscriberInfoLIZIZ.getMethodInfos()) {
                            Intrinsics.checkExpressionValueIsNotNull(methodInfo, "methodInfo");
                            String bridgeMethodName = methodInfo.getBridgeMethodName();
                            List<C1517730pUO> list = C1517690pUK.LIZ.get(bridgeMethodName);
                            if (list != null) {
                                CopyOnWriteArrayList<String> copyOnWriteArrayList = C1517690pUK.LJFF;
                                if (copyOnWriteArrayList.contains(bridgeMethodName)) {
                                    copyOnWriteArrayList.remove(bridgeMethodName);
                                }
                            }
                            C1517730pUO c1517730pUOLIZIZ = C1517700pUL.LIZIZ(list, lifecycle2);
                            if (list != null && c1517730pUOLIZIZ != null) {
                                list.remove(c1517730pUOLIZIZ);
                                Logger logger3 = Logger.INSTANCE;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("unregister  ");
                                sb3.append(lifecycle2);
                                sb3.append(" -- ");
                                sb3.append(bridgeMethodName);
                                logger3.d("JsBridgeRegistry", StringBuilderCache.release(sb3));
                            }
                        }
                    } catch (ClassCastException e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.br.js.JsBridgeRegistry", "unr1", "java/lang/ClassCastException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("error_msg", Log.getStackTraceString(e));
                        jSONObject.put("error_code", 1);
                        jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                        BridgeMonitor.INSTANCE.monitorEvent(1, BgAudioManagerClient.API_CALLBACK_EXCEPTION, new JSONObject(), jSONObject, null);
                    }
                }
                CopyOnWriteArrayList<C1517740pUP> copyOnWriteArrayList2 = C1517690pUK.LIZLLL;
                synchronized (copyOnWriteArrayList2) {
                    Iterator<C1517740pUP> it = copyOnWriteArrayList2.iterator();
                    Intrinsics.checkExpressionValueIsNotNull(it, "commonJsBridgeModuleContainer.iterator()");
                    while (it.hasNext()) {
                        C1517740pUP next = it.next();
                        if (Intrinsics.areEqual(obj3, next.LIZ)) {
                            C1517690pUK.LIZLLL.remove(next);
                        }
                    }
                }
                C1517690pUK.LJII();
                if (obj3 instanceof AbsBridgeLifeCycleModule) {
                    ((AbsBridgeLifeCycleModule) obj3).onUnRegistered();
                }
            }

            {
                this.a = obj;
                this.b = lifecycle;
            }
        });
        C1517690pUK.LJIIIIZZ(obj, lifecycle);
        if (obj instanceof AbsBridgeLifeCycleModule) {
            ((AbsBridgeLifeCycleModule) obj).onRegistered();
        }
    }

    public final void delegateJavaScriptInterface(IWebView iWebView, Lifecycle lifecycle) {
        try {
            String str = C1517670pUI.LIZ;
            C1517700pUL.LIZLLL();
            iWebView.addJavascriptInterface(new C1517660pUH(iWebView, lifecycle), "JS2NativeBridge");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.JsBridgeManager", "delegateJavaScriptInterface", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String stackTraceString = Log.getStackTraceString(e);
            BridgeService bridgeService2 = bridgeService;
            if (bridgeService2 != null) {
                bridgeService2.reportErrorInfo("JsBridgeManager", O.C("delegateJavaScriptInterface = ", stackTraceString));
            }
        }
    }

    public final void unregisterSingleBridgeModuleWithWebView(Object obj, WebView webView) {
        Iterator<Map.Entry<WeakReference<Object>, CopyOnWriteArrayList<C1517740pUP>>> it = C1517690pUK.LJ.entrySet().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Map.Entry<WeakReference<Object>, CopyOnWriteArrayList<C1517740pUP>> next = it.next();
            Object obj2 = next.getKey().get();
            if (obj2 == null) {
                Iterator<T> it2 = next.getValue().iterator();
                while (it2.hasNext()) {
                    Object obj3 = ((C1517740pUP) it2.next()).LIZ;
                    if (!(obj3 instanceof AbsBridgeLifeCycleModule)) {
                        obj3 = null;
                    }
                    AbsBridgeLifeCycleModule absBridgeLifeCycleModule = (AbsBridgeLifeCycleModule) obj3;
                    if (absBridgeLifeCycleModule != null) {
                        absBridgeLifeCycleModule.onUnRegistered();
                    }
                }
                it.remove();
            } else if (Intrinsics.areEqual(obj2, webView)) {
                Iterator<C1517740pUP> it3 = next.getValue().iterator();
                Intrinsics.checkExpressionValueIsNotNull(it3, "entry.value.iterator()");
                while (it3.hasNext()) {
                    C1517740pUP next2 = it3.next();
                    if (Intrinsics.areEqual(next2.LIZ, obj)) {
                        arrayList.add(next2);
                    }
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C1517740pUP c1517740pUP = (C1517740pUP) it4.next();
                Object obj4 = c1517740pUP.LIZ;
                if (!(obj4 instanceof AbsBridgeLifeCycleModule)) {
                    obj4 = null;
                }
                AbsBridgeLifeCycleModule absBridgeLifeCycleModule2 = (AbsBridgeLifeCycleModule) obj4;
                if (absBridgeLifeCycleModule2 != null) {
                    absBridgeLifeCycleModule2.onUnRegistered();
                }
                next.getValue().remove(c1517740pUP);
            }
        }
        C1517690pUK.LJII();
    }

    public final boolean delegateMessage(WebView webView, String str, Lifecycle lifecycle) {
        try {
            String str2 = C1517670pUI.LIZ;
            C0WAL c0walLIZ = C1517670pUI.LIZ(webView);
            C1517700pUL.LIZLLL();
            return C1517670pUI.LIZIZ(c0walLIZ, str, lifecycle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.JsBridgeManager", "delegateMessage", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String stackTraceString = Log.getStackTraceString(e);
            BridgeService bridgeService2 = bridgeService;
            if (bridgeService2 != null) {
                bridgeService2.reportErrorInfo("JsBridgeManager", O.C("delegateMessage = ", stackTraceString));
                return false;
            }
            return false;
        }
    }

    public final boolean delegateRequest(C1516070pRi c1516070pRi, JsBridgeContext jsBridgeContext, Lifecycle lifecycle) {
        try {
            String str = C1517670pUI.LIZ;
            return C1517670pUI.LJ(c1516070pRi, jsBridgeContext, lifecycle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.JsBridgeManager", "delegateRequest", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String stackTraceString = Log.getStackTraceString(e);
            BridgeService bridgeService2 = bridgeService;
            if (bridgeService2 != null) {
                bridgeService2.reportErrorInfo("JsBridgeManager", O.C("delegateRequest = ", stackTraceString));
                return false;
            }
            return false;
        }
    }

    public final void delegateWebView(WebView webView, final WebViewClient webViewClient, Lifecycle lifecycle) {
        try {
            String str = C1517670pUI.LIZ;
            C1517700pUL.LIZLLL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new WebViewClient(webViewClient) { // from class: X.0W8D
                public final WebViewClient LIZ;

                {
                    this.LIZ = webViewClient;
                }

                @Override // android.webkit.WebViewClient
                public final void onLoadResource(WebView webView2, String str2) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onLoadResource(webView2, str2);
                    } else {
                        super.onLoadResource(webView2, str2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageCommitVisible(WebView webView2, String str2) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onPageCommitVisible(webView2, str2);
                    } else {
                        super.onPageCommitVisible(webView2, str2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView2, String str2) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onPageFinished(webView2, str2);
                    } else {
                        super.onPageFinished(webView2, str2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedClientCertRequest(WebView webView2, ClientCertRequest clientCertRequest) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onReceivedClientCertRequest(webView2, clientCertRequest);
                    } else {
                        super.onReceivedClientCertRequest(webView2, clientCertRequest);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onUnhandledKeyEvent(WebView webView2, KeyEvent keyEvent) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onUnhandledKeyEvent(webView2, keyEvent);
                    } else {
                        super.onUnhandledKeyEvent(webView2, keyEvent);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideKeyEvent(WebView webView2, KeyEvent keyEvent) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        return webViewClient2.shouldOverrideKeyEvent(webView2, keyEvent);
                    }
                    return super.shouldOverrideKeyEvent(webView2, keyEvent);
                }

                public final boolean LIZIZ(WebView webView2, String str2) {
                    String str3 = C1517670pUI.LIZ;
                    C1517670pUI.LIZIZ(C1517670pUI.LIZ(webView2), str2, null);
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        return webViewClient2.shouldOverrideUrlLoading(webView2, str2);
                    }
                    return super.shouldOverrideUrlLoading(webView2, str2);
                }

                @Override // android.webkit.WebViewClient
                public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null && Build.VERSION.SDK_INT >= 26) {
                        webViewClient2.onRenderProcessGone(webView2, renderProcessGoneDetail);
                        return WebViewClientUtils.insertActionInMethod(webView2, renderProcessGoneDetail);
                    }
                    super.onRenderProcessGone(webView2, renderProcessGoneDetail);
                    return WebViewClientUtils.insertActionInMethod(webView2, renderProcessGoneDetail);
                }

                public final boolean LIZ(WebView webView2, WebResourceRequest webResourceRequest) throws JSONException {
                    Uri url;
                    if (webView2 != null) {
                        String str2 = C1517670pUI.LIZ;
                        C0WAL c0walLIZ = C1517670pUI.LIZ(webView2);
                        if (webResourceRequest != null) {
                            url = webResourceRequest.getUrl();
                        } else {
                            url = null;
                        }
                        C1517670pUI.LIZIZ(c0walLIZ, String.valueOf(url), null);
                    }
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        return webViewClient2.shouldOverrideUrlLoading(webView2, webResourceRequest);
                    }
                    return super.shouldOverrideUrlLoading(webView2, webResourceRequest);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView2, String str2) {
                    if (C0WN4.LIZIZ(webView2, HostLancetType.WebViewLancet)) {
                        return LIZLLL(this, webView2, str2);
                    }
                    if (LIZLLL(this, webView2, str2)) {
                        return true;
                    }
                    try {
                        return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView2, str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.br.js.we.WebViewClientWrapper", "com_bytedance_sdk_bridge_js_webview_WebViewClientWrapper_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                }

                @Override // android.webkit.WebViewClient
                public final WebResourceResponse shouldInterceptRequest(WebView webView2, String str2) {
                    WebResourceResponse webResourceResponseShouldInterceptRequest;
                    WebResourceResponse webResourceResponseShouldInterceptRequest2;
                    if (!NetWorkMonitorGlobalConfig.isReady()) {
                        WebViewClient webViewClient2 = this.LIZ;
                        if (webViewClient2 != null && (webResourceResponseShouldInterceptRequest2 = webViewClient2.shouldInterceptRequest(webView2, str2)) != null) {
                            return webResourceResponseShouldInterceptRequest2;
                        }
                        return super.shouldInterceptRequest(webView2, str2);
                    }
                    InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str2, null, webView2, null, null, InterceptActionEnum.CONTINUE));
                    if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                        return interceptContextOnShouldInterceptRequestUrl.getResponse();
                    }
                    if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                        throw interceptContextOnShouldInterceptRequestUrl.getException();
                    }
                    WebView webView3 = interceptContextOnShouldInterceptRequestUrl.getWebView();
                    String request = interceptContextOnShouldInterceptRequestUrl.getRequest();
                    WebViewClient webViewClient3 = this.LIZ;
                    if (webViewClient3 != null && (webResourceResponseShouldInterceptRequest = webViewClient3.shouldInterceptRequest(webView3, request)) != null) {
                        return webResourceResponseShouldInterceptRequest;
                    }
                    return super.shouldInterceptRequest(webView3, request);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                    String string;
                    if (C0WN4.LIZIZ(webView2, HostLancetType.MultiPlatformLancet)) {
                        return LIZ(webView2, webResourceRequest);
                    }
                    IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        string = url.toString();
                    } else {
                        string = null;
                    }
                    boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView2, string);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C0W8D.class.getCanonicalName());
                    sb.append("@");
                    sb.append(hashCode());
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                    sb2.append(!zShouldOverrideUrlLoading);
                    sb2.append(" originUrl: ");
                    sb2.append(url);
                    StringBuilderCache.release(sb2);
                    if (!zShouldOverrideUrlLoading) {
                        if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView2, url.toString())) {
                            return true;
                        }
                        return LIZ(webView2, webResourceRequest);
                    }
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public final WebResourceResponse shouldInterceptRequest(WebView webView2, WebResourceRequest webResourceRequest) {
                    if (!NetWorkMonitorGlobalConfig.isReady()) {
                        WebViewClient webViewClient2 = this.LIZ;
                        if (webViewClient2 != null) {
                            return webViewClient2.shouldInterceptRequest(webView2, webResourceRequest);
                        }
                        return super.shouldInterceptRequest(webView2, webResourceRequest);
                    }
                    InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView2, null, null, InterceptActionEnum.CONTINUE));
                    if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
                        return interceptContextOnShouldInterceptRequest.getResponse();
                    }
                    if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
                        throw interceptContextOnShouldInterceptRequest.getException();
                    }
                    WebView webView3 = interceptContextOnShouldInterceptRequest.getWebView();
                    WebResourceRequest request = interceptContextOnShouldInterceptRequest.getRequest();
                    WebViewClient webViewClient3 = this.LIZ;
                    if (webViewClient3 != null) {
                        return webViewClient3.shouldInterceptRequest(webView3, request);
                    }
                    return super.shouldInterceptRequest(webView3, request);
                }

                @Override // android.webkit.WebViewClient
                public final void doUpdateVisitedHistory(WebView webView2, String str2, boolean z) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.doUpdateVisitedHistory(webView2, str2, z);
                    } else {
                        super.doUpdateVisitedHistory(webView2, str2, z);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onFormResubmission(WebView webView2, Message message, Message message2) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onFormResubmission(webView2, message, message2);
                    } else {
                        super.onFormResubmission(webView2, message, message2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView2, String str2, Bitmap bitmap) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onPageStarted(webView2, str2, bitmap);
                    } else {
                        super.onPageStarted(webView2, str2, bitmap);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                    } else {
                        super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onReceivedSslError(webView2, sslErrorHandler, sslError);
                    } else {
                        super.onReceivedSslError(webView2, sslErrorHandler, sslError);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onScaleChanged(WebView webView2, float f, float f2) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onScaleChanged(webView2, f, f2);
                    } else {
                        super.onScaleChanged(webView2, f, f2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onTooManyRedirects(WebView webView2, Message message, Message message2) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onTooManyRedirects(webView2, message, message2);
                    } else {
                        super.onTooManyRedirects(webView2, message, message2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onReceivedError(webView2, webResourceRequest, webResourceError);
                    } else {
                        super.onReceivedError(webView2, webResourceRequest, webResourceError);
                    }
                }

                public static boolean LIZJ(C0W8D c0w8d, WebView webView2, String str2) {
                    if (C0WN4.LIZIZ(webView2, HostLancetType.SecLinkLancet)) {
                        return c0w8d.LIZIZ(webView2, str2);
                    }
                    if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                        System.nanoTime();
                        boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView2, str2);
                        System.nanoTime();
                        if (zShouldOverrideUrlLoading) {
                            return true;
                        }
                    }
                    return c0w8d.LIZIZ(webView2, str2);
                }

                public static boolean LIZLLL(C0W8D c0w8d, WebView webView2, String str2) {
                    if (C0WN4.LIZIZ(webView2, HostLancetType.MultiPlatformLancet)) {
                        return LIZJ(c0w8d, webView2, str2);
                    }
                    boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView2, str2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c0w8d.getClass().getCanonicalName());
                    sb.append("@");
                    sb.append(c0w8d.hashCode());
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                    sb2.append(!zShouldOverrideUrlLoading);
                    sb2.append(" url: ");
                    sb2.append(str2);
                    StringBuilderCache.release(sb2);
                    if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView2, str2)) {
                        return true;
                    }
                    return LIZJ(c0w8d, webView2, str2);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView2, int i, String str2, String str3) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onReceivedError(webView2, i, str2, str3);
                    } else {
                        super.onReceivedError(webView2, i, str2, str3);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedHttpAuthRequest(WebView webView2, HttpAuthHandler httpAuthHandler, String str2, String str3) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onReceivedHttpAuthRequest(webView2, httpAuthHandler, str2, str3);
                    } else {
                        super.onReceivedHttpAuthRequest(webView2, httpAuthHandler, str2, str3);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedLoginRequest(WebView webView2, String str2, String str3, String str4) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onReceivedLoginRequest(webView2, str2, str3, str4);
                    } else {
                        super.onReceivedLoginRequest(webView2, str2, str3, str4);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onSafeBrowsingHit(WebView webView2, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
                    WebViewClient webViewClient2 = this.LIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.onSafeBrowsingHit(webView2, webResourceRequest, i, safeBrowsingResponse);
                    } else {
                        super.onSafeBrowsingHit(webView2, webResourceRequest, i, safeBrowsingResponse);
                    }
                }
            });
            webView.addJavascriptInterface(new C1517660pUH(C1517670pUI.LIZ(webView), lifecycle), "JS2NativeBridge");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.JsBridgeManager", "delegateWebView", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String stackTraceString = Log.getStackTraceString(e);
            BridgeService bridgeService2 = bridgeService;
            if (bridgeService2 != null) {
                bridgeService2.reportErrorInfo("JsBridgeManager", O.C("delegateWebView = ", stackTraceString));
            }
        }
    }

    public final boolean delegateMessage(IWebView iWebView, String str, Lifecycle lifecycle) {
        try {
            String str2 = C1517670pUI.LIZ;
            C1517700pUL.LIZLLL();
            return C1517670pUI.LIZIZ(iWebView, str, lifecycle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.js.JsBridgeManager", "delegateMessage", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String stackTraceString = Log.getStackTraceString(e);
            BridgeService bridgeService2 = bridgeService;
            if (bridgeService2 != null) {
                bridgeService2.reportErrorInfo("JsBridgeManager", O.C("delegateMessage = ", stackTraceString));
                return false;
            }
            return false;
        }
    }
}
