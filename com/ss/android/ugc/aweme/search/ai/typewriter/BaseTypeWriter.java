package com.ss.android.ugc.aweme.search.ai.typewriter;

import X.C0LPV;
import X.C0LS2;
import X.C547360LRz;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes6.dex */
public abstract class BaseTypeWriter<T extends C0LS2> {
    public final Lazy LIZ;
    public final MutableSharedFlow LIZIZ;

    public abstract void LIZ();

    public abstract C547360LRz LIZIZ();

    public abstract int LIZJ();

    public abstract void LJ();

    public abstract void LJFF();

    public abstract void LJI(int i);

    public abstract void LJII(String str, boolean z, boolean z2);

    public abstract void LJIIIIZZ();

    public final MutableSharedFlow<C0LPV> LIZLLL() {
        return (MutableSharedFlow) this.LIZ.getValue();
    }

    public BaseTypeWriter(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(393));
        this.LIZIZ = LIZLLL();
    }
}
