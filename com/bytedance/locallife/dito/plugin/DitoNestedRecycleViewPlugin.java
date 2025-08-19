package com.bytedance.locallife.dito.plugin;

import X.C16WL;
import X.C16WQ;
import X.C1911360zjH;
import X.C1911370zjI;
import X.C1912220zkf;
import X.InterfaceC1911430zjO;
import X.InterfaceC1917920ztr;
import Y.AObjectS90S0200000_37;
import android.graphics.Rect;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoNestedRecycleViewPlugin implements InterfaceC1911430zjO, InterfaceC1917920ztr {
    public DitoViewModel a;
    public final Rect b = new Rect();
    public final Rect c = new Rect();

    @Override // X.InterfaceC1911430zjO
    public final String getName() {
        String name = DitoNestedRecycleViewPlugin.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "this::class.java.name");
        return name;
    }

    @Override // X.InterfaceC1911430zjO
    public final void LIZJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.a = ditoViewModel;
        ditoViewModel.g.LJJII().observe(ditoViewModel.a, new AObjectS90S0200000_37(ditoViewModel, this, 5));
    }

    @Override // X.InterfaceC1917920ztr
    public final Rect LIZ(C16WL nestedRecyclerView) {
        int i;
        DitoStickLayout ditoStickLayoutLIZIZ;
        Intrinsics.checkNotNullParameter(nestedRecyclerView, "nestedRecyclerView");
        this.b.setEmpty();
        DitoViewModel ditoViewModel = this.a;
        if (ditoViewModel != null && (ditoStickLayoutLIZIZ = C1911360zjH.LIZIZ(ditoViewModel.a)) != null) {
            ditoStickLayoutLIZIZ.getGlobalVisibleRect(this.b);
        }
        this.c.setEmpty();
        nestedRecyclerView.getGlobalVisibleRect(this.c);
        Rect rect = this.c;
        int i2 = rect.top;
        Rect rect2 = this.b;
        int i3 = rect2.bottom;
        if (i2 <= i3 && i3 <= rect.bottom) {
            rect.top = i2 + (i3 - i2);
        }
        rect2.setEmpty();
        DitoViewModel ditoViewModel2 = this.a;
        if (ditoViewModel2 != null) {
            DitoFragment ditoFragment = ditoViewModel2.a;
            Intrinsics.checkNotNullParameter(ditoFragment, "<this>");
            ditoFragment.WV().getGlobalVisibleRect(this.b);
        }
        int i4 = this.b.top;
        Rect rect3 = this.c;
        if (i4 >= rect3.top && i4 <= (i = rect3.bottom)) {
            rect3.bottom = i - (i - i4);
        }
        return rect3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1917920ztr
    public final int LIZIZ(C16WQ c16wq) {
        DitoViewModel ditoViewModel;
        DitoStickLayout ditoStickLayoutDW;
        Pair<String, C1911370zjI> lastStickPair;
        BaseDitoView baseDitoView;
        String strLJJIJIIJI = null;
        if ((c16wq instanceof BaseDitoView) && (baseDitoView = (BaseDitoView) c16wq) != null) {
            strLJJIJIIJI = baseDitoView.LJJIJIIJI();
        }
        if (C1912220zkf.LJIIIZ(strLJJIJIIJI) && (ditoViewModel = this.a) != null && (ditoStickLayoutDW = ditoViewModel.a.dW()) != null && (lastStickPair = ditoStickLayoutDW.getLastStickPair()) != null && Intrinsics.areEqual(lastStickPair.getFirst(), strLJJIJIIJI) && lastStickPair.getSecond().LIZJ == 1) {
            return lastStickPair.getSecond().LIZIZ.getHeight();
        }
        return 0;
    }
}
