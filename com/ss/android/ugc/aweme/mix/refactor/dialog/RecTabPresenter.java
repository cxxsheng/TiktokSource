package com.ss.android.ugc.aweme.mix.refactor.dialog;

import X.C1699430uDS;
import X.C1699650uDo;
import X.C1699660uDp;
import X.C1699700uDt;
import X.C1699790uE2;
import X.C23573095k;
import Y.AObjectS170S0100000_33;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.flow.RecommendCompilationFlowV2;
import com.ss.android.ugc.aweme.mix.videodetail.CompilationTabView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RecTabPresenter {
    public final View LIZ;
    public final C1699430uDS LIZIZ;
    public final CompilationListFragment LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public C1699700uDt LJI;
    public final AObjectS170S0100000_33 LJII;
    public final AObjectS170S0100000_33 LJIIIIZZ;
    public int LJIIIZ;
    public long LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;

    public final C1699790uE2 LIZ() {
        return (C1699790uE2) this.LJFF.getValue();
    }

    public final RecyclerView LIZLLL() {
        return (RecyclerView) this.LJ.getValue();
    }

    public final CompilationTabView LJ() {
        return (CompilationTabView) this.LIZLLL.getValue();
    }

    public final boolean LJFF() {
        if (this.LIZIZ.LIZLLL && this.LJIIL) {
            return true;
        }
        return false;
    }

    public final CompilationFlow LIZIZ() {
        C1699660uDp c1699660uDp = this.LIZJ.CV().a.n;
        if (c1699660uDp != null) {
            return c1699660uDp.LIZ();
        }
        return null;
    }

    public final void LJI() {
        LinearLayoutManager linearLayoutManager;
        CompilationTabView compilationTabViewLJ = LJ();
        if (compilationTabViewLJ != null && compilationTabViewLJ.getCurrentTab() == 1) {
            this.LIZJ.NV(1);
            RecyclerView recyclerViewLIZLLL = LIZLLL();
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerViewLIZLLL != null) {
                layoutManager = recyclerViewLIZLLL.getLayoutManager();
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(this.LIZJ.j, -C23573095k.LIZLLL(32));
            }
        }
    }

    public final RecommendCompilationFlowV2 LIZJ() {
        RecommendCompilationFlowV2 recommendCompilationFlowV2;
        if (!LJFF()) {
            return null;
        }
        if (this.LJI == null) {
            C1699700uDt c1699700uDtSM = this.LIZJ.CV().SM();
            if (c1699700uDtSM == null) {
                C1699650uDo c1699650uDoTr = this.LIZJ.CV().tr();
                if (c1699650uDoTr != null) {
                    c1699700uDtSM = (C1699700uDt) c1699650uDoTr.LJI.getValue();
                } else {
                    c1699700uDtSM = null;
                }
            }
            this.LJI = c1699700uDtSM;
            if (c1699700uDtSM != null && (recommendCompilationFlowV2 = c1699700uDtSM.LIZ) != null) {
                LifecycleOwner lifecycleOwner = this.LIZJ;
                recommendCompilationFlowV2.ol1().observe(lifecycleOwner, this.LJII);
                BaseDataFlowViewModel.this.e.observe(lifecycleOwner, this.LJIIIIZZ);
            }
        }
        C1699700uDt c1699700uDt = this.LJI;
        if (c1699700uDt == null) {
            return null;
        }
        return c1699700uDt.LIZ;
    }

    public final void LJII(boolean z) {
        BaseDataFlowViewModel<T, K>.a aVar;
        if (LJFF()) {
            CompilationFlow compilationFlowLIZIZ = LIZIZ();
            if (compilationFlowLIZIZ != null && (aVar = compilationFlowLIZIZ.f10126t) != null && BaseDataFlowViewModel.this.q) {
                return;
            }
            RecommendCompilationFlowV2 recommendCompilationFlowV2LIZJ = LIZJ();
            if (z) {
                if (recommendCompilationFlowV2LIZJ == null) {
                    return;
                }
                List<Aweme> listNl1 = recommendCompilationFlowV2LIZJ.nl1();
                if ((listNl1 != null && !listNl1.isEmpty()) || recommendCompilationFlowV2LIZJ == null) {
                    return;
                }
                recommendCompilationFlowV2LIZJ.qU(null);
                return;
            }
            if (recommendCompilationFlowV2LIZJ == null) {
                return;
            }
            recommendCompilationFlowV2LIZJ.rl1(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(List<? extends Aweme> list) {
        List list2;
        CompilationFlow compilationFlowLIZIZ;
        List<Aweme> listNl1;
        BaseDataFlowViewModel<T, K>.a aVar;
        C1699790uE2 c1699790uE2LIZ = LIZ();
        if (c1699790uE2LIZ != null) {
            list2 = c1699790uE2LIZ.mItems;
        } else {
            list2 = null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        this.LIZJ.j = 0;
        CompilationFlow compilationFlowLIZIZ2 = LIZIZ();
        if ((compilationFlowLIZIZ2 == null || (aVar = compilationFlowLIZIZ2.f10126t) == null || !BaseDataFlowViewModel.this.q) && (compilationFlowLIZIZ = LIZIZ()) != null && (listNl1 = compilationFlowLIZIZ.nl1()) != null) {
            arrayList.addAll(0, listNl1);
            this.LIZJ.j = ((ArrayList) listNl1).size();
        }
        C1699790uE2 c1699790uE2LIZ2 = LIZ();
        if (c1699790uE2LIZ2 != 0) {
            c1699790uE2LIZ2.LLLLZLL(LIZLLL(), list2, arrayList);
        }
        C1699790uE2 c1699790uE2LIZ3 = LIZ();
        if (c1699790uE2LIZ3 != null) {
            c1699790uE2LIZ3.A = this.LIZJ.j;
        }
    }

    public RecTabPresenter(View view, C1699430uDS config, CompilationListFragment component) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = view;
        this.LIZIZ = config;
        this.LIZJ = component;
        this.LIZLLL = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 577));
        this.LJ = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 576));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 575));
        this.LJII = new AObjectS170S0100000_33(this, 294);
        this.LJIIIIZZ = new AObjectS170S0100000_33(this, 295);
        this.LJIIJ = 1L;
    }
}
