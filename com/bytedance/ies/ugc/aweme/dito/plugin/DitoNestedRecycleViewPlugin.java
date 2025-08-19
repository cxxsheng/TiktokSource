package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C16WM;
import X.C16WP;
import X.C1911460zjR;
import X.C1911470zjS;
import X.InterfaceC1911420zjN;
import X.InterfaceC1917910ztq;
import Y.AObjectS90S0200000_37;
import android.graphics.Rect;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoNestedRecycleViewPlugin implements InterfaceC1911420zjN, InterfaceC1917910ztq {
    public DitoViewModel a;
    public final Rect b = new Rect();
    public final Rect c = new Rect();

    @Override // X.InterfaceC1911420zjN
    public final String getName() {
        String name = DitoNestedRecycleViewPlugin.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // X.InterfaceC1911420zjN
    public final void LIZJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.a = ditoViewModel;
        ditoViewModel.g.LJJII().observe(ditoViewModel.a, new AObjectS90S0200000_37(ditoViewModel, this, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1917910ztq
    public final int LIZ(C16WP c16wp) {
        DitoViewModel ditoViewModel;
        DitoStickLayout ditoStickLayoutAW;
        Pair<String, C1911470zjS> lastStickPair;
        BaseDitoView baseDitoView;
        String strLJJIZ = null;
        if ((c16wp instanceof BaseDitoView) && (baseDitoView = (BaseDitoView) c16wp) != null) {
            strLJJIZ = baseDitoView.LJJIZ();
        }
        if (DitoExtUtilsKt.isNotNullOrEmpty(strLJJIZ) && (ditoViewModel = this.a) != null && (ditoStickLayoutAW = ditoViewModel.a.aW()) != null && (lastStickPair = ditoStickLayoutAW.getLastStickPair()) != null && Intrinsics.areEqual(lastStickPair.getFirst(), strLJJIZ) && lastStickPair.getSecond().LIZJ == 1) {
            return lastStickPair.getSecond().LIZIZ.getHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC1917910ztq
    public final Rect LIZIZ(C16WM nestedRecyclerView) {
        int i;
        DitoStickLayout ditoStickLayoutLIZIZ;
        Intrinsics.checkNotNullParameter(nestedRecyclerView, "nestedRecyclerView");
        this.b.setEmpty();
        DitoViewModel ditoViewModel = this.a;
        if (ditoViewModel != null && (ditoStickLayoutLIZIZ = C1911460zjR.LIZIZ(ditoViewModel.a)) != null) {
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
            ditoFragment.UV().getGlobalVisibleRect(this.b);
        }
        int i4 = this.b.top;
        Rect rect3 = this.c;
        if (i4 >= rect3.top && i4 <= (i = rect3.bottom)) {
            rect3.bottom = i - (i - i4);
        }
        return rect3;
    }
}
