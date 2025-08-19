package com.bytedance.forest;

import X.AbstractC1530570pp6;
import X.C1528640plz;
import X.C1529570pnU;
import X.C1529620pnZ;
import X.C1529630pna;
import X.C1529640pnb;
import X.C1530500poz;
import X.C1530520pp1;
import X.C1530540pp3;
import X.C1530550pp4;
import X.C1530670ppG;
import X.C1530850ppY;
import X.C1530940pph;
import X.C1540640q5L;
import X.RunnableC1530740ppN;
import android.app.Application;
import android.net.Uri;
import android.os.Handler;
import android.webkit.WebResourceResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.ResourceFetcherChain;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.interceptor.GlobalInterceptor;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.ForestEnvData;
import com.bytedance.forest.model.PreloadConfig;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceConfig;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.model.Status;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.postprocessor.ForestPostProcessor;
import com.bytedance.forest.postprocessor.PostProcessRequest;
import com.bytedance.forest.postprocessor.ProcessedData;
import com.bytedance.forest.postprocessor.ResourceProcessChain;
import com.bytedance.forest.preload.PreLoader;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.MemoryManager;
import com.bytedance.forest.utils.OfflineUtil;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.forest.utils.UriParserKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS109S0400000_31;
import kotlin.jvm.internal.ALambdaS11S1500000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class Forest {

    /* renamed from: app, reason: collision with root package name */
    public static Application f7525app;
    public static int cdnCacheDiskMaxAge;
    public static boolean enableKEVAOpt;
    public static ForestEnvData envData;
    public final Application application;
    public final ForestConfig config;
    public final GeckoXAdapter geckoXAdapter;
    public final MemoryManager memoryManager;
    public final Lazy preLoader$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 101));
    public final C1530550pp4 sessionManager;
    public static final Companion Companion = new Companion();
    public static final CopyOnWriteArrayList<WeakReference<Forest>> instanceRefs = new CopyOnWriteArrayList<>();

    @JvmStatic
    public static final void setCDNCacheDiskMaxAge(int i) {
        Companion.setCDNCacheDiskMaxAge(i);
    }

    @JvmStatic
    public static final void sweepCDNDiskCachedFiles() {
        Companion.sweepCDNDiskCachedFiles();
    }

    public final PreLoader getPreLoader() {
        return (PreLoader) this.preLoader$delegate.getValue();
    }

    public final void preload(String str, RequestParams requestParams) {
        preload$default(this, str, requestParams, false, null, null, 28, null);
    }

    public final void preload(String str, RequestParams requestParams, boolean z) {
        preload$default(this, str, requestParams, z, null, null, 24, null);
    }

    public final void preload(String str, RequestParams requestParams, boolean z, String str2) {
        preload$default(this, str, requestParams, z, str2, null, 16, null);
    }

    public static final class Companion {
        public final int getCdnCacheDiskMaxAge$forest_release() {
            return Forest.cdnCacheDiskMaxAge;
        }

        public final boolean getEnableKEVAOpt$forest_release() {
            return Forest.enableKEVAOpt;
        }

        public final ForestEnvData getEnvData$forest_release() {
            return Forest.envData;
        }

        public final CopyOnWriteArrayList<WeakReference<Forest>> getInstanceRefs() {
            return Forest.instanceRefs;
        }

        public final Application getApp() {
            Application application = Forest.f7525app;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException("app");
            }
            return application;
        }

        public final void onLowMemory() {
            Iterator<WeakReference<Forest>> it = getInstanceRefs().iterator();
            while (it.hasNext()) {
                Forest forest = it.next().get();
                if (forest != null) {
                    forest.onLowMemory();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x0142 A[PHI: r0
          0x0142: PHI (r0v19 java.util.Map<java.lang.String, java.lang.Object>) = (r0v14 java.util.Map<java.lang.String, java.lang.Object>), (r0v41 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:80:0x01e5, B:50:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void sweepCDNDiskCachedFiles() {
            /*
                Method dump skipped, instructions count: 530
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.Forest.Companion.sweepCDNDiskCachedFiles():void");
        }

        public final void injectEnv(ForestEnvData forestEnvData) {
            setEnvData$forest_release(forestEnvData);
        }

        public final void setApp(Application application) {
            Forest.f7525app = application;
        }

        @JvmStatic
        public final void setCDNCacheDiskMaxAge(int i) {
            setCdnCacheDiskMaxAge$forest_release(i);
        }

        public final void setCdnCacheDiskMaxAge$forest_release(int i) {
            Forest.cdnCacheDiskMaxAge = i;
        }

        public final void setEnableKEVAOpt$forest_release(boolean z) {
            Forest.enableKEVAOpt = z;
        }

        public final void setEnvData$forest_release(ForestEnvData forestEnvData) {
            Forest.envData = forestEnvData;
        }

        public final void setKEVAOptimize(boolean z) {
            setEnableKEVAOpt$forest_release(z);
        }

        @Deprecated(message = "Using instance scope check instead of global scope", replaceWith = @ReplaceWith(expression = "forest.isPreloaded(url)", imports = {}))
        public final boolean isPreloaded(String str) {
            return isPreloaded(str, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Deprecated(message = "Using instance scope check instead of global scope", replaceWith = @ReplaceWith(expression = "forest.isPreloaded(url)", imports = {}))
        public final boolean isPreloaded(String str, RequestParams requestParams) {
            Object objCreateFailure;
            Set<String> set;
            List listSplit$default;
            RequestParams requestParams2 = requestParams;
            C1529620pnZ c1529620pnZ = C1529630pna.LIZLLL;
            Scene scene = null;
            Object[] objArr = 0;
            if (requestParams2 == null) {
                requestParams2 = new RequestParams(scene, 1, objArr == true ? 1 : 0);
                try {
                    objCreateFailure = Uri.parse(str);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.for2.Forest$Companion", "isPreloaded", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Uri uri = (Uri) objCreateFailure;
                if (uri != null) {
                    String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "forest_key_include");
                    if (strSafeGetQueryParameter != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSafeGetQueryParameter, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (true ^ listSplit$default.isEmpty())) {
                        set = CollectionsKt___CollectionsKt.toSet(listSplit$default);
                    } else {
                        set = null;
                    }
                    requestParams2.LJIJJLI = set;
                    requestParams2.LJIL = Intrinsics.areEqual(uri.getQueryParameter("forest_key_ua_include"), ProfileManager.VERSION);
                }
            }
            c1529620pnZ.getClass();
            C1529630pna c1529630pnaLIZ = C1529620pnZ.LIZ(null, requestParams2, str);
            boolean zLIZJ = false;
            if (c1529630pnaLIZ != null) {
                Iterator<WeakReference<PreLoader>> it = PreLoader.LIZJ.iterator();
                while (it.hasNext()) {
                    PreLoader preLoader = it.next().get();
                    if (preLoader != null) {
                        zLIZJ |= preLoader.LIZJ(c1529630pnaLIZ);
                    }
                }
            }
            return zLIZJ;
        }
    }

    public final Application getApplication() {
        return this.application;
    }

    public final ForestConfig getConfig() {
        return this.config;
    }

    public final GeckoXAdapter getGeckoXAdapter() {
        return this.geckoXAdapter;
    }

    public final MemoryManager getMemoryManager$forest_release() {
        return this.memoryManager;
    }

    public final C1530550pp4 getSessionManager$forest_release() {
        return this.sessionManager;
    }

    public final void preload(final PreloadConfig preloadConfig, final String str, final String str2) {
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0pm1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:70:0x0150  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 340
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1528660pm1.run():void");
            }
        });
    }

    public final void preload(final String str, final RequestParams requestParams, JSONObject jSONObject, Function1<? super String, ? extends ForestPostProcessor<?>> function1) {
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0pnY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PreLoader preLoader = this.a.getPreLoader();
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                preLoader.LJ(str2, requestParams);
            }
        });
        if (jSONObject == null) {
            return;
        }
        PreloadType preloadType = requestParams.LJJIFFI == Scene.WEB_MAIN_DOCUMENT ? PreloadType.WEB : PreloadType.LYNX;
        jSONObject.remove("type");
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
        PreloadConfig preloadConfig = new PreloadConfig(preloadType, parseSubResourceConfig(jSONObject, UriParserKt.LIZ(uri), false, NetWorker.TTNet, requestParams.LJIJ, function1));
        Object obj = requestParams.LIZIZ().get("x-forest-preload-from");
        if (!(obj instanceof String)) {
            obj = null;
        }
        preloadConfig.LIZ = (String) obj;
        preloadConfig.LIZIZ = requestParams.LJIIIIZZ();
        preload(preloadConfig, requestParams.LJIIIZ, requestParams.LJIIJ);
    }

    @Deprecated(message = "use\nfun preload(\n        url: String?,\n        params: RequestParams,\n        subRes: JSONObject?,\n        postProcessorBuilder: PostProcessorBuilder? = null\n    )\ninstead")
    public final void preload(String str, JSONObject jSONObject, PreloadType preloadType) {
        preload(str, jSONObject, preloadType, null, null, null, null, null, 0, null);
    }

    @Deprecated(message = "use\nfun preload(\n        url: String?,\n        params: RequestParams,\n        subRes: JSONObject?,\n        postProcessorBuilder: PostProcessorBuilder? = null\n    )\ninstead")
    public final void preload(String str, JSONObject jSONObject, PreloadType preloadType, ForestPostProcessor<?> forestPostProcessor) {
        preload(str, jSONObject, preloadType, forestPostProcessor, null, null, null, null, 0, null);
    }

    @Deprecated(message = "use\nfun preload(\n        url: String?,\n        params: RequestParams,\n        subRes: JSONObject?,\n        postProcessorBuilder: PostProcessorBuilder? = null\n    )\ninstead")
    public final void preload(String str, JSONObject jSONObject, PreloadType preloadType, ForestPostProcessor<?> forestPostProcessor, String str2, String str3, String str4, String str5, int i, Function1<? super String, ? extends ForestPostProcessor<?>> function1) {
        if ((str == null || str.length() == 0) && jSONObject == null) {
            return;
        }
        if (str == null) {
            Intrinsics.throwNpe();
        }
        NetWorker netWorker = NetWorker.TTNet;
        ResourceConfig resourceConfig = new ResourceConfig(str, true, netWorker, (ForestPostProcessor) forestPostProcessor, 12);
        resourceConfig.setMaxAge(i);
        if (jSONObject != null) {
            jSONObject.remove("type");
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
        PreloadConfig preloadConfig = new PreloadConfig(resourceConfig, preloadType, parseSubResourceConfig(jSONObject, UriParserKt.LIZ(uri), false, netWorker, i, function1));
        preloadConfig.LIZ = str4;
        preloadConfig.LIZIZ = str5;
        preload(preloadConfig, str2, str3);
    }

    public final void preload(String str, RequestParams requestParams, boolean z, String str2, String str3, Function1<? super String, ? extends ForestPostProcessor<?>> function1) {
        ThreadUtils.LIZJ(new Forest$preload$task$1(this, str, requestParams, str2, str3, z, function1));
    }

    public final void onLowMemory() {
        MemoryManager memoryManager = this.memoryManager;
        memoryManager.LIZIZ.LIZ.evictAll();
        memoryManager.LIZ.LIZ.evictAll();
    }

    public final boolean isPreloaded(String str) {
        return isPreloaded(str, null);
    }

    public final void preload(PreloadConfig preloadConfig) {
        preload(preloadConfig, (String) null, (String) null);
    }

    public final <T> C1529640pnb<T> fetchSyncWithProcessor$forest_release(C1530520pp1<T> c1530520pp1) {
        Response response;
        Response responseFetchSync$forest_release = fetchSync$forest_release(c1530520pp1);
        if (!(responseFetchSync$forest_release instanceof C1529640pnb)) {
            response = null;
        } else {
            response = responseFetchSync$forest_release;
        }
        C1529640pnb<T> c1529640pnb = (C1529640pnb) response;
        if (c1529640pnb == null) {
            C1529640pnb<T> c1529640pnb2 = new C1529640pnb<>(responseFetchSync$forest_release, (ProcessedData) null);
            ErrorInfo errorInfo = c1529640pnb2.getErrorInfo();
            ErrorInfo.Type type = ErrorInfo.Type.PostProcess;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can not cast from ");
            sb.append(responseFetchSync$forest_release.getClass());
            sb.append(" to ");
            sb.append(C1529640pnb.class);
            errorInfo.LIZJ(type, 2, StringBuilderCache.release(sb));
            return c1529640pnb2;
        }
        return c1529640pnb;
    }

    public final String openSession(String str) {
        this.sessionManager.getClass();
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(System.currentTimeMillis()));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(UUID.randomUUID().toString());
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public final void closeSession(String str) {
        C1530550pp4 c1530550pp4 = this.sessionManager;
        synchronized (c1530550pp4.LIZ) {
            Iterator it = ((LinkedHashMap) c1530550pp4.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (Intrinsics.areEqual((String) ((Pair) entry.getKey()).getFirst(), str)) {
                    ((C1540640q5L) entry.getValue()).LIZJ();
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, com.bytedance.forest.model.Response] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final Response fetchSync$forest_release(RequestOperation requestOperation) {
        Response response;
        RequestParams requestParams = requestOperation.LIZ;
        C1530850ppY c1530850ppY = new C1530850ppY(this.application);
        c1530850ppY.LIZIZ(null, new String[]{"res_load_start", "res_load_internal_start"});
        C1530670ppG c1530670ppG = c1530850ppY.LJI;
        Object obj = requestParams.LIZIZ().get("rl_container_uuid");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = requestParams.LJIIIZ;
        }
        c1530670ppG.LIZIZ = str;
        C1530670ppG c1530670ppG2 = c1530850ppY.LJI;
        c1530670ppG2.LIZ = this.config.LIZIZ;
        c1530670ppG2.LIZJ = requestOperation.LIZIZ;
        C1530670ppG.LIZ(c1530670ppG2, 4, "fetchSync", "resource sync load start.", true, null, "res_load_start", 16);
        if (!requestParams.LJIIL) {
            C1529620pnZ c1529620pnZ = C1529630pna.LIZLLL;
            String str2 = requestOperation.LIZIZ;
            RequestParams requestParams2 = requestOperation.LIZ;
            c1529620pnZ.getClass();
            C1529630pna c1529630pnaLIZ = C1529620pnZ.LIZ(this, requestParams2, str2);
            c1530850ppY.LJI.LIZIZ(4, "preload", true, null, "", new ALambdaS862S0100000_31(c1529630pnaLIZ, 97));
            if (requestParams.LJIILIIL || getPreLoader().LIZJ(c1529630pnaLIZ)) {
                requestParams.LJIILIIL = true;
                C1530540pp3 c1530540pp3LIZIZ = getPreLoader().LIZIZ(c1529630pnaLIZ, requestParams.LJIILJJIL, c1530850ppY.LJI, this.memoryManager);
                if (c1530540pp3LIZIZ != null && (response = c1530540pp3LIZIZ.LIZ) != null && checkRequestReuseValid(response, requestParams, c1530850ppY)) {
                    Response responseReuseResponse = reuseResponse(response, c1530540pp3LIZIZ.LIZIZ, requestParams, c1530850ppY);
                    c1530850ppY.LIZIZ(null, new String[]{"res_load_finish"});
                    c1530850ppY.LJI.LIZIZ(4, "preload", true, null, "res_load_finish", new ALambdaS862S0100000_31(responseReuseResponse, 98));
                    c1530850ppY.LJI.LIZIZ(4, "preload", true, null, "res_load_finish", new ALambdaS862S0100000_31(response, 99));
                    GlobalInterceptor.INSTANCE.getClass();
                    GlobalInterceptor.LIZ(responseReuseResponse, c1530850ppY);
                    InternalReporter internalReporter = c1530850ppY.LIZ;
                    internalReporter.getClass();
                    ((Handler) ThreadUtils.LIZJ.getValue()).post(new RunnableC1530740ppN(internalReporter, responseReuseResponse));
                    return responseReuseResponse;
                }
                c1530850ppY.LJI.LIZIZ(4, "fetchSync", true, null, "preload_request_reused_failed", new ALambdaS556S0200000_31(c1530540pp3LIZIZ, requestParams, 6));
            }
        }
        GlobalInterceptor globalInterceptor = GlobalInterceptor.INSTANCE;
        String str3 = requestOperation.LIZIZ;
        RequestParams requestParams3 = requestOperation.LIZ;
        globalInterceptor.getClass();
        GlobalInterceptor.LIZIZ(str3, requestParams3);
        c1530850ppY.LIZIZ(null, new String[]{"init_start", "req_build_start"});
        Request requestLIZ = C1529570pnU.LIZ(this, requestOperation.LIZ, c1530850ppY, requestOperation.LIZIZ, false);
        c1530850ppY.LIZIZ(null, new String[]{"req_build_finish"});
        GlobalInterceptor.LIZJ(requestLIZ);
        C1530670ppG.LIZ(c1530850ppY.LJI, 4, "fetchSync", "start request", true, null, "req_build_finish", 16);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Response response2 = new Response(requestLIZ, c1530850ppY.LJI);
        ?? c1529640pnb = response2;
        if (requestLIZ instanceof PostProcessRequest) {
            c1529640pnb = new C1529640pnb(response2, (PostProcessRequest) requestLIZ);
        }
        objectRef.element = c1529640pnb;
        ResourceFetcherChain resourceFetcherChainLIZ = C1530500poz.LIZ(requestLIZ, c1529640pnb, new ResourceProcessChain(requestLIZ, c1530850ppY), c1530850ppY);
        requestOperation.LIZLLL = resourceFetcherChainLIZ;
        c1530850ppY.LIZIZ(null, new String[]{"init_finish"});
        resourceFetcherChainLIZ.LIZIZ(new ALambdaS504S0200000_31(c1530850ppY, objectRef, 14));
        requestOperation.LJ = Status.FINISHED;
        c1530850ppY.LJI.LIZIZ(4, "fetchSync", true, null, "res_load_internal_finish", new ALambdaS844S0100000_13(objectRef, 32));
        Set<Map.Entry<String, String>> setEntrySet = c1530850ppY.LJFF.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "context.cdnHeadersInfo.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map<String, Object> customParams = ((Response) objectRef.element).LJIILLIIL.getCustomParams();
            Object key = entry.getKey();
            Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
            Object value = entry.getValue();
            Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
            customParams.put(key, value);
        }
        InternalReporter internalReporter2 = c1530850ppY.LIZ;
        Response response3 = (Response) objectRef.element;
        internalReporter2.getClass();
        ((Handler) ThreadUtils.LIZJ.getValue()).post(new RunnableC1530740ppN(internalReporter2, response3));
        GlobalInterceptor globalInterceptor2 = GlobalInterceptor.INSTANCE;
        Response response4 = (Response) objectRef.element;
        globalInterceptor2.getClass();
        GlobalInterceptor.LIZ(response4, c1530850ppY);
        return (Response) objectRef.element;
    }

    public final void preload(PreloadConfig preloadConfig, String str) {
        preload(preloadConfig, str, (String) null);
    }

    private final boolean checkRequestValid(String str, RequestParams requestParams) {
        List<String> list;
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        if ((!loaderUtils.isNotNullOrEmpty(requestParams.getChannel()) || !loaderUtils.isNotNullOrEmpty(requestParams.getBundle())) && ((list = requestParams.LIZIZ) == null || list.isEmpty())) {
            if (!StringsKt__StringsKt.isBlank(str)) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
                if (!uri.isHierarchical()) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public Forest(Application application, ForestConfig forestConfig) {
        this.application = application;
        this.config = forestConfig;
        this.geckoXAdapter = new GeckoXAdapter(application, this);
        this.memoryManager = new MemoryManager(forestConfig.LIZJ, forestConfig.LIZLLL);
        f7525app = application;
        CopyOnWriteArrayList<WeakReference<Forest>> copyOnWriteArrayList = instanceRefs;
        if (copyOnWriteArrayList.isEmpty()) {
            List<String> list = OfflineUtil.LIZ;
            OfflineUtil.LIZ(application);
        }
        copyOnWriteArrayList.add(new WeakReference<>(this));
        this.sessionManager = new C1530550pp4(application);
    }

    public final RequestOperation createSyncRequest(String str, RequestParams requestParams) {
        C1530520pp1 c1530520pp1CreateSyncRequestWithProcessor;
        LogUtils logUtils = LogUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url:");
        sb.append(str);
        sb.append(" params:");
        sb.append(requestParams);
        String strRelease = StringBuilderCache.release(sb);
        logUtils.getClass();
        LogUtils.LIZ("createSyncRequest", strRelease, false, null, "", null);
        RequestParams requestParams2 = null;
        if (!checkRequestValid(str, requestParams)) {
            logUtils.e(null, "url is blank or no channel/bundle/prefix in params", null);
            return null;
        }
        if (requestParams instanceof C1528640plz) {
            requestParams2 = requestParams;
        }
        C1528640plz c1528640plz = (C1528640plz) requestParams2;
        if (c1528640plz != null && (c1530520pp1CreateSyncRequestWithProcessor = createSyncRequestWithProcessor(str, c1528640plz)) != null) {
            return c1530520pp1CreateSyncRequestWithProcessor;
        }
        return new RequestOperation(requestParams, str, this, null, Status.PENDING);
    }

    public final <T> C1530520pp1<T> createSyncRequestWithProcessor(final String str, final C1528640plz<T> c1528640plz) {
        LogUtils logUtils = LogUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url:");
        sb.append(str);
        sb.append(" params:");
        sb.append(c1528640plz);
        String strRelease = StringBuilderCache.release(sb);
        logUtils.getClass();
        LogUtils.LIZ("createSyncRequestWithProcessor", strRelease, false, null, "", null);
        if (!checkRequestValid(str, c1528640plz)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" is invalid and no channel/bundle/prefix in params");
            logUtils.e(null, StringBuilderCache.release(sb2), null);
            return null;
        }
        return (C1530520pp1<T>) new RequestOperation(c1528640plz, str, this) { // from class: X.0pp1
            @Override // com.bytedance.forest.model.RequestOperation
            public final Response execute() {
                if (this.LJ != Status.PENDING) {
                    return null;
                }
                this.LJ = Status.FETCHING;
                return this.LIZJ.fetchSyncWithProcessor$forest_release(this);
            }

            {
                Status status = Status.PENDING;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.bytedance.forest.model.Scene, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final boolean isPreloaded(String str, RequestParams requestParams) {
        Object objCreateFailure;
        List listSplit$default;
        RequestParams requestParams2 = requestParams;
        C1529620pnZ c1529620pnZ = C1529630pna.LIZLLL;
        if (requestParams2 == null) {
            ?? set = 0;
            set = 0;
            set = 0;
            requestParams2 = new RequestParams(set, 1, set);
            try {
                objCreateFailure = Uri.parse(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.Forest", "isPreloaded", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Uri uri = (Uri) objCreateFailure;
            if (uri != null) {
                String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "forest_key_include");
                if (strSafeGetQueryParameter != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSafeGetQueryParameter, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (true ^ listSplit$default.isEmpty())) {
                    set = CollectionsKt___CollectionsKt.toSet(listSplit$default);
                }
                requestParams2.LJIJJLI = set;
                requestParams2.LJIL = Intrinsics.areEqual(uri.getQueryParameter("forest_key_ua_include"), ProfileManager.VERSION);
            }
        }
        c1529620pnZ.getClass();
        C1529630pna c1529630pnaLIZ = C1529620pnZ.LIZ(this, requestParams2, str);
        if (c1529630pnaLIZ != null) {
            return getPreLoader().LIZJ(c1529630pnaLIZ);
        }
        return false;
    }

    public final void preload(String str, RequestParams requestParams, JSONObject jSONObject) {
        preload(str, requestParams, jSONObject, (Function1<? super String, ? extends ForestPostProcessor<?>>) null);
    }

    public final <T> RequestOperation fetchAsyncWithProcessor(String str, C1528640plz<T> c1528640plz, Function1<? super C1529640pnb<T>, Unit> function1) {
        return fetchResourceAsync(str, c1528640plz, new ALambdaS915S0100000_31(function1, 58));
    }

    public final void triggerCallback(final C1530850ppY c1530850ppY, final Function1<? super Response, Unit> function1, final Response response) {
        if (c1530850ppY.LIZIZ) {
            c1530850ppY.LIZIZ(null, new String[]{"res_callback_switch_thread_start"});
            ThreadUtils.LIZLLL(new Runnable() { // from class: X.0pp2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1530850ppY.LIZIZ(null, new String[]{"res_callback_switch_thread_finish", "res_load_finish", "callback_execute_start"});
                    function1.invoke(response);
                    c1530850ppY.LIZIZ(null, new String[]{"callback_execute_finish"});
                }
            });
        } else {
            c1530850ppY.LIZIZ(null, new String[]{"res_load_finish", "callback_execute_start"});
            function1.invoke(response);
            c1530850ppY.LIZIZ(null, new String[]{"callback_execute_finish"});
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void finishWithCallback(Response response, C1530850ppY c1530850ppY, Function1<? super Response, Unit> function1) {
        c1530850ppY.LJI.LIZIZ(4, "fetchResourceAsync", true, null, "res_load_internal_finish", new ALambdaS862S0100000_31(response, 100));
        Set<Map.Entry<String, String>> setEntrySet = c1530850ppY.LJFF.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "context.cdnHeadersInfo.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map<String, Object> customParams = response.LJIILLIIL.getCustomParams();
            Object key = entry.getKey();
            Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
            Object value = entry.getValue();
            Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
            customParams.put(key, value);
        }
        triggerCallback(c1530850ppY, function1, response);
        GlobalInterceptor.INSTANCE.getClass();
        GlobalInterceptor.LIZ(response, c1530850ppY);
        InternalReporter internalReporter = c1530850ppY.LIZ;
        internalReporter.getClass();
        ((Handler) ThreadUtils.LIZJ.getValue()).post(new RunnableC1530740ppN(internalReporter, response));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        if (r0 != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009e, code lost:
    
        if (r8.LJFF() != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ad, code lost:
    
        if (r8.LJFF() != null) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean checkRequestReuseValid(com.bytedance.forest.model.Response r8, com.bytedance.forest.model.RequestParams r9, X.C1530850ppY r10) {
        /*
            r7 = this;
            r6 = 0
            if (r8 != 0) goto L4
            return r6
        L4:
            boolean r0 = r8.isSucceed()
            if (r0 != 0) goto Lb
            return r6
        Lb:
            com.bytedance.forest.model.Request r0 = r8.LJIILLIIL
            com.bytedance.forest.model.Scene r1 = r0.getScene()
            com.bytedance.forest.model.Scene r0 = com.bytedance.forest.model.Scene.LYNX_IMAGE
            r2 = 1
            if (r1 != r0) goto L1d
            com.facebook.common.references.CloseableReference r0 = r8.LJ()
            if (r0 == 0) goto L1d
            return r2
        L1d:
            java.lang.String r1 = r8.getFilePath()
            r5 = 0
            if (r1 == 0) goto L31
            com.bytedance.forest.utils.LoaderUtils r0 = com.bytedance.forest.utils.LoaderUtils.INSTANCE
            boolean r0 = r0.isNotNullOrEmpty(r1)
            if (r0 == 0) goto L31
            java.io.File r5 = new java.io.File
            r5.<init>(r1)
        L31:
            com.bytedance.forest.model.ResourceFrom r3 = r8.getFrom()
            com.bytedance.forest.model.ResourceFrom r0 = com.bytedance.forest.model.ResourceFrom.MEMORY
            if (r3 == r0) goto L8c
            if (r3 == 0) goto L8c
        L3b:
            int[] r1 = X.C1528320plT.LIZ
            int r0 = r3.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L85
            r0 = 2
            if (r1 == r0) goto L58
            r0 = 3
            if (r1 != r0) goto L92
            com.bytedance.forest.utils.LoaderUtils r1 = com.bytedance.forest.utils.LoaderUtils.INSTANCE
            java.lang.String r0 = r8.getFilePath()
            boolean r0 = r1.isNotNullOrEmpty(r0)
        L55:
            if (r0 != 0) goto Laf
        L57:
            return r6
        L58:
            com.bytedance.forest.model.Request r0 = r8.LJIILLIIL
            java.lang.String r4 = r0.getOriginUrl()
            X.0pp9 r3 = com.bytedance.forest.chain.fetchers.MemoryFetcher.Companion
            com.bytedance.forest.pollyfill.ForestNetAPI$HttpResponse r1 = r8.LIZ()
            com.bytedance.forest.model.Request r0 = r8.LJIILLIIL
            int r0 = r0.getCustomHttpMaxAge()
            r3.getClass()
            boolean r0 = X.C1530600pp9.LIZ(r4, r1, r5, r10, r0)
            if (r0 == 0) goto La1
            com.bytedance.forest.model.Request r0 = r8.LJIILLIIL
            com.bytedance.forest.Forest r0 = r0.getForest()
            com.bytedance.forest.utils.MemoryManager r1 = r0.memoryManager
            com.bytedance.forest.model.Request r0 = r8.LJIILLIIL
            X.0pna r0 = r0.getCacheKey$forest_release()
            r1.LIZLLL(r0)
            return r6
        L85:
            if (r5 == 0) goto L57
            boolean r0 = r5.isFile()
            goto L55
        L8c:
            com.bytedance.forest.model.ResourceFrom r3 = r8.getOriginFrom()
            if (r3 != 0) goto L3b
        L92:
            if (r5 == 0) goto L9a
            boolean r0 = r5.isFile()
            if (r0 == r2) goto Laf
        L9a:
            X.0pp6 r0 = r8.LJFF()
            if (r0 == 0) goto L57
            goto Laf
        La1:
            if (r5 == 0) goto La9
            boolean r0 = r5.isFile()
            if (r0 == r2) goto Laf
        La9:
            X.0pp6 r0 = r8.LJFF()
            if (r0 == 0) goto L57
        Laf:
            boolean r0 = r8 instanceof X.C1529640pnb
            if (r0 == 0) goto Le6
            r0 = r8
            X.0pnb r0 = (X.C1529640pnb) r0
            boolean r0 = r0.LJIL
            if (r0 == 0) goto Le6
            boolean r0 = r9 instanceof X.C1528640plz
            if (r0 != 0) goto Lbf
            return r6
        Lbf:
            com.bytedance.forest.model.Request r0 = r8.LJIILLIIL
            if (r0 == 0) goto Lde
            com.bytedance.forest.postprocessor.PostProcessRequest r0 = (com.bytedance.forest.postprocessor.PostProcessRequest) r0
            com.bytedance.forest.postprocessor.ForestPostProcessor r1 = r0.getPostProcessor$forest_release()
            X.0plz r9 = (X.C1528640plz) r9
            com.bytedance.forest.postprocessor.ForestPostProcessor<T> r0 = r9.LJJII
            java.lang.Class r1 = r1.getClass()
            java.lang.Class r0 = r0.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Le6
            return r6
        Lde:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.forest.postprocessor.PostProcessRequest<*>"
            r1.<init>(r0)
            throw r1
        Le6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.Forest.checkRequestReuseValid(com.bytedance.forest.model.Response, com.bytedance.forest.model.RequestParams, X.0ppY):boolean");
    }

    public final RequestOperation fetchResourceAsync(String str, RequestParams requestParams, Function1<? super Response, Unit> function1) {
        C1530850ppY c1530850ppY = new C1530850ppY(this.application);
        c1530850ppY.LIZIZ(null, new String[]{"res_load_start", "res_load_internal_start"});
        C1530670ppG c1530670ppG = c1530850ppY.LJI;
        Object obj = requestParams.LIZIZ().get("rl_container_uuid");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 == null) {
            str2 = requestParams.LJIIIZ;
        }
        c1530670ppG.LIZIZ = str2;
        C1530670ppG c1530670ppG2 = c1530850ppY.LJI;
        c1530670ppG2.LIZ = this.config.LIZIZ;
        c1530670ppG2.LIZJ = str;
        C1530670ppG.LIZ(c1530670ppG2, 4, "fetchResourceAsync", "resource async load start.", true, null, "res_load_start", 16);
        if (!checkRequestValid(str, requestParams)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" is invalid and no channel/bundle/prefix in params");
            String strRelease = StringBuilderCache.release(sb);
            C1530670ppG.LIZ(c1530850ppY.LJI, 6, null, strRelease, false, null, null, 58);
            Response response = new Response(new Request(str, this, requestParams.LIZIZ(), null, false, false, false, false, false, false, false, false, false, false, 0, null, false, null, false, false, false, null, false, false, false, null, null, false, false, 0, false, null, null, false, false, null, -8, 15, null), c1530850ppY.LJI);
            response.getErrorInfo().LJIIJJI = strRelease;
            function1.invoke(response);
            return null;
        }
        if (!requestParams.LJIIL) {
            C1529630pna.LIZLLL.getClass();
            C1529630pna c1529630pnaLIZ = C1529620pnZ.LIZ(this, requestParams, str);
            c1530850ppY.LJI.LIZIZ(4, "preload", true, null, "", new ALambdaS862S0100000_31(c1529630pnaLIZ, 94));
            if (requestParams.LJIILIIL || getPreLoader().LIZJ(c1529630pnaLIZ)) {
                requestParams.LJIILIIL = true;
                RequestOperation requestOperation = new RequestOperation(requestParams, str, this, null, Status.FETCHING);
                getPreLoader().LIZ(c1529630pnaLIZ, requestParams.LJIILJJIL, c1530850ppY.LJI, this.memoryManager, new ALambdaS11S1500000_31(this, requestParams, c1530850ppY, function1, str, requestOperation, 0));
                return requestOperation;
            }
        }
        return fetchAsyncInner(str, requestParams, c1530850ppY, function1);
    }

    public final RequestOperation fetchAsyncInner(String str, RequestParams requestParams, C1530850ppY c1530850ppY, Function1<? super Response, Unit> function1) {
        GlobalInterceptor.INSTANCE.getClass();
        GlobalInterceptor.LIZIZ(str, requestParams);
        c1530850ppY.LIZIZ(null, new String[]{"init_start", "req_build_start"});
        Request requestLIZ = C1529570pnU.LIZ(this, requestParams, c1530850ppY, str, true);
        c1530850ppY.LIZIZ(null, new String[]{"req_build_finish"});
        GlobalInterceptor.LIZJ(requestLIZ);
        Response response = new Response(requestLIZ, c1530850ppY.LJI);
        if (requestLIZ instanceof PostProcessRequest) {
            response = new C1529640pnb(response, (PostProcessRequest) requestLIZ);
        }
        C1530670ppG.LIZ(c1530850ppY.LJI, 3, "fetchResourceAsync", "start request", true, null, "req_build_finish", 16);
        ResourceFetcherChain resourceFetcherChainLIZ = C1530500poz.LIZ(requestLIZ, response, new ResourceProcessChain(requestLIZ, c1530850ppY), c1530850ppY);
        c1530850ppY.LIZIZ(null, new String[]{"init_finish"});
        RequestOperation requestOperation = new RequestOperation(requestParams, str, this, resourceFetcherChainLIZ, Status.FETCHING);
        c1530850ppY.LIZIZ(null, new String[]{"res_pipeline_start"});
        resourceFetcherChainLIZ.LIZIZ(new ALambdaS109S0400000_31(this, c1530850ppY, requestOperation, function1, 1));
        return requestOperation;
    }

    public final Response reuseResponse(Response response, boolean z, RequestParams requestParams, C1530850ppY c1530850ppY) {
        Response response2;
        AbstractC1530570pp6 abstractC1530570pp6LJFF;
        WebResourceResponse webResourceResponseLIZJ;
        InputStream inputStreamProvideInputStream;
        Map<String, String> map;
        Object objCreateFailure;
        if (requestParams instanceof C1528640plz) {
            if (response instanceof C1529640pnb) {
                C1529640pnb c1529640pnb = (C1529640pnb) response;
                response2 = new C1529640pnb(c1529640pnb, c1529640pnb.LJIJJLI);
            } else {
                Request request = response.LJIILLIIL;
                ForestPostProcessor<T> forestPostProcessor = ((C1528640plz) requestParams).LJJII;
                if (forestPostProcessor != 0) {
                    response2 = new C1529640pnb(response, new PostProcessRequest(request, forestPostProcessor));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.forest.postprocessor.ForestPostProcessor<kotlin.Any>");
                }
            }
        } else {
            response2 = new Response(response, c1530850ppY.LJI);
        }
        c1530850ppY.LIZIZ(null, new String[]{"req_reuse_start"});
        response2.LJIIL = true;
        response2.LJI = response.LIZJ();
        response2.LJIIIZ = response.LIZIZ();
        response2.LJIIJ = response.LJIIJ;
        response2.LJ = response.LJ;
        response2.LJFF = response.LJFF;
        response2.LJIJ = response.LJIJ;
        response2.LJIIZILJ = response.LJIIZILJ;
        response2.LJIILJJIL = response.LJIILJJIL;
        response2.getErrorInfo().LIZ(response.getErrorInfo(), new ErrorInfo.Type[0]);
        response2.LJIILLIIL.setPreload(false);
        response2.LJIILLIIL.setEnableRequestReuse(true);
        response2.LJIILLIIL.setScene(requestParams.LJJIFFI);
        response2.LJIILLIIL.setGroupId(requestParams.LJIIIZ);
        response2.LJIILLIIL.setCustomParams(requestParams.LIZIZ());
        if (response2.LJIILLIIL.getScene() == Scene.LYNX_IMAGE && response2.LJ() != null) {
            response2.LJIIJJI = true;
        }
        C1530940pph c1530940pphLIZIZ = response2.LJIILLIIL.getForest().memoryManager.LIZIZ(response2.LJIILLIIL.getCacheKey$forest_release(), response2.LJIILLIIL.getEnableRequestReuse());
        if ((c1530940pphLIZIZ != null && (abstractC1530570pp6LJFF = c1530940pphLIZIZ.a) != null) || (abstractC1530570pp6LJFF = response.LJFF()) != null) {
            abstractC1530570pp6LJFF.setContext$forest_release(c1530850ppY);
            if (!abstractC1530570pp6LJFF.isCacheReady$forest_release() && response2.LJIILLIIL.getLoadToMemory()) {
                try {
                    abstractC1530570pp6LJFF.tryLoadToMemory$forest_release(response2);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.for2.Forest", "reuseResponse", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ErrorInfo errorInfo = response2.getErrorInfo();
                    ErrorInfo.Type type = ErrorInfo.Type.Pipeline;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(thM1869exceptionOrNullimpl);
                    sb.append(" occurred, ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    errorInfo.LIZJ(type, 4, StringBuilderCache.release(sb));
                }
            } else if (!z) {
                response2.LJIIJJI = true;
            }
            response2.LJIILIIL(abstractC1530570pp6LJFF);
        }
        if (response.LIZLLL != null) {
            List<String> list = OfflineUtil.LIZ;
            String strLIZJ = response2.LIZJ();
            String strLIZIZ = response2.LIZIZ();
            AbstractC1530570pp6 abstractC1530570pp6LJFF2 = response2.LJFF();
            if (abstractC1530570pp6LJFF2 != null) {
                inputStreamProvideInputStream = abstractC1530570pp6LJFF2.provideInputStream(response2);
            } else {
                inputStreamProvideInputStream = null;
            }
            String url = response2.LJIILLIIL.getUrl();
            ForestNetAPI.HttpResponse httpResponse = response2.LJ;
            if (httpResponse != null) {
                map = httpResponse.LIZJ;
            } else {
                map = null;
            }
            webResourceResponseLIZJ = OfflineUtil.LIZJ(strLIZJ, strLIZIZ, inputStreamProvideInputStream, url, map);
        } else {
            webResourceResponseLIZJ = null;
        }
        response2.LIZLLL = webResourceResponseLIZJ;
        if (!z && response2.LJIIJJI) {
            ResourceFrom from = response2.getFrom();
            ResourceFrom resourceFrom = ResourceFrom.MEMORY;
            if (from != resourceFrom) {
                response2.LJIILJJIL(response.getFrom());
                response2.LJIIL(resourceFrom);
            }
        }
        c1530850ppY.LIZIZ(null, new String[]{"req_reuse_finish"});
        return response2;
    }

    public final void preload(String str, RequestParams requestParams, boolean z, String str2, String str3) {
        preload(str, requestParams, z, str2, str3, (Function1<? super String, ? extends ForestPostProcessor<?>>) null);
    }

    @Deprecated(message = "use\nfun preload(\n        url: String?,\n        params: RequestParams,\n        subRes: JSONObject?,\n        postProcessorBuilder: PostProcessorBuilder? = null\n    )\ninstead")
    public final void preload(String str, JSONObject jSONObject, PreloadType preloadType, ForestPostProcessor<?> forestPostProcessor, String str2) {
        preload(str, jSONObject, preloadType, forestPostProcessor, str2, null, null, null, 0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0160 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.util.List<com.bytedance.forest.model.ResourceConfig>> parseSubResourceConfig(org.json.JSONObject r36, java.util.Map<java.lang.String, java.lang.String> r37, boolean r38, com.bytedance.forest.pollyfill.NetWorker r39, int r40, kotlin.jvm.functions.Function1<? super java.lang.String, ? extends com.bytedance.forest.postprocessor.ForestPostProcessor<?>> r41) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.Forest.parseSubResourceConfig(org.json.JSONObject, java.util.Map, boolean, com.bytedance.forest.pollyfill.NetWorker, int, kotlin.jvm.functions.Function1):java.util.Map");
    }

    @Deprecated(message = "use\nfun preload(\n        url: String?,\n        params: RequestParams,\n        subRes: JSONObject?,\n        postProcessorBuilder: PostProcessorBuilder? = null\n    )\ninstead")
    public final void preload(String str, JSONObject jSONObject, PreloadType preloadType, ForestPostProcessor<?> forestPostProcessor, String str2, String str3) {
        preload(str, jSONObject, preloadType, forestPostProcessor, str2, str3, null, null, 0, null);
    }

    @Deprecated(message = "use\nfun preload(\n        url: String?,\n        params: RequestParams,\n        subRes: JSONObject?,\n        postProcessorBuilder: PostProcessorBuilder? = null\n    )\ninstead")
    public final void preload(String str, JSONObject jSONObject, PreloadType preloadType, ForestPostProcessor<?> forestPostProcessor, String str2, String str3, String str4) {
        preload(str, jSONObject, preloadType, forestPostProcessor, str2, str3, str4, null, 0, null);
    }

    public static /* synthetic */ void preload$default(Forest forest, String str, RequestParams requestParams, boolean z, String str2, String str3, int i, Object obj) {
        String str4 = str2;
        boolean z2 = z;
        if ((i & 4) != 0) {
            z2 = false;
        }
        String str5 = null;
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) == 0) {
            str5 = str3;
        }
        forest.preload(str, requestParams, z2, str4, str5);
    }

    @Deprecated(message = "use\nfun preload(\n        url: String?,\n        params: RequestParams,\n        subRes: JSONObject?,\n        postProcessorBuilder: PostProcessorBuilder? = null\n    )\ninstead")
    public final void preload(String str, JSONObject jSONObject, PreloadType preloadType, ForestPostProcessor<?> forestPostProcessor, String str2, String str3, String str4, String str5) {
        preload(str, jSONObject, preloadType, forestPostProcessor, str2, str3, str4, str5, 0, null);
    }

    @Deprecated(message = "use\nfun preload(\n        url: String?,\n        params: RequestParams,\n        subRes: JSONObject?,\n        postProcessorBuilder: PostProcessorBuilder? = null\n    )\ninstead")
    public final void preload(String str, JSONObject jSONObject, PreloadType preloadType, ForestPostProcessor<?> forestPostProcessor, String str2, String str3, String str4, String str5, int i) {
        preload(str, jSONObject, preloadType, forestPostProcessor, str2, str3, str4, str5, i, null);
    }
}
