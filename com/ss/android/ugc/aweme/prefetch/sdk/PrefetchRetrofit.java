package com.ss.android.ugc.aweme.prefetch.sdk;

import X.C1016670cSE;
import X.C1016680cSF;
import X.C1016690cSG;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PrefetchRetrofit {
    public final IRetrofit LIZ;
    public final boolean LIZIZ;

    public final <T> T LIZ(final Class<T> service) {
        Intrinsics.checkNotNullParameter(service, "service");
        final Object objCreate = this.LIZ.create(service);
        Intrinsics.checkNotNull(objCreate, "null cannot be cast to non-null type kotlin.Any");
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(service.getClassLoader(), new Class[]{service}, new InvocationHandler() { // from class: com.ss.android.ugc.aweme.prefetch.sdk.PrefetchRetrofit$create$1
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) throws NoSuchMethodException, SecurityException {
                String strJoinToString$default;
                if (method == null) {
                    return null;
                }
                if (Intrinsics.areEqual(method.getDeclaringClass(), service) && this.LIZIZ) {
                    if (objArr == null || (strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(objArr, Constants.ACCEPT_TIME_SEPARATOR_SERVER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS381S0000000_23.get$arr$(253), 30, (Object) null)) == null) {
                        strJoinToString$default = "";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(method.getName());
                    sb.append('(');
                    sb.append(strJoinToString$default);
                    sb.append(')');
                    String strRelease = StringBuilderCache.release(sb);
                    C1016690cSG c1016690cSG = C1016680cSF.LIZJ.get(obj);
                    if (c1016690cSG == null) {
                        c1016690cSG = new C1016690cSG(0);
                    }
                    RenamedLruCache<String, C1016670cSE> renamedLruCache = C1016680cSF.LIZ;
                    C1016670cSE c1016670cSE = renamedLruCache.get(strRelease);
                    if (c1016670cSE == null) {
                        c1016670cSE = new C1016670cSE(c1016690cSG);
                    }
                    renamedLruCache.put(strRelease, c1016670cSE);
                }
                Class<?> cls = objCreate.getClass();
                String name = method.getName();
                Class<?>[] parameterTypes = method.getParameterTypes();
                Method declaredMethod = cls.getDeclaredMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
                if (objArr == null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objCreate, new Object[0]);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objCreate, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public PrefetchRetrofit(IRetrofit realRetrofitImp, boolean z) {
        Intrinsics.checkNotNullParameter(realRetrofitImp, "realRetrofitImp");
        this.LIZ = realRetrofitImp;
        this.LIZIZ = z;
    }
}
