package com.bytedance.bdp.app.interactgame.core;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ListenerDispatchOwner<T> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(25));

    public final void LIZ(Function1<? super T, Unit> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        Iterator it = ((CopyOnWriteArrayList) this.LIZ.getValue()).iterator();
        while (it.hasNext()) {
            fn.invoke((Object) it.next());
        }
    }
}
