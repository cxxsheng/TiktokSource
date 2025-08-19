package com.ss.android.ugc.aweme.dito.performance;

import X.InterfaceC1911420zjN;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class AbsPerformancePlugin implements InterfaceC1911420zjN {
    public DitoViewModel a;

    public abstract void LJI(DitoViewModel ditoViewModel);

    public final DitoDataCenter LIZLLL() {
        return LJFF().g;
    }

    public final DitoFragment LJ() {
        return LJFF().a;
    }

    public final DitoViewModel LJFF() {
        DitoViewModel ditoViewModel = this.a;
        if (ditoViewModel != null) {
            return ditoViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoViewMode");
        return null;
    }

    @Override // X.InterfaceC1911420zjN
    public String getName() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // X.InterfaceC1911420zjN
    public final void LIZJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.a = ditoViewModel;
        LJI(ditoViewModel);
    }
}
