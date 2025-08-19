package com.ss.android.sdk.webview;

import X.AbstractC1520010pY4;
import X.C1520300pYX;
import X.C1520490pYq;
import X.C1546420qEf;
import X.InterfaceC1520510pYs;
import Y.ACallableS16S1100000_26;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.JsBridge2IESSupport;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.TimeLineEventSummary;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.sdk.webview.BaseJsMessageHandler;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS444S0000000_31;
import kotlin.jvm.internal.AFLambdaS488S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DMTJsBridge {
    public static final C1520490pYq Companion = new Object() { // from class: X.0pYq
    };
    public C1546420qEf contextProviderFactory;
    public Environment environment;
    public final Lazy gson$delegate;
    public IESJsBridge iesJsBridge;
    public boolean isDebug;
    public JsBridge2 jsBridge2;
    public JsBridge2IESSupport jsBridge2Support;
    public BaseJsMessageHandler jsMessageHandler;
    public JsBridge2 realJsb2;
    public final List<String> secureFunc;
    public boolean useInjection;
    public WebChromeClient webChromeClient;
    public final WebView webView;
    public WebViewClient webViewClient;

    public final IESJsBridge getIesJsBridge() {
        return this.iesJsBridge;
    }

    public final JsBridge2 getJsBridge2() {
        return this.jsBridge2;
    }

    public final WebView getWebView() {
        return this.webView;
    }

    public final void disablePermissionCheck() {
        Environment environment = this.environment;
        if (environment != null) {
            environment.disableAllPermissionCheck();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BridgeAccess {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BridgeAccess[] $VALUES;
        public static final BridgeAccess PRIVATE;
        public static final BridgeAccess PUBLIC;

        public static EnumEntries<BridgeAccess> getEntries() {
            return $ENTRIES;
        }

        public static BridgeAccess[] values() {
            return (BridgeAccess[]) $VALUES.clone();
        }

        static {
            BridgeAccess bridgeAccess = new BridgeAccess("PUBLIC", 0);
            PUBLIC = bridgeAccess;
            BridgeAccess bridgeAccess2 = new BridgeAccess("PRIVATE", 1);
            PRIVATE = bridgeAccess2;
            BridgeAccess[] bridgeAccessArr = {bridgeAccess, bridgeAccess2};
            $VALUES = bridgeAccessArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bridgeAccessArr);
        }

        public static BridgeAccess valueOf(String str) {
            return (BridgeAccess) Enum.valueOf(BridgeAccess.class, str);
        }

        public BridgeAccess(String str, int i) {
        }
    }

    public final Gson getGson() {
        return (Gson) this.gson$delegate.getValue();
    }

    public final void onDestroy() {
        IESJsBridge iESJsBridge = this.iesJsBridge;
        if (iESJsBridge != null) {
            iESJsBridge.onDestroy();
        }
        JsBridge2 jsBridge2 = this.jsBridge2;
        if (jsBridge2 != null) {
            jsBridge2.release();
        }
    }

    public final DMTJsBridge setup() {
        setup(CollectionsKt__CollectionsJVMKt.listOf("host"), true, AFLambdaS444S0000000_31.get$arr$(2), AFLambdaS488S0000000_31.get$arr$(8));
        return this;
    }

    public final DMTJsBridge bindContexProviderFactory(C1546420qEf c1546420qEf) {
        this.contextProviderFactory = c1546420qEf;
        return this;
    }

    public final void setIesJsBridge(IESJsBridge iESJsBridge) {
        this.iesJsBridge = iESJsBridge;
    }

    public final DMTJsBridge setIsDebug(boolean z) {
        this.isDebug = z;
        return this;
    }

    public final void setJsBridge2(JsBridge2 jsBridge2) {
        this.jsBridge2 = jsBridge2;
    }

    public final DMTJsBridge useInjection(boolean z) {
        this.useInjection = z;
        return this;
    }

    public final DMTJsBridge bindJsMessageHandler(BaseJsMessageHandler jsMessageHandler) {
        Intrinsics.checkNotNullParameter(jsMessageHandler, "jsMessageHandler");
        this.jsMessageHandler = jsMessageHandler;
        return this;
    }

    public final DMTJsBridge bindWebChromeClient(WebChromeClient webChromeClient) {
        Intrinsics.checkNotNullParameter(webChromeClient, "webChromeClient");
        this.webChromeClient = webChromeClient;
        return this;
    }

    public final DMTJsBridge bindWebViewClient(WebViewClient webViewClient) {
        Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
        this.webViewClient = webViewClient;
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DMTJsBridge(JsBridge2 jsb2) {
        Intrinsics.checkNotNullParameter(jsb2, "jsb2");
        WebView webView = jsb2.LIZIZ;
        Intrinsics.checkNotNull(webView);
        this(webView);
        this.realJsb2 = jsb2;
    }

    @JvmStatic
    public static final DMTJsBridge create(WebView webView) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(webView, "webView");
        return new DMTJsBridge(webView);
    }

    @JvmStatic
    public static final DMTJsBridge createDummy(JsBridge2 jsb2) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(jsb2, "jsb2");
        return new DMTJsBridge(jsb2);
    }

    public final boolean checkJsEventEnable(ValueCallback<Boolean> valueCallback) {
        IESJsBridge iESJsBridge = this.iesJsBridge;
        if (iESJsBridge != null) {
            Intrinsics.checkNotNull(iESJsBridge);
            return iESJsBridge.checkJsEventEnable(valueCallback);
        }
        return false;
    }

    public DMTJsBridge(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
        this.secureFunc = new ArrayList();
        this.useInjection = true;
        this.gson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(219));
    }

    public final boolean isSafeHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        JsBridge2 jsBridge2 = this.jsBridge2;
        if (jsBridge2 != null) {
            Intrinsics.checkNotNull(jsBridge2);
            Intrinsics.checkNotNull(str);
            return jsBridge2.isSafeHost(str, null);
        }
        IESJsBridge iESJsBridge = this.iesJsBridge;
        if (iESJsBridge == null) {
            return false;
        }
        Intrinsics.checkNotNull(iESJsBridge);
        return iESJsBridge.isSafeHost(str);
    }

    public final DMTJsBridge setup(List<String> namespaces) {
        Intrinsics.checkNotNullParameter(namespaces, "namespaces");
        setup(namespaces, true, AFLambdaS444S0000000_31.get$arr$(2), AFLambdaS488S0000000_31.get$arr$(8));
        return this;
    }

    public final void invokeJsCallback(String str, JSONObject jSONObject) throws JSONException {
        IESJsBridge iESJsBridge = this.iesJsBridge;
        if (iESJsBridge != null) {
            iESJsBridge.invokeJsCallback(str, jSONObject);
        }
    }

    public final void sendJsEvent(String str, JSONObject jSONObject) throws JSONException {
        IESJsBridge iESJsBridge = this.iesJsBridge;
        if (iESJsBridge != null) {
            iESJsBridge.sendJsEvent(str, jSONObject);
        }
    }

    public final void invokeJsMethod(String method, String... params) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        IESJsBridge iESJsBridge = this.iesJsBridge;
        if (iESJsBridge != null) {
            iESJsBridge.invokeJsMethod(method, (String[]) Arrays.copyOf(params, params.length));
        }
    }

    @JvmStatic
    public static final void injectId(WebView webView, String str) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javascript:(function () {    window.reactId = '");
            sb.append(str);
            sb.append("';})();");
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, StringBuilderCache.release(sb));
        }
    }

    public final DMTJsBridge registerJavaMethod(String str, IJavaMethod iJavaMethod) {
        if (this.jsBridge2Support != null) {
            if (CollectionsKt___CollectionsKt.contains(this.secureFunc, str)) {
                JsBridge2IESSupport jsBridge2IESSupport = this.jsBridge2Support;
                Intrinsics.checkNotNull(jsBridge2IESSupport);
                jsBridge2IESSupport.registerJavaMethod(str, iJavaMethod, PermissionGroup.SECURE);
            } else {
                JsBridge2IESSupport jsBridge2IESSupport2 = this.jsBridge2Support;
                Intrinsics.checkNotNull(jsBridge2IESSupport2);
                jsBridge2IESSupport2.registerJavaMethod(str, iJavaMethod);
                return this;
            }
        } else {
            IESJsBridge iESJsBridge = this.iesJsBridge;
            if (iESJsBridge != null) {
                iESJsBridge.registerJavaMethod(str, iJavaMethod);
                return this;
            }
        }
        return this;
    }

    public final DMTJsBridge setup(List<String> namespaces, boolean z) {
        Intrinsics.checkNotNullParameter(namespaces, "namespaces");
        setup(namespaces, z, AFLambdaS444S0000000_31.get$arr$(2), AFLambdaS488S0000000_31.get$arr$(8));
        return this;
    }

    public final DMTJsBridge setup(List<String> namespaces, boolean z, Function2<? super String, ? super BridgeAccess, Unit> invokeHandler) {
        Intrinsics.checkNotNullParameter(namespaces, "namespaces");
        Intrinsics.checkNotNullParameter(invokeHandler, "invokeHandler");
        setup(namespaces, z, invokeHandler, AFLambdaS488S0000000_31.get$arr$(8));
        return this;
    }

    public final DMTJsBridge setup(List<String> namespaces, boolean z, final Function2<? super String, ? super BridgeAccess, Unit> invokeHandler, final Function3<? super String, ? super BridgeAccess, ? super Integer, Unit> rejectHandler) {
        IESJsBridge iESJsBridge;
        IESJsBridge iESJsBridge2;
        Environment environment;
        Intrinsics.checkNotNullParameter(namespaces, "namespaces");
        Intrinsics.checkNotNullParameter(invokeHandler, "invokeHandler");
        Intrinsics.checkNotNullParameter(rejectHandler, "rejectHandler");
        BaseJsMessageHandler baseJsMessageHandler = this.jsMessageHandler;
        Intrinsics.checkNotNull(baseJsMessageHandler);
        final List<String> listAddPublicFunc = baseJsMessageHandler.addPublicFunc();
        Intrinsics.checkNotNullExpressionValue(listAddPublicFunc, "addPublicFunc(...)");
        BaseJsMessageHandler baseJsMessageHandler2 = this.jsMessageHandler;
        Intrinsics.checkNotNull(baseJsMessageHandler2);
        List<String> listAddSecureFunc = baseJsMessageHandler2.addSecureFunc();
        if (listAddSecureFunc != null) {
            this.secureFunc.addAll(listAddSecureFunc);
        }
        if (this.useInjection) {
            JsBridge2 jsBridge2 = this.realJsb2;
            if (jsBridge2 == null) {
                environment = JsBridge2.createWith(this.webView);
            } else {
                C1520300pYX c1520300pYX = JsBridge2.LJI;
                environment = new Environment(jsBridge2.LIZJ);
                environment.LJIILJJIL = true;
                environment.LJIIIIZZ = false;
            }
            BaseJsMessageHandler baseJsMessageHandler3 = this.jsMessageHandler;
            Intrinsics.checkNotNull(baseJsMessageHandler3);
            boolean zDisableAllPermissionCheck = baseJsMessageHandler3.disableAllPermissionCheck();
            environment.enablePermissionCheck(true);
            environment.setJsObjectName("ToutiaoJSBridge");
            environment.addPublicMethod(listAddPublicFunc);
            environment.setDataConverter(new IDataConverter() { // from class: X.01kT
                @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
                public final <T> String toRawData(T value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    String json = GsonProtectorUtils.toJson(this.LIZ.getGson(), value);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    return json;
                }

                @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
                public final <T> T fromRawData(String data, Type type) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(type, "type");
                    T t2 = (T) GsonProtectorUtils.fromJson(this.LIZ.getGson(), data, type);
                    Intrinsics.checkNotNullExpressionValue(t2, "fromJson(...)");
                    return t2;
                }
            });
            BaseJsMessageHandler baseJsMessageHandler4 = this.jsMessageHandler;
            Intrinsics.checkNotNull(baseJsMessageHandler4);
            environment.addSafeHost(baseJsMessageHandler4.getSafeHost(namespaces, z));
            Environment environment2 = environment;
            environment2.setDebug(false);
            environment2.setShouldFlattenData(true);
            environment2.setMethodInvocationListener(new IMethodInvocationListener() { // from class: X.0pYK
                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final /* synthetic */ void onInvoked(String str, String str2, TimeLineEventSummary timeLineEventSummary) {
                    onInvoked(str, str2);
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final /* synthetic */ void onRejected(Js2JavaCall js2JavaCall, int i, Object obj) {
                    IMethodInvocationListener.CC.$default$onRejected(this, js2JavaCall, i, obj);
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final /* synthetic */ void onRejected(String str, String str2, int i, String str3) {
                    onRejected(str, str2, i);
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final /* synthetic */ void onRejected(String str, String str2, int i, String str3, TimeLineEventSummary timeLineEventSummary) {
                    onRejected(str, str2, i, str3);
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onInvoked(String str, String str2) {
                    DMTJsBridge.BridgeAccess bridgeAccess;
                    if (str2 != null) {
                        Function2<String, DMTJsBridge.BridgeAccess, Unit> function2 = invokeHandler;
                        if (listAddPublicFunc.contains(str2)) {
                            bridgeAccess = DMTJsBridge.BridgeAccess.PUBLIC;
                        } else {
                            bridgeAccess = DMTJsBridge.BridgeAccess.PRIVATE;
                        }
                        function2.invoke(str2, bridgeAccess);
                    }
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onRejected(String str, String str2, int i) {
                    String strTrimMargin$default;
                    DMTJsBridge.BridgeAccess bridgeAccess;
                    if (str2 != null) {
                        Function3<String, DMTJsBridge.BridgeAccess, Integer, Unit> function3 = rejectHandler;
                        if (listAddPublicFunc.contains(str2)) {
                            bridgeAccess = DMTJsBridge.BridgeAccess.PUBLIC;
                        } else {
                            bridgeAccess = DMTJsBridge.BridgeAccess.PRIVATE;
                        }
                        function3.invoke(str2, bridgeAccess, Integer.valueOf(i));
                    }
                    if (this.isDebug) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(str);
                                        sb.append(" failed to visit func: ");
                                        sb.append(str2);
                                        sb.append(", reason: ");
                                        sb.append(i);
                                        sb.append(";\n                                                Enter DebugSettings->JSB and try to add secure domain for debugging\n                                            ");
                                        strTrimMargin$default = StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb), null, 1, null);
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(str);
                                        sb2.append(" failed to visit func: ");
                                        sb2.append(str2);
                                        sb2.append(", reason: ");
                                        sb2.append(i);
                                        sb2.append(";\n                                                BridgeMethod Released;\n                                            ");
                                        strTrimMargin$default = StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb2), null, 1, null);
                                    }
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(str);
                                    sb3.append(" failed to visit func: ");
                                    sb3.append(str2);
                                    sb3.append(", reason: ");
                                    sb3.append(i);
                                    sb3.append(";\n                                                Malformed data;\n                                            ");
                                    strTrimMargin$default = StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb3), null, 1, null);
                                }
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(str);
                                sb4.append(" failed to visit func: ");
                                sb4.append(str2);
                                sb4.append(", reason: ");
                                sb4.append(i);
                                sb4.append(";\n                                                Method not registered;\n                                            ");
                                strTrimMargin$default = StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb4), null, 1, null);
                            }
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(str);
                            sb5.append(" failed to visit func: ");
                            sb5.append(str2);
                            sb5.append(", reason: ");
                            sb5.append(i);
                            sb5.append(";\n                                                Permission Denied;\n                                                Enter DebugSettings->JSB and try to add secure domain for debugging\n                                            ");
                            strTrimMargin$default = StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb5), null, 1, null);
                        }
                        Task.call(new ACallableS16S1100000_26(this, strTrimMargin$default, 1), Task.UI_THREAD_EXECUTOR);
                    }
                }
            });
            environment2.addMethodInvocationListener(new IMethodInvocationListener() { // from class: X.0pYI
                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onInvoked(String str, String str2) {
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final /* synthetic */ void onRejected(Js2JavaCall js2JavaCall, int i, Object obj) {
                    IMethodInvocationListener.CC.$default$onRejected(this, js2JavaCall, i, obj);
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onRejected(String str, String str2, int i) {
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final /* synthetic */ void onRejected(String str, String str2, int i, String str3) {
                    onRejected(str, str2, i);
                }

                /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onInvoked(java.lang.String r4, java.lang.String r5, com.bytedance.ies.web.jsbridge2.TimeLineEventSummary r6) {
                    /*
                        r3 = this;
                        com.ss.android.sdk.webview.DMTJsBridge r0 = r3.LIZ
                        boolean r0 = r0.isDebug
                        if (r0 == 0) goto L5a
                        com.google.gson.Gson r2 = new com.google.gson.Gson
                        r2.<init>()
                        r1 = 0
                        if (r6 == 0) goto L5f
                        java.util.List<com.bytedance.ies.web.jsbridge2.TimeLineEvent> r0 = r6.LIZ
                        if (r0 == 0) goto L1f
                        boolean r0 = r0.isEmpty()
                        if (r0 != 0) goto L1f
                        if (r6 == 0) goto L5d
                        java.util.List<com.bytedance.ies.web.jsbridge2.TimeLineEvent> r0 = r6.LIZ
                    L1c:
                        com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r2, r0)
                    L1f:
                        if (r6 == 0) goto L5f
                        java.util.List<com.bytedance.ies.web.jsbridge2.TimeLineEvent> r0 = r6.LIZIZ
                        if (r0 == 0) goto L32
                        boolean r0 = r0.isEmpty()
                        if (r0 != 0) goto L32
                        if (r6 == 0) goto L5b
                        java.util.List<com.bytedance.ies.web.jsbridge2.TimeLineEvent> r0 = r6.LIZIZ
                    L2f:
                        com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r2, r0)
                    L32:
                        if (r6 == 0) goto L5f
                        java.util.List<com.bytedance.ies.web.jsbridge2.TimeLineEvent> r0 = r6.jsbCallTimeLineEvents
                        if (r0 == 0) goto L5f
                        boolean r0 = r0.isEmpty()
                        if (r0 != 0) goto L5f
                        if (r6 == 0) goto L42
                        java.util.List<com.bytedance.ies.web.jsbridge2.TimeLineEvent> r1 = r6.jsbCallTimeLineEvents
                    L42:
                        java.lang.String r2 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r2, r1)
                    L46:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "\njsbCallTimeLineEventsContent\n"
                        r1.append(r0)
                        r1.append(r2)
                        r0 = 10
                        r1.append(r0)
                        com.bytedance.memoryx.StringBuilderCache.release(r1)
                    L5a:
                        return
                    L5b:
                        r0 = r1
                        goto L2f
                    L5d:
                        r0 = r1
                        goto L1c
                    L5f:
                        java.lang.String r2 = ""
                        goto L46
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1520150pYI.onInvoked(java.lang.String, java.lang.String, com.bytedance.ies.web.jsbridge2.TimeLineEventSummary):void");
                }

                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                public final void onRejected(String str, String str2, int i, String str3, TimeLineEventSummary timeLineEventSummary) throws JSONException {
                    C1555040qSZ c1555040qSZ;
                    List<TimeLineEvent> list;
                    boolean z2;
                    List<TimeLineEvent> list2;
                    String json;
                    String json2;
                    String json3;
                    List<TimeLineEvent> list3;
                    List<TimeLineEvent> list4;
                    List<TimeLineEvent> list5;
                    C1546420qEf c1546420qEf = this.LIZ.contextProviderFactory;
                    if (c1546420qEf != null && (c1555040qSZ = (C1555040qSZ) c1546420qEf.LIZ(C1555040qSZ.class)) != null) {
                        Gson gson = new Gson();
                        List<TimeLineEvent> list6 = null;
                        if (timeLineEventSummary != null) {
                            list = timeLineEventSummary.LIZ;
                        } else {
                            list = null;
                        }
                        if (list != null && !list.isEmpty()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            json = "";
                        } else {
                            if (timeLineEventSummary != null) {
                                list2 = timeLineEventSummary.LIZ;
                            } else {
                                list2 = null;
                            }
                            json = GsonProtectorUtils.toJson(gson, list2);
                        }
                        if (timeLineEventSummary == null || (list4 = timeLineEventSummary.LIZIZ) == null || list4.isEmpty()) {
                            json2 = "";
                        } else {
                            if (timeLineEventSummary != null) {
                                list5 = timeLineEventSummary.LIZIZ;
                            } else {
                                list5 = null;
                            }
                            json2 = GsonProtectorUtils.toJson(gson, list5);
                        }
                        if (timeLineEventSummary == null || (list3 = timeLineEventSummary.jsbCallTimeLineEvents) == null || list3.isEmpty()) {
                            json3 = "";
                        } else {
                            if (timeLineEventSummary != null) {
                                list6 = timeLineEventSummary.jsbCallTimeLineEvents;
                            }
                            json3 = GsonProtectorUtils.toJson(gson, list6);
                        }
                        InterfaceC1546450qEi interfaceC1546450qEiLJIL = c1555040qSZ.LJIL(InterfaceC1546400qEd.class);
                        if (interfaceC1546450qEiLJIL != null) {
                            JSONObject jSONObject = new JSONObject();
                            if (str2 == null) {
                                str2 = "";
                            }
                            jSONObject.put("bridge_name", str2);
                            jSONObject.put("bridge_access", "false");
                            jSONObject.put(MiPushCommandMessage.KEY_REASON, i);
                            if (str == null) {
                                str = "";
                            }
                            jSONObject.put("url", str);
                            if (str3 == null) {
                                str3 = "";
                            }
                            jSONObject.put("log", str3);
                            jSONObject.put("jsb_sdk_init_time_line", json);
                            jSONObject.put("jsb_instance_time_line", json2);
                            jSONObject.put("jsb_call_time_line", json3);
                            interfaceC1546450qEiLJIL.LJIILJJIL("jsb_call_monitor", "jsb_call_rejected", jSONObject, null, null);
                        }
                    }
                }
            });
            environment2.LJIIJ = new InterfaceC1520510pYs() { // from class: X.0pYh
                @Override // X.InterfaceC1520510pYs
                public final void LIZ() {
                    BaseJsMessageHandler baseJsMessageHandler5 = this.LIZ.jsMessageHandler;
                    if (baseJsMessageHandler5 != null) {
                        baseJsMessageHandler5.onDestroy();
                    }
                }
            };
            environment2.addOpenJsbValidator(new IBridgePermissionConfigurator.OpenJsbPermissionValidator() { // from class: X.0pYk
                @Override // com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator.OpenJsbPermissionValidator
                public final boolean shouldValidateUrl(String str) {
                    if (str == null) {
                        return false;
                    }
                    return C1520520pYt.LIZ.LIZ.containsKey(Uri.parse(str).getHost());
                }

                @Override // com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator.OpenJsbPermissionValidator
                public final boolean shouldIntercept(String str, String method) throws JSONException {
                    C1555040qSZ c1555040qSZ;
                    InterfaceC1546450qEi interfaceC1546450qEiLJIL;
                    Intrinsics.checkNotNullParameter(method, "method");
                    boolean z2 = false;
                    if (str == null) {
                        return false;
                    }
                    Uri uri = Uri.parse(str);
                    C1520530pYu c1520530pYu = C1520520pYt.LIZ;
                    HashMap<String, String> map = c1520530pYu.LIZ.get(uri.getHost());
                    if (map != null) {
                        method.toString();
                        z2 = !map.containsKey(method);
                    }
                    C1546420qEf c1546420qEf = this.LIZ.contextProviderFactory;
                    if (c1546420qEf != null && (c1555040qSZ = (C1555040qSZ) c1546420qEf.LIZ(C1555040qSZ.class)) != null && (interfaceC1546450qEiLJIL = c1555040qSZ.LJIL(InterfaceC1546400qEd.class)) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "jsb");
                        jSONObject.put("bridge_name", method);
                        jSONObject.put("bridge_access", String.valueOf(!z2));
                        jSONObject.put("bridge_list", String.valueOf(c1520530pYu.LIZ.get(uri.getHost())));
                        jSONObject.put("stage", "open_jsb_auth");
                        interfaceC1546450qEiLJIL.LJIILJJIL("open_jsb_monitor", "open_jsb_auth", jSONObject, null, null);
                    }
                    return z2;
                }
            });
            environment2.addPermissionCheckingListener(new IBridgePermissionConfigurator.PermissionCheckingListener() { // from class: X.0pYJ
                @Override // com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator.PermissionCheckingListener
                public final void LIZIZ(String str, String str2) throws JSONException {
                    C1555040qSZ c1555040qSZ;
                    InterfaceC1546450qEi interfaceC1546450qEiLJIL;
                    C1546420qEf c1546420qEf = this.LIZ.contextProviderFactory;
                    if (c1546420qEf != null && (c1555040qSZ = (C1555040qSZ) c1546420qEf.LIZ(C1555040qSZ.class)) != null && (interfaceC1546450qEiLJIL = c1555040qSZ.LJIL(InterfaceC1546400qEd.class)) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "jsb");
                        if (str == null) {
                            str = "";
                        }
                        jSONObject.put("bridge_name", str);
                        jSONObject.put("stage", "jsb_auth");
                        if (str2 == null) {
                            str2 = "";
                        }
                        jSONObject.put("url", str2);
                        interfaceC1546450qEiLJIL.LJIILJJIL("open_jsb_monitor", "jsb_auth_start", jSONObject, null, null);
                    }
                }

                @Override // com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator.PermissionCheckingListener
                public final void LIZ(String str, String str2, String str3, boolean z2) throws JSONException {
                    IMonitorReportService iMonitorReportService;
                    C1555040qSZ c1555040qSZ;
                    InterfaceC1546450qEi interfaceC1546450qEiLJIL;
                    String str4;
                    String str5;
                    String str6;
                    String str7 = str2;
                    C1546420qEf c1546420qEf = this.LIZ.contextProviderFactory;
                    String str8 = "";
                    if (c1546420qEf != null && (c1555040qSZ = (C1555040qSZ) c1546420qEf.LIZ(C1555040qSZ.class)) != null && (interfaceC1546450qEiLJIL = c1555040qSZ.LJIL(InterfaceC1546400qEd.class)) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "jsb");
                        if (str7 == null) {
                            str4 = "";
                        } else {
                            str4 = str7;
                        }
                        jSONObject.put("bridge_name", str4);
                        if (z2) {
                            str5 = "true";
                        } else {
                            str5 = "false";
                        }
                        jSONObject.put("bridge_access", str5);
                        jSONObject.put("stage", str);
                        if (str3 == null) {
                            str6 = "";
                        } else {
                            str6 = str3;
                        }
                        jSONObject.put("url", str6);
                        interfaceC1546450qEiLJIL.LJIILJJIL("open_jsb_monitor", "jsb_auth_invoked", jSONObject, null, null);
                    }
                    if (!z2 && (iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class)) != null) {
                        ReportInfo reportInfo = new ReportInfo("bdx_jsb_auth_error", null, null, null, null, Boolean.FALSE, null, null);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type", "iesjsbridge");
                        if (str7 == null) {
                            str7 = "";
                        }
                        jSONObject2.put("bridge_name", str7);
                        if (str3 != null) {
                            str8 = str3;
                        }
                        jSONObject2.put("auth_url", str8);
                        jSONObject2.put("stage", str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(" jsb auth failed");
                        jSONObject2.put("failed_reason", StringBuilderCache.release(sb));
                        reportInfo.setCategory(jSONObject2);
                        reportInfo.setSampleLevel(3);
                        iMonitorReportService.report(reportInfo);
                    }
                }
            });
            if (zDisableAllPermissionCheck) {
                environment.disableAllPermissionCheck();
            }
            this.environment = environment;
            JsBridge2 jsBridge2Build = environment.build();
            this.jsBridge2 = jsBridge2Build;
            JsBridge2IESSupport jsBridge2IESSupportFrom = JsBridge2IESSupport.from(this.webView, jsBridge2Build);
            this.jsBridge2Support = jsBridge2IESSupportFrom;
            Intrinsics.checkNotNull(jsBridge2IESSupportFrom);
            this.iesJsBridge = jsBridge2IESSupportFrom.getLegacyJsBridge();
            BaseJsMessageHandler baseJsMessageHandler5 = this.jsMessageHandler;
            Intrinsics.checkNotNull(baseJsMessageHandler5);
            List<String> listAddSecureFunc2 = baseJsMessageHandler5.addSecureFunc();
            JsBridge2IESSupport jsBridge2IESSupport = this.jsBridge2Support;
            Intrinsics.checkNotNull(jsBridge2IESSupport);
            jsBridge2IESSupport.getClass();
            Iterator<String> it = listAddSecureFunc2.iterator();
            while (it.hasNext()) {
                AbstractC1520010pY4 abstractC1520010pY4 = (AbstractC1520010pY4) ((ConcurrentHashMap) jsBridge2IESSupport.LIZLLL).get(it.next());
                if (abstractC1520010pY4 != null) {
                    abstractC1520010pY4.a = PermissionGroup.SECURE;
                }
            }
        } else {
            this.iesJsBridge = IESJsBridge.create(this.webView);
        }
        IESJsBridge iESJsBridge3 = this.iesJsBridge;
        Intrinsics.checkNotNull(iESJsBridge3);
        BaseJsMessageHandler baseJsMessageHandler6 = this.jsMessageHandler;
        Intrinsics.checkNotNull(baseJsMessageHandler6);
        iESJsBridge3.setBridgeScheme(baseJsMessageHandler6.getBridgeScheme());
        BaseJsMessageHandler baseJsMessageHandler7 = this.jsMessageHandler;
        Intrinsics.checkNotNull(baseJsMessageHandler7);
        iESJsBridge3.setProtectedFuncHandler(baseJsMessageHandler7);
        BaseJsMessageHandler baseJsMessageHandler8 = this.jsMessageHandler;
        Intrinsics.checkNotNull(baseJsMessageHandler8);
        iESJsBridge3.setSafeHost(baseJsMessageHandler8.getSafeHost(namespaces, false));
        iESJsBridge3.setPublicFunc(listAddPublicFunc);
        WebChromeClient webChromeClient = this.webChromeClient;
        if (webChromeClient != null && (iESJsBridge2 = this.iesJsBridge) != null) {
            iESJsBridge2.setWebChromeClient(webChromeClient);
        }
        WebViewClient webViewClient = this.webViewClient;
        if (webViewClient != null && (iESJsBridge = this.iesJsBridge) != null) {
            iESJsBridge.setWebViewClient(webViewClient);
        }
        return this;
    }
}
