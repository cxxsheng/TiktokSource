package com.ss.android.ugc.core.fastloader.preload;

import X.C1277620jF7;
import X.C1GNE;
import X.C1GNL;
import X.C20292914Ls;
import X.C2335931GPc;
import X.C2335961GPf;
import X.C2336001GPj;
import X.C2336011GPk;
import X.C2336031GPm;
import X.C781340Ue9;
import X.InterfaceC1277640jF9;
import X.InterfaceC2336041GPn;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsHttpCall;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.core.fastloader.FastLoaderManager;
import com.ss.android.ugc.core.fastloader.cache.CacheDataWrap;
import com.ss.android.ugc.core.fastloader.util.ParseRequestInfoUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PreloadManager implements IPreloadManager {
    public static final Executor LJI;
    public static final PreloadManager LJII = new PreloadManager();
    public static final List<C2336001GPj> LIZIZ = new CopyOnWriteArrayList();
    public static final List<C2336001GPj> LIZJ = new CopyOnWriteArrayList();
    public static final ConcurrentHashMap<String, InterfaceC1277640jF9> LIZLLL = new ConcurrentHashMap<>();
    public static final List<String> LJ = new CopyOnWriteArrayList();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(234));

    static {
        InterfaceC2336041GPn.LIZ.getClass();
        List<C2336001GPj> list = C2336031GPm.LIZIZ;
        new Object() { // from class: X.1GPp
        };
        List<C2336001GPj> list2 = C2336031GPm.LIZIZ;
        FastLoaderManager.INSTANCE.getClass();
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(4);
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "Executors.newFixedThreadPool(4)");
        LJI = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
    }

    public static C2336001GPj LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Iterator it = ((CopyOnWriteArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            C2336001GPj c2336001GPj = (C2336001GPj) it.next();
            if (Intrinsics.areEqual(c2336001GPj.LIZ(), str)) {
                return c2336001GPj;
            }
        }
        return null;
    }

    public static Object LIZLLL(C2336001GPj c2336001GPj) {
        CacheDataWrap cacheDataWrapLIZIZ = LIZIZ(c2336001GPj, false);
        C2336011GPk c2336011GPk = c2336001GPj.LJIIIIZZ;
        if (cacheDataWrapLIZIZ != null && c2336011GPk != null && System.currentTimeMillis() - cacheDataWrapLIZIZ.LIZLLL <= c2336011GPk.LIZ) {
            Object response = cacheDataWrapLIZIZ.getResponse();
            if (response instanceof Object) {
                return response;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.core.fastloader.preload.IPreloadManager
    public final <T> T getValidPreloadCache(Call<T> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Request request = call.request();
        Intrinsics.checkNotNullExpressionValue(request, "call.request()");
        String path = request.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "call.request().path");
        Request request2 = call.request();
        Intrinsics.checkNotNullExpressionValue(request2, "call.request()");
        String url = request2.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "call.request().url");
        ConcurrentHashMap<String, InterfaceC1277640jF9> concurrentHashMap = LIZLLL;
        Request request3 = call.request();
        Intrinsics.checkNotNullExpressionValue(request3, "call.request()");
        C2336001GPj c2336001GPjLIZ = LIZ(C1277620jF7.LIZ(path, url, concurrentHashMap.get(request3.getPath())));
        if (c2336001GPjLIZ != null) {
            return (T) LIZLLL(c2336001GPjLIZ);
        }
        return null;
    }

    public static Object LIZJ(CacheDataWrap cacheDataWrap, Call call) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object response;
        try {
            response = cacheDataWrap.getResponse();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.co.fastloader.pre1.PreloadManager", "gres1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!(response instanceof Object)) {
            response = null;
        }
        if (response != null && !(response instanceof TypedInput)) {
            return response;
        }
        SsHttpCall ssHttpCallLIZ = ParseRequestInfoUtil.LIZ(call);
        if (!(ssHttpCallLIZ instanceof SsHttpCall)) {
            ssHttpCallLIZ = null;
        }
        Object response2 = cacheDataWrap.getResponse();
        if (!(response2 instanceof TypedInput)) {
            response2 = null;
        }
        TypedInput typedInput = (TypedInput) response2;
        if (typedInput == null || ssHttpCallLIZ == null) {
            return null;
        }
        return ssHttpCallLIZ.toResponseBody(typedInput);
    }

    public static void LJ(C2336001GPj requestInfo, Object data) {
        C2335961GPf c2335961GPf = (C2335961GPf) LJFF.getValue();
        c2335961GPf.getClass();
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Intrinsics.checkNotNullParameter(data, "data");
        C1GNE c1gne = c2335961GPf.LIZ;
        String requestKey = requestInfo.LIZ();
        CacheDataWrap data2 = C1GNL.LIZ(data);
        c1gne.getClass();
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(data2, "data");
        c1gne.LIZ.put(requestKey, data2);
    }

    public static void LJFF(C2336001GPj c2336001GPj, int i) {
        C781340Ue9 c781340Ue9 = new C781340Ue9();
        c781340Ue9.LIZ(c2336001GPj.LIZIZ(), "requestPath");
        c781340Ue9.LIZ(c2336001GPj.LIZ(), "requestKey");
        c781340Ue9.LIZ(Integer.valueOf(i), "result");
        c781340Ue9.LIZ(Long.valueOf(System.currentTimeMillis() - c2336001GPj.LIZJ), "duration");
        FastLoaderManager.INSTANCE.getClass();
    }

    public static CacheDataWrap LIZIZ(C2336001GPj requestInfo, boolean z) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        Lazy lazy = LJFF;
        C2335961GPf c2335961GPf = (C2335961GPf) lazy.getValue();
        c2335961GPf.getClass();
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        CacheDataWrap cacheDataWrapLIZ = c2335961GPf.LIZ.LIZ(requestInfo.LIZ());
        Boolean boolValueOf = null;
        if (cacheDataWrapLIZ == null) {
            C20292914Ls c20292914Ls = requestInfo.LJ;
            if (c20292914Ls != null) {
                boolValueOf = Boolean.valueOf(c20292914Ls.LIZ);
            }
            if (boolValueOf.booleanValue()) {
                cacheDataWrapLIZ = c2335961GPf.LIZIZ.LIZ(requestInfo.LIZ());
            }
        }
        if (z) {
            C2335961GPf c2335961GPf2 = (C2335961GPf) lazy.getValue();
            c2335961GPf2.getClass();
            C1GNE c1gne = c2335961GPf2.LIZ;
            String requestKey = requestInfo.LIZ();
            c1gne.getClass();
            Intrinsics.checkNotNullParameter(requestKey, "requestKey");
            c1gne.LIZ.remove(requestKey);
            if (requestInfo.LJ.LIZ) {
                C2335931GPc c2335931GPc = c2335961GPf2.LIZIZ;
                String requestKey2 = requestInfo.LIZ();
                c2335931GPc.getClass();
                Intrinsics.checkNotNullParameter(requestKey2, "requestKey");
                Context context = FastLoaderManager.INSTANCE.getContext();
                if (context != null) {
                    String spName = c2335931GPc.LIZ;
                    Intrinsics.checkNotNullParameter(spName, "spName");
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, spName, 0);
                    if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorRemove = editorEdit.remove(requestKey2)) != null) {
                        editorRemove.apply();
                    }
                }
            }
        }
        return cacheDataWrapLIZ;
    }

    public static SsResponse LJI(Call call, Interceptor.Chain chain, C2336001GPj c2336001GPj) {
        Object objLIZLLL;
        Call call2 = chain.call();
        Intrinsics.checkNotNullExpressionValue(call2, "chain.call()");
        synchronized (call2) {
            String strLIZIZ = c2336001GPj.LIZIZ();
            String strLIZ = c2336001GPj.LIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                C781340Ue9 c781340Ue9 = new C781340Ue9();
                c781340Ue9.LIZ(strLIZIZ, "requestPath");
                c781340Ue9.LIZ(strLIZ, "requestKey");
                FastLoaderManager.INSTANCE.getClass();
            }
            C2336011GPk c2336011GPk = c2336001GPj.LJIIIIZZ;
            if (c2336011GPk != null && c2336011GPk.LIZIZ != null && (objLIZLLL = LIZLLL(c2336001GPj)) != null) {
                if (call != null) {
                    return C1277620jF7.LIZIZ(objLIZLLL, call);
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.retrofit2.Call<kotlin.Any>");
            }
            c2336001GPj.LIZJ = System.currentTimeMillis();
            c2336001GPj.LIZIZ = 1;
            Request request = chain.request();
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNullExpressionValue(request, "request");
            if (request.getHeaders() != null) {
                arrayList.addAll(request.getHeaders());
            }
            arrayList.add(new Header("preload-tag", ProfileManager.VERSION));
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.headers(arrayList);
            SsResponse ssResponseProceed = chain.proceed(builderNewBuilder.build());
            Object objBody = ssResponseProceed.body();
            Intrinsics.checkNotNullExpressionValue(objBody, "response.body()");
            LJ(c2336001GPj, objBody);
            c2336001GPj.LIZIZ = 2;
            System.currentTimeMillis();
            LJFF(c2336001GPj, 0);
            return ssResponseProceed;
        }
    }
}
