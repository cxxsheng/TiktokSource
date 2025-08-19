package com.ss.android.ugc.aweme.localize.core.storage;

import X.InterfaceC376920EjP;
import X.InterfaceC377510EkM;
import X.InterfaceC377620EkX;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class EmptyTableStorage<V> implements InterfaceC376920EjP<V> {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC376920EjP
    public final String getTargetUid() {
        return "";
    }

    @Override // X.InterfaceC376920EjP
    public final void release() {
    }

    @Override // X.InterfaceC376920EjP
    public final InterfaceC377510EkM<V> LIZIZ() {
        return (InterfaceC377510EkM) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC376920EjP
    public final InterfaceC377620EkX<V> LIZJ() {
        return (InterfaceC377620EkX) this.LIZ.getValue();
    }

    @Override // X.InterfaceC376920EjP
    public final InterfaceC377620EkX<V> LIZLLL() {
        return (InterfaceC377620EkX) this.LIZ.getValue();
    }

    @Override // X.InterfaceC376920EjP
    public final InterfaceC377620EkX<V> LJ() {
        return (InterfaceC377620EkX) this.LIZ.getValue();
    }

    @Override // X.InterfaceC376920EjP
    public final Object LIZ(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public EmptyTableStorage(Class<V> entityClass) {
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(271));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(272));
    }
}
