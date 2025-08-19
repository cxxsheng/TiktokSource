package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import X.InterfaceC551800Ldn;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ObjectHelperImpl implements InterfaceC551800Ldn {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS297S0000000_1.get$arr$(741));

    @Override // X.InterfaceC551800Ldn
    public final <MODEL> MODEL LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        MODEL model = (MODEL) ((Map) this.a.getValue()).get(key);
        if (model == null) {
            return null;
        }
        return model;
    }

    @Override // X.InterfaceC551800Ldn
    public final <MODEL> void LIZLLL(MODEL value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((Map) this.a.getValue()).put(value.getClass().getName(), value);
    }

    @Override // X.InterfaceC551800Ldn
    public final <MODEL> MODEL LJII(Class<MODEL> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        MODEL model = (MODEL) ((Map) this.a.getValue()).get(clazz.getName());
        if (model == null) {
            return null;
        }
        return model;
    }

    @Override // X.InterfaceC551800Ldn
    public final void LJIIJ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((Map) this.a.getValue()).put(key, value);
    }
}
