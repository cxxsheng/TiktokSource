package com.bytedance.frameworks.baselib.netx.chunk;

import X.C1290650ja8;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public interface NetXChunkInject {
    public static final Companion LIZ = Companion.LIZIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZIZ = new Companion();
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(16));
    }

    C1290650ja8 LIZ(Type type, Annotation[] annotationArr, Retrofit retrofit, TypedInput typedInput);
}
