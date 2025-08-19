package com.ss.android.ugc.aweme.search.visualsearch.container.mix;

import X.AbstractC1023460cdB;
import X.AbstractC884590YgI;
import X.C0Z77;
import X.C0Z7B;
import X.C0ZET;
import X.C0ZF3;
import X.C2295541EmT;
import X.C2295561EmV;
import X.C837900WnB;
import X.C875990YHy;
import X.C879440YVf;
import X.C894700Ywb;
import X.C898510Z6o;
import X.C900620ZEr;
import X.InterfaceC884600YgJ;
import X.InterfaceC890040Yp5;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisualCardPreloadExperiment;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.ugc.android.cachalot.common.CachalotExtendsKt;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class MixCachalotViewModule extends CachalotViewModule implements InterfaceC890040Yp5 {
    public final String j;
    public VisualSearchResultViewModel k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12200m;
    public final AObjectS159S0100000_21 n;
    public final AObjectS159S0100000_21 o;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule
    public String LJIL() {
        return "vision_general";
    }

    @Override // X.InterfaceC890040Yp5
    public final AbstractC1023460cdB<?, ?> LJIIZILJ() {
        AbstractC884590YgI abstractC884590YgI;
        InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJLJIJJ = LJIJJ();
        if (!(interfaceC884600YgJLJIJJ instanceof C875990YHy) || (abstractC884590YgI = (AbstractC884590YgI) interfaceC884600YgJLJIJJ) == null) {
            return null;
        }
        return abstractC884590YgI.e;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.C0ZHQ, X.C901390ZHq, X.C0ZHN
    public final void LJFF() {
        MutableLiveData<Integer> mutableLiveData;
        VisualSearchResultViewModel visualSearchResultViewModel = this.k;
        if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.e) != null) {
            mutableLiveData.removeObserver(this.n);
        }
        super.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule
    public final void LJJ() {
        super.LJJ();
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (cachalotContext != null) {
                cachalotContext.LIZIZ(InterfaceC890040Yp5.class, new ALambdaS852S0100000_21(this, 1025));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        this.f12200m = false;
        VisualSearchResultViewModel visualSearchResultViewModel = this.k;
        if (visualSearchResultViewModel != null) {
            visualSearchResultViewModel.wl1(LJIL(), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        boolean z = true;
        this.f12200m = true;
        VisualSearchResultViewModel visualSearchResultViewModel = this.k;
        if (visualSearchResultViewModel != null) {
            String strLJIL = LJIL();
            if (!this.l) {
                z = false;
            }
            visualSearchResultViewModel.wl1(strLJIL, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule
    public final C0ZF3 LJJI() {
        if (((SearchVisualCardPreloadExperiment.Config) SearchVisualCardPreloadExperiment.LIZIZ.getValue()).getEnable()) {
            C0ZET c0zet = C900620ZEr.LIZ;
            CachalotContext cachalotContextLIZJ = c0zet.LIZJ(LJIILLIIL().LIZ, LJIL());
            cachalotContextLIZJ.LJIIJ = new C0Z77() { // from class: com.ss.android.ugc.aweme.search.visualsearch.container.mix.MixCachalotViewModule$onCreateCachalotEngine$cachalotContext$1$1
                @Override // X.C0Z77
                public final C0Z7B VS() {
                    return null;
                }

                @Override // X.C0Z77
                public final void WG(DmtStatusView dmtStatusView) {
                }

                @Override // X.C0Z77
                public final int tQ() {
                    return 0;
                }

                @Override // X.C0Z77
                public final int vL() {
                    return 1;
                }

                @Override // X.C0Z77
                public final CachalotAsyncConfig<FeedStructModel> Xg() {
                    return new CachalotAsyncConfig<>(new C2295561EmV(AFLambdaS482S0000000_21.get$arr$(14), new C894700Ywb() { // from class: X.0YrD
                        @Override // X.C894700Ywb
                        public final int LJII() {
                            Integer maxPreloadCount = ((SearchVisualCardPreloadExperiment.Config) SearchVisualCardPreloadExperiment.LIZIZ.getValue()).getMaxPreloadCount();
                            if (maxPreloadCount != null) {
                                return maxPreloadCount.intValue();
                            }
                            return 2;
                        }
                    }, new C2295541EmT("vision_general"), false, false, 50), false, null, false, 0.0f, 0.0f, false, false, false, false, 2045);
                }

                @Override // X.C0Z77
                public final int eu(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    return -1;
                }
            };
            if (ABManager.getInstance().getIntValue(true, "search_visual_without_cachalot_vlayout", 31744, 0) == 1) {
                ContainerCore containerCoreLIZ = c0zet.LIZ(cachalotContextLIZJ, null, "cachalot.container.system.staggered.grid");
                Intrinsics.checkNotNull(containerCoreLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.SearchStaggeredGridFeedContainer");
                return (C0ZF3) containerCoreLIZ;
            }
            return CachalotExtendsKt.LIZ(c0zet, cachalotContextLIZJ);
        }
        if (ABManager.getInstance().getIntValue(true, "search_visual_without_cachalot_vlayout", 31744, 0) == 1) {
            C0ZET c0zet2 = C900620ZEr.LIZ;
            String containerName = LJIL();
            Context context = LJIILLIIL().LIZ;
            Intrinsics.checkNotNullParameter(c0zet2, "<this>");
            Intrinsics.checkNotNullParameter(containerName, "containerName");
            Intrinsics.checkNotNullParameter(context, "context");
            ContainerCore containerCoreLIZIZ = C0ZET.LIZIZ(c0zet2, containerName, "cachalot.container.system.staggered.grid", context);
            Intrinsics.checkNotNull(containerCoreLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.SearchStaggeredGridFeedContainer");
            return (C0ZF3) containerCoreLIZIZ;
        }
        return super.LJJI();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        boolean z2;
        SceneContextTracker.pop(SceneContextTracker.push(this, "setUserVisibleHint", "business"));
        this.l = z;
        VisualSearchResultViewModel visualSearchResultViewModel = this.k;
        if (visualSearchResultViewModel != null) {
            String strLJIL = LJIL();
            if (z && this.f12200m) {
                z2 = true;
            } else {
                z2 = false;
            }
            visualSearchResultViewModel.wl1(strLJIL, z2);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        VisualSearchResultViewModel visualSearchResultViewModelLIZ = C837900WnB.LIZ(LJIILLIIL().LIZJ);
        this.k = visualSearchResultViewModelLIZ;
        if (visualSearchResultViewModelLIZ != null && (mutableLiveData = visualSearchResultViewModelLIZ.e) != null) {
            mutableLiveData.observe(LJIILLIIL().LIZJ, this.n);
        }
        VisualSearchResultViewModel visualSearchResultViewModel = this.k;
        if (visualSearchResultViewModel != null) {
            String tabType = LJIL();
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            MutableLiveData<Boolean> mutableLiveData2 = visualSearchResultViewModel.fl1(tabType).LJIILLIIL;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observe(LJIILLIIL().LIZIZ, this.o);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixCachalotViewModule(C875990YHy c875990YHy, C879440YVf autoPlayModule, String scanType) {
        super(c875990YHy, autoPlayModule);
        Intrinsics.checkNotNullParameter(autoPlayModule, "autoPlayModule");
        Intrinsics.checkNotNullParameter(scanType, "scanType");
        this.j = scanType;
        this.n = new AObjectS159S0100000_21(this, 350);
        this.o = new AObjectS159S0100000_21(this, 349);
    }
}
