package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.autoplay;

import X.C03ML;
import X.C0YI7;
import X.C0ZEF;
import X.C0ZHJ;
import X.C901330ZHk;
import X.C901390ZHq;
import X.InterfaceC872300Y3t;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.t;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAutoPlayModule extends C901390ZHq implements C0YI7, C0ZHJ {
    public a0 d;
    public boolean e;
    public SearchIntermediateViewModel f;

    @Override // X.C0ZHJ
    public final void LJ(boolean z) {
    }

    @Override // X.C0ZHJ
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.C0ZHJ
    public final void onDestroy() {
    }

    @Override // X.C0ZHJ
    public final void onDestroyView() {
    }

    @Override // X.C0ZHJ
    public final void onStart() {
    }

    @Override // X.C0ZHJ
    public final void onStop() {
    }

    @Override // X.C0YI7
    public final a0 LJII() {
        return this.d;
    }

    @Override // X.C0YI7
    public final InterfaceC872300Y3t LIZ() {
        return LJIILLIIL().LJ;
    }

    @Override // X.C0ZHJ
    public final void onPause() {
        a0 a0Var = this.d;
        if (a0Var != null) {
            a0Var.LJIILJJIL();
        }
    }

    @Override // X.C0ZHJ
    public final void onResume() {
        a0 a0Var = this.d;
        if (a0Var != null) {
            a0Var.LJIILL();
        }
    }

    public final void LJIJI() {
        SearchIntermediateViewModel searchIntermediateViewModel;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        if (this.e && (searchIntermediateViewModel = this.f) != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            a0 a0Var = this.d;
            if (a0Var != null) {
                a0Var.LJIILL();
                return;
            }
            return;
        }
        a0 a0Var2 = this.d;
        if (a0Var2 != null) {
            a0Var2.LJIILJJIL();
        }
        SearchMediaCenter.LIZ.LIZ();
    }

    @Override // X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        if (z != this.e) {
            this.e = z;
            LJIJI();
        }
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        SearchIntermediateViewModel.Companion.getClass();
        SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
        searchIntermediateViewModelLIZIZ.yl1().observe(moduleContext.LIZIZ, new C03ML(new ALambdaS905S0100000_21(this, 83)));
        this.f = searchIntermediateViewModelLIZIZ;
    }

    @Override // X.C0YI7
    public final void LJIIL(C0ZEF viewAbstract) {
        Intrinsics.checkNotNullParameter(viewAbstract, "viewAbstract");
        View view = LJIILLIIL().LJFF;
        if (view == null) {
            return;
        }
        a0 a0Var = new a0(viewAbstract, (t) null, (a0.c) null);
        this.d = a0Var;
        a0Var.LJII = new SearchHittingArea(view, a0Var);
        LJIILLIIL().LJIILIIL = this.d;
    }

    @Override // X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
