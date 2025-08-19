package com.ss.android.ugc.aweme.mix.refactor.dialog;

import X.C094W;
import X.C094X;
import X.C0BAA;
import X.C1694890u68;
import X.C1699430uDS;
import X.C1699440uDT;
import X.C1699630uDm;
import X.C1699650uDo;
import X.C1699660uDp;
import X.C1699670uDq;
import X.C1699790uE2;
import X.C1699800uE3;
import X.C1699860uE9;
import X.C2002107m4;
import X.C510150Jso;
import X.InterfaceC1699600uDj;
import X.InterfaceC1699710uDu;
import Y.AObjectS170S0100000_33;
import Y.AObjectS87S0200000_33;
import Y.ASListenerS22S0100000_33;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.dialog.ScrollDirection;
import com.ss.android.ugc.aweme.mix.experiment.EpisodeSegment;
import com.ss.android.ugc.aweme.mix.flow.RecommendCompilationFlowV2;
import com.ss.android.ugc.aweme.mix.refactor.dialog.RecTabPresenter;
import com.ss.android.ugc.aweme.mix.refactor.dialog.SegmentPresenter;
import com.ss.android.ugc.aweme.mix.videodetail.CompilationTabView;
import com.ss.android.ugc.aweme.mix.widget.CenterLinearLayoutManager;
import com.ss.android.ugc.aweme.mix.widget.ChildCoordinatorLayout;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS1018S0100000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public class CompilationListFragment extends BaseListFragment {
    public static final /* synthetic */ int G = 0;
    public C1699440uDT h;
    public int j;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1699710uDu f11304m;
    public C1699660uDp n;
    public boolean o;
    public C1699430uDS g = new C1699430uDS();
    public int k = 4;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 573));
    public long p = -1;
    public ScrollDirection q = ScrollDirection.NONE;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 570));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 572));

    /* renamed from: t, reason: collision with root package name */
    public final List<InterfaceC1699600uDj> f11305t = new ArrayList();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 574));
    public final AObjectS170S0100000_33 v = new AObjectS170S0100000_33(this, 290);
    public final AObjectS170S0100000_33 w = new AObjectS170S0100000_33(this, 285);
    public final AObjectS170S0100000_33 x = new AObjectS170S0100000_33(this, 293);
    public final AObjectS170S0100000_33 y = new AObjectS170S0100000_33(this, 292);
    public final AObjectS170S0100000_33 z = new AObjectS170S0100000_33(this, 291);
    public final AObjectS170S0100000_33 A = new AObjectS170S0100000_33(this, 289);
    public final AObjectS170S0100000_33 B = new AObjectS170S0100000_33(this, 288);
    public final AObjectS170S0100000_33 C = new AObjectS170S0100000_33(this, 287);
    public final AObjectS170S0100000_33 D = new AObjectS170S0100000_33(this, 286);
    public final AObjectS170S0100000_33 E = new AObjectS170S0100000_33(this, 284);
    public final Lazy F = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 571));

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/refactor/dialog/CompilationListFragment";
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CompilationListFragment";
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment
    public final void AV() {
        CompilationFlow compilationFlowFV = FV();
        if (compilationFlowFV != null) {
            compilationFlowFV.sl1(null);
        }
    }

    public final C1699800uE3 CV() {
        return (C1699800uE3) this.F.getValue();
    }

    public final C1699790uE2 EV() {
        return (C1699790uE2) this.r.getValue();
    }

    public final CompilationFlow FV() {
        C1699660uDp c1699660uDp = this.n;
        if (c1699660uDp != null) {
            return c1699660uDp.LIZ();
        }
        return null;
    }

    public final RecTabPresenter GV() {
        return (RecTabPresenter) this.s.getValue();
    }

    public final SegmentPresenter HV() {
        return (SegmentPresenter) this.l.getValue();
    }

    public final RecyclerView JV() {
        if (getView() != null) {
            return getRecyclerView();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EV().LLLLZLLIL(getRecyclerView());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EV().LLLLZLLIL(getRecyclerView());
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment
    public final boolean wV() {
        return this.g.LJI.night();
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment
    public final void initRecyclerView() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setAdapter(EV());
        }
        super.initRecyclerView();
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS22S0100000_33(this, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment
    public final void initRefreshLayout() {
        super.initRefreshLayout();
        SmartRefreshLayout smartRefreshLayoutZV = zV();
        if (smartRefreshLayoutZV != null) {
            smartRefreshLayoutZV.setEnableRefresh(this.g.LIZIZ);
        }
        SmartRefreshLayout smartRefreshLayoutZV2 = zV();
        if (smartRefreshLayoutZV2 != null) {
            smartRefreshLayoutZV2.LIZIZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment, X.InterfaceC1512505pI
    public final void loadMore() {
        if (vV()) {
            CompilationFlow compilationFlowFV = FV();
            if (compilationFlowFV != null) {
                compilationFlowFV.rl1(null);
                return;
            }
            return;
        }
        RecTabPresenter recTabPresenterGV = GV();
        if (recTabPresenterGV == null) {
            return;
        }
        recTabPresenterGV.LJII(false);
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment
    public final boolean uV() {
        BaseDataFlowViewModel<T, K>.a aVar;
        CompilationFlow compilationFlowFV = FV();
        if (compilationFlowFV != null && (aVar = compilationFlowFV.f10126t) != null) {
            return BaseDataFlowViewModel.this.r;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment
    public final boolean vV() {
        BaseDataFlowViewModel<T, K>.a aVar;
        CompilationFlow compilationFlowFV = FV();
        if (compilationFlowFV != null && (aVar = compilationFlowFV.f10126t) != null) {
            return BaseDataFlowViewModel.this.q;
        }
        return false;
    }

    public final boolean IV() {
        String str;
        C1699440uDT c1699440uDT = this.h;
        String str2 = null;
        if (c1699440uDT != null) {
            str = c1699440uDT.LIZIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "offline_active_download")) {
            C1699440uDT c1699440uDT2 = this.h;
            if (c1699440uDT2 != null) {
                str2 = c1699440uDT2.LIZIZ;
            }
            if (!Intrinsics.areEqual(str2, "offline_mode")) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment
    public final void refresh() {
        List<Aweme> listNl1;
        CompilationFlow compilationFlowFV;
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        CompilationFlow compilationFlowFV2;
        CompilationFlow compilationFlowFV3 = FV();
        if (compilationFlowFV3 != null) {
            listNl1 = compilationFlowFV3.nl1();
        } else {
            listNl1 = null;
        }
        if ((listNl1 == null || listNl1.isEmpty()) && (compilationFlowFV = FV()) != null && (aVar = compilationFlowFV.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.c) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (compilationFlowFV2 = FV()) != null) {
            compilationFlowFV2.qU(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment, X.InterfaceC1700010uEO
    public final void LLZL(int i) {
        if (!IV()) {
            super.LLZL(i);
        }
    }

    public final void OV(CompilationFlow compilationFlow) {
        if (compilationFlow == null) {
            return;
        }
        compilationFlow.ol1().removeObserver(this.w);
        BaseDataFlowViewModel<T, K>.a aVar = compilationFlow.f10126t;
        BaseDataFlowViewModel.this.c.removeObserver(this.x);
        BaseDataFlowViewModel.this.i.removeObserver(this.z);
        BaseDataFlowViewModel.this.j.removeObserver(this.y);
        BaseDataFlowViewModel.this.f.removeObserver(this.A);
        BaseDataFlowViewModel.this.e.removeObserver(this.B);
        BaseDataFlowViewModel.this.n.removeObserver(this.C);
        BaseDataFlowViewModel.this.f10125m.removeObserver(this.D);
        BaseDataFlowViewModel.this.g.removeObserver(this.E);
    }

    public final void PV(List<? extends Aweme> list) {
        RecTabPresenter recTabPresenterGV;
        RecommendCompilationFlowV2 recommendCompilationFlowV2LIZJ;
        List<Aweme> listNl1;
        List<T> list2 = EV().mItems;
        ArrayList arrayList = new ArrayList();
        for (Aweme aweme : list) {
            if (!aweme.isAd()) {
                arrayList.add(aweme);
            }
        }
        this.j = ((ArrayList) list).size();
        if (!vV() && (recTabPresenterGV = GV()) != null && (recommendCompilationFlowV2LIZJ = recTabPresenterGV.LIZJ()) != null && (listNl1 = recommendCompilationFlowV2LIZJ.nl1()) != null) {
            arrayList.addAll(listNl1);
        }
        if (this.o) {
            this.o = false;
            EV().setData(arrayList);
        } else {
            EV().LLLLZLL(getRecyclerView(), list2, arrayList);
        }
        EV().A = this.j;
    }

    public final void NV(int i) {
        C1699670uDq c1699670uDq;
        C1699650uDo c1699650uDoTr;
        CompilationFlow compilationFlowLIZ;
        long j;
        C1699660uDp c1699660uDpLIZ;
        CompilationFlow compilationFlowLIZ2;
        CompilationFlow compilationFlowLIZ3;
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        C1699670uDq c1699670uDq2;
        C1699650uDo c1699650uDoTr2;
        long j2;
        C1699660uDp c1699660uDp;
        C1699630uDm c1699630uDmFl1;
        MixStruct mixStructLIZ;
        MixStatisStruct mixStatisStruct;
        C1699660uDp c1699660uDpLIZ2 = null;
        if (i != 0) {
            if (i == 1 && vV()) {
                C1699660uDp c1699660uDp2 = this.n;
                if (c1699660uDp2 != null) {
                    OV(c1699660uDp2.LIZ());
                    c1699660uDp2.LIZ.removeObserver(this.v);
                }
                InterfaceC1699710uDu interfaceC1699710uDu = this.f11304m;
                if (interfaceC1699710uDu != null && (c1699650uDoTr2 = interfaceC1699710uDu.tr()) != null) {
                    CompilationFlow compilationFlowFV = FV();
                    if (compilationFlowFV != null && (c1699630uDmFl1 = compilationFlowFV.Fl1()) != null && (mixStructLIZ = c1699630uDmFl1.LIZ()) != null && (mixStatisStruct = mixStructLIZ.statis) != null) {
                        j2 = mixStatisStruct.updatedToEpisode;
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (this.g.LIZ.isDetail()) {
                        c1699660uDp = this.n;
                    } else {
                        c1699660uDp = null;
                    }
                    c1699660uDpLIZ = C1699650uDo.LIZ(c1699650uDoTr2, j2, null, c1699660uDp, 2);
                } else {
                    c1699660uDpLIZ = null;
                }
                this.n = c1699660uDpLIZ;
                if (c1699660uDpLIZ != null && (c1699670uDq2 = c1699660uDpLIZ.LIZ) != null) {
                    c1699670uDq2.observeForever(this.v);
                }
                C1699660uDp c1699660uDp3 = this.n;
                if (c1699660uDp3 != null && (compilationFlowLIZ3 = c1699660uDp3.LIZ()) != null && (aVar = compilationFlowLIZ3.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.c) != null) {
                    mutableLiveData.removeObserver(this.x);
                }
                C1699660uDp c1699660uDp4 = this.n;
                if (c1699660uDp4 != null && (compilationFlowLIZ2 = c1699660uDp4.LIZ()) != null) {
                    compilationFlowLIZ2.qU(null);
                    return;
                }
                return;
            }
            return;
        }
        C1699660uDp c1699660uDp5 = this.n;
        long j3 = 1;
        if (c1699660uDp5 != null && (compilationFlowLIZ = c1699660uDp5.LIZ()) != null) {
            RecTabPresenter recTabPresenterGV = GV();
            if (recTabPresenterGV != null) {
                j = recTabPresenterGV.LJIIJ;
            } else {
                j = 1;
            }
            if (compilationFlowLIZ.Ql1(j)) {
                return;
            }
        }
        C1699660uDp c1699660uDp6 = this.n;
        if (c1699660uDp6 != null) {
            OV(c1699660uDp6.LIZ());
            c1699660uDp6.LIZ.removeObserver(this.v);
        }
        InterfaceC1699710uDu interfaceC1699710uDu2 = this.f11304m;
        if (interfaceC1699710uDu2 != null && (c1699650uDoTr = interfaceC1699710uDu2.tr()) != null) {
            RecTabPresenter recTabPresenterGV2 = GV();
            if (recTabPresenterGV2 != null) {
                j3 = recTabPresenterGV2.LJIIJ;
            }
            if (this.g.LIZ.isDetail()) {
                c1699660uDpLIZ2 = this.n;
            }
            c1699660uDpLIZ2 = C1699650uDo.LIZ(c1699650uDoTr, j3, null, c1699660uDpLIZ2, 2);
        }
        this.n = c1699660uDpLIZ2;
        if (c1699660uDpLIZ2 == null || (c1699670uDq = c1699660uDpLIZ2.LIZ) == null) {
            return;
        }
        c1699670uDq.observeForever(this.v);
    }

    public final int BV(String str, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), str)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1699670uDq c1699670uDq;
        C1699630uDm c1699630uDmFl1;
        MutableLiveData<MixStruct> mutableLiveData;
        Context context;
        Aweme awemeAl1;
        RecyclerView.ItemAnimator itemAnimator;
        SimpleItemAnimator simpleItemAnimator;
        String aid;
        String uid;
        String mixId;
        User author;
        CompilationFlow compilationFlowLIZ;
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData2;
        CompilationFlow compilationFlowLIZ2;
        BaseDataFlowViewModel<T, K>.a aVar2;
        NextLiveData<Boolean> nextLiveData;
        CenterLinearLayoutManager centerLinearLayoutManager;
        Context context2;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!IV()) {
            refresh();
        }
        final RecTabPresenter recTabPresenterGV = GV();
        if (recTabPresenterGV != null) {
            CompilationTabView compilationTabViewLJ = recTabPresenterGV.LJ();
            if (compilationTabViewLJ != null) {
                if (!recTabPresenterGV.LIZIZ.LJI.night()) {
                    compilationTabViewLJ.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(compilationTabViewLJ.getResources(), R.color.TextPrimary);
                    compilationTabViewLJ.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(compilationTabViewLJ.getResources(), R.color.__res_0x7f060187);
                } else {
                    compilationTabViewLJ.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(compilationTabViewLJ.getResources(), R.color.__res_0x7f060095);
                    compilationTabViewLJ.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(compilationTabViewLJ.getResources(), R.color.__res_0x7f060098);
                }
                compilationTabViewLJ.LIZIZ();
            }
            final CompilationTabView compilationTabViewLJ2 = recTabPresenterGV.LJ();
            if (compilationTabViewLJ2 != null) {
                compilationTabViewLJ2.setTabChangeListener(new C0BAA() { // from class: X.0uE6
                    @Override // X.C0BAA
                    public final boolean LIZIZ(int i) {
                        long j;
                        C1699630uDm c1699630uDmFl12;
                        MixStruct mixStructLIZ;
                        MixStatisStruct mixStatisStruct;
                        com.bytedance.ies.sdk.widgets.NextLiveData<Integer> nextLiveData2;
                        BaseDataFlowViewModel<T, K>.a aVar3;
                        MutableLiveData<Boolean> mutableLiveData3;
                        CompilationFlow compilationFlowLIZIZ;
                        CompilationFlow compilationFlowLIZIZ2;
                        CompilationFlow compilationFlowLIZIZ3;
                        BaseDataFlowViewModel<T, K>.a aVar4;
                        BaseDataFlowViewModel<T, K>.a aVar5;
                        List<Aweme> listNl1;
                        RecyclerView.LayoutManager layoutManager;
                        RecyclerView.Adapter adapter;
                        List<Aweme> listNl12;
                        com.bytedance.ies.sdk.widgets.NextLiveData<Integer> nextLiveData3;
                        AbstractC1698840uCV abstractC1698840uCV;
                        Aweme awemeLLLLZIL;
                        MixStruct mixInfo;
                        MixStatisStruct mixStatisStruct2;
                        Function1<? super Integer, Unit> function1 = recTabPresenterGV.LIZIZ.LJIIL;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(i));
                        }
                        long jLl1 = 1;
                        if (i != 0) {
                            if (i == 1) {
                                RecyclerView recyclerViewLIZLLL = recTabPresenterGV.LIZLLL();
                                if (recyclerViewLIZLLL != null) {
                                    recyclerViewLIZLLL.stopScroll();
                                }
                                RecyclerView recyclerViewLIZLLL2 = recTabPresenterGV.LIZLLL();
                                if (recyclerViewLIZLLL2 != null) {
                                    layoutManager = recyclerViewLIZLLL2.getLayoutManager();
                                } else {
                                    layoutManager = null;
                                }
                                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                                int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                                RecTabPresenter recTabPresenter = recTabPresenterGV;
                                RecyclerView recyclerViewLIZLLL3 = recTabPresenter.LIZLLL();
                                if (recyclerViewLIZLLL3 != null) {
                                    adapter = recyclerViewLIZLLL3.getAdapter();
                                } else {
                                    adapter = null;
                                }
                                if ((adapter instanceof C1699790uE2) && (abstractC1698840uCV = (AbstractC1698840uCV) adapter) != null && (awemeLLLLZIL = abstractC1698840uCV.LLLLZIL(iFindFirstVisibleItemPosition)) != null && (mixInfo = awemeLLLLZIL.getMixInfo()) != null && (mixStatisStruct2 = mixInfo.statis) != null) {
                                    jLl1 = mixStatisStruct2.currentEpisode;
                                } else {
                                    CompilationFlow compilationFlowLIZIZ4 = recTabPresenterGV.LIZIZ();
                                    if (compilationFlowLIZIZ4 != null) {
                                        jLl1 = compilationFlowLIZIZ4.Ll1();
                                    }
                                }
                                recTabPresenter.LJIIJ = jLl1;
                                C1699210uD6 c1699210uD6H2 = recTabPresenterGV.LIZJ.CV().H2();
                                if (c1699210uD6H2 != null && (nextLiveData3 = c1699210uD6H2.b) != null) {
                                    nextLiveData3.setValue(1);
                                }
                                RecTabPresenter recTabPresenter2 = recTabPresenterGV;
                                RecTabPresenter recTabPresenterGV2 = recTabPresenter2.LIZJ.GV();
                                if (recTabPresenterGV2 != null && recTabPresenterGV2.LJFF()) {
                                    CompilationTabView compilationTabViewLJ3 = recTabPresenter2.LJ();
                                    if (compilationTabViewLJ3 != null) {
                                        compilationTabViewLJ3.getCurrentTab();
                                    }
                                    CompilationTabView compilationTabViewLJ4 = recTabPresenter2.LJ();
                                    if (compilationTabViewLJ4 != null) {
                                        compilationTabViewLJ4.LIZ(1, 1);
                                    }
                                    RecommendCompilationFlowV2 recommendCompilationFlowV2LIZJ = recTabPresenter2.LIZJ();
                                    if (recommendCompilationFlowV2LIZJ != null && (listNl12 = recommendCompilationFlowV2LIZJ.nl1()) != null && (!listNl12.isEmpty())) {
                                        recTabPresenter2.LJIIIIZZ(listNl12);
                                        recTabPresenter2.LJI();
                                    } else {
                                        recTabPresenter2.LJIIJJI = true;
                                        RecyclerView recyclerViewLIZLLL4 = recTabPresenter2.LIZLLL();
                                        if (recyclerViewLIZLLL4 != null) {
                                            recyclerViewLIZLLL4.setVisibility(4);
                                        }
                                        DmtStatusView statusView = recTabPresenter2.LIZJ.getStatusView();
                                        if (statusView != null) {
                                            statusView.showLoading();
                                        }
                                        RecommendCompilationFlowV2 recommendCompilationFlowV2LIZJ2 = recTabPresenter2.LIZJ();
                                        if (recommendCompilationFlowV2LIZJ2 != null) {
                                            recommendCompilationFlowV2LIZJ2.qU(null);
                                            return true;
                                        }
                                    }
                                }
                            }
                        } else {
                            RecyclerView recyclerViewLIZLLL5 = recTabPresenterGV.LIZLLL();
                            if (recyclerViewLIZLLL5 != null) {
                                recyclerViewLIZLLL5.stopScroll();
                            }
                            CompilationFlow compilationFlowLIZIZ5 = recTabPresenterGV.LIZIZ();
                            if (compilationFlowLIZIZ5 == null || (aVar3 = compilationFlowLIZIZ5.f10126t) == null || (mutableLiveData3 = BaseDataFlowViewModel.this.g) == null || !Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE) || (((compilationFlowLIZIZ = recTabPresenterGV.LIZIZ()) != null && (listNl1 = compilationFlowLIZIZ.nl1()) != null && !listNl1.isEmpty()) || (((compilationFlowLIZIZ2 = recTabPresenterGV.LIZIZ()) != null && (aVar5 = compilationFlowLIZIZ2.f10126t) != null && BaseDataFlowViewModel.this.q) || ((compilationFlowLIZIZ3 = recTabPresenterGV.LIZIZ()) != null && (aVar4 = compilationFlowLIZIZ3.f10126t) != null && BaseDataFlowViewModel.this.r)))) {
                                C1699210uD6 c1699210uD6H22 = recTabPresenterGV.LIZJ.CV().H2();
                                if (c1699210uD6H22 != null && (nextLiveData2 = c1699210uD6H22.b) != null) {
                                    nextLiveData2.setValue(0);
                                }
                                recTabPresenterGV.LIZJ.NV(0);
                                SegmentPresenter segmentPresenterHV = recTabPresenterGV.LIZJ.HV();
                                if (segmentPresenterHV == null || !segmentPresenterHV.LIZIZ.LJ || !segmentPresenterHV.LJIIJJI) {
                                    CompilationFlow compilationFlowLIZIZ6 = recTabPresenterGV.LIZIZ();
                                    if (compilationFlowLIZIZ6 != null && (c1699630uDmFl12 = compilationFlowLIZIZ6.Fl1()) != null && (mixStructLIZ = c1699630uDmFl12.LIZ()) != null && (mixStatisStruct = mixStructLIZ.statis) != null) {
                                        j = mixStatisStruct.updatedToEpisode;
                                    } else {
                                        j = 1;
                                    }
                                    RecTabPresenter recTabPresenter3 = recTabPresenterGV;
                                    int i2 = recTabPresenter3.LIZIZ.LJFF;
                                    long j2 = recTabPresenter3.LJIIJ;
                                    long j3 = j - j2;
                                    if (0 <= j3 && j3 < i2) {
                                        recTabPresenter3.LJIIJ = Math.max(j2 - i2, 1L);
                                    }
                                }
                                RecTabPresenter recTabPresenter4 = recTabPresenterGV;
                                recTabPresenter4.LIZJ.MV(recTabPresenter4.LJIIJ, true, false, false);
                                CompilationTabView compilationTabViewLJ5 = recTabPresenterGV.LJ();
                                if (compilationTabViewLJ5 != null) {
                                    compilationTabViewLJ5.LIZ(0, 1);
                                    return true;
                                }
                            } else {
                                DuxToast.showText(compilationTabViewLJ2.getContext(), R.string.__res_0x7f115d38);
                                return false;
                            }
                        }
                        return true;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:68:0x0116  */
                    /* JADX WARN: Removed duplicated region for block: B:71:0x011c  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x012f  */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x0131  */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x0137 A[PHI: r1
                      0x0137: PHI (r1v2 com.ss.android.ugc.aweme.feed.model.MixStruct) = 
                      (r1v1 com.ss.android.ugc.aweme.feed.model.MixStruct)
                      (r1v4 com.ss.android.ugc.aweme.feed.model.MixStruct)
                      (r1v4 com.ss.android.ugc.aweme.feed.model.MixStruct)
                     binds: [B:77:0x0134, B:62:0x00ff, B:64:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.C0BAA
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(int r19, int r20) {
                        /*
                            Method dump skipped, instructions count: 313
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1699830uE6.LIZ(int, int):void");
                    }
                });
            }
        }
        final SegmentPresenter segmentPresenterHV = HV();
        if (segmentPresenterHV != null) {
            View view2 = segmentPresenterHV.LIZ;
            if (view2 != null) {
                context = view2.getContext();
            } else {
                context = null;
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                awemeAl1 = C2002107m4.al1(fragmentActivity);
            } else {
                awemeAl1 = null;
            }
            long jLJFF = C1694890u68.LJFF(awemeAl1);
            final long jLJI = C1694890u68.LJI(awemeAl1);
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            EpisodeSegment[] episodeSegmentArr = C1699860uE9.LIZ;
            if (episodeSegmentArr != null) {
                for (EpisodeSegment episodeSegment : episodeSegmentArr) {
                    if (episodeSegment.getMin() <= jLJI && jLJI < episodeSegment.getMax() && episodeSegment.getCount() != 0) {
                        intRef.element = MathKt__MathJVMKt.roundToInt(Math.ceil((jLJI * 1.0d) / episodeSegment.getCount()));
                        intRef2.element = episodeSegment.getCount();
                    }
                }
            }
            if (intRef.element > 0 && segmentPresenterHV.LIZIZ.LJ && C1699860uE9.LIZIZ) {
                AppBarLayout appBarLayoutLIZIZ = segmentPresenterHV.LIZIZ();
                if (appBarLayoutLIZIZ != null) {
                    appBarLayoutLIZIZ.setVisibility(0);
                }
                segmentPresenterHV.LJIIJJI = true;
            } else {
                AppBarLayout appBarLayoutLIZIZ2 = segmentPresenterHV.LIZIZ();
                if (appBarLayoutLIZIZ2 != null) {
                    appBarLayoutLIZIZ2.setVisibility(8);
                }
                segmentPresenterHV.LJIIJJI = false;
            }
            if (segmentPresenterHV.LIZIZ.LJI.night()) {
                AppBarLayout appBarLayoutLIZIZ3 = segmentPresenterHV.LIZIZ();
                if (appBarLayoutLIZIZ3 != null) {
                    appBarLayoutLIZIZ3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161616"));
                }
            } else {
                AppBarLayout appBarLayoutLIZIZ4 = segmentPresenterHV.LIZIZ();
                if (appBarLayoutLIZIZ4 != null) {
                    appBarLayoutLIZIZ4.setBackgroundResource(R.color.__res_0x7f060004);
                }
            }
            AppBarLayout appBarLayoutLIZIZ5 = segmentPresenterHV.LIZIZ();
            if (appBarLayoutLIZIZ5 != null) {
                appBarLayoutLIZIZ5.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0uEB
                    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                        segmentPresenterHV.LJIIL = i;
                    }
                });
            }
            ChildCoordinatorLayout childCoordinatorLayout = (ChildCoordinatorLayout) segmentPresenterHV.LJII.getValue();
            if (childCoordinatorLayout != null) {
                childCoordinatorLayout.setNeedInterceptScroll(new ALambdaS1018S0100000_33(segmentPresenterHV, 5));
            }
            if (intRef.element == 0) {
                segmentPresenterHV.LJIIJJI = false;
            } else {
                segmentPresenterHV.LJIIJJI = true;
                ((ArrayList) segmentPresenterHV.LJIIJ).clear();
                List<C094W> list = segmentPresenterHV.LJIIJ;
                int i = intRef.element;
                long j = 1;
                long j2 = 1;
                int i2 = 0;
                int i3 = 0;
                while (i2 < i) {
                    int i4 = intRef2.element;
                    long j3 = i4 + j2;
                    if (j3 > jLJI) {
                        j3 = jLJI + j;
                    }
                    if (j2 <= jLJFF && jLJFF < j3) {
                        i3 = i2;
                    }
                    ((ArrayList) list).add(new C094W(i2, j2, j3, i4, intRef.element));
                    j2 += intRef2.element;
                    i2++;
                    j = 1;
                }
                if (segmentPresenterHV.LJIIIZ == null) {
                    View view3 = segmentPresenterHV.LIZ;
                    if (view3 != null && (context2 = view3.getContext()) != null) {
                        centerLinearLayoutManager = new CenterLinearLayoutManager(context2);
                    } else {
                        centerLinearLayoutManager = null;
                    }
                    segmentPresenterHV.LJIIIZ = centerLinearLayoutManager;
                    RecyclerView recyclerViewLIZJ = segmentPresenterHV.LIZJ();
                    if (recyclerViewLIZJ != null) {
                        recyclerViewLIZJ.setLayoutManager(segmentPresenterHV.LJIIIZ);
                    }
                }
                if (segmentPresenterHV.LJIIIIZZ == null) {
                    final C094X c094x = new C094X(segmentPresenterHV.LJIIJ);
                    c094x.d = awemeAl1;
                    segmentPresenterHV.LJIIIIZZ = c094x;
                    RecyclerView recyclerViewLIZJ2 = segmentPresenterHV.LIZJ();
                    if (recyclerViewLIZJ2 != null) {
                        recyclerViewLIZJ2.setAdapter(segmentPresenterHV.LJIIIIZZ);
                    }
                    final Ref.IntRef intRef3 = new Ref.IntRef();
                    intRef3.element = i3;
                    c094x.b = new Function4<Long, Long, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.mix.refactor.dialog.SegmentPresenter$initSegmentList$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Integer num, Integer num2) {
                            Context context3;
                            FragmentActivity fragmentActivity2;
                            long jLongValue = l.longValue();
                            long jLongValue2 = l2.longValue();
                            num.intValue();
                            int iIntValue = num2.intValue();
                            intRef3.element = c094x.c;
                            SegmentPresenter segmentPresenter = segmentPresenterHV;
                            segmentPresenter.LJIILIIL = false;
                            segmentPresenter.LJ(iIntValue);
                            SegmentPresenter segmentPresenter2 = segmentPresenterHV;
                            segmentPresenter2.LJIILJJIL = iIntValue;
                            View view4 = segmentPresenter2.LIZ;
                            Aweme awemeAl12 = null;
                            if (view4 != null) {
                                context3 = view4.getContext();
                            } else {
                                context3 = null;
                            }
                            if ((context3 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context3) != null) {
                                awemeAl12 = C2002107m4.al1(fragmentActivity2);
                            }
                            long jLJFF2 = C1694890u68.LJFF(awemeAl12);
                            if (jLongValue <= jLJFF2 && jLJFF2 < jLongValue2) {
                                segmentPresenterHV.LIZJ.MV(jLJFF2, true, true, false);
                            } else {
                                segmentPresenterHV.LIZJ.MV(jLongValue, true, true, false);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    C1699660uDp c1699660uDp = segmentPresenterHV.LIZJ.CV().a.n;
                    if (c1699660uDp != null && (compilationFlowLIZ2 = c1699660uDp.LIZ()) != null && (aVar2 = compilationFlowLIZ2.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.f10125m) != null) {
                        nextLiveData.observe(segmentPresenterHV.LIZJ, new C510150Jso(new ALambdaS506S0200000_33(segmentPresenterHV, intRef3, 52)));
                    }
                    C1699660uDp c1699660uDp2 = segmentPresenterHV.LIZJ.CV().a.n;
                    if (c1699660uDp2 != null && (compilationFlowLIZ = c1699660uDp2.LIZ()) != null && (aVar = compilationFlowLIZ.f10126t) != null && (mutableLiveData2 = BaseDataFlowViewModel.this.g) != null) {
                        mutableLiveData2.observe(segmentPresenterHV.LIZJ, new C510150Jso(new ALambdaS506S0200000_33(segmentPresenterHV, intRef3, 53)));
                    }
                    RecyclerView recyclerViewLIZJ3 = segmentPresenterHV.LIZJ();
                    if (recyclerViewLIZJ3 != null) {
                        itemAnimator = recyclerViewLIZJ3.getItemAnimator();
                    } else {
                        itemAnimator = null;
                    }
                    if (itemAnimator instanceof DefaultItemAnimator) {
                        simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
                    } else {
                        simpleItemAnimator = null;
                    }
                    if (simpleItemAnimator != null) {
                        simpleItemAnimator.setSupportsChangeAnimations(false);
                    }
                    RecyclerView recyclerViewLIZJ4 = segmentPresenterHV.LIZJ();
                    if (recyclerViewLIZJ4 != null) {
                        recyclerViewLIZJ4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rp
                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(view4, "view");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                Intrinsics.checkNotNullParameter(state, "state");
                                if (parent.getChildAdapterPosition(view4) != 0) {
                                    outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                }
                            }
                        });
                    }
                    RecyclerView recyclerViewLIZJ5 = segmentPresenterHV.LIZJ();
                    if (recyclerViewLIZJ5 != null) {
                        recyclerViewLIZJ5.setHasFixedSize(true);
                    }
                    RecyclerView recyclerViewLIZJ6 = segmentPresenterHV.LIZJ();
                    if (recyclerViewLIZJ6 != null) {
                        recyclerViewLIZJ6.clearOnScrollListeners();
                    }
                    RecyclerView recyclerViewLIZJ7 = segmentPresenterHV.LIZJ();
                    if (recyclerViewLIZJ7 != null) {
                        final Aweme aweme = awemeAl1;
                        recyclerViewLIZJ7.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0uE7
                            /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
                            /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
                            /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
                            /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
                            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r11, int r12) {
                                /*
                                    Method dump skipped, instructions count: 242
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1699840uE7.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
                            }
                        });
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Pair[] pairArr = new Pair[7];
                    pairArr[0] = TuplesKt.to("enter_from", "compilation_play");
                    if (awemeAl1 != null) {
                        aid = awemeAl1.getAid();
                    } else {
                        aid = null;
                    }
                    pairArr[1] = TuplesKt.to("group_id", aid);
                    if (awemeAl1 != null && (author = awemeAl1.getAuthor()) != null) {
                        uid = author.getUid();
                    } else {
                        uid = null;
                    }
                    pairArr[2] = TuplesKt.to("author_id", uid);
                    if (awemeAl1 != null) {
                        mixId = awemeAl1.getMixId();
                    } else {
                        mixId = null;
                    }
                    pairArr[3] = TuplesKt.to("compilation_id", mixId);
                    pairArr[4] = TuplesKt.to("compilation_total_order", String.valueOf(jLJI));
                    pairArr[5] = TuplesKt.to("section_type", String.valueOf(intRef2.element));
                    pairArr[6] = TuplesKt.to("section_total_order", String.valueOf(intRef.element));
                    eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_section_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.refactor.dialog.SegmentPresenter", "com.ss.android.ugc.aweme.mix.refactor.dialog.SegmentPresenter", "initSegmentList", "()V", "0");
                }
                C094X c094x2 = segmentPresenterHV.LJIIIIZZ;
                if (c094x2 != null) {
                    c094x2.c = i3;
                    RecyclerView recyclerViewLIZJ8 = segmentPresenterHV.LIZJ();
                    if (recyclerViewLIZJ8 != null) {
                        recyclerViewLIZJ8.smoothScrollToPosition(i3);
                    }
                    c094x2.notifyDataSetChanged();
                }
            }
        }
        CompilationFlow compilationFlowFV = FV();
        if (compilationFlowFV != null && (c1699630uDmFl1 = compilationFlowFV.Fl1()) != null && (mutableLiveData = c1699630uDmFl1.LIZIZ) != null) {
            mutableLiveData.observe(this, new AObjectS87S0200000_33(mutableLiveData, this, 25));
        }
        C1699660uDp c1699660uDp3 = this.n;
        if (c1699660uDp3 != null && (c1699670uDq = c1699660uDp3.LIZ) != null) {
            c1699670uDq.observeForever(this.v);
        }
        Iterator it = ((ArrayList) this.f11305t).iterator();
        while (it.hasNext()) {
            ((InterfaceC1699600uDj) it.next()).LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C1699660uDp c1699660uDpLE;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        InterfaceC1699710uDu interfaceC1699710uDu = this.f11304m;
        if (interfaceC1699710uDu != null) {
            c1699660uDpLE = interfaceC1699710uDu.lE();
        } else {
            c1699660uDpLE = null;
        }
        this.n = c1699660uDpLE;
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    public final void KV(long j, boolean z, boolean z2) {
        List<Aweme> listNl1;
        Aweme awemeIl1;
        C1699790uE2 c1699790uE2EV;
        List list;
        int iBV;
        int i;
        C1699790uE2 c1699790uE2EV2;
        List list2;
        int iBV2;
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        CompilationTabView compilationTabViewLJ;
        RecTabPresenter recTabPresenterGV = GV();
        if (recTabPresenterGV != null && (compilationTabViewLJ = recTabPresenterGV.LJ()) != null) {
            compilationTabViewLJ.LIZ(0, -1);
        }
        CompilationFlow compilationFlowFV = FV();
        if (compilationFlowFV == null || (aVar = compilationFlowFV.f10126t) == null || (mutableLiveData = BaseDataFlowViewModel.this.c) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            CompilationFlow compilationFlowFV2 = FV();
            RecyclerView.LayoutManager layoutManager = null;
            if (compilationFlowFV2 != null && (listNl1 = compilationFlowFV2.nl1()) != null && !listNl1.isEmpty()) {
                CompilationFlow compilationFlowFV3 = FV();
                if (compilationFlowFV3 != null && (awemeIl1 = compilationFlowFV3.Il1(j)) != null && !awemeIl1.isAd()) {
                    String str = "";
                    if (z2) {
                        String aid = awemeIl1.getAid();
                        if (aid != null) {
                            str = aid;
                        }
                        if (str.length() != 0 && isAdded() && (c1699790uE2EV2 = EV()) != null && (list2 = c1699790uE2EV2.mItems) != null && (iBV2 = BV(str, list2)) >= 0) {
                            if (!z) {
                                iBV2 = RangesKt___RangesKt.coerceAtLeast(iBV2 - 2, 0);
                            }
                            RecyclerView recyclerView = getRecyclerView();
                            if (recyclerView != null) {
                                layoutManager = recyclerView.getLayoutManager();
                            }
                            if (layoutManager instanceof LinearLayoutManager) {
                                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                                final int iAbs = Math.abs(linearLayoutManager.findFirstVisibleItemPosition() - iBV2);
                                if (iAbs < 10) {
                                    final Context context = getContext();
                                    LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0lQo
                                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                                        public final int getHorizontalSnapPreference() {
                                            return -1;
                                        }

                                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                                        public final int getVerticalSnapPreference() {
                                            return -1;
                                        }

                                        @Override // androidx.recyclerview.widget.LinearSmoothScroller
                                        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                                            return super.calculateSpeedPerPixel(displayMetrics) * (10 / (iAbs + 1));
                                        }
                                    };
                                    linearSmoothScroller.setTargetPosition(iBV2);
                                    linearLayoutManager.startSmoothScroll(linearSmoothScroller);
                                    return;
                                }
                                linearLayoutManager.scrollToPositionWithOffset(iBV2, 0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    String aid2 = awemeIl1.getAid();
                    if (aid2 != null) {
                        str = aid2;
                    }
                    if (str.length() == 0 || !isAdded() || (c1699790uE2EV = EV()) == null || (list = c1699790uE2EV.mItems) == null || (iBV = BV(str, list)) < 0) {
                        return;
                    }
                    if (!z && iBV - 1 >= 0) {
                        iBV = i;
                    }
                    RecyclerView recyclerView2 = getRecyclerView();
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    }
                    if (!(layoutManager instanceof LinearLayoutManager)) {
                        return;
                    }
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(iBV, 0);
                    return;
                }
                return;
            }
        }
        this.p = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MV(long r10, boolean r12, boolean r13, boolean r14) {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.mix.refactor.dialog.RecTabPresenter r0 = r9.GV()
            r2 = 0
            if (r0 == 0) goto L11
            com.ss.android.ugc.aweme.mix.videodetail.CompilationTabView r1 = r0.LJ()
            if (r1 == 0) goto L11
            r0 = -1
            r1.LIZ(r2, r0)
        L11:
            androidx.recyclerview.widget.RecyclerView r0 = r9.getRecyclerView()
            if (r0 == 0) goto L1a
            r0.stopScroll()
        L1a:
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r9.FV()
            r1 = 1
            r4 = r10
            if (r0 == 0) goto L2c
            boolean r0 = r0.Ql1(r4)
            if (r0 != r1) goto L2c
            r9.KV(r4, r12, r14)
            return
        L2c:
            X.0uDp r3 = r9.n
            if (r3 == 0) goto L3e
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r3.LIZ()
            r9.OV(r0)
            X.0uDq r3 = r3.LIZ
            Y.AObjectS170S0100000_33 r0 = r9.v
            r3.removeObserver(r0)
        L3e:
            r6 = 0
            if (r13 == 0) goto L85
            X.0uDu r0 = r9.f11304m
            if (r0 == 0) goto L97
            X.0uDo r3 = r0.tr()
            if (r3 == 0) goto L97
            r8 = 6
            r7 = r6
            X.0uDp r0 = X.C1699650uDo.LIZ(r3, r4, r6, r7, r8)
        L51:
            r9.n = r0
            if (r0 == 0) goto L5e
            X.0uDq r3 = r0.LIZ
            if (r3 == 0) goto L5e
            Y.AObjectS170S0100000_33 r0 = r9.v
            r3.observeForever(r0)
        L5e:
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r9.FV()
            if (r0 == 0) goto L75
            if (r13 == 0) goto L75
            boolean r0 = r0.Rl1(r4)
            if (r0 != 0) goto L75
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r9.getStatusView()
            if (r0 == 0) goto L75
            r0.showLoading()
        L75:
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r9.FV()
            if (r0 == 0) goto L99
            boolean r0 = r0.Ql1(r4)
            if (r0 != r1) goto L99
            r9.KV(r4, r12, r2)
            return
        L85:
            X.0uDu r0 = r9.f11304m
            if (r0 == 0) goto L97
            X.0uDo r3 = r0.tr()
            if (r3 == 0) goto L97
            X.0uDp r7 = r9.n
            r8 = 2
            X.0uDp r0 = X.C1699650uDo.LIZ(r3, r4, r6, r7, r8)
            goto L51
        L97:
            r0 = r6
            goto L51
        L99:
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r9.FV()
            if (r0 == 0) goto La2
            r0.qU(r6)
        La2:
            r9.p = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment.MV(long, boolean, boolean, boolean):void");
    }
}
