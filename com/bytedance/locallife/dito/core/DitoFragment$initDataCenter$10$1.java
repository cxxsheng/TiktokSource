package com.bytedance.locallife.dito.core;

import X.C1911500zjV;
import X.C1911550zja;
import X.C1916390zrO;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final /* synthetic */ class DitoFragment$initDataCenter$10$1 extends FunctionReferenceImpl implements Function4<RecyclerView, C1911500zjV, Integer, Function1<? super Long, ? extends Unit>, Unit> {
    public DitoFragment$initDataCenter$10$1(Object obj) {
        super(4, obj, DitoFragment.class, "doTopModel", "doTopModel(Landroidx/recyclerview/widget/RecyclerView;Lcom/bytedance/locallife/dito/core/viewmodel/TopModelData;ILkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(RecyclerView recyclerView, C1911500zjV c1911500zjV, Integer num, Function1<? super Long, ? extends Unit> function1) {
        invoke(recyclerView, c1911500zjV, num.intValue(), (Function1<? super Long, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke(RecyclerView p0, C1911500zjV p1, int i, Function1<? super Long, Unit> function1) {
        int height;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        DitoFragment ditoFragment = (DitoFragment) this.receiver;
        ditoFragment.getClass();
        C1916390zrO.LIZ.i("Dito", "doTopModel");
        if (ditoFragment.h && p1.LIZJ) {
            height = ditoFragment.YV().getHeight();
        } else {
            height = 0;
        }
        new C1911550zja(p0.getLayoutManager()).LIZ(i, height + p1.LIZIZ);
        if (function1 != null) {
            function1.invoke(500L);
        }
    }
}
