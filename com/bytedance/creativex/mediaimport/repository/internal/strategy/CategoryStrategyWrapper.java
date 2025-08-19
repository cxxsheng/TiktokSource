package com.bytedance.creativex.mediaimport.repository.internal.strategy;

import X.C0M99;
import X.InterfaceC546960LQl;
import X.InterfaceC567750M8k;
import X.InterfaceC567760M8l;
import X.InterfaceC568000M9j;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CategoryStrategyWrapper implements InterfaceC567760M8l {
    public final InterfaceC567760M8l LIZ;
    public final Map<InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>> LIZIZ;

    @Override // X.InterfaceC567550M7q
    public final List<InterfaceC546960LQl> LIZJ(InterfaceC568000M9j item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.LIZ.LIZJ(item);
    }

    @Override // X.InterfaceC567760M8l, X.InterfaceC567550M7q
    public Comparator<InterfaceC546960LQl> getComparator() {
        return this.LIZ.getComparator();
    }

    @Override // X.InterfaceC567760M8l
    public final List<C0M99> w1() {
        return this.LIZ.w1();
    }

    @Override // X.InterfaceC567760M8l
    public final Function1<InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>> x1() {
        return new ALambdaS897S0100000_13(this, 38);
    }

    public CategoryStrategyWrapper(Map groupStrategies, InterfaceC567760M8l categoryStrategy) {
        Intrinsics.checkNotNullParameter(categoryStrategy, "categoryStrategy");
        Intrinsics.checkNotNullParameter(groupStrategies, "groupStrategies");
        this.LIZ = categoryStrategy;
        this.LIZIZ = groupStrategies;
    }
}
