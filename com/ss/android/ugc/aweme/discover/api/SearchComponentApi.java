package com.ss.android.ugc.aweme.discover.api;

import X.C1176530gc4;
import X.C877210YMq;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchNoNetOptimize;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.network.NoNetInterceptor;
import com.ss.android.ugc.aweme.search.network.SearchLogIdListenInterceptor;
import com.ss.android.ugc.aweme.search.network.SearchRequestInterceptor;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class SearchComponentApi {
    public static final SearchComponentApi LIZ = new SearchComponentApi();
    public static final HashMap<String, IRetrofit> LIZIZ = new HashMap<>();
    public static final String LIZJ = Api.LIZIZ;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(143));

    public static IBuilder LIZJ(String str) {
        ISearchBusinessService iSearchBusinessServiceLIZIZ;
        Interceptor interceptorCreateSearchVideoAbInterceptor;
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str);
        Lazy<SearchLogIdListenInterceptor> lazy = SearchLogIdListenInterceptor.c;
        SearchLogIdListenInterceptor searchLogIdListenInterceptorLIZ = C1176530gc4.LIZ();
        if (searchLogIdListenInterceptorLIZ != null) {
            iBuilderCreateBuilder.addInterceptor(searchLogIdListenInterceptorLIZ);
        }
        if (ISearchBusinessService.LIZ != null && (iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ()) != null && (interceptorCreateSearchVideoAbInterceptor = iSearchBusinessServiceLIZIZ.createSearchVideoAbInterceptor()) != null) {
            iBuilderCreateBuilder.addInterceptor(interceptorCreateSearchVideoAbInterceptor);
        }
        if (ABManager.getInstance().getBooleanValue(true, "search_gson_debug_log", 31744, false)) {
            iBuilderCreateBuilder.addConverterFactory(new Converter.Factory() { // from class: X.0jZt
                @Override // com.bytedance.retrofit2.Converter.Factory
                public final Converter<TypedInput, ?> responseBodyConverter(final Type type, final Annotation[] annotations, final Retrofit retrofit) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(annotations, "annotations");
                    Intrinsics.checkNotNullParameter(retrofit, "retrofit");
                    return new Converter() { // from class: X.0jZs
                        @Override // com.bytedance.retrofit2.Converter
                        public final Object convert(Object obj) {
                            TypedInput typedInput = (TypedInput) obj;
                            if (typedInput instanceof TypedByteArray) {
                                TypedByteArray typedByteArray = (TypedByteArray) typedInput;
                                String charset = "UTF-8";
                                if (typedByteArray.mimeType() != null) {
                                    charset = MimeUtil.parseCharset(typedByteArray.mimeType(), "UTF-8");
                                    Intrinsics.checkNotNullExpressionValue(charset, "parseCharset(...)");
                                }
                                byte[] bytes = typedByteArray.getBytes();
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                Charset charsetForName = Charset.forName(charset);
                                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                                C1181120gjT.LIZ("SearchNetworkResponse", new String(bytes, charsetForName));
                            }
                            return retrofit.nextResponseBodyConverter(this, type, annotations).convert(typedInput);
                        }
                    };
                }
            });
            iBuilderCreateBuilder.addInterceptor(new SearchRequestInterceptor());
        }
        if (((Boolean) SearchNoNetOptimize.LIZ.getValue()).booleanValue()) {
            iBuilderCreateBuilder.addInterceptor(new NoNetInterceptor());
        }
        Intrinsics.checkNotNull(iBuilderCreateBuilder);
        return iBuilderCreateBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.bytedance.ies.ugc.aweme.network.IRetrofit, java.lang.Object] */
    @JvmStatic
    public static final IRetrofit LIZ(String host, Function1<? super IBuilder, Unit> function1, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (z) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            HashMap<String, IRetrofit> map = LIZIZ;
            ?? r0 = map.get(host);
            objectRef.element = r0;
            if (r0 == 0) {
                synchronized (LIZ) {
                    ?? r02 = map.get(host);
                    objectRef.element = r02;
                    if (r02 == 0) {
                        ?? Build = LIZJ(host).build();
                        map.put(host, Build);
                        objectRef.element = Build;
                    }
                }
            }
            IRetrofit iRetrofit = (IRetrofit) objectRef.element;
            if (iRetrofit == null) {
                IRetrofit iRetrofitBuild = LIZJ(host).build();
                map.put(host, iRetrofitBuild);
                Intrinsics.checkNotNullExpressionValue(iRetrofitBuild, "apply(...)");
                return iRetrofitBuild;
            }
            return iRetrofit;
        }
        IBuilder iBuilderLIZJ = LIZJ(host);
        if (function1 != null) {
            function1.invoke(iBuilderLIZJ);
        }
        IRetrofit iRetrofitBuild2 = iBuilderLIZJ.build();
        Intrinsics.checkNotNullExpressionValue(iRetrofitBuild2, "build(...)");
        return iRetrofitBuild2;
    }
}
