package com.bytedance.sdk.xbridge.cn.network;

import X.AbstractC522420KUb;
import X.C0KTV;
import X.C0KYO;
import X.C0KYP;
import X.C1224980hsD;
import X.C1530300pof;
import X.InterfaceC522440KUd;
import X.InterfaceC523830KZm;
import Y.ACallableS50S0300000_12;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.monitorV2.entity.FetchError;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfig;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequest;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequestKt;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.ies.bullet.prefetchv2.PrefetchTask;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.network.XRequestMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.runtime.network.RequestMethod;
import com.bytedance.sdk.xbridge.cn.utils.UGLogger;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class XRequestMethod extends AbstractC522420KUb {

    public interface IRequestInterceptor {
        String addParamsToUrl(String str);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    public enum RequestMethodType {
        GET(FetchV3Method.METHOD_GET),
        POST("post"),
        PUT("put"),
        DELETE("delete"),
        UNSUPPORTED("unsupported");

        public static final C0KYP Companion = new Object() { // from class: X.0KYP
        };
        public final String method;

        public final String getMethod() {
            return this.method;
        }

        RequestMethodType(String str) {
            this.method = str;
        }
    }

    public final ExecutorService LIZ(IBDXBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        XBaseRuntime.INSTANCE.getClass();
        ExecutorService normalThreadExecutor = XBaseRuntime.LIZIZ().getNormalThreadExecutor();
        if (normalThreadExecutor == null) {
            ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
            Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
            return normalExecutor;
        }
        return normalThreadExecutor;
    }

    public final void LIZJ(String str, IBDXBridgeContext iBDXBridgeContext, long j) {
        if (XBridge.INSTANCE.getConfig().LIZ) {
            String str2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("x.request about ");
            sb.append(str);
            sb.append(" consume ：");
            sb.append(System.currentTimeMillis() - j);
            XBridge.log(str2, StringBuilderCache.release(sb), "BridgeProcessing", iBDXBridgeContext.getContainerID());
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final void handle(final InterfaceC522440KUd params, final IBDXBridgeContext bridgeContext, final CompletionBlock callback) {
        Context applicationContext;
        String bid;
        RequestMethodType requestMethodTypeValueOf;
        int iIntValue;
        JSONObject jSONObject;
        IBulletContainer iBulletContainer;
        IKitViewService kitView;
        IServiceToken context;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Boolean usePrefetch = params.getUsePrefetch();
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity != null) {
            applicationContext = ownerActivity.getApplicationContext();
        } else {
            applicationContext = null;
        }
        final ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
        if (contextProviderFactory != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (kitView = iBulletContainer.getKitView()) != null && (context = kitView.getContext()) != null) {
            bid = context.getBid();
        } else {
            bid = null;
        }
        boolean zBooleanValue = false;
        boolean zEquals$default = StringsKt__StringsJVMKt.equals$default(bid, "miniapp", false, 2, null);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(usePrefetch, bool) && (applicationContext != null || zEquals$default)) {
            if (params.getBody() instanceof Map) {
                Object body = params.getBody();
                Intrinsics.checkNotNull(body, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                jSONObject = new JSONObject((Map) body);
            } else {
                jSONObject = new JSONObject();
            }
            String url = params.getUrl();
            String method = params.getMethod();
            Map<String, String> stringMap = PrefetchRequestKt.toStringMap(params.getHeader());
            Map<String, String> stringMap2 = PrefetchRequestKt.toStringMap(params.getParams());
            boolean addCommonParams = params.getAddCommonParams();
            Boolean boolIsCustomizedCookie = params.isCustomizedCookie();
            if (boolIsCustomizedCookie != null) {
                zBooleanValue = boolIsCustomizedCookie.booleanValue();
            }
            PrefetchRequest prefetchRequest = new PrefetchRequest(url, method, stringMap, stringMap2, jSONObject, addCommonParams, zBooleanValue, Intrinsics.areEqual((Object) params.getStreamLoadType(), (Object) 1), 1024);
            PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
            final PrefetchResult cacheByRequest = prefetchV2.getCacheByRequest(prefetchRequest);
            if (Intrinsics.areEqual((Object) params.getStreamLoadType(), (Object) 1)) {
                if (cacheByRequest != null && cacheByRequest.LJIIIIZZ != null && cacheByRequest.LJIIIZ) {
                    if (params.getStreamSessionId() == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "streamSessionId is null", null, 4, null);
                        return;
                    }
                    Task.callInBackground(new ACallableS50S0300000_12(cacheByRequest, params, bridgeContext, 0));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, C0KTV.LIZ(cacheByRequest, 2), null, 2, null);
                    LJ(contextProviderFactory, params.getUrl(), true, 2, "hit cache", System.currentTimeMillis() - jCurrentTimeMillis, cacheByRequest.LJII);
                    return;
                }
                HybridLogger.INSTANCE.e("XPrefetch", "not use cache pipedInputStream", null, null);
            } else if (cacheByRequest != null) {
                CompletionBlock.DefaultImpls.onSuccess$default(callback, C0KTV.LIZ(cacheByRequest, 2), null, 2, null);
                LJ(contextProviderFactory, params.getUrl(), true, 2, "hit cache", System.currentTimeMillis() - jCurrentTimeMillis, cacheByRequest.LJII);
                return;
            }
            PrefetchTask runningPrefetchTask = prefetchV2.getRunningPrefetchTask(prefetchRequest);
            if (runningPrefetchTask != null) {
                if (Intrinsics.areEqual((Object) params.getStreamLoadType(), (Object) 1)) {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    runningPrefetchTask.observe(new InterfaceC523830KZm() { // from class: X.0KTT
                        @Override // X.InterfaceC523830KZm
                        public final void LIZ(PrefetchRequest request, PrefetchResult result) {
                            Intrinsics.checkNotNullParameter(request, "request");
                            Intrinsics.checkNotNullParameter(result, "result");
                            Ref.IntRef intRef2 = intRef;
                            C0KTS c0kts = C0KTS.LIZ;
                            String streamSessionId = params.getStreamSessionId();
                            Intrinsics.checkNotNull(streamSessionId);
                            intRef2.element = c0kts.LIZ(streamSessionId, intRef.element, bridgeContext, result);
                            if (!booleanRef.element) {
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, C0KTV.LIZ(result, 1), null, 2, null);
                                booleanRef.element = true;
                            }
                        }

                        @Override // X.InterfaceC523830KZm
                        public final void LIZIZ(PrefetchRequest request, PrefetchResult result) {
                            Intrinsics.checkNotNullParameter(request, "request");
                            Intrinsics.checkNotNullParameter(result, "result");
                            Ref.IntRef intRef2 = intRef;
                            C0KTS c0kts = C0KTS.LIZ;
                            String streamSessionId = params.getStreamSessionId();
                            Intrinsics.checkNotNull(streamSessionId);
                            intRef2.element = c0kts.LIZ(streamSessionId, intRef.element, bridgeContext, result);
                            if (!booleanRef.element) {
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, C0KTV.LIZ(result, 1), null, 2, null);
                                booleanRef.element = true;
                            }
                        }

                        @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchTask.Callback
                        public final void onSuccess(PrefetchRequest request, PrefetchResult result) {
                            Intrinsics.checkNotNullParameter(request, "request");
                            Intrinsics.checkNotNullParameter(result, "result");
                            C0KTS c0kts = C0KTS.LIZ;
                            String streamSessionId = params.getStreamSessionId();
                            Intrinsics.checkNotNull(streamSessionId);
                            c0kts.LIZ(streamSessionId, intRef.element, bridgeContext, result);
                            if (!booleanRef.element) {
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, C0KTV.LIZ(result, 1), null, 2, null);
                                booleanRef.element = true;
                            }
                        }

                        @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchTask.Callback
                        public final void onFailure(PrefetchRequest request, Throwable throwable) throws JSONException {
                            Integer num;
                            Intrinsics.checkNotNullParameter(request, "request");
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("task observe failed, error: ");
                            sb.append(throwable.getMessage());
                            hybridLogger.e("XPrefetch", StringBuilderCache.release(sb), null, null);
                            String sessionId = params.getStreamSessionId();
                            Intrinsics.checkNotNull(sessionId);
                            IBDXBridgeContext bridgeContext2 = bridgeContext;
                            PrefetchResult prefetchResult = cacheByRequest;
                            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("streamLoadType", 1);
                            linkedHashMap.put("stage", "complete");
                            linkedHashMap.put("streamSessionId", sessionId);
                            linkedHashMap.put("dataType", "base64");
                            int iIntValue2 = 0;
                            linkedHashMap.put("clientCode", 0);
                            if (prefetchResult != null && (num = prefetchResult.LIZ) != null) {
                                iIntValue2 = num.intValue();
                            }
                            linkedHashMap.put("httpCode", Integer.valueOf(iIntValue2));
                            String message = throwable.getMessage();
                            if (message == null) {
                                message = "un known error";
                            }
                            linkedHashMap.put("msg", message);
                            bridgeContext2.sendEvent("x.requestChunkData", linkedHashMap);
                            CompletionBlock<C0KPH> completionBlock = callback;
                            String string = throwable.toString();
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KPH.class));
                            C0KPH c0kph = (C0KPH) xBaseModelCreateXModel;
                            c0kph.setHttpCode(-408);
                            c0kph.setClientCode(c0kph.getClientCode());
                            c0kph.setPrefetchStatus(1);
                            c0kph.setRawResponse(c0kph.getRawResponse());
                            completionBlock.onFailure(-688, string, (XBaseResultModel) xBaseModelCreateXModel);
                            XRequestMethod xRequestMethod = this;
                            ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                            String url2 = params.getUrl();
                            String string2 = throwable.toString();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            String str = request.LJIIL;
                            xRequestMethod.getClass();
                            XRequestMethod.LJ(contextProviderFactory2, url2, false, 1, string2, jCurrentTimeMillis2, str);
                        }
                    });
                    return;
                }
                runningPrefetchTask.observe(new PrefetchTask.Callback() { // from class: X.0KTU
                    @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchTask.Callback
                    public final void onSuccess(PrefetchRequest request, PrefetchResult result) throws JSONException {
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(result, "result");
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, C0KTV.LIZ(result, 1), null, 2, null);
                        XRequestMethod xRequestMethod = this;
                        ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                        String url2 = params.getUrl();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        String str = result.LJII;
                        xRequestMethod.getClass();
                        XRequestMethod.LJ(contextProviderFactory2, url2, true, 1, "hit pending success", jCurrentTimeMillis2, str);
                    }

                    @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchTask.Callback
                    public final void onFailure(PrefetchRequest request, Throwable throwable) throws JSONException {
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        CompletionBlock<C0KPH> completionBlock = callback;
                        String string = throwable.toString();
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KPH.class));
                        C0KPH c0kph = (C0KPH) xBaseModelCreateXModel;
                        c0kph.setHttpCode(-408);
                        c0kph.setClientCode(c0kph.getClientCode());
                        c0kph.setPrefetchStatus(1);
                        c0kph.setRawResponse(c0kph.getRawResponse());
                        completionBlock.onFailure(-688, string, (XBaseResultModel) xBaseModelCreateXModel);
                        XRequestMethod xRequestMethod = this;
                        ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                        String url2 = params.getUrl();
                        String string2 = throwable.toString();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        String str = request.LJIIL;
                        xRequestMethod.getClass();
                        XRequestMethod.LJ(contextProviderFactory2, url2, false, 1, string2, jCurrentTimeMillis2, str);
                    }
                });
                return;
            }
        }
        if (Intrinsics.areEqual(usePrefetch, bool)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("未命中prefetch，请检查bridge请求参数跟配置是否匹配: ");
            sb.append(params.getUrl());
            C1530300pof.LIZIZ(StringBuilderCache.release(sb));
            Task.callInBackground(new Callable() { // from class: X.0KYf
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    String str;
                    IBulletContainer iBulletContainer2;
                    BulletContext bulletContext;
                    String sessionId;
                    ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                    PrefetchConfig prefetchConfig = null;
                    if (contextProviderFactory2 != null && (iBulletContainer2 = (IBulletContainer) contextProviderFactory2.provideInstance(IBulletContainer.class)) != null && (bulletContext = iBulletContainer2.getBulletContext()) != null && (sessionId = bulletContext.getSessionId()) != null) {
                        prefetchConfig = C523520KYh.LIZ(sessionId).LIZ;
                    }
                    XRequestMethod xRequestMethod = this;
                    ContextProviderFactory contextProviderFactory3 = contextProviderFactory;
                    String url2 = params.getUrl();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (prefetchConfig == null || (str = prefetchConfig.LIZIZ) == null) {
                        str = "unknown";
                    }
                    xRequestMethod.getClass();
                    XRequestMethod.LJ(contextProviderFactory3, url2, false, 0, "prefetch missed", jCurrentTimeMillis2, str);
                    return Unit.INSTANCE;
                }
            });
        }
        C0KYP c0kyp = RequestMethodType.Companion;
        String method2 = params.getMethod();
        c0kyp.getClass();
        if (method2 != null) {
            try {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String upperCase = method2.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                requestMethodTypeValueOf = RequestMethodType.valueOf(upperCase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.n.xre14", "gremettybna", "java/lang/Exception", ProfileManager.VERSION);
                requestMethodTypeValueOf = RequestMethodType.UNSUPPORTED;
            }
        } else {
            requestMethodTypeValueOf = RequestMethodType.UNSUPPORTED;
        }
        final PlatformType platformType = bridgeContext.getPlatformType();
        if (requestMethodTypeValueOf == RequestMethodType.UNSUPPORTED) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Illegal method ");
            sb2.append(params.getMethod());
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb2), null, 4, null);
            return;
        }
        final Map<String, Object> header = params.getHeader();
        final Object body2 = params.getBody();
        final String bodyType = params.getBodyType();
        final Map<String, Object> params2 = params.getParams();
        Number maxLength = params.getMaxLength();
        if (maxLength != null) {
            iIntValue = maxLength.intValue();
        } else {
            iIntValue = -1;
        }
        if (TextUtils.isEmpty(params.getUrl())) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "url is empty", null, 4, null);
            return;
        }
        if (iIntValue > 10485760) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("maxLength too large: ");
            sb3.append(iIntValue);
            sb3.append(", exceed max size 10MB, maybe cause oom");
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb3), null, 4, null);
            return;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        final RequestMethodType requestMethodType = requestMethodTypeValueOf;
        final int i = iIntValue;
        LIZ(bridgeContext).execute(new Runnable() { // from class: X.0KYR
            public CallbackRunnable _d_p;

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Type inference failed for: r13v0, types: [X.01Yw, X.0KRf] */
            /* JADX WARN: Type inference failed for: r3v6, types: [X.0KTP] */
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                String targetUrl;
                IHostNetworkDepend hostNetworkDepend;
                JSONObject jSONObject2;
                boolean zBooleanValue2;
                JSONObject jSONObject3;
                boolean zBooleanValue3;
                boolean zBooleanValue4;
                boolean zBooleanValue5;
                IContextProvider provider;
                XRequestMethod.IRequestInterceptor iRequestInterceptor;
                C0KYS c0kys = C0KYS.LIZ;
                Map<String, Object> map = header;
                c0kys.getClass();
                final LinkedHashMap<String, String> linkedHashMapLJFF = C0KYS.LJFF(map);
                if (linkedHashMapLJFF.containsKey("content-type")) {
                    str = linkedHashMapLJFF.get("content-type");
                } else if (linkedHashMapLJFF.containsKey("Content-Type")) {
                    str = linkedHashMapLJFF.get("Content-Type");
                } else {
                    str = null;
                }
                C0KYS.LIZIZ(linkedHashMapLJFF, bridgeContext);
                ContextProviderFactory contextProviderFactory2 = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory2 != null && (provider = contextProviderFactory2.getProvider(XRequestMethod.IRequestInterceptor.class)) != null && (iRequestInterceptor = (XRequestMethod.IRequestInterceptor) provider.provideInstance()) != null) {
                    String strAddParamsToUrl = iRequestInterceptor.addParamsToUrl(params.getUrl());
                    if (strAddParamsToUrl == null) {
                        strAddParamsToUrl = params.getUrl();
                    }
                    targetUrl = C0KYS.LIZ(strAddParamsToUrl, params2, platformType, params.getAddCommonParams());
                } else {
                    targetUrl = C0KYS.LIZ(params.getUrl(), params2, platformType, params.getAddCommonParams());
                }
                ?? r13 = new InterfaceC395501Yw(jCurrentTimeMillis2, params, this, bridgeContext, callback) { // from class: X.0KRf
                    public final String LIZ;
                    public final String LIZIZ;
                    public final /* synthetic */ InterfaceC522440KUd LIZJ;
                    public final /* synthetic */ XRequestMethod LIZLLL;
                    public final /* synthetic */ IBDXBridgeContext LJ;
                    public final /* synthetic */ long LJFF;
                    public final /* synthetic */ CompletionBlock<C0KPH> LJI;

                    @Override // X.InterfaceC395501Yw
                    public final void LIZJ(Integer num, LinkedHashMap<String, String> linkedHashMap, Throwable throwable, int i2) {
                        int statusCode;
                        int iIntValue2;
                        String str2;
                        int iIntValue3;
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        this.LIZLLL.LIZJ(this.LIZJ.getUrl(), this.LJ, this.LJFF);
                        if (throwable instanceof NetworkNotAvailabeException) {
                            statusCode = -1001;
                        } else if (throwable instanceof HttpResponseException) {
                            statusCode = ((HttpResponseException) throwable).getStatusCode();
                        } else if (throwable instanceof CronetIOException) {
                            statusCode = ((CronetIOException) throwable).getStatusCode();
                        } else {
                            statusCode = 0;
                        }
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = -408;
                        }
                        if (linkedHashMap != null) {
                            str2 = linkedHashMap.get("x-tt-logid");
                        } else {
                            str2 = null;
                        }
                        int i3 = iIntValue2;
                        this.LIZLLL.LIZLLL(this.LJ, this.LIZ, this.LIZIZ, i3, statusCode, throwable.toString(), 0, null, str2);
                        CompletionBlock<C0KPH> completionBlock = this.LJI;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Request failed, httpCode: ");
                        sb4.append(i3);
                        sb4.append(", clientCode:");
                        sb4.append(i2);
                        sb4.append(", message: ");
                        sb4.append(throwable);
                        String strRelease = StringBuilderCache.release(sb4);
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KPH.class));
                        C0KPH c0kph = (C0KPH) xBaseModelCreateXModel;
                        c0kph.setPrefetchStatus(0);
                        c0kph.setHttpCode(Integer.valueOf(i3));
                        c0kph.setClientCode(Integer.valueOf(i2));
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        if (num != null) {
                            iIntValue3 = num.intValue();
                        } else {
                            iIntValue3 = -408;
                        }
                        linkedHashMap2.put("errCode", Integer.valueOf(iIntValue3));
                        String message = throwable.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        linkedHashMap2.put("message", message);
                        linkedHashMap2.put("prompts", "");
                        if (str2 == null) {
                            str2 = "";
                        }
                        linkedHashMap2.put("_Header_RequestID", str2);
                        c0kph.setResponse(XBridgeKTXKt.assignX(linkedHashMap2));
                        completionBlock.onFailure(statusCode, strRelease, (XBaseResultModel) xBaseModelCreateXModel);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:3:0x0030, B:13:0x0058, B:15:0x005e, B:17:0x0066, B:19:0x006c, B:23:0x0080, B:26:0x0088, B:32:0x00b8, B:35:0x00c1, B:38:0x00c9, B:40:0x00d5, B:41:0x00e0, B:43:0x00ec, B:45:0x00f2, B:27:0x008d, B:29:0x0099, B:30:0x00a8, B:8:0x003c, B:10:0x0044, B:12:0x004a), top: B:72:0x0030 }] */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:3:0x0030, B:13:0x0058, B:15:0x005e, B:17:0x0066, B:19:0x006c, B:23:0x0080, B:26:0x0088, B:32:0x00b8, B:35:0x00c1, B:38:0x00c9, B:40:0x00d5, B:41:0x00e0, B:43:0x00ec, B:45:0x00f2, B:27:0x008d, B:29:0x0099, B:30:0x00a8, B:8:0x003c, B:10:0x0044, B:12:0x004a), top: B:72:0x0030 }] */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x0146  */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x0172 A[Catch: all -> 0x019b, LOOP:0: B:61:0x016c->B:63:0x0172, LOOP_END, TryCatch #2 {all -> 0x019b, blocks: (B:60:0x015e, B:61:0x016c, B:63:0x0172, B:67:0x0190), top: B:76:0x015e }] */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x018e  */
                    @Override // X.InterfaceC395501Yw
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(org.json.JSONObject r28, java.util.LinkedHashMap<java.lang.String, java.lang.String> r29, java.lang.Integer r30, int r31) {
                        /*
                            Method dump skipped, instructions count: 423
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C521680KRf.LIZ(org.json.JSONObject, java.util.LinkedHashMap, java.lang.Integer, int):void");
                    }

                    {
                        this.LIZJ = interfaceC522440KUd;
                        this.LIZLLL = xRequestMethod;
                        this.LJ = iBDXBridgeContext;
                        this.LJI = completionBlock;
                        this.LIZ = interfaceC522440KUd.getMethod();
                        this.LIZIZ = interfaceC522440KUd.getUrl();
                    }

                    @Override // X.InterfaceC395501Yw
                    public final Unit LIZIZ(JSONObject body3, LinkedHashMap<String, String> responseHeader, String rawResponse, Throwable throwable, Integer num, int i2) {
                        int iIntValue2;
                        Integer num2 = num;
                        Intrinsics.checkNotNullParameter(body3, "body");
                        Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        String str2 = responseHeader.get("x-tt-logid");
                        this.LIZLLL.LIZJ(this.LIZJ.getUrl(), this.LJ, this.LJFF);
                        XRequestMethod xRequestMethod = this.LIZLLL;
                        IBDXBridgeContext iBDXBridgeContext = this.LJ;
                        String str3 = this.LIZ;
                        String str4 = this.LIZIZ;
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = -1;
                        }
                        xRequestMethod.LIZLLL(iBDXBridgeContext, str3, str4, iIntValue2, 0, throwable.toString(), 0, null, str2);
                        CompletionBlock<C0KPH> completionBlock = this.LJI;
                        String string = throwable.toString();
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KPH.class));
                        C0KPH c0kph = (C0KPH) xBaseModelCreateXModel;
                        if (num2 == null) {
                            num2 = -1;
                        }
                        c0kph.setHttpCode(num2);
                        c0kph.setClientCode(Integer.valueOf(i2));
                        c0kph.setPrefetchStatus(0);
                        c0kph.setHeader(responseHeader);
                        try {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<String> itKeys = body3.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "body.keys()");
                            while (itKeys.hasNext()) {
                                String key = itKeys.next();
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                Object obj = body3.get(key);
                                Intrinsics.checkNotNullExpressionValue(obj, "body.get(key)");
                                linkedHashMap.put(key, obj);
                            }
                            if (str2 == null) {
                                str2 = "";
                            }
                            linkedHashMap.put("_Header_RequestID", str2);
                            c0kph.setResponse(XBridgeKTXKt.assignX(linkedHashMap));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.n.XRequestMethod$handle$5$responseCallback$1", "onParsingFailed", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        c0kph.setRawResponse(rawResponse);
                        completionBlock.onFailure(0, string, (XBaseResultModel) xBaseModelCreateXModel);
                        return Unit.INSTANCE;
                    }
                };
                final XRequestMethod xRequestMethod = this;
                final InterfaceC522440KUd interfaceC522440KUd = params;
                final IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                final long j = jCurrentTimeMillis2;
                final CompletionBlock<C0KPH> completionBlock = callback;
                C0KTW c0ktw = new C0KTW() { // from class: X.0KQw
                    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc A[Catch: IOException -> 0x0105, TryCatch #9 {IOException -> 0x0105, blocks: (B:33:0x00ae, B:55:0x00f7, B:57:0x00fc, B:59:0x0101), top: B:81:0x0061 }] */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x0101 A[Catch: IOException -> 0x0105, TryCatch #9 {IOException -> 0x0105, blocks: (B:33:0x00ae, B:55:0x00f7, B:57:0x00fc, B:59:0x0101), top: B:81:0x0061 }] */
                    /* JADX WARN: Removed duplicated region for block: B:68:0x0117 A[Catch: IOException -> 0x0120, TryCatch #13 {IOException -> 0x0120, blocks: (B:66:0x0112, B:68:0x0117, B:70:0x011c), top: B:82:0x0112 }] */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x011c A[Catch: IOException -> 0x0120, TRY_LEAVE, TryCatch #13 {IOException -> 0x0120, blocks: (B:66:0x0112, B:68:0x0117, B:70:0x011c), top: B:82:0x0112 }] */
                    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
                    @Override // X.C0KTW
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C0KTM r20) throws java.lang.Throwable {
                        /*
                            Method dump skipped, instructions count: 296
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C521590KQw.LIZ(X.0KTM):void");
                    }
                };
                final ?? r3 = new C0KTW() { // from class: X.0KTP
                    /* JADX WARN: Removed duplicated region for block: B:94:0x01f5 A[Catch: IOException -> 0x01f9, TRY_LEAVE, TryCatch #1 {IOException -> 0x01f9, blocks: (B:92:0x01f0, B:94:0x01f5), top: B:101:0x01f0 }] */
                    @Override // X.C0KTW
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C0KTM r29) throws java.lang.Throwable {
                        /*
                            Method dump skipped, instructions count: 521
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0KTP.LIZ(X.0KTM):void");
                    }
                };
                if (C0KVJ.LIZLLL() != null) {
                    hostNetworkDepend = C0KVJ.LIZLLL();
                    Intrinsics.checkNotNull(hostNetworkDepend);
                } else if (params.getAddCommonParams()) {
                    hostNetworkDepend = C0KVJ.LIZJ();
                } else {
                    hostNetworkDepend = C0KVJ.LJFF();
                }
                UGLogger.Context context2 = new UGLogger.Context();
                context2.pushStage("session_id", bridgeContext.getContainerID());
                UGLogger.INSTANCE.i("BulletSdk", "x.request do request by net depend", "BridgeProcessing", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("method", requestMethodType.getMethod())), context2);
                String method3 = requestMethodType.getMethod();
                switch (method3.hashCode()) {
                    case -1335458389:
                        if (method3.equals("delete")) {
                            boolean addCommonParams2 = params.getAddCommonParams();
                            Boolean boolIsCustomizedCookie2 = params.isCustomizedCookie();
                            if (boolIsCustomizedCookie2 != null) {
                                zBooleanValue5 = boolIsCustomizedCookie2.booleanValue();
                            } else {
                                zBooleanValue5 = false;
                            }
                            int i2 = i;
                            Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
                            Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
                            C0KYT c0kyt = new C0KYT(targetUrl);
                            c0kyt.LIZIZ = linkedHashMapLJFF;
                            c0kyt.LIZJ = addCommonParams2;
                            c0kyt.LJIIJ = zBooleanValue5;
                            c0kyt.LJIIJJI = i2;
                            C1295480jhv c1295480jhv = C1295480jhv.LIZ;
                            RequestMethod requestMethod = RequestMethod.DELETE;
                            c1295480jhv.getClass();
                            C0KYS.LJIIIZ(C1295480jhv.LJFF(requestMethod, c0kyt, hostNetworkDepend), r13);
                            break;
                        }
                        break;
                    case 102230:
                        if (method3.equals(FetchV3Method.METHOD_GET)) {
                            if (Intrinsics.areEqual((Object) params.getStreamLoadType(), (Object) 1)) {
                                final InterfaceC522440KUd interfaceC522440KUd2 = params;
                                final String str2 = targetUrl;
                                final IHostNetworkDepend iHostNetworkDepend = hostNetworkDepend;
                                Task.callInBackground(new Callable() { // from class: X.0KUe
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        boolean zBooleanValue6;
                                        C0KYS c0kys2 = C0KYS.LIZ;
                                        String str3 = str2;
                                        LinkedHashMap<String, String> linkedHashMap = linkedHashMapLJFF;
                                        C0KTP c0ktp = r3;
                                        IHostNetworkDepend iHostNetworkDepend2 = iHostNetworkDepend;
                                        boolean addCommonParams3 = interfaceC522440KUd2.getAddCommonParams();
                                        Boolean boolIsCustomizedCookie3 = interfaceC522440KUd2.isCustomizedCookie();
                                        if (boolIsCustomizedCookie3 != null) {
                                            zBooleanValue6 = boolIsCustomizedCookie3.booleanValue();
                                        } else {
                                            zBooleanValue6 = false;
                                        }
                                        C0KYS.LIZLLL(c0kys2, str3, linkedHashMap, c0ktp, iHostNetworkDepend2, addCommonParams3, zBooleanValue6);
                                        return Unit.INSTANCE;
                                    }
                                });
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KPH.class)), null, 2, null);
                                break;
                            } else {
                                boolean addCommonParams3 = params.getAddCommonParams();
                                Boolean boolIsCustomizedCookie3 = params.isCustomizedCookie();
                                if (boolIsCustomizedCookie3 != null) {
                                    zBooleanValue4 = boolIsCustomizedCookie3.booleanValue();
                                } else {
                                    zBooleanValue4 = false;
                                }
                                C0KYS.LJII(targetUrl, linkedHashMapLJFF, r13, hostNetworkDepend, addCommonParams3, zBooleanValue4, i);
                                break;
                            }
                        }
                        break;
                    case 111375:
                        if (method3.equals("put")) {
                            Object obj = body2;
                            if (obj != null && (obj instanceof Map)) {
                                jSONObject3 = new JSONObject((Map) body2);
                            } else {
                                jSONObject3 = new JSONObject();
                            }
                            if (str == null) {
                                str = "application/x-www-form-urlencoded";
                            }
                            boolean addCommonParams4 = params.getAddCommonParams();
                            Boolean boolIsCustomizedCookie4 = params.isCustomizedCookie();
                            if (boolIsCustomizedCookie4 != null) {
                                zBooleanValue3 = boolIsCustomizedCookie4.booleanValue();
                            } else {
                                zBooleanValue3 = false;
                            }
                            int i3 = i;
                            Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
                            Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
                            C0KYT c0kyt2 = new C0KYT(targetUrl);
                            c0kyt2.LIZIZ = linkedHashMapLJFF;
                            c0kyt2.LJFF = str;
                            c0kyt2.LIZJ = addCommonParams4;
                            c0kyt2.LJIIJ = zBooleanValue3;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "postData.toString()");
                            Charset charsetForName = Charset.forName("UTF-8");
                            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            c0kyt2.LJ = bytes;
                            c0kyt2.LJIIJJI = i3;
                            C1295480jhv c1295480jhv2 = C1295480jhv.LIZ;
                            RequestMethod requestMethod2 = RequestMethod.PUT;
                            c1295480jhv2.getClass();
                            C0KYS.LJIIIZ(C1295480jhv.LJFF(requestMethod2, c0kyt2, hostNetworkDepend), r13);
                            break;
                        }
                        break;
                    case 3446944:
                        if (method3.equals("post")) {
                            if (str == null) {
                                str = "application/x-www-form-urlencoded";
                            }
                            linkedHashMapLJFF.put("Content-Type", str);
                            Object obj2 = body2;
                            if (obj2 instanceof String) {
                                if (Intrinsics.areEqual(bodyType, "base64")) {
                                    byte[] bArrDecode = Base64.decode((String) body2, 0);
                                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(body, Base64.DEFAULT)");
                                    boolean addCommonParams5 = params.getAddCommonParams();
                                    Boolean boolIsCustomizedCookie5 = params.isCustomizedCookie();
                                    if (boolIsCustomizedCookie5 != null) {
                                        zBooleanValue2 = boolIsCustomizedCookie5.booleanValue();
                                    } else {
                                        zBooleanValue2 = false;
                                    }
                                    Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
                                    Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
                                    try {
                                        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                                        linkedHashMap.putAll(linkedHashMapLJFF);
                                        C0KYT c0kyt3 = new C0KYT(targetUrl);
                                        c0kyt3.LIZIZ = linkedHashMap;
                                        c0kyt3.LJFF = str;
                                        c0kyt3.LIZJ = addCommonParams5;
                                        c0kyt3.LJIIJ = zBooleanValue2;
                                        c0kyt3.LJ = bArrDecode;
                                        C1295480jhv c1295480jhv3 = C1295480jhv.LIZ;
                                        RequestMethod requestMethod3 = RequestMethod.POST;
                                        c1295480jhv3.getClass();
                                        c0ktw.LIZ(C1295480jhv.LJ(requestMethod3, c0kyt3, hostNetworkDepend));
                                        break;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ru.ut.xbr4", "po", "java/lang/Throwable", ProfileManager.VERSION);
                                        return;
                                    }
                                } else {
                                    boolean zBooleanValue6 = false;
                                    byte[] bytes2 = ((String) body2).getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                    boolean addCommonParams6 = params.getAddCommonParams();
                                    Boolean boolIsCustomizedCookie6 = params.isCustomizedCookie();
                                    if (boolIsCustomizedCookie6 != null) {
                                        zBooleanValue6 = boolIsCustomizedCookie6.booleanValue();
                                    }
                                    C0KYS.LJIILIIL(targetUrl, linkedHashMapLJFF, str, bytes2, r13, hostNetworkDepend, addCommonParams6, zBooleanValue6, i);
                                    break;
                                }
                            } else {
                                boolean zBooleanValue7 = false;
                                if (obj2 != null && (obj2 instanceof List)) {
                                    String string = new JSONArray((Collection) body2).toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "JSONArray(body).toString()");
                                    byte[] bytes3 = string.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                                    boolean addCommonParams7 = params.getAddCommonParams();
                                    Boolean boolIsCustomizedCookie7 = params.isCustomizedCookie();
                                    if (boolIsCustomizedCookie7 != null) {
                                        zBooleanValue7 = boolIsCustomizedCookie7.booleanValue();
                                    }
                                    C0KYS.LJIILIIL(targetUrl, linkedHashMapLJFF, str, bytes3, r13, hostNetworkDepend, addCommonParams7, zBooleanValue7, i);
                                    break;
                                } else {
                                    if (obj2 instanceof Map) {
                                        jSONObject2 = new JSONObject((Map) body2);
                                    } else {
                                        jSONObject2 = new JSONObject();
                                    }
                                    boolean addCommonParams8 = params.getAddCommonParams();
                                    Boolean boolIsCustomizedCookie8 = params.isCustomizedCookie();
                                    if (boolIsCustomizedCookie8 != null) {
                                        zBooleanValue7 = boolIsCustomizedCookie8.booleanValue();
                                    }
                                    C0KYS.LJIIL(targetUrl, linkedHashMapLJFF, str, jSONObject2, r13, hostNetworkDepend, addCommonParams8, zBooleanValue7, i);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
    }

    public static void LJ(ContextProviderFactory contextProviderFactory, String str, boolean z, int i, String str2, long j, String str3) throws JSONException {
        String bid;
        C1224980hsD uriIdentifier;
        String str4;
        IBulletContainer iBulletContainer;
        BulletContext bulletContext;
        IBulletContainer iBulletContainer2;
        BulletContext bulletContext2;
        if (contextProviderFactory == null || (iBulletContainer2 = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) == null || (bulletContext2 = iBulletContainer2.getBulletContext()) == null || (bid = bulletContext2.getBid()) == null) {
            bid = "default_bid";
        }
        if (contextProviderFactory != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (bulletContext = iBulletContainer.getBulletContext()) != null) {
            uriIdentifier = bulletContext.getUriIdentifier();
        } else {
            uriIdentifier = null;
        }
        C0KYO c0kyo = new C0KYO(bid, uriIdentifier, str, z, i, str2, j, str3);
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(c0kyo.LIZ, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_prefetch_data", null, null, null, null, Boolean.FALSE, null, null);
            reportInfo.setPageIdentifier(c0kyo.LIZIZ);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("prefetch_api", c0kyo.LIZJ);
            if (c0kyo.LIZLLL) {
                str4 = "success";
            } else {
                str4 = "fail";
            }
            jSONObject.put("prefetch_state", str4);
            jSONObject.put("prefetch_from", "bridge");
            jSONObject.put("prefetch_cached", c0kyo.LJ);
            jSONObject.put("prefetch_type", "v2");
            jSONObject.put("prefetch_error", c0kyo.LJFF);
            jSONObject.put("prefetch_config_from", c0kyo.LJII);
            reportInfo.setCategory(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", c0kyo.LJI);
            reportInfo.setMetrics(jSONObject2);
            iMonitorReportService.report(reportInfo);
        }
    }

    public final void LIZLLL(final IBDXBridgeContext iBDXBridgeContext, final String str, final String str2, final int i, final int i2, final String str3, final int i3, final String str4, final String str5) {
        LIZ(iBDXBridgeContext).execute(new Runnable() { // from class: X.0pjb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WebView webView;
                int i4 = C1152890fzw.LIZ[iBDXBridgeContext.getPlatformType().ordinal()];
                LynxView lynxView = null;
                if (i4 != 1) {
                    if (i4 == 2) {
                        View engineView = iBDXBridgeContext.getEngineView();
                        if ((engineView instanceof WebView) && (webView = (WebView) engineView) != null) {
                            String str6 = str;
                            String str7 = str2;
                            int i5 = i;
                            int i6 = i2;
                            String str8 = str3;
                            int i7 = i3;
                            String str9 = str4;
                            String str10 = str5;
                            IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
                            FetchError fetchError = new FetchError();
                            fetchError.method = str6;
                            fetchError.url = str7;
                            fetchError.LIZ = i5;
                            fetchError.requestErrorCode = i6;
                            fetchError.requestErrorMsg = str8;
                            fetchError.errorCode = i7;
                            fetchError.errorMessage = str9;
                            fetchError.LIZIZ = str10;
                            webViewMonitorHelper.handleFetchError(webView, fetchError);
                            return;
                        }
                        return;
                    }
                    return;
                }
                LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                View engineView2 = iBDXBridgeContext.getEngineView();
                if (engineView2 instanceof LynxView) {
                    lynxView = (LynxView) engineView2;
                }
                C1527170pjc c1527170pjc = new C1527170pjc();
                String str11 = str;
                String str12 = str2;
                int i8 = i;
                int i9 = i2;
                String str13 = str3;
                int i10 = i3;
                String str14 = str4;
                String str15 = str5;
                c1527170pjc.LIZ = str11;
                c1527170pjc.LIZIZ = str12;
                c1527170pjc.LIZJ = i8;
                c1527170pjc.LIZLLL = i9;
                c1527170pjc.LJ = str13;
                c1527170pjc.LJI = i10;
                c1527170pjc.LJFF = str14;
                c1527170pjc.LJII = str15;
                instance.LJI(lynxView, c1527170pjc);
            }
        });
    }
}
