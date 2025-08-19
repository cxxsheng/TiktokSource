package com.bytedance.locallife.dito.core;

import X.C0IUO;
import X.C0IUP;
import X.C1911500zjV;
import X.C1916390zrO;
import X.C2383611ICm;
import Y.AObjectS0S0211000_37;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final /* synthetic */ class DitoFragment$initDataCenter$11$1 extends FunctionReferenceImpl implements Function4<RecyclerView, C1911500zjV, Integer, Function1<? super Long, ? extends Unit>, Unit> {
    public DitoFragment$initDataCenter$11$1(Object obj) {
        super(4, obj, DitoFragment.class, "doSmoothTopModel", "doSmoothTopModel(Landroidx/recyclerview/widget/RecyclerView;Lcom/bytedance/locallife/dito/core/viewmodel/TopModelData;ILkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(RecyclerView recyclerView, C1911500zjV c1911500zjV, Integer num, Function1<? super Long, ? extends Unit> function1) {
        invoke(recyclerView, c1911500zjV, num.intValue(), (Function1<? super Long, Unit>) function1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(RecyclerView p0, C1911500zjV p1, int i, final Function1<? super Long, Unit> function1) {
        int height;
        C0IUO c0iuo;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        DitoFragment ditoFragment = (DitoFragment) this.receiver;
        ditoFragment.getClass();
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        c1916390zrO.i("Dito", "doSmoothTopModel");
        if (ditoFragment.h && p1.LIZJ) {
            height = ditoFragment.YV().getHeight();
        } else {
            height = 0;
        }
        int i2 = height + p1.LIZIZ;
        if (p1.LJFF && ditoFragment.cW().LJ.LIZ != 0) {
            ditoFragment.PV().LJJJJZ().observe(ditoFragment, new AObjectS0S0211000_37(p0, i, ditoFragment, 1));
        }
        float f = p1.LIZLLL;
        boolean z = p1.LJI;
        boolean z2 = p1.LJII;
        String str = p1.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("smoothScrollToPosition ");
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        c1916390zrO.d("DynamicFragment", StringBuilderCache.release(sb));
        DitoViewModel ditoViewModelEW = ditoFragment.eW();
        DitoStickLayout ditoStickLayoutDW = ditoFragment.dW();
        if (function1 == null) {
            c0iuo = 0;
        } else {
            c0iuo = new C0IUP() { // from class: X.0IUO
                @Override // X.C0IUP
                public final void LIZ(long j) {
                    long jMin = Math.min(Math.max(j, 0L), 5000L);
                    Function1<Long, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Long.valueOf(jMin));
                    }
                }
            };
        }
        new C2383611ICm(p0, i, i2, f, z, ditoViewModelEW, ditoStickLayoutDW, z2, c0iuo, str).LIZIZ();
    }
}
