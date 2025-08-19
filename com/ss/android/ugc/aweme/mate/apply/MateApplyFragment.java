package com.ss.android.ugc.aweme.mate.apply;

import X.C0BM3;
import X.C0FFH;
import X.C0FFI;
import X.C0FFR;
import X.C0FFS;
import X.C0FFZ;
import X.C0X20;
import X.C103Q;
import X.C1DCZ;
import X.C233300oS;
import X.C372560EcN;
import X.C383270Ete;
import X.C391230FFm;
import X.C391240FFn;
import X.C393700FOz;
import X.C556160Lkp;
import X.C560290LrU;
import X.C859000Xg7;
import X.InterfaceC391130FFc;
import X.InterfaceC391260FFp;
import Y.AObjectS148S0100000_8;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.recuser.decoupling.GridLayoutInfoGroup;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.xiaomi.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class MateApplyFragment extends AmeBaseFragment implements SwipeRefreshLayout.OnRefreshListener, InterfaceC391260FFp {
    public final Lazy c;
    public RecyclerView d;
    public C0FFR e;
    public DmtStatusView f;
    public DoubleBallSwipeRefreshLayout g;
    public View h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11178m;
    public final Lazy n;
    public MateListGuideVM o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11179t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mate/apply/MateApplyFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MateApplyFragment";
    }

    @Override // X.InterfaceC391260FFp
    public final void Uv() {
        RelationLog.i("Social_Friends_MateApplyFragment", "onFragmentUnselected");
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        RelationLog.i("Social_Friends_MateApplyFragment", "onRefresh");
        wV(true);
    }

    public final MateApplyViewModel xV() {
        return (MateApplyViewModel) this.s.getValue();
    }

    public final C0FFS zV() {
        return (C0FFS) this.f11179t.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        RelationLog.i("Social_Friends_MateApplyFragment", "onDestroy");
        C393700FOz c393700FOz = (C393700FOz) this.c.getValue();
        c393700FOz.getClass();
        RelationLog.i("Social_Friends_MateApplyReplyDialog", BuildConfig.BUILD_TYPE);
        c393700FOz.LIZLLL = null;
    }

    public final void AV() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRemovePagingEvent, data size: ");
        sb.append(xV().getData().size());
        RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
        if (xV().getData().size() <= 0) {
            BV(zV().LIZ());
        }
    }

    public final void EV() {
        ViewGroup.LayoutParams layoutParams;
        int iLJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRefreshLayoutMargin, unreadTipsLayout.isVisible: ");
        sb.append(IMExtKt.LJIIIIZZ(this.h));
        RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.g;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (doubleBallSwipeRefreshLayout != null) {
            layoutParams = doubleBallSwipeRefreshLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (IMExtKt.LJIIIIZZ(this.h)) {
                iLJ = (int) DuxUnitExtensionKt.LJ(36);
            } else {
                iLJ = 0;
            }
            marginLayoutParams.topMargin = iLJ;
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.g;
        if (doubleBallSwipeRefreshLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleBallSwipeRefreshLayout2, marginLayoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vV() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("displayApplyList, context is null: ");
        boolean z2 = false;
        if (getContext() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
        if (getContext() == null) {
            return;
        }
        CV(MateApplyListContainerState.CONTENT);
        if (xV().getData().getData().isEmpty()) {
            RelationLog.i("Social_Friends_MateApplyFragment", "displayApplyList, apply list is empty");
            EnsureManager.ensureNotReachHere("apply list is empty in displayApplyList");
            return;
        }
        ((C391230FFm) this.q.getValue()).LIZIZ(this.o);
        C0FFH c0ffh = (C0FFH) this.l.getValue();
        MateListGuideVM mateListGuideVM = this.o;
        if (mateListGuideVM != null && mateListGuideVM.Yk1()) {
            z2 = true;
        }
        c0ffh.LIZ.LLLLLIL(c0ffh.LIZJ);
        if (z2) {
            c0ffh.LIZIZ(true);
        }
        c0ffh.LIZ(c0ffh.LIZLLL);
    }

    public MateApplyFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 339));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 335));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 331));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 329));
        this.f11178m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 334));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 330));
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode2, (Function0) new ALambdaS839S0100000_8(this, 333));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode2, (Function0) new ALambdaS839S0100000_8(this, 337));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 338));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 340));
        this.f11179t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 342));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 341));
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 419));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 332));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 336));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged, newConfig: ");
        sb.append(newConfig);
        RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
        ((GridLayoutManager) this.j.getValue()).setSpanCount(((GridLayoutInfoGroup) this.f11178m.getValue()).getSpanCount());
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.invalidateItemDecorations();
        }
    }

    public final void wV(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRefresh, isSwipeRefresh: ");
        sb.append(z);
        RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
        EzListViewModel.refresh$default(xV(), false, 1, null);
        zV().LIZJ(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void BV(boolean z) {
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onApplyListEmpty, hasRecUser: ");
        sb.append(z);
        sb.append(", context is null: ");
        boolean z3 = false;
        if (getContext() == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
        if (getContext() == null) {
            return;
        }
        if (z) {
            CV(MateApplyListContainerState.CONTENT);
            ((C391230FFm) this.q.getValue()).LIZIZ(this.o);
            C0FFH c0ffh = (C0FFH) this.l.getValue();
            MateListGuideVM mateListGuideVM = this.o;
            if (mateListGuideVM != null && mateListGuideVM.Yk1()) {
                z3 = true;
            }
            c0ffh.LIZ.LLLLLIL(c0ffh.LIZLLL);
            c0ffh.LIZ(c0ffh.LIZJ);
            if (z3) {
                c0ffh.LIZIZ(true);
                return;
            }
            return;
        }
        CV(MateApplyListContainerState.EMPTY);
        ((C391240FFn) this.p.getValue()).LIZIZ(this.o);
    }

    public final void CV(MateApplyListContainerState mateApplyListContainerState) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchStatusAndRecyclerView, state: ");
        sb.append(mateApplyListContainerState);
        RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.g;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
        int i = C0FFZ.LIZ[mateApplyListContainerState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        RecyclerView recyclerView = this.d;
                        if (recyclerView != null) {
                            recyclerView.setVisibility(8);
                        }
                        DmtStatusView dmtStatusView = this.f;
                        if (dmtStatusView != null) {
                            dmtStatusView.showEmpty();
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                DmtStatusView dmtStatusView2 = this.f;
                if (dmtStatusView2 == null) {
                    return;
                }
                dmtStatusView2.setVisibility(8);
                return;
            }
            RecyclerView recyclerView3 = this.d;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            DmtStatusView dmtStatusView3 = this.f;
            if (dmtStatusView3 == null) {
                return;
            }
            dmtStatusView3.showError();
            return;
        }
        RecyclerView recyclerView4 = this.d;
        if (recyclerView4 != null) {
            recyclerView4.setVisibility(8);
        }
        DmtStatusView dmtStatusView4 = this.f;
        if (dmtStatusView4 == null) {
            return;
        }
        dmtStatusView4.showLoading();
    }

    @Override // X.InterfaceC391260FFp
    public final void vo(C0FFR pageParams) {
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFragmentSelected, pageParams: ");
        sb.append(pageParams);
        RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
        this.e = uV(pageParams.LIZJ, pageParams.LIZ, pageParams.LIZIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onFragmentSelected，");
        sb2.append(this.e);
        String log = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(log, "log");
        C0FFR c0ffr = this.e;
        if (c0ffr != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c0ffr.LIZ);
            eventMapBuilderNewBuilder.appendParam("enter_method", c0ffr.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_with_notice", c0ffr.LIZJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_friend_application_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "enterApplicationList", "(Lcom/ss/android/ugc/aweme/mate/managepage/PageParams;)V", "0");
        }
        MateListGuideVM mateListGuideVM = this.o;
        if (mateListGuideVM != null) {
            mateListGuideVM.cl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DmtStatusView dmtStatusView;
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RelationLog.i("Social_Friends_MateApplyFragment", "onViewCreated");
        RelationLog.i("Social_Friends_MateApplyFragment", "initEnterApplicationList");
        Bundle arguments = getArguments();
        int i = 0;
        if (arguments != null) {
            String string = arguments.getString("enter_from", "");
            String string2 = arguments.getString("enter_method", "");
            int i2 = arguments.getInt("enter_with_notice", 0);
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNull(string2);
            this.e = uV(i2, string, string2);
        }
        RelationLog.i("Social_Friends_MateApplyFragment", "initRefreshLayout");
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qls);
        this.g = doubleBallSwipeRefreshLayout;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setOnRefreshListener(this);
        }
        RelationLog.i("Social_Friends_MateApplyFragment", "initTopGuide");
        MateListGuideVM mateListGuideVMLIZ = C0FFI.LIZ(this);
        this.o = mateListGuideVMLIZ;
        if (mateListGuideVMLIZ != null) {
            mateListGuideVMLIZ.al1("apply", "friend_application_list");
        }
        BuildersKt__Builders_commonKt.launch$default(C372560EcN.LIZ(this, "mate_apply"), null, null, new MateApplyFragment$initTopGuide$1(this, null), 3, null);
        RelationLog.i("Social_Friends_MateApplyFragment", "initRecyclerView");
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qlb);
        this.d = recyclerView;
        if (recyclerView != null) {
            if (C233300oS.LIZ()) {
                RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                    simpleItemAnimator.setSupportsChangeAnimations(false);
                }
            }
            recyclerView.addItemDecoration(new C0BM3((int) DuxUnitExtensionKt.LJ(16), i, 2));
            EzListAdapter ezListAdapter = (EzListAdapter) this.r.getValue();
            ezListAdapter.observeViewModel(xV());
            ezListAdapter.getTypePool().getRealPool().register(InterfaceC391130FFc.class, MateApplyNoticeViewHolder.class, new C0X20<InterfaceC391130FFc>() { // from class: X.0FFa
                @Override // X.C0X20
                public final boolean match(Object item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return item instanceof C378970Emi;
                }
            });
            ezListAdapter.getTypePool().getRealPool().register(InterfaceC391130FFc.class, C859000Xg7.class, new C0X20<InterfaceC391130FFc>() { // from class: X.0FFb
                @Override // X.C0X20
                public final boolean match(Object item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return item instanceof C859010Xg8;
                }
            });
            ezListAdapter.LLLLLL(true, true);
            recyclerView.setLayoutManager((RecyclerView.LayoutManager) this.j.getValue());
            recyclerView.addItemDecoration(((GridLayoutInfoGroup) this.f11178m.getValue()).LLJILLL());
            recyclerView.setAdapter((RecyclerView.Adapter) this.k.getValue());
            FpsMonitorFactory.Companion.create("mate_apply_list").startRecyclerView(recyclerView);
        }
        RelationLog.i("Social_Friends_MateApplyFragment", "initStatusView");
        this.f = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qlv);
        Context context = getContext();
        if (context != null && (dmtStatusView = this.f) != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.setEmptyView((View) this.p.getValue());
            builderCreateDefaultBuilder.setErrorView(C560290LrU.LIZ(context, new MateApplyFragment$initStatusView$1(this)));
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        RelationLog.i("Social_Friends_MateApplyFragment", "observerUnreadTips");
        xV().g.observe(getViewLifecycleOwner(), new C383270Ete(new ALambdaS481S0200000_8(this, view, 93)));
        RelationLog.i("Social_Friends_MateApplyFragment", "observerLoadStatus");
        xV().observeRefreshing(new MateApplyFragment$observerLoadStatus$1(this, null));
        xV().observeLoadError(new MateApplyFragment$observerLoadStatus$2(this, null));
        xV().observeLoadSuccess(new MateApplyFragment$observerLoadStatus$3(this, null));
        RelationLog.i("Social_Friends_MateApplyFragment", "observerFriendsState");
        MateApplyViewModel mateApplyViewModelXV = xV();
        mateApplyViewModelXV.getClass();
        RelationLog.i("Social_Friends_MateApplyViewModel", "observerFriendState");
        C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(mateApplyViewModelXV.h, "mate_apply"), new ALambdaS892S0100000_8(mateApplyViewModelXV, 314));
        C556160Lkp.LIZ.LIZJ(new AObjectS148S0100000_8(mateApplyViewModelXV, 19));
        RelationLog.i("Social_Friends_MateApplyFragment", "observerStateFlow");
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new MateApplyFragment$observerStateFlow$1(this, null), 3, null);
        wV(false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        RelationLog.i("Social_Friends_MateApplyFragment", "onCreateView");
        MateApplyViewModel mateApplyViewModelXV = xV();
        mateApplyViewModelXV.getClass();
        RelationLog.i("Social_Friends_MateApplyViewModel", "onCreateView");
        mateApplyViewModelXV.e = System.currentTimeMillis();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d23be, viewGroup, false);
    }

    public static C0FFR uV(int i, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createPageParams, enterFrom: ");
        sb.append(str);
        sb.append(", enterMethod: ");
        sb.append(str2);
        sb.append(", enterWithNotice: ");
        sb.append(i);
        RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
        if (ArraysKt___ArraysKt.contains(new String[]{"outer_push", "inner_push"}, str)) {
            str2 = str;
        }
        if (ArraysKt___ArraysKt.contains(new String[]{"outer_push", "inner_push"}, str)) {
            i = 1;
        } else if (Intrinsics.areEqual(str, "friends_list")) {
            i = 0;
        }
        return new C0FFR(str, str2, i);
    }
}
