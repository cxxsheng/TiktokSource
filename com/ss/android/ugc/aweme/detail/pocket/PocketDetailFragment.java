package com.ss.android.ugc.aweme.detail.pocket;

import X.AbstractC1696680u91;
import X.AbstractC1697060u9d;
import X.C10XR;
import X.C1697070u9e;
import X.C1698380uBl;
import X.C508680JqR;
import X.InterfaceC1362450lRw;
import X.InterfaceC1696780u9B;
import X.InterfaceC1696860u9J;
import X.InterfaceC1696870u9K;
import X.InterfaceC1698630uCA;
import Y.ACListenerS66S0100000_29;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesDetailFragment;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.PocketRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public abstract class PocketDetailFragment<H, K extends FlowAwemeSet, VM extends AbstractC1696680u91<K>> extends AmeBaseFragment implements InterfaceC1696870u9K, View.OnClickListener, InterfaceC1362450lRw, InterfaceC1698630uCA {
    public View c;
    public ViewStub d;
    public ViewStub e;
    public View f;
    public View g;
    public PocketRefreshLayout h;
    public FpsRecyclerView j;
    public DmtStatusView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f9318m;
    public View n;
    public AbstractC1697060u9d<H> o;
    public C10XR p;
    public boolean q;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9319t;
    public long u;
    public final C1697070u9e r = new C1697070u9e();
    public final int s = UIUtils.getScreenHeight(getActivity());
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33((PocketDetailFragment) this, 239));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33((PocketDetailFragment) this, ReportExperiment.MASK_REPORT));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33((PocketDetailFragment) this, 241));

    public abstract boolean AV();

    public abstract boolean BV();

    public abstract void CV(long j);

    public abstract void EV();

    public abstract void FV();

    public abstract void GV();

    public int getBottomViewLayoutId() {
        return R.layout.__res_0x7f0d2860;
    }

    @Override // X.InterfaceC1696870u9K
    public final Aweme getCurrentAwemePlaying() {
        return null;
    }

    public abstract InterfaceC1696860u9J<Aweme, K, VM> getPocketComponentFactory();

    @Override // X.InterfaceC1696870u9K
    public final Fragment getPocketFragment() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/pocket/PocketDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PocketDetailFragment";
    }

    public abstract void initArguments();

    public abstract void initBottomView(View view);

    public abstract C1698380uBl vV();

    public abstract String wV();

    @Override // X.InterfaceC1696870u9K
    public final InterfaceC1696780u9B<Aweme, K, VM> getPocketComponent() {
        return xV();
    }

    @Override // X.InterfaceC1696870u9K
    public final Context getPocketContext() {
        return getContext();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f9319t = false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f9319t = true;
    }

    @Override // X.InterfaceC1696870u9K
    public final FragmentActivity getPocketActivity() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.u = SystemClock.elapsedRealtime();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        CV(SystemClock.elapsedRealtime() - this.u);
    }

    public final InterfaceC1696780u9B<Aweme, K, VM> xV() {
        return (InterfaceC1696780u9B) this.w.getValue();
    }

    public final VM zV() {
        return (VM) this.x.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        xV().dF(this);
        AbstractC1697060u9d<H> abstractC1697060u9d = this.o;
        if (abstractC1697060u9d != null) {
            abstractC1697060u9d.LJ();
        }
    }

    public final void uV() {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        View view = this.g;
        PocketRefreshLayout pocketRefreshLayout = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin = this.r.LIZ;
            }
        } else {
            layoutParams2 = null;
        }
        View view2 = this.g;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
        PocketRefreshLayout pocketRefreshLayout2 = this.h;
        if (pocketRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            pocketRefreshLayout2 = null;
        }
        PocketRefreshLayout pocketRefreshLayout3 = this.h;
        if (pocketRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        } else {
            pocketRefreshLayout = pocketRefreshLayout3;
        }
        pocketRefreshLayout2.setPadding(0, pocketRefreshLayout.getPaddingTop(), 0, this.r.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initArguments();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf;
        ViewEventTracker.onViewClick(view);
        if (!NoDoubleClickUtils.isDoubleClick(view) && view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.back_btn) {
                getPocketActivity().finish();
            } else {
                if (numValueOf.intValue() != R.id.x1q) {
                    return;
                }
                FV();
            }
        }
    }

    @Override // X.InterfaceC1698630uCA
    public final void onScrolled(int i) {
        View viewLIZJ;
        ViewGroup.LayoutParams layoutParams;
        DmtTextView dmtTextViewLIZLLL;
        RelativeLayout relativeLayout;
        if (i > this.s / 2 && !this.q) {
            this.q = true;
            final FragmentActivity activity = getActivity();
            if (activity != null && (relativeLayout = this.f9318m) != null) {
                TimonTransmit.android_view_View_postDelayed(relativeLayout, new Runnable(this) { // from class: X.0u9c
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ PocketDetailFragment<Object, FlowAwemeSet, AbstractC1696680u91<Object>> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        PocketDetailFragment<Object, FlowAwemeSet, AbstractC1696680u91<Object>> pocketDetailFragment = this.a;
                        C1668590tPi c1668590tPi = new C1668590tPi(activity);
                        c1668590tPi.LJII = 6000L;
                        c1668590tPi.LJ = false;
                        c1668590tPi.LJIIZILJ = true;
                        c1668590tPi.LJIJI = false;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("点击标题快速回到");
                        sb.append(this.a.wV());
                        sb.append("顶部");
                        String str = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(str, "str");
                        c1668590tPi.LJIIJ = str;
                        pocketDetailFragment.p = new C10XR(c1668590tPi);
                        PocketDetailFragment<Object, FlowAwemeSet, AbstractC1696680u91<Object>> pocketDetailFragment2 = this.a;
                        C10XR c10xr = pocketDetailFragment2.p;
                        if (c10xr != null) {
                            c10xr.LJIILIIL(pocketDetailFragment2.f9318m, 80, true);
                        }
                        this.a.GV();
                    }
                }, 500L);
            }
        }
        if (this.o != null) {
            boolean z = xV().C10().z;
            AbstractC1697060u9d<H> abstractC1697060u9d = this.o;
            if (abstractC1697060u9d != null && (viewLIZJ = abstractC1697060u9d.LIZJ()) != null) {
                View view = this.g;
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (!BV() || layoutParams2 == null || layoutParams2.bottomMargin != (-UnitUtils.dp2px(72.0d))) {
                    if (z) {
                        int bottom = viewLIZJ.getBottom();
                        if (bottom - UnitUtils.dp2px(72.0d) <= 0) {
                            C1697070u9e c1697070u9e = this.r;
                            c1697070u9e.LIZ = -bottom;
                            c1697070u9e.LIZIZ = UnitUtils.dp2px(72.0d) - bottom;
                            uV();
                        } else {
                            this.r.LIZ = -UnitUtils.dp2px(72.0d);
                            this.r.LIZIZ = 0;
                            uV();
                        }
                    } else {
                        C1697070u9e c1697070u9e2 = this.r;
                        c1697070u9e2.LIZ = 0;
                        c1697070u9e2.LIZIZ = UnitUtils.dp2px(72.0d);
                        uV();
                    }
                }
                AbstractC1697060u9d<H> abstractC1697060u9d2 = this.o;
                if (abstractC1697060u9d2 != null && (dmtTextViewLIZLLL = abstractC1697060u9d2.LIZLLL()) != null) {
                    int height = dmtTextViewLIZLLL.getHeight();
                    ViewGroup.LayoutParams layoutParams3 = dmtTextViewLIZLLL.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    int top = viewLIZJ.getTop() + height + ((RelativeLayout.LayoutParams) layoutParams3).topMargin;
                    float height2 = 1.0f;
                    if (top > 0) {
                        if (top < dmtTextViewLIZLLL.getHeight()) {
                            height2 = 1.0f - (top / dmtTextViewLIZLLL.getHeight());
                        } else {
                            height2 = 0.0f;
                        }
                    }
                    this.r.getClass();
                    RelativeLayout relativeLayout2 = this.f9318m;
                    if (relativeLayout2 != null) {
                        relativeLayout2.setAlpha(height2);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.q = AV();
        ((SeriesDetailFragment) this).getViewModel().qU(null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d285c, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f0u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fx__res_0x7f0a2a83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vt7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (PocketRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.c;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        FpsRecyclerView fpsRecyclerView = (FpsRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(fpsRecyclerView, "<set-?>");
        this.j = fpsRecyclerView;
        View view4 = this.c;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view5 = this.c;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view5 = null;
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._2sx_res_0x7f0abb05), "findViewById(...)");
        ViewStub viewStub = this.d;
        if (viewStub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopViewStub");
            viewStub = null;
        }
        viewStub.setLayoutResource(R.layout.__res_0x7f0d285d);
        ViewStub viewStub2 = this.d;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopViewStub");
            viewStub2 = null;
        }
        this.f = viewStub2.inflate();
        View view6 = this.c;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view6 = null;
        }
        RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.vx1);
        this.f9318m = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setAlpha(0.0f);
        }
        View view7 = this.c;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view7 = null;
        }
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.title);
        View view8 = this.c;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view8 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.back_btn), this);
        View view9 = this.c;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view9 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.x1q);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, this);
        }
        DmtTextView dmtTextView = this.l;
        if (dmtTextView != null) {
            dmtTextView.setText("");
        }
        DmtTextView dmtTextView2 = this.l;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS66S0100000_29(this, 15));
        }
        if (getBottomViewLayoutId() > 0) {
            ViewStub viewStub3 = this.e;
            if (viewStub3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBottomViewStub");
                viewStub3 = null;
            }
            viewStub3.setLayoutResource(getBottomViewLayoutId());
            ViewStub viewStub4 = this.e;
            if (viewStub4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBottomViewStub");
                viewStub4 = null;
            }
            View viewInflate = viewStub4.inflate();
            this.g = viewInflate;
            initBottomView(viewInflate);
        }
        InterfaceC1696780u9B<Aweme, K, VM> interfaceC1696780u9BXV = xV();
        DmtStatusView dmtStatusView = this.k;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listStatusView");
            dmtStatusView = null;
        }
        interfaceC1696780u9BXV.initStatusView(dmtStatusView);
        InterfaceC1696780u9B<Aweme, K, VM> interfaceC1696780u9BXV2 = xV();
        PocketRefreshLayout pocketRefreshLayout = this.h;
        if (pocketRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            pocketRefreshLayout = null;
        }
        FpsRecyclerView fpsRecyclerView2 = this.j;
        if (fpsRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            fpsRecyclerView2 = null;
        }
        interfaceC1696780u9BXV2.mb(pocketRefreshLayout, fpsRecyclerView2, "series_detail");
        xV().W21(this);
        if (getActivity() != null) {
            this.o = vV();
        }
        BaseDataFlowViewModel.this.j.observe(requireActivity(), new C508680JqR(new ALambdaS917S0100000_33((PocketDetailFragment) this, 199)));
        View view10 = this.c;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view10 = null;
        }
        view10.setPadding(0, StatusBarUtil.getStatusBarHeight(), 0, 0);
        View view11 = this.c;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            return null;
        }
        return view11;
    }
}
