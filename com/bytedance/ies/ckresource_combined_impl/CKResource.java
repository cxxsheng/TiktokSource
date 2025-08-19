package com.bytedance.ies.ckresource_combined_impl;

import X.C1098030eZS;
import X.C2316561FfH;
import X.C2317751FhC;
import X.C2317771FhE;
import X.C2317791FhG;
import X.C2317881FhP;
import X.C2318031Fhe;
import X.C422980GbV;
import android.content.Context;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKCategoryData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdResponse;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendResponse;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateCategoryRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateCategoryResponse;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateUpdateFavoriteData;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateUpdateFavoriteResponse;
import com.bytedance.ies.ckresource_combined_impl.network.CKNetworkManager;
import com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.cache.CKCacheManager;
import com.ss.ugc.android.ckresource.network.BaseRequestModel;
import com.ss.ugc.android.ckresource.network.CKRequestUtil;
import com.ss.ugc.android.davinciresource.jni.CKCacheManagerWrapper;
import com.ss.ugc.android.davinciresource.jni.CKConfigCenter;
import com.ss.ugc.android.davinciresource.jni.CKHttpRequest;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import com.ss.ugc.android.davinciresource.jni.CKMonitor;
import com.ss.ugc.android.davinciresource.jni.CKNetworkManagerWrapper;
import com.ss.ugc.android.davinciresource.jni.HttpMethod;
import com.ss.ugc.android.davinciresource.jni.ICKCacheManager;
import com.ss.ugc.android.davinciresource.jni.ICKLogger;
import com.ss.ugc.android.davinciresource.jni.ICKMonitor;
import com.ss.ugc.android.davinciresource.jni.ICKNetworkManager;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.effectplatform.listener.CallbackManager;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CKResource {
    public static CKConfig LIZ;
    public static boolean LIZIZ;
    public static ICKCacheManager LIZJ;
    public static ICKNetworkManager LIZLLL;
    public static final CKResource LJIIIIZZ = new CKResource();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(254));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(85));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(255));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(253));

    public static CallbackManager LIZIZ() {
        return (CallbackManager) LJII.getValue();
    }

    public static C2316561FfH LIZJ() {
        return (C2316561FfH) LJI.getValue();
    }

    public static void LIZ(CKTemplateCategoryRequest cKTemplateCategoryRequest, HashMap map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        CKConfig cKConfig = LIZ;
        if (cKConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        if (cKConfig.getHost() == null) {
            iEffectPlatformBaseListener.onFail(null, new ExceptionResult(new IllegalArgumentException("CKConfig.host is null!")));
            return;
        }
        final CKHttpRequest cKHttpRequest = new CKHttpRequest();
        cKHttpRequest.setMethod(HttpMethod.kPost);
        CKRequestUtil cKRequestUtil = CKRequestUtil.LIZ;
        CKConfig cKConfig2 = LIZ;
        if (cKConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        String host = cKConfig2.getHost();
        if (host == null) {
            Intrinsics.throwNpe();
        }
        cKHttpRequest.setUrl(cKRequestUtil.concatUrl(host, "/templates/category/v2", cKTemplateCategoryRequest));
        Gson instance = GsonUtils.LIZIZ.getINSTANCE();
        CKConfig cKConfig3 = LIZ;
        if (cKConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        cKHttpRequest.setBody(GsonProtectorUtils.toJson(instance, BaseRequestModel.toParamsMap$default(cKTemplateCategoryRequest, cKConfig3, map, false, 4, null)));
        cKHttpRequest.setQueries(new MapStringString());
        final C2317751FhC c2317751FhC = new C2317751FhC();
        CallbackManager callbackManagerLIZIZ = LIZIZ();
        String signature = cKHttpRequest.getSignature();
        Intrinsics.checkExpressionValueIsNotNull(signature, "request.signature");
        callbackManagerLIZIZ.LIZIZ(signature, iEffectPlatformBaseListener);
        final CallbackManager callbackManagerLIZIZ2 = LIZIZ();
        CKNetworkTask<CKCategoryData, CKTemplateCategoryResponse> cKNetworkTask = new CKNetworkTask<CKCategoryData, CKTemplateCategoryResponse>(c2317751FhC, cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC) { // from class: X.0G8f
            /* JADX WARN: Type inference failed for: r0v3, types: [X.1FgY, com.bytedance.ies.ckresource_combined_impl.model.CKTemplateCategoryResponse] */
            @Override // com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask
            public final CKTemplateCategoryResponse LJIILIIL(String str) {
                return (AbstractC2317351FgY) GsonProtectorUtils.fromJson(GsonUtils.LIZIZ.getINSTANCE(), str, CKTemplateCategoryResponse.class);
            }

            {
                super(cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC);
                this.LIZJ = "fetchCategory";
            }
        };
        LJIIIIZZ.getClass();
        LIZJ().LIZ(cKNetworkTask);
    }

    public static void LIZLLL(C422980GbV c422980GbV, HashMap map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        CKConfig cKConfig = LIZ;
        if (cKConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        if (cKConfig.getHost() == null) {
            iEffectPlatformBaseListener.onFail(null, new ExceptionResult(new IllegalArgumentException("CKConfig.host is null!")));
            return;
        }
        final CKHttpRequest cKHttpRequest = new CKHttpRequest();
        cKHttpRequest.setMethod(HttpMethod.kPost);
        CKRequestUtil cKRequestUtil = CKRequestUtil.LIZ;
        CKConfig cKConfig2 = LIZ;
        if (cKConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        String host = cKConfig2.getHost();
        if (host == null) {
            Intrinsics.throwNpe();
        }
        cKHttpRequest.setUrl(cKRequestUtil.concatUrl(host, "/templates/favorite/update", c422980GbV));
        Gson instance = GsonUtils.LIZIZ.getINSTANCE();
        CKConfig cKConfig3 = LIZ;
        if (cKConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        cKHttpRequest.setBody(GsonProtectorUtils.toJson(instance, BaseRequestModel.toParamsMap$default(c422980GbV, cKConfig3, map, false, 4, null)));
        cKHttpRequest.setQueries(new MapStringString());
        CallbackManager callbackManagerLIZIZ = LIZIZ();
        String signature = cKHttpRequest.getSignature();
        Intrinsics.checkExpressionValueIsNotNull(signature, "request.signature");
        callbackManagerLIZIZ.LIZIZ(signature, iEffectPlatformBaseListener);
        final CallbackManager callbackManagerLIZIZ2 = LIZIZ();
        CKNetworkTask<CKTemplateUpdateFavoriteData, CKTemplateUpdateFavoriteResponse> cKNetworkTask = new CKNetworkTask<CKTemplateUpdateFavoriteData, CKTemplateUpdateFavoriteResponse>(cKHttpRequest, callbackManagerLIZIZ2) { // from class: X.0G8i
            /* JADX WARN: Type inference failed for: r0v3, types: [X.1FgY, com.bytedance.ies.ckresource_combined_impl.model.CKTemplateUpdateFavoriteResponse] */
            @Override // com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask
            public final CKTemplateUpdateFavoriteResponse LJIILIIL(String str) {
                return (AbstractC2317351FgY) GsonProtectorUtils.fromJson(GsonUtils.LIZIZ.getINSTANCE(), str, CKTemplateUpdateFavoriteResponse.class);
            }

            {
                this.LIZJ = "updateTemplateFavorite";
            }
        };
        LJIIIIZZ.getClass();
        LIZJ().LIZ(cKNetworkTask);
    }

    public final void fetchGenericRecommendTemplateList(CKGenericTemplateRecommendRequest cKGenericTemplateRecommendRequest, HashMap<String, Object> map, final IEffectPlatformBaseListener<CKGenericTemplateRecommendData> iEffectPlatformBaseListener) {
        CKConfig cKConfig = LIZ;
        if (cKConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        if (cKConfig.getHost() == null) {
            iEffectPlatformBaseListener.onFail(null, new ExceptionResult(new IllegalArgumentException("CKConfig.host is null!")));
            return;
        }
        final CKHttpRequest cKHttpRequest = new CKHttpRequest();
        cKHttpRequest.setMethod(HttpMethod.kPost);
        CKRequestUtil cKRequestUtil = CKRequestUtil.LIZ;
        CKConfig cKConfig2 = LIZ;
        if (cKConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        String host = cKConfig2.getHost();
        if (host == null) {
            Intrinsics.throwNpe();
        }
        cKHttpRequest.setUrl(cKRequestUtil.concatUrl(host, "/templates/recommend", cKGenericTemplateRecommendRequest));
        Gson instance = GsonUtils.LIZIZ.getINSTANCE();
        CKConfig cKConfig3 = LIZ;
        if (cKConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        cKHttpRequest.setBody(GsonProtectorUtils.toJson(instance, BaseRequestModel.toParamsMap$default(cKGenericTemplateRecommendRequest, cKConfig3, map, false, 4, null)));
        MapStringString mapStringString = new MapStringString();
        mapStringString.put("timeStamp", String.valueOf(System.currentTimeMillis()));
        cKHttpRequest.setQueries(mapStringString);
        IEffectPlatformBaseListener<CKGenericTemplateRecommendData> iEffectPlatformBaseListener2 = new IEffectPlatformBaseListener<CKGenericTemplateRecommendData>() { // from class: X.0G10
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKGenericTemplateRecommendData cKGenericTemplateRecommendData) {
                Collection<CKGenericTemplateRecommendList> collectionValues;
                CKGenericTemplateRecommendData cKGenericTemplateRecommendData2 = cKGenericTemplateRecommendData;
                HashMap<String, CKGenericTemplateRecommendList> data_map = cKGenericTemplateRecommendData2.getData_map();
                if (data_map != null && (collectionValues = data_map.values()) != null) {
                    for (CKGenericTemplateRecommendList cKGenericTemplateRecommendList : collectionValues) {
                        List<CKGenericTemplateModel> template = cKGenericTemplateRecommendList.getTemplate();
                        if (template != null) {
                            Iterator<T> it = template.iterator();
                            while (it.hasNext()) {
                                ((CKGenericTemplateModel) it.next()).setReq_id(cKGenericTemplateRecommendList.getReq_id());
                            }
                        }
                    }
                }
                iEffectPlatformBaseListener.onSuccess(cKGenericTemplateRecommendData2);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKGenericTemplateRecommendData cKGenericTemplateRecommendData, ExceptionResult exceptionResult) {
                iEffectPlatformBaseListener.onFail(cKGenericTemplateRecommendData, exceptionResult);
            }
        };
        final C2317751FhC c2317751FhC = new C2317751FhC();
        CallbackManager callbackManagerLIZIZ = LIZIZ();
        String signature = cKHttpRequest.getSignature();
        Intrinsics.checkExpressionValueIsNotNull(signature, "request.signature");
        callbackManagerLIZIZ.LIZIZ(signature, iEffectPlatformBaseListener2);
        final CallbackManager callbackManagerLIZIZ2 = LIZIZ();
        CKNetworkTask<CKGenericTemplateRecommendData, CKGenericTemplateRecommendResponse> cKNetworkTask = new CKNetworkTask<CKGenericTemplateRecommendData, CKGenericTemplateRecommendResponse>(c2317751FhC, cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC) { // from class: X.0G8g
            /* JADX WARN: Type inference failed for: r0v3, types: [X.1FgY, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendResponse] */
            @Override // com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask
            public final CKGenericTemplateRecommendResponse LJIILIIL(String str) {
                return (AbstractC2317351FgY) GsonProtectorUtils.fromJson(GsonUtils.LIZIZ.getINSTANCE(), str, CKGenericTemplateRecommendResponse.class);
            }

            {
                super(cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC);
                this.LIZJ = "GenericRecommendList";
            }
        };
        LJIIIIZZ.getClass();
        LIZJ().LIZ(cKNetworkTask);
    }

    public final void fetchGenericTemplateByIds(CKGenericTemplateIdRequest cKGenericTemplateIdRequest, HashMap<String, Object> map, IEffectPlatformBaseListener<CKGenericTemplateList> iEffectPlatformBaseListener) {
        CKConfig cKConfig = LIZ;
        if (cKConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        if (cKConfig.getHost() == null) {
            iEffectPlatformBaseListener.onFail(null, new ExceptionResult(new IllegalArgumentException("CKConfig.host is null!")));
            return;
        }
        final CKHttpRequest cKHttpRequest = new CKHttpRequest();
        cKHttpRequest.setMethod(HttpMethod.kGet);
        CKRequestUtil cKRequestUtil = CKRequestUtil.LIZ;
        CKConfig cKConfig2 = LIZ;
        if (cKConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        String host = cKConfig2.getHost();
        if (host == null) {
            Intrinsics.throwNpe();
        }
        cKHttpRequest.setUrl(cKRequestUtil.concatUrl(host, "/templates/recommend/item", cKGenericTemplateIdRequest));
        MapStringString mapStringString = new MapStringString();
        CKConfig cKConfig3 = LIZ;
        if (cKConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        for (Map.Entry entry : BaseRequestModel.toParamsMap$default(cKGenericTemplateIdRequest, cKConfig3, map, false, 4, null).entrySet()) {
            mapStringString.put(entry.getKey(), entry.getValue().toString());
        }
        cKHttpRequest.setQueries(mapStringString);
        final C2317751FhC c2317751FhC = new C2317751FhC();
        CallbackManager callbackManagerLIZIZ = LIZIZ();
        String signature = cKHttpRequest.getSignature();
        Intrinsics.checkExpressionValueIsNotNull(signature, "request.signature");
        callbackManagerLIZIZ.LIZIZ(signature, iEffectPlatformBaseListener);
        final CallbackManager callbackManagerLIZIZ2 = LIZIZ();
        CKNetworkTask<CKGenericTemplateList, CKGenericTemplateIdResponse> cKNetworkTask = new CKNetworkTask<CKGenericTemplateList, CKGenericTemplateIdResponse>(c2317751FhC, cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC) { // from class: X.0G8h
            /* JADX WARN: Type inference failed for: r0v3, types: [X.1FgY, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdResponse] */
            @Override // com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask
            public final CKGenericTemplateIdResponse LJIILIIL(String str) {
                return (AbstractC2317351FgY) GsonProtectorUtils.fromJson(GsonUtils.LIZIZ.getINSTANCE(), str, CKGenericTemplateIdResponse.class);
            }

            {
                super(cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC);
                this.LIZJ = "GenericItemDetail";
            }
        };
        LJIIIIZZ.getClass();
        LIZJ().LIZ(cKNetworkTask);
    }

    public final void init(CKConfig cKConfig, ICKLogger iCKLogger, ICKMonitor iCKMonitor) {
        if (LIZIZ) {
            return;
        }
        LIZ = cKConfig;
        CKConfigCenter.setGlobalABConfig(cKConfig.LIZIZ);
        CKLogger cKLoggerObtain = CKLogger.obtain();
        Lazy lazy = LJFF;
        cKLoggerObtain.setDelegate((ICKLogger) lazy.getValue());
        ((C1098030eZS) lazy.getValue()).LIZ = iCKLogger;
        Lazy lazy2 = LJ;
        CKMonitor.addListener((ICKMonitor) lazy2.getValue());
        ((C2317771FhE) lazy2.getValue()).LIZ = iCKMonitor;
        C2317791FhG.LJ = cKConfig.LJIILJJIL;
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init : ");
        sb.append(cKConfig.LJIILJJIL);
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("JKL", strRelease);
        Context context = cKConfig.LIZ;
        if (context != null) {
            CKResource cKResource = LJIIIIZZ;
            CKCacheManager cKCacheManagerLIZ = CKCacheManager.LJII.LIZ(context);
            cKResource.getClass();
            if (LIZJ == null) {
                LIZJ = cKCacheManagerLIZ;
                CKCacheManagerWrapper.setCacheManager(cKCacheManagerLIZ);
            }
            C2317881FhP c2317881FhP = CKNetworkManager.LIZLLL;
            if (CKNetworkManager.LIZJ == null) {
                synchronized (c2317881FhP) {
                    if (CKNetworkManager.LIZJ == null) {
                        CKNetworkManager.LIZJ = new CKNetworkManager(context);
                    }
                }
            }
            CKNetworkManager cKNetworkManager = CKNetworkManager.LIZJ;
            if (LIZLLL == null) {
                LIZLLL = cKNetworkManager;
                CKNetworkManagerWrapper.setNetworkManager(cKNetworkManager);
            }
            CKLogger.obtain().d("inject platform delegate to native");
        }
        if (cKConfig.LIZ == null) {
            CKLogger.obtain().e("config.context == null, CKResource init failed!");
        } else {
            CKLogger.obtain().d("CKResource init finished");
        }
        LIZIZ = true;
    }
}
