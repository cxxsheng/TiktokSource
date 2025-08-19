package com.ss.android.ugc.aweme.recuser.decoupling;

import X.AbstractC192319105q;
import X.C0FFU;
import androidx.recyclerview.widget.GridLayoutManager;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GridLayoutInfoGroup implements C0FFU {
    public final Set<C0FFU> a;
    public final Function1<Integer, Pair<C0FFU, Integer>> b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.C0FFU
    public final GridLayoutManager.SpanSizeLookup LJJJLZIJ() {
        return (GridLayoutManager.SpanSizeLookup) this.c.getValue();
    }

    @Override // X.C0FFU
    public final AbstractC192319105q LLJILLL() {
        return (AbstractC192319105q) this.d.getValue();
    }

    @Override // X.C0FFU
    public final int getSpanCount() {
        Iterator<T> it = this.a.iterator();
        int spanCount = 1;
        while (it.hasNext()) {
            spanCount *= ((C0FFU) it.next()).getSpanCount();
        }
        return spanCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GridLayoutInfoGroup(Set<? extends C0FFU> providers, Function1<? super Integer, ? extends Pair<? extends C0FFU, Integer>> globalPosToLocalProviderMapper) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(globalPosToLocalProviderMapper, "globalPosToLocalProviderMapper");
        this.a = providers;
        this.b = globalPosToLocalProviderMapper;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 391));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 390));
    }
}
