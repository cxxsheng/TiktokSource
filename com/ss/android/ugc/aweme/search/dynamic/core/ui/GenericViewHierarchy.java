package com.ss.android.ugc.aweme.search.dynamic.core.ui;

import X.C1211300hW9;
import X.C890430Ypi;
import X.C893980YvR;
import X.InterfaceC889010YnQ;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class GenericViewHierarchy implements InterfaceC889010YnQ {
    public final DynamicCardContext LIZ;
    public final Lazy LIZIZ;
    public AnnieXLynxView LIZJ;

    @Override // X.InterfaceC889010YnQ
    public final AnnieXLynxView LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC889010YnQ
    public final C890430Ypi LIZ() {
        return LJ();
    }

    @Override // X.InterfaceC889010YnQ
    public View LIZIZ() {
        return LJ();
    }

    @Override // X.InterfaceC889010YnQ
    public final void clear() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJ());
    }

    public final C890430Ypi LJ() {
        return (C890430Ypi) this.LIZIZ.getValue();
    }

    public GenericViewHierarchy(DynamicCardContext cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 976));
    }

    @Override // X.InterfaceC889010YnQ
    public final void LIZJ(AnnieXLynxView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJ().setAnnieXLynxView(view);
        this.LIZJ = view;
        int i = -1;
        if (C1211300hW9.LIZLLL() && SearchAutoMultiColumnExperiment.LIZ()) {
            LJ().addView(view, new FrameLayout.LayoutParams(-1, -2));
        } else {
            LJ().addView(view);
        }
        if (!C1211300hW9.LIZLLL() || !SearchAutoMultiColumnExperiment.LIZ()) {
            i = -2;
        }
        C890430Ypi c890430YpiLJ = LJ();
        ISearchDynamicHost.LIZ.getClass();
        c890430YpiLJ.addView(C893980YvR.LIZ().LIZJ(this.LIZ.a), new FrameLayout.LayoutParams(i, -2));
    }
}
