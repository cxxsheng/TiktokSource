package com.ss.android.ugc.aweme.livetab;

import X.AbstractC19287710Rc;
import X.C1058703yI;
import X.C10P5;
import X.C14HE;
import X.C2124908Ea;
import X.C2252721Czb;
import X.C2252831Czm;
import X.C2252871Czq;
import X.C2252901Czt;
import X.C2252921Czv;
import X.C2252931Czw;
import X.C920003bv;
import X.InterfaceC2252791Czi;
import X.InterfaceC2252891Czs;
import X.InterfaceC2252951Czy;
import X.InterfaceC550460Lbd;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.livetab.LiveTabViewModel;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes44.dex */
public final class LiveTabFragment extends AbstractC19287710Rc implements IProfileTabVisibleListener {

    /* renamed from: m, reason: collision with root package name */
    public LiveTabViewModel f11091m;
    public RecyclerView o;
    public DmtStatusView p;
    public C2252721Czb q;
    public C2252931Czw r;
    public ProfileTabItem s;

    /* renamed from: t, reason: collision with root package name */
    public C10P5 f11092t;
    public int u;
    public final C2252921Czv l = new ViewModelProvider.NewInstanceFactory() { // from class: X.1Czv
        @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            if (modelClass.isAssignableFrom(LiveTabViewModel.class)) {
                return new LiveTabViewModel(this.a);
            }
            return (T) super.create(modelClass);
        }
    };
    public final C2252871Czq n = new InterfaceC2252891Czs() { // from class: X.1Czq
        @Override // X.InterfaceC2252891Czs
        public final void onFailed() {
            RecyclerView recyclerView = this.LIZ.o;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            DmtStatusView dmtStatusView = this.LIZ.p;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
            }
        }

        @Override // X.InterfaceC2252891Czs
        public final void onLoading() {
            RecyclerView recyclerView = this.LIZ.o;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            DmtStatusView dmtStatusView = this.LIZ.p;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
        }

        @Override // X.InterfaceC2252891Czs
        public final void LIZ(C2252831Czm items, boolean z) {
            Intrinsics.checkNotNullParameter(items, "items");
            RecyclerView recyclerView = this.LIZ.o;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            if (((ArrayList) items.LIZIZ).isEmpty()) {
                if (!z) {
                    C2252721Czb c2252721Czb = this.LIZ.q;
                    if (c2252721Czb != null) {
                        ((ArrayList) c2252721Czb.b).clear();
                        C2124908Ea.LIZ(c2252721Czb, "clearData()");
                        c2252721Czb.notifyDataSetChanged();
                    }
                    DmtStatusView dmtStatusView = this.LIZ.p;
                    if (dmtStatusView != null) {
                        dmtStatusView.showEmpty();
                        return;
                    }
                    return;
                }
                return;
            }
            DmtStatusView dmtStatusView2 = this.LIZ.p;
            if (dmtStatusView2 != null) {
                dmtStatusView2.reset(true);
            }
            if (!z) {
                C2252931Czw c2252931Czw = this.LIZ.r;
                if (c2252931Czw != null) {
                    c2252931Czw.LIZ();
                }
                C2252721Czb c2252721Czb2 = this.LIZ.q;
                if (c2252721Czb2 != null) {
                    ((ArrayList) c2252721Czb2.b).clear();
                    ((ArrayList) c2252721Czb2.b).addAll(items.LIZIZ);
                    c2252721Czb2.c = items.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setData(), liveTabItems(");
                    sb.append(items);
                    sb.append(')');
                    C2124908Ea.LIZ(c2252721Czb2, StringBuilderCache.release(sb));
                    c2252721Czb2.notifyDataSetChanged();
                    return;
                }
                return;
            }
            C2252721Czb c2252721Czb3 = this.LIZ.q;
            if (c2252721Czb3 == null) {
                return;
            }
            ((ArrayList) c2252721Czb3.b).addAll(items.LIZIZ);
            c2252721Czb3.c = items.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addData(), liveTabItems(");
            sb2.append(items);
            sb2.append("), itemSize(");
            sb2.append(((ArrayList) c2252721Czb3.b).size());
            sb2.append(')');
            C2124908Ea.LIZ(c2252721Czb3, StringBuilderCache.release(sb2));
            c2252721Czb3.notifyItemRangeInserted(((ArrayList) c2252721Czb3.b).size() - ((ArrayList) items.LIZIZ).size(), ((ArrayList) c2252721Czb3.b).size());
        }
    };
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(955));

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/livetab/LiveTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveTabFragment";
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.o;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        LiveTabViewModel liveTabViewModel = this.f11091m;
        if (liveTabViewModel != null) {
            liveTabViewModel.Zk1(false);
        }
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        LiveTabViewModel liveTabViewModel = this.f11091m;
        if (liveTabViewModel != null) {
            return liveTabViewModel.f11093m;
        }
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        LiveTabViewModel liveTabViewModel;
        if (getUserVisibleHint() && (liveTabViewModel = this.f11091m) != null) {
            liveTabViewModel.al1(true);
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        super.clearData();
        LiveTabViewModel liveTabViewModel = this.f11091m;
        if (liveTabViewModel != null) {
            liveTabViewModel.clearData();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C2252831Czm c2252831Czm;
        List<InterfaceC2252791Czi> list;
        LiveTabViewModel liveTabViewModel = this.f11091m;
        if (liveTabViewModel == null || (c2252831Czm = liveTabViewModel.d) == null || (list = c2252831Czm.LIZIZ) == null) {
            return true;
        }
        return ((ArrayList) list).isEmpty();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        LiveTabViewModel liveTabViewModel = this.f11091m;
        if (liveTabViewModel != null) {
            liveTabViewModel.al1(false);
        }
        C2252931Czw c2252931Czw = this.r;
        if (c2252931Czw != null) {
            c2252931Czw.LIZ();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        LiveTabViewModel liveTabViewModel;
        super.onResume();
        if (getUserVisibleHint() && (liveTabViewModel = this.f11091m) != null) {
            liveTabViewModel.al1(true);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        LiveTabViewModel liveTabViewModel;
        C2252931Czw c2252931Czw;
        RecyclerView recyclerView;
        C2252901Czt c2252901Czt;
        super.setUserVisibleHint(z);
        if (!isAdded()) {
            return;
        }
        LiveTabViewModel liveTabViewModel2 = this.f11091m;
        if (liveTabViewModel2 != null) {
            liveTabViewModel2.al1(z);
        }
        if (!z) {
            C2252931Czw c2252931Czw2 = this.r;
            if (c2252931Czw2 != null) {
                c2252931Czw2.LIZ();
                return;
            }
            return;
        }
        if (!isViewValid() || this.o == null || (liveTabViewModel = this.f11091m) == null || !liveTabViewModel.Yk1() || (c2252931Czw = this.r) == null || (recyclerView = c2252931Czw.LIZIZ) == null || (c2252901Czt = c2252931Czw.LIZJ) == null) {
            return;
        }
        c2252901Czt.LIZ(recyclerView);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        C2252721Czb c2252721Czb;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        if (z) {
            if (this.g) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVisibleChange: isVisible(");
                sb.append(z);
                sb.append("), type(");
                sb.append(changeType);
                sb.append(')');
                C2124908Ea.LIZ(this, StringBuilderCache.release(sb));
                LiveTabViewModel liveTabViewModel = this.f11091m;
                if (liveTabViewModel != null) {
                    liveTabViewModel.Zk1(false);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.g || (c2252721Czb = this.q) == null) {
            return;
        }
        ((ArrayList) c2252721Czb.b).clear();
        C2124908Ea.LIZ(c2252721Czb, "clearData()");
        c2252721Czb.notifyDataSetChanged();
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.1Czl] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        User user;
        boolean z2;
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated: tabData is init (");
        final int i = 0;
        if (this.f11092t != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(')');
        C2124908Ea.LIZ(this, StringBuilderCache.release(sb));
        C2252921Czv factory = this.l;
        Intrinsics.checkNotNullParameter(factory, "factory");
        LiveTabViewModel liveTabViewModel = (LiveTabViewModel) ViewModelProviders.of(this, factory).get(LiveTabViewModel.class);
        liveTabViewModel.e = this.s;
        C10P5 c10p5 = this.f11092t;
        Object obj2 = null;
        boolean z3 = false;
        if (c10p5 != null) {
            user = c10p5.LIZIZ;
        } else {
            user = null;
        }
        liveTabViewModel.k = user;
        if (c10p5 != null) {
            z2 = c10p5.LIZ;
        } else {
            z2 = false;
        }
        liveTabViewModel.l = z2;
        liveTabViewModel.j = this.e;
        liveTabViewModel.n = this.n;
        this.f11091m = liveTabViewModel;
        this.o = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o7w);
        this.p = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        try {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 339);
            C1058703yI c1058703yI = new C1058703yI(contextRequireContext, null, 0);
            View view2 = c1058703yI.a;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(aLambdaS879S0100000_48, 4540));
            }
            builderCreateDefaultBuilder.setErrorView(c1058703yI);
            final Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            final boolean z4 = z3 ? 1 : 0;
            builderCreateDefaultBuilder.setEmptyView(new ConstraintLayout(contextRequireContext2, z4, i) { // from class: X.03wa
                @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv254.v.LiveTabEmptyView", "com_ss_android_ugc_aweme_livetab_view_LiveTabEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextRequireContext2, z4, i);
                    Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextRequireContext2), R.layout.__res_0x7f0d2b59, this, true);
                }
            });
            Result.m1866constructorimpl(builderCreateDefaultBuilder);
            obj = builderCreateDefaultBuilder;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv254.liv48", "set3stav", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        DmtStatusView.Builder builder = (DmtStatusView.Builder) obj2;
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builder);
        }
        LiveTabViewModel liveTabViewModel2 = this.f11091m;
        if (liveTabViewModel2 != null) {
            this.q = new C2252721Czb(liveTabViewModel2);
            final WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getContext(), 1);
            RecyclerView recyclerView = this.o;
            if (recyclerView != null) {
                recyclerView.setAdapter(this.q);
            }
            RecyclerView recyclerView2 = this.o;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(wrapLinearLayoutManager);
            }
            RecyclerView recyclerView3 = this.o;
            if (recyclerView3 != null) {
                recyclerView3.setOverScrollMode(2);
            }
            RecyclerView recyclerView4 = this.o;
            if (recyclerView4 != null) {
                recyclerView4.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.1Czr
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView5, int i2) {
                        LiveTabViewModel liveTabViewModel3;
                        Intrinsics.checkNotNullParameter(recyclerView5, "recyclerView");
                        if (i2 == 0 && (liveTabViewModel3 = this.a.f11091m) != null) {
                            int iFindLastVisibleItemPosition = wrapLinearLayoutManager.findLastVisibleItemPosition();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("loadMore, position(");
                            sb2.append(iFindLastVisibleItemPosition);
                            sb2.append(')');
                            C2124908Ea.LIZ(liveTabViewModel3, StringBuilderCache.release(sb2));
                            if (liveTabViewModel3.i - iFindLastVisibleItemPosition <= 3) {
                                liveTabViewModel3.Zk1(true);
                            }
                        }
                    }
                });
            }
            C2252931Czw c2252931Czw = new C2252931Czw(liveTabViewModel2, this.o);
            this.r = c2252931Czw;
            final LiveTabViewModel liveTabViewModel3 = c2252931Czw.LIZ;
            final RecyclerView recyclerView5 = c2252931Czw.LIZIZ;
            final C2252901Czt c2252901Czt = new C2252901Czt(new InterfaceC2252951Czy(liveTabViewModel3, recyclerView5) { // from class: X.1Czl
                public final LiveTabViewModel LIZ;
                public final RecyclerView LIZIZ;

                @Override // X.InterfaceC2252951Czy
                public final void LIZ(int i2) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    RecyclerView recyclerView6 = this.LIZIZ;
                    if (recyclerView6 != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView6.findViewHolderForAdapterPosition(i2);
                    } else {
                        viewHolderFindViewHolderForAdapterPosition = null;
                    }
                    boolean z5 = viewHolderFindViewHolderForAdapterPosition instanceof AbstractC2252701CzZ;
                }

                {
                    Intrinsics.checkNotNullParameter(liveTabViewModel3, "tabViewModel");
                    this.LIZ = liveTabViewModel3;
                    this.LIZIZ = recyclerView5;
                }

                @Override // X.InterfaceC2252951Czy
                public final void LIZIZ(int i2, boolean z5) {
                    AbstractC2252701CzZ abstractC2252701CzZ;
                    boolean z6;
                    RecyclerView recyclerView6 = this.LIZIZ;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                    if (recyclerView6 != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView6.findViewHolderForAdapterPosition(i2);
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractC2252701CzZ) && (abstractC2252701CzZ = (AbstractC2252701CzZ) viewHolderFindViewHolderForAdapterPosition) != null) {
                        if (z5 && this.LIZ.Yk1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        abstractC2252701CzZ.h2(z6);
                    }
                }
            });
            c2252901Czt.LIZIZ = new InterfaceC550460Lbd() { // from class: X.0Lbc
                public final int[] LIZ = new int[2];
                public final int[] LIZIZ = new int[2];
                public int LIZJ;

                @Override // X.InterfaceC550460Lbd
                public final boolean LIZ(View itemView, RecyclerView parent) {
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(parent, this.LIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(itemView, this.LIZIZ);
                    if (this.LIZJ == 0) {
                        this.LIZJ = ScreenUtils.getScreenHeight(itemView.getContext());
                    }
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(parent.getHeight() + this.LIZ[1], this.LIZJ);
                    int i2 = this.LIZIZ[1];
                    if (i2 >= this.LIZ[1] && i2 + itemView.getHeight() <= iCoerceAtMost) {
                        return true;
                    }
                    return false;
                }
            };
            c2252931Czw.LIZJ = c2252901Czt;
            final LiveTabViewModel liveTabViewModel4 = c2252931Czw.LIZ;
            RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration(liveTabViewModel4, c2252901Czt) { // from class: X.1Czu
                public final LiveTabViewModel a;
                public final InterfaceC2252941Czx b;
                public final int c;

                {
                    Intrinsics.checkNotNullParameter(liveTabViewModel4, "tabViewModel");
                    this.a = liveTabViewModel4;
                    this.b = c2252901Czt;
                    this.c = C1501905na.LIZ(12.0f);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    InterfaceC2252941Czx interfaceC2252941Czx;
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onDraw(c, parent, state);
                    if (this.a.Yk1() && (interfaceC2252941Czx = this.b) != null) {
                        interfaceC2252941Czx.LIZ(parent);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int i2 = this.c;
                    outRect.set(0, i2, 0, i2);
                }
            };
            RecyclerView recyclerView6 = c2252931Czw.LIZIZ;
            if (recyclerView6 != null) {
                recyclerView6.addItemDecoration(itemDecoration);
            }
        }
        RecyclerView recyclerView7 = this.o;
        if (recyclerView7 != null) {
            recyclerView7.setPadding(0, 0, 0, this.u);
        }
        DmtStatusView dmtStatusView2 = this.p;
        if (dmtStatusView2 != null) {
            dmtStatusView2.reset();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView: tabData is init (");
        if (this.f11092t != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(')');
        C2124908Ea.LIZ(this, StringBuilderCache.release(sb));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ab0, viewGroup, false);
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        ProfileTabInfoStruct profileTabInfoStruct;
        List<ProfileTabItem> profileTabList;
        String uid;
        String secUid;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initFragmentData: firstCreate(");
        sb.append(z);
        sb.append(')');
        C2124908Ea.LIZ(this, StringBuilderCache.release(sb));
        this.f11092t = data;
        this.d = data.LIZLLL;
        User user = null;
        if (z) {
            User user2 = data.LIZIZ;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            this.h = uid;
            User user3 = data.LIZIZ;
            if (user3 != null) {
                secUid = user3.getSecUid();
            } else {
                secUid = null;
            }
            this.j = secUid;
        }
        boolean z2 = false;
        if (!data.LIZ) {
            this.e = data.LJIIJJI;
            this.u = 0;
        } else {
            int i2 = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity = getActivity();
            c14he.getClass();
            this.u = C14HE.LJ(activity);
        }
        User user4 = data.LIZIZ;
        if (user4 != null && (profileTabInfoStruct = user4.getProfileTabInfoStruct()) != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null) {
            for (ProfileTabItem profileTabItem : profileTabList) {
                if (profileTabItem.getId() == i) {
                    break;
                }
            }
            profileTabItem = null;
        } else {
            profileTabItem = null;
        }
        this.s = profileTabItem;
        LiveTabViewModel liveTabViewModel = this.f11091m;
        if (liveTabViewModel != null) {
            liveTabViewModel.e = profileTabItem;
            C10P5 c10p5 = this.f11092t;
            if (c10p5 != null) {
                user = c10p5.LIZIZ;
            }
            liveTabViewModel.k = user;
            if (c10p5 != null) {
                z2 = c10p5.LIZ;
            }
            liveTabViewModel.l = z2;
            liveTabViewModel.j = this.e;
            liveTabViewModel.n = this.n;
        }
    }
}
