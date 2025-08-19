package com.bytedance.caijing.sdk.infra.base.impl.jsb;

import X.C1509910pHm;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.lifecycle.Lifecycle;
import bytedance.io.BdMediaFileSystem;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.ContainerService;
import com.bytedance.caijing.sdk.infra.base.api.container.IBdMedia;
import com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBEventHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.container.IJsbAuth;
import com.bytedance.caijing.sdk.infra.base.api.container.IXBridgeHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.view.CJJSBModuleView;
import com.bytedance.caijing.sdk.infra.base.api.container.view.IJSBModule;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.event.CJContainerEventCenter;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.CJJSBModule;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.CJPayXBridge;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XBridgeFinder;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPrefetchResMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.ContainerUtils;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.HostXBridgeFinderUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.auth.AbsBridgeAuthFilter;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.js.auth.JSBridgeAuthenticator;
import com.bytedance.sdk.bridge.js.delegate.JsCallHandler;
import com.bytedance.sdk.bridge.js.delegate.JsCallInterceptor;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class JsbServiceImpl implements ContainerService {
    public final HashMap<String, JsCallInterceptor> a = new HashMap<>();

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ContainerService
    public final IEventHelper getEventHelper() {
        return CJContainerEventCenter.LIZ;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ContainerService
    public final IBdMedia getBdMediaFileSystem() {
        return new IBdMedia() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl.getBdMediaFileSystem.1
            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBdMedia
            public final Uri createVideoUri(Context context, String fileName) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                return BdMediaFileSystem.LIZJ(context, fileName);
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBdMedia
            public final Uri createImageUri(Context context, String fileName, String mimeType) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                if (mimeType.length() == 0) {
                    return BdMediaFileSystem.createImageUri(context, fileName);
                }
                return BdMediaFileSystem.LIZ(context, fileName, mimeType);
            }
        };
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ContainerService
    public final IH5JsbHelper getH5JSBridgeHelper() {
        return new IH5JsbHelper() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl.getH5JSBridgeHelper.1
            public CJJSBModule LIZ;

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final boolean canHandleUrl(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return JsBridgeManager.INSTANCE.canHandleUrl(url);
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final void registerJsEvent(String eventName) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                JsBridgeManager.INSTANCE.registerJsEvent(eventName, "public");
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final void addBridgeAuthFilter(final IJsbAuth jsbAuth) {
                Intrinsics.checkNotNullParameter(jsbAuth, "jsbAuth");
                try {
                    JSBridgeAuthenticator.inst().add(new AbsBridgeAuthFilter<String>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl$getH5JSBridgeHelper$1$addBridgeAuthFilter$1
                        @Override // com.bytedance.sdk.bridge.auth.AbsBridgeAuthFilter
                        public final boolean auth(String str, BridgeMethodInfo bridgeMethodInfo) {
                            String str2 = str;
                            IJsbAuth iJsbAuth = jsbAuth;
                            if (str2 == null) {
                                str2 = "";
                            }
                            return iJsbAuth.auth(str2);
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.JsbServiceImpl$getH5JSBridgeHelper$1", "addBridgeAuthFilter", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final void removeInterceptor(String interceptorId) {
                Intrinsics.checkNotNullParameter(interceptorId, "interceptorId");
                JsCallInterceptor jsCallInterceptor = JsbServiceImpl.this.a.get(interceptorId);
                if (jsCallInterceptor != null) {
                    LinkedBlockingDeque<JsCallInterceptor> linkedBlockingDeque = C1509910pHm.LIZ;
                    if (linkedBlockingDeque.contains(jsCallInterceptor)) {
                        linkedBlockingDeque.remove(jsCallInterceptor);
                    }
                    jsCallInterceptor.LIZIZ();
                }
                JsbServiceImpl.this.a.remove(interceptorId);
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final boolean delegateMessage(WebView webView, String url) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url, "url");
                return JsBridgeManager.INSTANCE.delegateMessage(webView, url, (Lifecycle) null);
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final void delegateWebView(WebView webView, WebViewClient webViewClient) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
                JsBridgeManager.INSTANCE.delegateWebView(webView, webViewClient, null);
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final String addHostXBridgeInterceptor(Activity context, final Function1<? super String, ? extends IJSBMethod> getBridgeFunc) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(getBridgeFunc, "getBridgeFunc");
                JsbServiceImpl jsbServiceImpl = JsbServiceImpl.this;
                jsbServiceImpl.getClass();
                JsCallInterceptor jsCallInterceptor = new JsCallInterceptor() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl$addHostXBridgeInterceptor$jsCallInterceptor$1
                    @Override // com.bytedance.sdk.bridge.js.delegate.JsCallInterceptor
                    public final boolean LIZ(String name, final JSONObject jSONObject, final JsBridgeContext context2) {
                        final IJSBMethod iJSBMethodInvoke;
                        Looper mainLooper;
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        if (StringsKt__StringsKt.isBlank(name) || (iJSBMethodInvoke = getBridgeFunc.invoke(name)) == null) {
                            return false;
                        }
                        Activity activity = context2.getActivity();
                        if (activity != null && (mainLooper = activity.getMainLooper()) != null) {
                            TransmitHandler transmitHandler = new TransmitHandler(mainLooper);
                            QmiHandler.setName2(transmitHandler, "JsbServiceImpl$addHostXBridgeInterceptor$jsCallInterceptor$1_intercept_mainHandler");
                            transmitHandler.post(new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl$addHostXBridgeInterceptor$jsCallInterceptor$1$intercept$2$1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    IJSBMethod iJSBMethod = iJSBMethodInvoke;
                                    Activity activity2 = context2.getActivity();
                                    JSONObject jSONObject2 = jSONObject;
                                    if (jSONObject2 == null) {
                                        jSONObject2 = new JSONObject();
                                    }
                                    final JsBridgeContext jsBridgeContext = context2;
                                    iJSBMethod.handle(activity2, jSONObject2, new IJSBCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl$addHostXBridgeInterceptor$jsCallInterceptor$1$intercept$2$1.1
                                        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                                        public final void onStart(IJSBMethod iJSBMethod2) {
                                        }

                                        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                                        public final void onSuccess(JSONObject result) {
                                            Intrinsics.checkNotNullParameter(result, "result");
                                            JsBridgeContext jsBridgeContext2 = jsBridgeContext;
                                            try {
                                                String strOptString = result.optString("msg");
                                                jsBridgeContext2.callback(BridgeResult.Companion.createSuccessResult(result.optJSONObject("data"), strOptString));
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.JsbServiceImpl$addHostXBridgeInterceptor$jsCallInterceptor$1$intercept$2$1$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }

                                        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                                        public final void onFailed(String errorMsg, JSONObject result) {
                                            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                            Intrinsics.checkNotNullParameter(result, "result");
                                            JsBridgeContext jsBridgeContext2 = jsBridgeContext;
                                            try {
                                                jsBridgeContext2.callback(BridgeResult.Companion.createErrorResult(result.optString("msg"), result.optJSONObject("data")));
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.JsbServiceImpl$addHostXBridgeInterceptor$jsCallInterceptor$1$intercept$2$1$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                    });
                                }
                            });
                            return true;
                        }
                        return true;
                    }
                };
                String strValueOf = String.valueOf(jsCallInterceptor.hashCode());
                jsbServiceImpl.a.put(strValueOf, jsCallInterceptor);
                C1509910pHm.LIZ(jsCallInterceptor);
                return strValueOf;
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final String addInterceptor(Activity context, List<? extends IJSBMethod> bridgeList) {
                JsCallHandler jsCallHandler;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(bridgeList, "bridgeList");
                JsbServiceImpl jsbServiceImpl = JsbServiceImpl.this;
                jsbServiceImpl.getClass();
                JsCallInterceptor jsCallInterceptor = new JsCallInterceptor() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl$addInterceptor$jsCallInterceptor$1
                };
                for (final IJSBMethod iJSBMethod : bridgeList) {
                    String name = iJSBMethod.getName();
                    JsCallHandler jsCallHandler2 = new JsCallHandler() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl$addInterceptor$jsCallInterceptor$2$1$1
                        @Override // com.bytedance.sdk.bridge.js.delegate.JsCallHandler
                        public final void onTerminate() {
                        }

                        @Override // com.bytedance.sdk.bridge.js.delegate.JsCallHandler
                        public final void invoke(JSONObject jSONObject, final JsBridgeContext context2) {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            IJSBMethod iJSBMethod2 = iJSBMethod;
                            Activity activity = context2.getActivity();
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            iJSBMethod2.handle(activity, jSONObject, new IJSBCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl$addInterceptor$jsCallInterceptor$2$1$1$invoke$1
                                @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                                public final void onStart(IJSBMethod iJSBMethod3) {
                                }

                                @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                                public final void onSuccess(JSONObject result) {
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    context2.callback(BridgeResult.Companion.createSuccessResult(result));
                                }

                                @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                                public final void onFailed(String errorMsg, JSONObject result) {
                                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    context2.callback(BridgeResult.Companion.createErrorResult(errorMsg, result));
                                }
                            });
                        }
                    };
                    if (!TextUtils.isEmpty(name)) {
                        if (jsCallInterceptor.LIZ.get(name) != null && (jsCallHandler = jsCallInterceptor.LIZ.get(name)) != null) {
                            jsCallHandler.onTerminate();
                        }
                        jsCallInterceptor.LIZ.put(name, jsCallHandler2);
                    }
                }
                String strValueOf = String.valueOf(jsCallInterceptor.hashCode());
                jsbServiceImpl.a.put(strValueOf, jsCallInterceptor);
                C1509910pHm.LIZ(jsCallInterceptor);
                return strValueOf;
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final void unregisterJsBridgeWithWebView(Activity activity, WebView webView, CJJSBModuleView jsbModuleVew) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(jsbModuleVew, "jsbModuleVew");
                if (this.LIZ != null) {
                    JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
                    CJJSBModule cJJSBModule = this.LIZ;
                    Intrinsics.checkNotNull(cJJSBModule);
                    jsBridgeManager.unregisterJsBridgeWithWebView(cJJSBModule, webView);
                }
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final IJSBModule registerJsBridgeWithWebView(Activity activity, WebView webView, CJJSBModuleView jsbModuleVew) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(jsbModuleVew, "jsbModuleVew");
                this.LIZ = new CJJSBModule(activity, jsbModuleVew);
                JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
                CJJSBModule cJJSBModule = this.LIZ;
                Intrinsics.checkNotNull(cJJSBModule);
                jsBridgeManager.registerJsBridgeWithWebView(cJJSBModule, webView);
                return this.LIZ;
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IH5JsbHelper
            public final void sendEvent(String eventName, JSONObject jSONObject, WebView webView) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(webView, "webView");
                ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                if (aLogService != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("eventName: ");
                    sb.append(eventName);
                    sb.append(", params: ");
                    sb.append(jSONObject);
                    sb.append(", webview: ");
                    sb.append(webView);
                    aLogService.i("ContainerServiceImpl", StringBuilderCache.release(sb));
                }
                JsbridgeEventHelper.INSTANCE.sendEvent(eventName, jSONObject, webView);
            }
        };
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ContainerService
    public final IJSBEventHelper getJsBridgeEventHelper() {
        return new IJSBEventHelper() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl.getJsBridgeEventHelper.1
            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBEventHelper
            public final void sendEvent(String eventName, JSONObject params, WebView webView) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(webView, "webView");
                JsbridgeEventHelper.INSTANCE.sendEvent(eventName, params, webView);
            }
        };
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ContainerService
    public final IXBridgeHelper getXBridgeHelper() {
        return new IXBridgeHelper() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.JsbServiceImpl.getXBridgeHelper.1
            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IXBridgeHelper
            public final Map<String, Class<? extends Object>> getXBridgeMap() {
                ContainerUtils.LIZ.getClass();
                return ContainerUtils.LIZ();
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IXBridgeHelper
            public final void registerMethod() {
                IXPayBaseMethod.f.getClass();
                ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                if (aLogService != null) {
                    aLogService.i("IXPayBaseMethod", "registerAllMethods");
                }
                ContainerUtils.LIZ.getClass();
                Iterator it = ContainerUtils.LIZ().entrySet().iterator();
                while (it.hasNext()) {
                    XBridge.INSTANCE.registerMethod((Class) ((Map.Entry) it.next()).getValue(), XBridgePlatformType.ALL, "DEFAULT");
                }
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IXBridgeHelper
            public final IJSBMethod getHostXBridge(String jsbName, final WebView webView, Context context) {
                Intrinsics.checkNotNullParameter(jsbName, "jsbName");
                HostXBridgeFinderUtil.LIZ.getClass();
                final IDLXBridgeMethod iDLXBridgeMethodLoadMethod = HostXBridgeFinderUtil.LIZJ.loadMethod(jsbName);
                if (iDLXBridgeMethodLoadMethod == null) {
                    iDLXBridgeMethodLoadMethod = HostXBridgeFinderUtil.LIZIZ.loadMethod(jsbName);
                    try {
                        if (iDLXBridgeMethodLoadMethod instanceof XBridgeFinder.OriginXBridge2XBridge3) {
                            XBridgeMethod xBridgeMethod = ((XBridgeFinder.OriginXBridge2XBridge3) iDLXBridgeMethodLoadMethod).a;
                            XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
                            xContextProviderFactory.registerWeakHolder(WebView.class, webView);
                            if (context != null) {
                                xContextProviderFactory.registerWeakHolder(Context.class, context);
                            }
                            xBridgeMethod.setProviderFactory(xContextProviderFactory);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.ut.hos22", "finhosxbr", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (iDLXBridgeMethodLoadMethod == null) {
                        return null;
                    }
                }
                return new IJSBMethod(webView) { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.HostXBridgeFinderUtil$findHostXBridge$1
                    public final String a;
                    public final /* synthetic */ WebView c;

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod
                    public final <T> void putDependency(Class<T> clazz, T t2) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod
                    public final String getName() {
                        return this.a;
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod
                    public final void release() {
                        IJSBMethod.DefaultImpls.release(this);
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod
                    public final boolean canRunInBackground() {
                        return IJSBMethod.DefaultImpls.canRunInBackground(this);
                    }

                    {
                        this.c = webView;
                        this.a = this.b.getName();
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod
                    public final void handle(final Context context2, JSONObject params, final IJSBCallback iJSBCallback) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        final IDLXBridgeMethod iDLXBridgeMethod = this.b;
                        final WebView webView2 = this.c;
                        try {
                            IBDXBridgeContext iBDXBridgeContext = new IBDXBridgeContext(iDLXBridgeMethod, webView2, context2) { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.HostXBridgeFinderUtil$findHostXBridge$1$handle$1$1
                                public final HostXBridgeFinderUtil$findHostXBridge$1$handle$1$1$bridgeCall$1 LIZ;
                                public final String LIZIZ;
                                public final /* synthetic */ WebView LIZJ;
                                public final /* synthetic */ Context LIZLLL;

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                public final String getContainerID() {
                                    return "";
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                public final String getNamespace() {
                                    return "";
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                public final <T> T getService(Class<T> clazz) {
                                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                                    return null;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                public final void sendEvent(String eventName, Map<String, ? extends Object> map) {
                                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                                public final BaseBridgeCall<?> getBridgeCall() {
                                    return this.LIZ;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                                public final String getCallId() {
                                    return this.LIZIZ;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                public final View getEngineView() {
                                    return this.LIZJ;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                public final PlatformType getPlatformType() {
                                    return PlatformType.WEB;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                public final JSEventDelegate getJsEventDelegate() {
                                    return new JSEventDelegate() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.HostXBridgeFinderUtil$findHostXBridge$1$handle$1$1$jsEventDelegate$1
                                        @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
                                        public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                                        }
                                    };
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                public final Activity getOwnerActivity() {
                                    Context context3 = this.LIZLLL;
                                    if (context3 != null) {
                                        return CJPayBasicExtensionKt.toActivity(context3);
                                    }
                                    return null;
                                }

                                /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.HostXBridgeFinderUtil$findHostXBridge$1$handle$1$1$bridgeCall$1] */
                                {
                                    this.LIZJ = webView2;
                                    this.LIZLLL = context2;
                                    final String name = iDLXBridgeMethod.getName();
                                    this.LIZ = new BaseBridgeCall<String>(name) { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.HostXBridgeFinderUtil$findHostXBridge$1$handle$1$1$bridgeCall$1
                                        public final String LJJIJL = "fakeBridgeCall";
                                        public final PlatformType LJJIJLIJ = PlatformType.WEB;
                                        public final String LJJIL = "fakeBridgeCall";

                                        @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                                        public final PlatformType LIZJ() {
                                            return this.LJJIJLIJ;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                                        public final String LIZLLL() {
                                            return this.LJJIL;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                                        public final String getParams() {
                                            return this.LJJIJL;
                                        }
                                    };
                                    this.LIZIZ = "bridgeCall.id";
                                }
                            };
                            Map<String, Object> mapTransformPlatformDataToMap = HostXBridgeFinderUtil.LIZLLL.transformPlatformDataToMap(iDLXBridgeMethod.getClass(), params);
                            if (mapTransformPlatformDataToMap == null && (mapTransformPlatformDataToMap = ConvertUtils.INSTANCE.jsonToMap(params)) == null) {
                                mapTransformPlatformDataToMap = MapsKt__MapsKt.emptyMap();
                            }
                            iDLXBridgeMethod.realHandle(iBDXBridgeContext, mapTransformPlatformDataToMap, new IDLXBridgeMethod.Callback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.HostXBridgeFinderUtil$findHostXBridge$1$handle$1$2
                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback
                                public final void invoke(Map<String, ? extends Object> data) {
                                    Integer num;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Object obj = data.get("code");
                                    String str = null;
                                    if (obj instanceof Integer) {
                                        num = (Integer) obj;
                                    } else {
                                        num = null;
                                    }
                                    Object obj2 = data.get("msg");
                                    if (obj2 instanceof String) {
                                        str = (String) obj2;
                                    }
                                    if (str == null) {
                                        str = "";
                                    }
                                    if (num != null) {
                                        if (num.intValue() == 1) {
                                            IJSBCallback iJSBCallback2 = iJSBCallback;
                                            if (iJSBCallback2 != null) {
                                                iJSBCallback2.onSuccess(KtSafeMethodExtensionKt.safeToJson(data));
                                                return;
                                            }
                                            return;
                                        }
                                        if (num.intValue() == 0) {
                                            IJSBCallback iJSBCallback3 = iJSBCallback;
                                            if (iJSBCallback3 == null) {
                                                return;
                                            }
                                            iJSBCallback3.onFailed(str, KtSafeMethodExtensionKt.safeToJson(data));
                                            return;
                                        }
                                    }
                                    IJSBCallback iJSBCallback4 = iJSBCallback;
                                    if (iJSBCallback4 == null) {
                                        return;
                                    }
                                    iJSBCallback4.onFailed("", KtSafeMethodExtensionKt.safeToJson(data));
                                }
                            });
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.cai.sd.inf1.ba.im.js.xb.ut.HostXBridgeFinderUtil$findHostXBridge$1", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                };
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IXBridgeHelper
            public final void invokeCJPayXBridge(Context context, String methodName, JSONObject params, IJSBCallback callback) throws SecurityException {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                CJPayXBridge.LIZ(context, methodName, params, callback);
            }
        };
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ContainerService
    public final WebResourceResponse getXPayPrefetchResWebResourceResponse(String sourceUrl) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        XPayPrefetchResMethod.j.getClass();
        try {
            String strLIZIZ = CJSchemaExtensionKt.LIZIZ(sourceUrl);
            HashMap<String, WebResourceResponse> map = XPayPrefetchResMethod.l;
            WebResourceResponse webResourceResponseRemove = map.remove(sourceUrl);
            if (webResourceResponseRemove == null) {
                WebResourceResponse webResourceResponseRemove2 = map.remove(strLIZIZ);
                if (webResourceResponseRemove2 == null) {
                    WebResourceResponse webResourceResponseLIZ = XPayPrefetchResMethod.Companion.LIZ(sourceUrl);
                    if (webResourceResponseLIZ == null) {
                        return XPayPrefetchResMethod.Companion.LIZ(strLIZIZ);
                    }
                    return webResourceResponseLIZ;
                }
                return webResourceResponseRemove2;
            }
            return webResourceResponseRemove;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.br.xpa3", "gweres2res1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
