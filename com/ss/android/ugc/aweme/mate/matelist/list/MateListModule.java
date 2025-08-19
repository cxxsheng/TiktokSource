package com.ss.android.ugc.aweme.mate.matelist.list;

import X.C0BM3;
import X.C0FFD;
import X.C0FFH;
import X.C0FFI;
import X.C0FFS;
import X.C194921117s;
import X.C370800EYx;
import X.C370810EYy;
import X.C372560EcN;
import X.C375070EgQ;
import X.C382230Ery;
import X.C383020EtF;
import X.C391230FFm;
import X.C391240FFn;
import X.C560290LrU;
import Y.AObjectS153S0300000_8;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo;
import com.ss.android.ugc.aweme.mate.matelist.experiment.EnableSimpleMateListStyle;
import com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListGroupLetterHolder;
import com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.holder.MateListGroupTitleHolder;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.holder.MateListItemHolder;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.MateListSlideIndexView;
import com.ss.android.ugc.aweme.recuser.decoupling.GridLayoutInfoGroup;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class MateListModule implements ByteXGenericLifecycleObserver {
    public final C0FFD a;
    public final Fragment b;
    public RecyclerView c;
    public View d;
    public DmtStatusView e;
    public final CoroutineScope f;
    public MateListGuideVM g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11181m;
    public final Lazy n;
    public final Lazy o;
    public final MutableStateFlow<Integer> p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11182t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final MateListDataVM LIZIZ() {
        return (MateListDataVM) this.r.getValue();
    }

    public final C0FFS LIZJ() {
        return (C0FFS) this.u.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        boolean z;
        RelationLog.i("MateListModule", "displayMateList");
        if (LIZIZ().GL0().isEmpty()) {
            EnsureManager.ensureNotReachHere("mate list is empty in displayMateList");
            return;
        }
        LJFF(MateListContainerState.CONTENT);
        ((C391230FFm) this.i.getValue()).LIZIZ(this.g);
        C0FFH c0ffh = (C0FFH) this.l.getValue();
        MateListGuideVM mateListGuideVM = this.g;
        if (mateListGuideVM != null && mateListGuideVM.Yk1()) {
            z = true;
        } else {
            z = false;
        }
        c0ffh.LIZ.LLLLLIL(c0ffh.LIZJ);
        if (z) {
            c0ffh.LIZIZ(true);
        }
        c0ffh.LIZ(c0ffh.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(boolean z) {
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMateListEmpty: hasRecUser=");
        sb.append(z);
        RelationLog.i("MateListModule", StringBuilderCache.release(sb));
        if (z) {
            LJFF(MateListContainerState.CONTENT);
            ((C391230FFm) this.i.getValue()).LIZIZ(this.g);
            C0FFH c0ffh = (C0FFH) this.l.getValue();
            MateListGuideVM mateListGuideVM = this.g;
            if (mateListGuideVM != null && mateListGuideVM.Yk1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0ffh.LIZ.LLLLLIL(c0ffh.LIZLLL);
            c0ffh.LIZ(c0ffh.LIZJ);
            if (z2) {
                c0ffh.LIZIZ(true);
                return;
            }
            return;
        }
        LJFF(MateListContainerState.EMPTY);
        ((C391240FFn) this.h.getValue()).LIZIZ(this.g);
    }

    public final void LJFF(MateListContainerState mateListContainerState) {
        int i = C383020EtF.LIZIZ[mateListContainerState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        DmtStatusView dmtStatusView = this.e;
                        if (dmtStatusView != null) {
                            dmtStatusView.showEmpty();
                        }
                        RecyclerView recyclerView = this.c;
                        if (recyclerView != null) {
                            recyclerView.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                DmtStatusView dmtStatusView2 = this.e;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.setVisibility(8);
                }
                RecyclerView recyclerView2 = this.c;
                if (recyclerView2 == null) {
                    return;
                }
                recyclerView2.setVisibility(0);
                return;
            }
            DmtStatusView dmtStatusView3 = this.e;
            if (dmtStatusView3 != null) {
                dmtStatusView3.showError();
            }
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 == null) {
                return;
            }
            recyclerView3.setVisibility(8);
            return;
        }
        DmtStatusView dmtStatusView4 = this.e;
        if (dmtStatusView4 != null) {
            dmtStatusView4.showLoading();
        }
        RecyclerView recyclerView4 = this.c;
        if (recyclerView4 == null) {
            return;
        }
        recyclerView4.setVisibility(8);
    }

    public MateListModule(C0FFD config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        Fragment fragment = config.LIZIZ;
        this.b = fragment;
        this.f = C372560EcN.LIZ(fragment, "mate_list");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 364));
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS839S0100000_8(this, 368));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 367));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 362));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 360));
        this.f11181m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 361));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 365));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 366));
        this.p = StateFlowKt.MutableStateFlow(-1);
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 370));
        Fragment fragment2 = config.LIZIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MateListDataVM.class);
        this.r = LazyKt__LazyJVMKt.lazy(new AObjectS153S0300000_8(fragment2, orCreateKotlinClass, orCreateKotlinClass, 2));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 374));
        this.f11182t = true;
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 372));
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 432));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 363));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 371));
    }

    public final void LIZLLL(FrameLayout frameLayout) {
        MateListSimpleSortVM mateListSimpleSortVM;
        DmtStatusView dmtStatusView;
        final RecyclerView recyclerView;
        SimpleItemAnimator simpleItemAnimator;
        View viewInflate = View.inflate(this.a.LIZ, R.layout.__res_0x7f0d1336, frameLayout);
        this.d = viewInflate;
        this.g = C0FFI.LIZ(this.a.LIZIZ);
        BuildersKt__Builders_commonKt.launch$default(this.f, null, null, new MateListModule$initTopGuide$1(this, null), 3, null);
        Intrinsics.checkNotNull(viewInflate);
        MateListDataVM mateListDataVMLIZIZ = LIZIZ();
        Fragment lifecycleOwner = this.b;
        if (EnableSimpleMateListStyle.LIZ()) {
            mateListSimpleSortVM = (MateListSimpleSortVM) this.s.getValue();
        } else {
            mateListSimpleSortVM = null;
        }
        mateListDataVMLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        mateListDataVMLIZIZ.e = SystemClock.elapsedRealtime();
        MateListDataRepo mateListDataRepo = mateListDataVMLIZIZ.g;
        mateListDataRepo.getClass();
        mateListDataRepo.LIZIZ = lifecycleOwner;
        BuildersKt__Builders_commonKt.launch$default(mateListDataVMLIZIZ.d, null, null, new MateListDataVM$init$1(mateListDataVMLIZIZ, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(mateListDataVMLIZIZ.d, null, null, new MateListDataVM$init$2(mateListDataVMLIZIZ, null), 3, null);
        mateListDataVMLIZIZ.f = mateListSimpleSortVM;
        if (C194921117s.LIZIZ.isExperimentOn()) {
            CloseFriendsDataService.INSTANCE.LIZJ(C382230Ery.LIZ(new ALambdaS892S0100000_8((LifecycleOwner) lifecycleOwner, 329)), new ALambdaS892S0100000_8(mateListDataVMLIZIZ, 328));
        }
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vf2);
        this.c = recyclerView2;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager((RecyclerView.LayoutManager) this.o.getValue());
            recyclerView2.addItemDecoration(new C0BM3(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 2));
            recyclerView2.addItemDecoration(((GridLayoutInfoGroup) this.n.getValue()).LLJILLL());
            RecyclerView.ItemAnimator itemAnimator = recyclerView2.getItemAnimator();
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            recyclerView2.setItemAnimator(null);
        }
        if (EnableSimpleMateListStyle.LIZ() && (recyclerView = this.c) != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.mate.matelist.list.MateListModule$bizTopPositionFlow$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView3, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    super.onScrolled(recyclerView3, i, i2);
                    MateListModule mateListModule = this.a;
                    BuildersKt__Builders_commonKt.launch$default(mateListModule.f, null, null, new MateListModule$bizTopPositionFlow$1$1$onScrolled$1(mateListModule, recyclerView, null), 3, null);
                }
            });
        }
        EzListAdapter ezListAdapter = (EzListAdapter) this.q.getValue();
        ezListAdapter.getTypePool().getRealPool().register(C375070EgQ.class, MateListItemHolder.class, null);
        ezListAdapter.getTypePool().getRealPool().register(C370810EYy.class, MateListGroupTitleHolder.class, null);
        ezListAdapter.getTypePool().getRealPool().register(C370800EYx.class, MateListGroupLetterHolder.class, null);
        ezListAdapter.observeViewModel(LIZIZ());
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter((RecyclerView.Adapter) this.k.getValue());
        }
        if (EnableSimpleMateListStyle.LIZ()) {
            ((MateListSimpleSortVM) this.s.getValue()).Yk1(this.b, LIZIZ(), this.f, this.p);
            MateListSlideIndexView mateListSlideIndexView = (MateListSlideIndexView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yjh);
            if (mateListSlideIndexView != null) {
                mateListSlideIndexView.LIZ(LIZIZ(), (MateListSimpleSortVM) this.s.getValue(), this.f);
                LIZIZ().j = new ALambdaS892S0100000_8(this, 333);
            }
        }
        View view = this.d;
        if (view != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ql0);
        } else {
            dmtStatusView = null;
        }
        this.e = dmtStatusView;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.a.LIZ);
        builderCreateDefaultBuilder.setEmptyView((View) this.h.getValue());
        builderCreateDefaultBuilder.setErrorView(C560290LrU.LIZ(this.a.LIZ, new ALambdaS839S0100000_8(this, 369)));
        DmtStatusView dmtStatusView2 = this.e;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        BuildersKt__Builders_commonKt.launch$default(this.f, null, null, new MateListModule$initObserver$1(this, null), 3, null);
    }
}
