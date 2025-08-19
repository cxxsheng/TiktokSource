package com.ss.android.ugc.aweme.search.visualsearch.ability;

import X.AbstractC1199580hDF;
import X.C1072270dtu;
import X.C1190490gya;
import X.C1190620gyn;
import X.C1190630gyo;
import X.C1196550h8M;
import X.C855203Fr;
import X.C877210YMq;
import X.C881260Yav;
import Y.AObjectS82S0200000_26;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.widget.VisualSearchFeelGoodEntranceView;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualSearchFeelGoodAbility extends C1190620gyn {
    public final boolean c = true;
    public boolean d = true;
    public final NextLiveData<Boolean> e = new NextLiveData<>();
    public final int f = View.generateViewId();
    public FeelGoodEntranceParams g;
    public FrameLayout h;
    public VisualSearchFeelGoodEntranceView.Companion i;
    public Fragment j;
    public final ISearchFeelGoodUtils k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f12198m;
    public C1190490gya n;
    public final String o;

    public final void LJIIJ() {
        FrameLayout frameLayout;
        VisualSearchFeelGoodEntranceView.Companion companion;
        this.e.postValue(Boolean.TRUE);
        if (!this.d && (frameLayout = this.h) != null && (companion = this.i) != null) {
            companion.hideEntrance(frameLayout, Integer.valueOf(this.f));
        }
    }

    public VisualSearchFeelGoodAbility() {
        C1196550h8M c1196550h8MLJIJJ;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ();
        } else {
            c1196550h8MLJIJJ = null;
        }
        this.k = c1196550h8MLJIJJ;
        this.o = C1196550h8M.a.LIZLLL("vision_general");
    }

    public final void LJIIJJI() {
        FrameLayout frameLayout;
        VisualSearchFeelGoodEntranceView.Companion companion;
        if (!this.c) {
            return;
        }
        this.e.postValue(Boolean.FALSE);
        if (!this.d && (frameLayout = this.h) != null && (companion = this.i) != null) {
            companion.showEntrance(frameLayout, Integer.valueOf(this.f));
        }
    }

    @Override // X.C1190620gyn, X.InterfaceC1190660gyr
    public final void LJI(C1190630gyo abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        this.a = abilityContext;
        this.n = C881260Yav.LIZ(abilityContext.LIZIZ);
    }

    @Override // X.C1190620gyn, X.InterfaceC1190660gyr
    public final void LIZ(C1190630gyo abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        super.LIZ(abilityContext);
        this.j = abilityContext.LIZ;
        VisualSearchFeelGoodEntranceView.Companion companion = VisualSearchFeelGoodEntranceView.f9559m;
        VisualSearchFeelGoodEntranceView.n = 80;
        this.i = companion;
    }

    public final void LJIIIZ(FeelGoodEntranceParams feelGoodEntranceParams) {
        Fragment fragment;
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        FrameLayout frameLayout = this.h;
        if (frameLayout != null && (fragment = this.j) != null && (iSearchFeelGoodUtils = this.k) != null) {
            iSearchFeelGoodUtils.showFeelGoodView(fragment, frameLayout, feelGoodEntranceParams, this.i, Integer.valueOf(this.f));
        }
        this.d = false;
        this.g = feelGoodEntranceParams;
    }

    @Override // X.C1190620gyn, X.InterfaceC1190650gyq
    public final void setUserVisibleHint(boolean z) {
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        Fragment fragment = this.j;
        if (fragment != null) {
            if (z) {
                ISearchFeelGoodUtils iSearchFeelGoodUtils2 = this.k;
                if (iSearchFeelGoodUtils2 != null) {
                    iSearchFeelGoodUtils2.LIZ(fragment);
                    return;
                }
                return;
            }
            FrameLayout frameLayout = this.h;
            if (frameLayout != null && (iSearchFeelGoodUtils = this.k) != null) {
                iSearchFeelGoodUtils.hideFeelGoodTips(frameLayout, Integer.valueOf(this.f));
            }
            ISearchFeelGoodUtils iSearchFeelGoodUtils3 = this.k;
            if (iSearchFeelGoodUtils3 == null) {
                return;
            }
            iSearchFeelGoodUtils3.LIZIZ(fragment);
        }
    }

    public final void LJIIL(FeelGoodEntranceParams params) {
        NextLiveData<Integer> nextLiveData;
        Integer value;
        Intrinsics.checkNotNullParameter(params, "params");
        C1190490gya c1190490gya = this.n;
        if (c1190490gya == null || (nextLiveData = c1190490gya.b) == null || (value = nextLiveData.getValue()) == null || value.intValue() != 0 || !this.c) {
            return;
        }
        if (this.e.getValue() != null && !Intrinsics.areEqual(this.e.getValue(), Boolean.FALSE)) {
            Fragment fragment = this.j;
            if (fragment != null) {
                this.e.observe(fragment, new AObjectS82S0200000_26(params, this, 21));
                return;
            }
            return;
        }
        LJIIIZ(params);
    }

    @Override // X.C1190620gyn, X.InterfaceC1190650gyq
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity fragmentActivity;
        C1190490gya c1190490gya;
        NextLiveData<Integer> nextLiveData;
        FragmentActivity fragmentActivity2;
        View viewFindViewById;
        VisualSearchBehavior visualSearchBehaviorLIZ;
        FrameLayout frameLayout;
        FragmentActivity fragmentActivity3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.h == null) {
            C1190630gyo c1190630gyo = this.a;
            FrameLayout frameLayout2 = null;
            if (c1190630gyo != null && (fragmentActivity3 = c1190630gyo.LIZIZ) != null) {
                frameLayout = (FrameLayout) fragmentActivity3.findViewById(R.id._4w2_res_0x7f0ac849);
            } else {
                frameLayout = null;
            }
            if (frameLayout instanceof FrameLayout) {
                frameLayout2 = frameLayout;
            }
            this.h = frameLayout2;
        }
        C1190630gyo c1190630gyo2 = this.a;
        if (c1190630gyo2 != null && (fragmentActivity2 = c1190630gyo2.LIZIZ) != null && (viewFindViewById = fragmentActivity2.findViewById(R.id._4xn_res_0x7f0ac862)) != null && (visualSearchBehaviorLIZ = C1072270dtu.LIZ(viewFindViewById)) != null) {
            visualSearchBehaviorLIZ.LJFF(new AbstractC1199580hDF() { // from class: X.0h6h
                @Override // X.AbstractC1199580hDF
                public final void LIZ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.AbstractC1199580hDF
                public final void LIZIZ(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        this.LIZ.LJIIJ();
                    } else {
                        if (i == 1) {
                            return;
                        }
                        this.LIZ.LJIIJJI();
                    }
                }
            });
        }
        C1190630gyo c1190630gyo3 = this.a;
        if (c1190630gyo3 != null && (fragmentActivity = c1190630gyo3.LIZIZ) != null && (c1190490gya = this.n) != null && (nextLiveData = c1190490gya.b) != null) {
            nextLiveData.observe(fragmentActivity, new C855203Fr(new ALambdaS910S0100000_26(this, 634)));
        }
    }
}
