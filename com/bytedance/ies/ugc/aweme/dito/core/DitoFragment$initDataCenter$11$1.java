package com.bytedance.ies.ugc.aweme.dito.core;

import X.C0IUM;
import X.C0IUN;
import X.C1911490zjU;
import X.C1916670zrq;
import X.C2383601ICl;
import Y.AObjectS0S0211000_37;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public /* synthetic */ class DitoFragment$initDataCenter$11$1 extends FunctionReferenceImpl implements Function4<RecyclerView, C1911490zjU, Integer, Function1<? super Long, ? extends Unit>, Unit> {
    public DitoFragment$initDataCenter$11$1(Object obj) {
        super(4, obj, DitoFragment.class, "doSmoothTopModel", "doSmoothTopModel(Landroidx/recyclerview/widget/RecyclerView;Lcom/bytedance/ies/ugc/aweme/dito/core/viewmodel/TopModelData;ILkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(RecyclerView recyclerView, C1911490zjU c1911490zjU, Integer num, Function1<? super Long, ? extends Unit> function1) {
        invoke(recyclerView, c1911490zjU, num.intValue(), (Function1<? super Long, Unit>) function1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(RecyclerView p0, C1911490zjU p1, int i, final Function1<? super Long, Unit> function1) {
        int height;
        C0IUM c0ium;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        DitoFragment ditoFragment = (DitoFragment) this.receiver;
        ditoFragment.getClass();
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        c1916670zrq.i("Dito", "doSmoothTopModel");
        if (ditoFragment.h && p1.LIZJ) {
            height = ditoFragment.WV().getHeight();
        } else {
            height = 0;
        }
        int i2 = height + p1.LIZIZ;
        if (p1.LJFF && ditoFragment.ZV().LJ.LIZ != 0) {
            ditoFragment.OV().LJJJJLL().observe(ditoFragment, new AObjectS0S0211000_37(p0, i, ditoFragment, 0));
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
        c1916670zrq.d("DynamicFragment", StringBuilderCache.release(sb));
        DitoViewModel ditoViewModelCW = ditoFragment.cW();
        DitoStickLayout ditoStickLayoutAW = ditoFragment.aW();
        if (function1 == null) {
            c0ium = 0;
        } else {
            c0ium = new C0IUN() { // from class: X.0IUM
                @Override // X.C0IUN
                public final void LIZ(long j) {
                    long jMin = Math.min(Math.max(j, 0L), 5000L);
                    Function1<Long, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Long.valueOf(jMin));
                    }
                }
            };
        }
        new C2383601ICl(p0, i, i2, f, z, ditoViewModelCW, ditoStickLayoutAW, z2, c0ium, str).LIZIZ();
    }
}
