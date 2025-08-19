package com.ss.android.ugc.aweme.search.api.network;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.app.api.Api;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class SearchRetrofitHelper {
    public static final SearchRetrofitHelper LIZ = new SearchRetrofitHelper();
    public static final HashMap<String, IRetrofit> LIZIZ = new HashMap<>();
    public static final String LIZJ = Api.LIZIZ;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(427));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(428));

    public static IBuilder LIZIZ(String str) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str);
        if (ABManager.getInstance().getBooleanValue(true, "search_gson_debug_log", 31744, false)) {
            iBuilderCreateBuilder.addConverterFactory(new Converter.Factory() { // from class: X.0jZq
                @Override // com.bytedance.retrofit2.Converter.Factory
                public final Converter<TypedInput, ?> responseBodyConverter(final Type type, final Annotation[] annotations, final Retrofit retrofit) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(annotations, "annotations");
                    Intrinsics.checkNotNullParameter(retrofit, "retrofit");
                    return new Converter() { // from class: X.0jZr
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
                                C1181130gjU.LIZ("SearchNetworkResponse", new String(bytes, charsetForName));
                            }
                            return retrofit.nextResponseBodyConverter(this, type, annotations).convert(typedInput);
                        }
                    };
                }
            });
            iBuilderCreateBuilder.addInterceptor(new SearchRequestInterceptor());
        }
        Intrinsics.checkNotNull(iBuilderCreateBuilder);
        return iBuilderCreateBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.bytedance.ies.ugc.aweme.network.IRetrofit, java.lang.Object] */
    public static IRetrofit LIZ(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        HashMap<String, IRetrofit> map = LIZIZ;
        ?? r0 = map.get(host);
        objectRef.element = r0;
        if (r0 == 0) {
            synchronized (LIZ) {
                ?? r02 = map.get(host);
                objectRef.element = r02;
                if (r02 == 0) {
                    ?? Build = LIZIZ(host).build();
                    map.put(host, Build);
                    objectRef.element = Build;
                }
            }
        }
        IRetrofit iRetrofit = (IRetrofit) objectRef.element;
        if (iRetrofit == null) {
            IRetrofit iRetrofitBuild = LIZIZ(host).build();
            map.put(host, iRetrofitBuild);
            Intrinsics.checkNotNullExpressionValue(iRetrofitBuild, "apply(...)");
            return iRetrofitBuild;
        }
        return iRetrofit;
    }
}
