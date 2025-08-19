package com.bytedance.ies.ugc.aweme.dito.core;

import X.C1911490zjU;
import X.C1911540zjZ;
import X.C1916670zrq;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public /* synthetic */ class DitoFragment$initDataCenter$10$1 extends FunctionReferenceImpl implements Function4<RecyclerView, C1911490zjU, Integer, Function1<? super Long, ? extends Unit>, Unit> {
    public DitoFragment$initDataCenter$10$1(Object obj) {
        super(4, obj, DitoFragment.class, "doTopModel", "doTopModel(Landroidx/recyclerview/widget/RecyclerView;Lcom/bytedance/ies/ugc/aweme/dito/core/viewmodel/TopModelData;ILkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(RecyclerView recyclerView, C1911490zjU c1911490zjU, Integer num, Function1<? super Long, ? extends Unit> function1) {
        invoke(recyclerView, c1911490zjU, num.intValue(), (Function1<? super Long, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke(RecyclerView p0, C1911490zjU p1, int i, Function1<? super Long, Unit> function1) {
        int height;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        DitoFragment ditoFragment = (DitoFragment) this.receiver;
        ditoFragment.getClass();
        C1916670zrq.LIZ.i("Dito", "doTopModel");
        if (ditoFragment.h && p1.LIZJ) {
            height = ditoFragment.WV().getHeight();
        } else {
            height = 0;
        }
        new C1911540zjZ(p0.getLayoutManager()).LIZ(i, height + p1.LIZIZ);
        if (function1 != null) {
            function1.invoke(500L);
        }
    }
}
