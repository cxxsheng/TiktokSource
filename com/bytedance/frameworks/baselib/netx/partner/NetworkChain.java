package com.bytedance.frameworks.baselib.netx.partner;

import X.C1292250jci;
import X.InterfaceC1292220jcf;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetworkChain {
    public final Call<?> LIZ;
    public final RetrofitMetrics LIZIZ;
    public final C1292250jci LIZJ;
    public final Lazy LIZLLL;

    public final Object LIZ(InterfaceC1292220jcf key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Map) this.LIZLLL.getValue()).get(key);
    }

    public NetworkChain(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZ = chain.call();
        this.LIZIZ = chain.metrics();
        this.LIZJ = new C1292250jci();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(103));
    }

    public final void LIZIZ(InterfaceC1292220jcf key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            ((Map) this.LIZLLL.getValue()).remove(key);
        } else {
            ((Map) this.LIZLLL.getValue()).put(key, obj);
        }
    }
}
