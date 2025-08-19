package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene;

import X.C0GP6;
import X.C0GPG;
import X.C0GPK;
import X.C0GWT;
import X.C0GWW;
import X.C1223780hqH;
import X.C290770BLc;
import X.C419760GRf;
import X.C421010GWa;
import X.C706770RhA;
import X.InterfaceC1223800hqJ;
import X.InterfaceC420390GTq;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.AIProfilePortraitCache;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitHomepageScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfilePortraitMobUtils;
import com.ss.android.ugc.aweme.setting.AiPortraitSettings;
import com.ss.android.ugc.aweme.setting.AigcUgcFusionInspireCardUiOptimize;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class AIProfilePortraitHomepageScene extends UIScene<C0GP6, C0GPK> {
    public ImageView A;
    public ImageView B;
    public View C;
    public LinearLayout D;
    public TextView E;
    public View F;
    public TextView G;
    public volatile boolean H;
    public volatile boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final float f12261J;
    public final int K;
    public final int L;
    public final int M;
    public ValueAnimator N;

    /* renamed from: O, reason: collision with root package name */
    public Job f12262O;
    public Job P;
    public final InspireRVFetcher a;
    public final IRecordInspireListRepo b;
    public final String c;
    public final InterfaceC420390GTq d;
    public final InspireCategory e;
    public final LifecycleCoroutineScope f;
    public final Lazy g;
    public final Lazy h;
    public final C1223780hqH i;
    public final List<Integer> j;
    public final C421010GWa k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public AppBarLayout f12263m;
    public View n;
    public TextView o;
    public ViewPager p;
    public DoubleBallSwipeRefreshLayout q;
    public DmtStatusView r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public View f12264t;
    public View u;
    public View v;
    public View w;
    public View x;
    public FrameLayout y;
    public SmartImageView z;

    public final InspireRVAdapter LLJJIJIIJIL() {
        return (InspireRVAdapter) this.h.getValue();
    }

    public final int LLJJIJIL() {
        return ((Number) this.g.getValue()).intValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.H = false;
        this.I = false;
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        getUiActions().LJIIIIZZ.invoke();
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        getUiActions().LJII.invoke();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        ((ArrayList) this.j).clear();
    }

    public final void LLJZIJLIL() {
        C419760GRf c419760GRf;
        ViewPager viewPager = this.p;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        PagerAdapter adapter = viewPager.getAdapter();
        if (!(adapter instanceof C419760GRf) || (c419760GRf = (C419760GRf) adapter) == null || c419760GRf.LJJ() <= 1) {
            return;
        }
        Job job = this.P;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.P = null;
        this.P = BuildersKt__Builders_commonKt.launch$default(this.f, null, null, new AIProfilePortraitHomepageScene$startLoopLoraWall$1(this, null), 3, null);
    }

    public final void LLL() {
        ImageView imageView = this.B;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarScan");
            imageView = null;
        }
        imageView.setVisibility(8);
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        Job job = this.f12262O;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f12262O = null;
    }

    public final void LLJJJIL(boolean z) {
        this.H = true;
        LLJLLL(false);
        LLJLIL(false);
        this.a.LIZ(this.e, (C0GWW) this.l.getValue(), z, null, null);
    }

    public final void LLJJL(String str) {
        AIProfilePortraitMobUtils.LIZJ(AIProfilePortraitMobUtils.LIZ(getUiStates().getState().LIZIZ.getFirst(), !getUiStates().getState().LJ.getSecond().isEmpty()), str);
    }

    public final void LLJLIL(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            RecyclerView recyclerView = this.s;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listView");
                recyclerView = null;
            }
            recyclerView.setVisibility(8);
            try {
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
                if (doubleBallSwipeRefreshLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    doubleBallSwipeRefreshLayout = null;
                }
                doubleBallSwipeRefreshLayout.setEnabled(false);
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.pr.sce.aip1", "dis4swi1ref", "java/lang/NullPointerException", ProfileManager.VERSION);
            }
            DmtStatusView dmtStatusView2 = this.r;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            dmtStatusView2.reset(false);
            DmtStatusView dmtStatusView3 = this.r;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.showEmpty(false);
            return;
        }
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            recyclerView2 = null;
        }
        recyclerView2.setVisibility(0);
        DmtStatusView dmtStatusView4 = this.r;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView4;
        }
        dmtStatusView.reset(true);
    }

    public final void LLJLLL(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            RecyclerView recyclerView = this.s;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listView");
                recyclerView = null;
            }
            recyclerView.setVisibility(8);
            try {
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
                if (doubleBallSwipeRefreshLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    doubleBallSwipeRefreshLayout = null;
                }
                doubleBallSwipeRefreshLayout.setEnabled(false);
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.pr.sce.aip1", "dis4swi1ref", "java/lang/NullPointerException", ProfileManager.VERSION);
            }
            DmtStatusView dmtStatusView2 = this.r;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            dmtStatusView2.reset(false);
            DmtStatusView dmtStatusView3 = this.r;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.showError(true);
            return;
        }
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            recyclerView2 = null;
        }
        recyclerView2.setVisibility(0);
        DmtStatusView dmtStatusView4 = this.r;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView4;
        }
        dmtStatusView.reset(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cf  */
    /* JADX WARN: Type inference failed for: r0v62, types: [android.widget.ImageView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJ(kotlin.Pair<? extends com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum, com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse> r9) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitHomepageScene.LLJJJ(kotlin.Pair):void");
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        AppBarLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.aa0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.f12263m = (AppBarLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.aa1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.n = viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.aa__res_0x7f0a06c9);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.o = (TextView) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.aba);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.p = (ViewPager) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.aa8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.q = (DoubleBallSwipeRefreshLayout) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.aa7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.r = (DmtStatusView) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.aa6);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewRequireViewById7;
        this.s = recyclerView;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            recyclerView = null;
        }
        recyclerView.setItemAnimator(null);
        View viewRequireViewById8 = requireViewById(R.id.aa5);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.f12264t = viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id.aa4);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.u = viewRequireViewById9;
        View viewRequireViewById10 = requireViewById(R.id.aa3);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.v = viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id.aa2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.w = viewRequireViewById11;
        View viewRequireViewById12 = requireViewById(R.id.aan);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById12, "requireViewById(...)");
        this.x = viewRequireViewById12;
        View viewRequireViewById13 = requireViewById(R.id.aaq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById13, "requireViewById(...)");
        this.y = (FrameLayout) viewRequireViewById13;
        View viewRequireViewById14 = requireViewById(R.id.aap);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById14, "requireViewById(...)");
        this.z = (SmartImageView) viewRequireViewById14;
        View viewRequireViewById15 = requireViewById(R.id.aas);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById15, "requireViewById(...)");
        this.A = (ImageView) viewRequireViewById15;
        View viewRequireViewById16 = requireViewById(R.id.aat);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById16, "requireViewById(...)");
        this.B = (ImageView) viewRequireViewById16;
        View viewRequireViewById17 = requireViewById(R.id.aar);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById17, "requireViewById(...)");
        this.C = viewRequireViewById17;
        View viewRequireViewById18 = requireViewById(R.id.aax);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById18, "requireViewById(...)");
        this.D = (LinearLayout) viewRequireViewById18;
        View viewRequireViewById19 = requireViewById(R.id.aav);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById19, "requireViewById(...)");
        this.E = (TextView) viewRequireViewById19;
        View viewRequireViewById20 = requireViewById(R.id.aau);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById20, "requireViewById(...)");
        this.F = viewRequireViewById20;
        View viewRequireViewById21 = requireViewById(R.id.aaw);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById21, "requireViewById(...)");
        this.G = (TextView) viewRequireViewById21;
        int iLJIILIIL = C706770RhA.LJIILIIL(requireActivity());
        final View viewRequireViewById22 = requireViewById(R.id.aa9);
        viewRequireViewById22.setPadding(0, iLJIILIIL, 0, 0);
        View viewRequireViewById23 = requireViewById(R.id.aa__res_0x7f0a06c8);
        viewRequireViewById23.setPadding(0, iLJIILIIL, 0, 0);
        viewRequireViewById23.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f0603d9), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060584)}));
        requireViewById(R.id.aaz).setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f06033e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060341)}));
        View viewRequireViewById24 = requireViewById(R.id.aa__res_0x7f0a06c6);
        Intrinsics.checkNotNull(viewRequireViewById24);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById24, new ACListenerS16S0200000_2(viewRequireViewById24, this, 981));
        TextView textView2 = this.o;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerIndexTv");
            textView2 = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(4.0f));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060342));
        textView2.setBackground(gradientDrawable);
        AppBarLayout appBarLayout = this.f12263m;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBar");
            appBarLayout = null;
        }
        appBarLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0FN9
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (outline != null) {
                    outline.setEmpty();
                }
            }
        });
        View viewRequireViewById25 = requireViewById(R.id.aa_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById25, "requireViewById(...)");
        final TextView textView3 = (TextView) viewRequireViewById25;
        AppBarLayout appBarLayout2 = this.f12263m;
        if (appBarLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBar");
            appBarLayout2 = null;
        }
        appBarLayout2.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0GWX
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout3, int i) {
                boolean z;
                RecyclerView recyclerView2 = this.a.s;
                TextView textView4 = null;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listView");
                    recyclerView2 = null;
                }
                if (recyclerView2.getVisibility() == 0) {
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.a.q;
                    if (doubleBallSwipeRefreshLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                        doubleBallSwipeRefreshLayout = null;
                    }
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    doubleBallSwipeRefreshLayout.setEnabled(z);
                }
                AppBarLayout appBarLayout4 = this.a.f12263m;
                if (appBarLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appBar");
                    appBarLayout4 = null;
                }
                float fAbs = Math.abs(RangesKt___RangesKt.coerceAtMost(i, r3) / (appBarLayout4.getHeight() - viewRequireViewById22.getHeight()));
                textView3.setAlpha(fAbs);
                TextView textView5 = this.a.o;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPagerIndexTv");
                } else {
                    textView4 = textView5;
                }
                textView4.setAlpha(1 - fAbs);
                viewRequireViewById22.setBackgroundColor(Color.argb((int) (RangesKt___RangesKt.coerceAtMost(1.0f, fAbs) * 255), 0, 0, 0));
            }
        });
        View view = this.n;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarRoot");
            view = null;
        }
        View view2 = this.n;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarRoot");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setScrollFlags(0);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
            ViewPager viewPager = this.p;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            viewPager.getLayoutParams().height = LLJJIJIL();
            ViewPager viewPager2 = this.p;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            viewPager2.getLayoutParams().width = LLJJIJIL();
        } else {
            ViewPager viewPager3 = this.p;
            if (viewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager3 = null;
            }
            viewPager3.getLayoutParams().height = (int) (LLJJIJIL() * 1.3333334f);
            ViewPager viewPager4 = this.p;
            if (viewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager4 = null;
            }
            viewPager4.getLayoutParams().width = LLJJIJIL();
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        C419760GRf c419760GRf = new C419760GRf(activityRequireActivity, this.e, new AIProfilePortraitHomepageScene$initCommonView$pagerAdapter$1(this), new ALambdaS840S0100000_9(this, 179), getUiActions().LJI, new ALambdaS840S0100000_9(this, 180));
        ViewPager viewPager5 = this.p;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager5 = null;
        }
        viewPager5.setAdapter(c419760GRf);
        try {
            final Activity activityRequireActivity2 = requireActivity();
            Scroller scroller = new Scroller(activityRequireActivity2) { // from class: X.0GhV
                @Override // android.widget.Scroller
                public final void startScroll(int i, int i2, int i3, int i4, int i5) {
                    super.startScroll(i, i2, i3, i4, 1200);
                }
            };
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            ViewPager viewPager6 = this.p;
            if (viewPager6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager6 = null;
            }
            declaredField.set(viewPager6, scroller);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.pr.sce.aip1", "incomv", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ViewPager viewPager7 = this.p;
        if (viewPager7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager7 = null;
        }
        viewPager7.setPageTransformer(true, new ViewPager.PageTransformer() { // from class: X.0GWb
            @Override // androidx.viewpager.widget.ViewPager.PageTransformer
            public final void transformPage(View page, float f) {
                Intrinsics.checkNotNullParameter(page, "page");
                int width = page.getWidth();
                if (f <= -1.0f) {
                    page.setAlpha(0.0f);
                    page.setClickable(false);
                    return;
                }
                if (f <= 0.0f) {
                    page.setAlpha(1 + f);
                    page.setTranslationX((-width) * f);
                    page.setClickable(true);
                } else if (f < 1.0f) {
                    page.setAlpha(1 - f);
                    page.setTranslationX((-width) * f);
                    page.setClickable(true);
                } else {
                    page.setAlpha(0.0f);
                    page.setClickable(false);
                }
            }
        });
        ViewPager viewPager8 = this.p;
        if (viewPager8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager8 = null;
        }
        viewPager8.setOffscreenPageLimit(1);
        ViewPager viewPager9 = this.p;
        if (viewPager9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager9 = null;
        }
        viewPager9.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0GUK
            public int a;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) throws Resources.NotFoundException {
                C419760GRf c419760GRf2;
                ViewPager viewPager10 = this.b.p;
                ViewPager viewPager11 = null;
                if (viewPager10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager10 = null;
                }
                PagerAdapter adapter = viewPager10.getAdapter();
                if (!(adapter instanceof C419760GRf) || (c419760GRf2 = (C419760GRf) adapter) == null || c419760GRf2.LJJ() <= 1) {
                    return;
                }
                if (i != 0) {
                    if (i == 1) {
                        AIProfilePortraitHomepageScene aIProfilePortraitHomepageScene = this.b;
                        Job job = aIProfilePortraitHomepageScene.P;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        aIProfilePortraitHomepageScene.P = null;
                        return;
                    }
                    return;
                }
                if (this.a == c419760GRf2.getCount() - 1) {
                    AIProfilePortraitHomepageScene aIProfilePortraitHomepageScene2 = this.b;
                    int iLJJ = c419760GRf2.h + (this.a % c419760GRf2.LJJ());
                    ViewPager viewPager12 = aIProfilePortraitHomepageScene2.p;
                    if (viewPager12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    } else {
                        viewPager11 = viewPager12;
                    }
                    viewPager11.setCurrentItem(iLJJ, false);
                } else if (this.b.P != null) {
                    c419760GRf2.LJJ();
                }
                this.b.LLJZIJLIL();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C419760GRf c419760GRf2;
                this.a = i;
                ViewPager viewPager10 = this.b.p;
                TextView textView4 = null;
                if (viewPager10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager10 = null;
                }
                PagerAdapter adapter = viewPager10.getAdapter();
                if (!(adapter instanceof C419760GRf) || (c419760GRf2 = (C419760GRf) adapter) == null || c419760GRf2.LJJ() <= 1) {
                    return;
                }
                int iLJJ = (i % c419760GRf2.LJJ()) + 1;
                TextView textView5 = this.b.o;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPagerIndexTv");
                } else {
                    textView4 = textView5;
                }
                textView4.setText(this.b.requireActivity().getString(R.string.__res_0x7f1104ac, Integer.valueOf(iLJJ), Integer.valueOf(c419760GRf2.LJJ())));
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(requireViewById(R.id.aao), new View.OnTouchListener() { // from class: X.0GWc
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return true;
            }
        });
        DmtStatusView dmtStatusView = this.r;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtStatusView dmtStatusView2 = this.r;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView2.getContext());
        DmtStatusView dmtStatusView3 = this.r;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView3 = null;
        }
        DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView3.getContext(), null);
        DmtStatusView dmtStatusView4 = this.r;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView4 = null;
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtStatusView4.getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840ac);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3749));
        dmtDefaultView.setStatus(builder.build());
        Boolean bool = Boolean.TRUE;
        dmtDefaultView.LIZJ(bool);
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        DmtStatusView dmtStatusView5 = this.r;
        if (dmtStatusView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView5 = null;
        }
        DmtDefaultView dmtDefaultView2 = new DmtDefaultView(dmtStatusView5.getContext(), null);
        DmtStatusView dmtStatusView6 = this.r;
        if (dmtStatusView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView6 = null;
        }
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(dmtStatusView6.getContext());
        builder2.LIZLLL(R.drawable.__res_0x7f0840ad);
        builder2.title(R.string.__res_0x7f117415);
        builder2.desc(R.string.__res_0x7f117413);
        builder2.button(buttonStyle, R.string.__res_0x7f116227, new ACListenerS40S0100000_2(this, 3750));
        dmtDefaultView2.setStatus(builder2.build());
        dmtDefaultView2.LIZJ(bool);
        builderCreateDefaultBuilder.setEmptyView(dmtDefaultView2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView7 = this.r;
        if (dmtStatusView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView7 = null;
        }
        TimonTransmit.android_view_View_post(dmtStatusView7, new Runnable() { // from class: X.0GWY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int height;
                View view3 = this.a.getView();
                if (view3 != null) {
                    height = view3.getHeight();
                } else {
                    height = -1;
                }
                AppBarLayout appBarLayout3 = this.a.f12263m;
                DmtStatusView dmtStatusView8 = null;
                if (appBarLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appBar");
                    appBarLayout3 = null;
                }
                Integer numValueOf = Integer.valueOf(height - appBarLayout3.getHeight());
                if (numValueOf.intValue() >= 0) {
                    AIProfilePortraitHomepageScene aIProfilePortraitHomepageScene = this.a;
                    int iIntValue = numValueOf.intValue();
                    DmtStatusView dmtStatusView9 = aIProfilePortraitHomepageScene.r;
                    if (dmtStatusView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    } else {
                        dmtStatusView8 = dmtStatusView9;
                    }
                    ViewGroup.LayoutParams layoutParams3 = dmtStatusView8.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.height = iIntValue;
                    }
                }
            }
        });
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
        if (doubleBallSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            doubleBallSwipeRefreshLayout = null;
        }
        doubleBallSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0GWZ
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                AIProfilePortraitHomepageScene aIProfilePortraitHomepageScene = this.a;
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = aIProfilePortraitHomepageScene.q;
                if (doubleBallSwipeRefreshLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
                    doubleBallSwipeRefreshLayout2 = null;
                }
                doubleBallSwipeRefreshLayout2.setRefreshing(true);
                aIProfilePortraitHomepageScene.H = true;
                aIProfilePortraitHomepageScene.I = true;
                aIProfilePortraitHomepageScene.a.loadMore(aIProfilePortraitHomepageScene.e, (C0GWW) aIProfilePortraitHomepageScene.l.getValue());
            }
        });
        InspireRVAdapter inspireRVAdapterLLJJIJIIJIL = LLJJIJIIJIL();
        ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9(this, 181);
        inspireRVAdapterLLJJIJIIJIL.getClass();
        inspireRVAdapterLLJJIJIIJIL.e = aLambdaS840S0100000_9;
        inspireRVAdapterLLJJIJIIJIL.f = new ALambdaS585S0200000_9(this, inspireRVAdapterLLJJIJIIJIL, 10);
        inspireRVAdapterLLJJIJIIJIL.LLLLJI(new ALambdaS482S0200000_9(this, inspireRVAdapterLLJJIJIIJIL, 72));
        inspireRVAdapterLLJJIJIIJIL.h = new ALambdaS840S0100000_9(this, 182);
        inspireRVAdapterLLJJIJIIJIL.i = new ALambdaS840S0100000_9(this, 183);
        inspireRVAdapterLLJJIJIIJIL.j = new ALambdaS840S0100000_9(this, 184);
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            recyclerView2 = null;
        }
        InspireRVAdapter inspireRVAdapterLLJJIJIIJIL2 = LLJJIJIIJIL();
        Lazy lazy = AIProfilePortraitCache.LIZLLL;
        if (!((List) lazy.getValue()).isEmpty()) {
            ((C0GWW) this.l.getValue()).onFetchSuccess(LoadType.FIRST, new InspirePanel((List) lazy.getValue(), true, true));
            BuildersKt__Builders_commonKt.launch$default(this.f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIProfilePortraitHomepageScene$initListView$3$1(this, null), 2, null);
        }
        recyclerView2.setAdapter(inspireRVAdapterLLJJIJIIJIL2);
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        if (AigcUgcFusionInspireCardUiOptimize.INSTANCE.enableOptimize()) {
            RecyclerView recyclerView4 = this.s;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listView");
                recyclerView4 = null;
            }
            recyclerView4.addItemDecoration(new C290770BLc());
        }
        C1223780hqH c1223780hqH = this.i;
        RecyclerView recyclerView5 = this.s;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            recyclerView5 = null;
        }
        c1223780hqH.LIZJ(recyclerView5, this.k);
        this.d.Ea0().LIZJ(this.e, LLJJIJIIJIL());
        View view3 = this.v;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idleBtn");
            view3 = null;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(UIUtils.dip2Px(100.0f));
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.white));
        view3.setBackground(gradientDrawable2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0200000_2(view3, this, 982));
        View view4 = this.w;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idleBottomTv");
            view4 = null;
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setCornerRadius(UIUtils.dip2Px(12.0f));
        gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f06033f));
        view4.setBackground(gradientDrawable3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS16S0200000_2(view4, this, 984));
        ViewGroup.LayoutParams layoutParams3 = view4.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams2.topMargin = (int) ((LLJJIJIL() * 1.3333334f) - UIUtils.dip2Px(26.0f));
        }
        final int i = (int) this.f12261J;
        FrameLayout frameLayout = this.y;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarContainer");
            frameLayout = null;
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarContainer");
            frameLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            marginLayoutParams.height = i;
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
        FrameLayout frameLayout3 = this.y;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarContainer");
            frameLayout3 = null;
        }
        frameLayout3.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0LsM
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view5, Outline outline) {
                Intrinsics.checkNotNullParameter(view5, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                int i2 = i;
                outline.setOval(0, 0, i2, i2);
            }
        });
        FrameLayout frameLayout4 = this.y;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarContainer");
            frameLayout4 = null;
        }
        frameLayout4.setClipToOutline(true);
        FrameLayout frameLayout5 = this.y;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarContainer");
            frameLayout5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout5, new ACListenerS16S0200000_2(frameLayout5, this, 985));
        View view5 = this.C;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarCreateTv");
            view5 = null;
        }
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(0);
        gradientDrawable4.setCornerRadius(UIUtils.dip2Px(100.0f));
        gradientDrawable4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.white));
        view5.setBackground(gradientDrawable4);
        View view6 = this.C;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarCreateTv");
            view6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS16S0200000_2(view6, this, 986));
        LinearLayout linearLayout = this.D;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitTextContainer");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(linearLayout, this, 987));
        TextView textView4 = this.G;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitRemainingTimeTv");
        } else {
            textView = textView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 988));
        View viewRequireViewById26 = requireViewById(R.id.aay);
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        gradientDrawable5.setShape(0);
        gradientDrawable5.setCornerRadius(UIUtils.dip2Px(10.0f));
        gradientDrawable5.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.white));
        viewRequireViewById26.setBackground(gradientDrawable5);
        Intrinsics.checkNotNull(viewRequireViewById26);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById26, new ACListenerS16S0200000_2(viewRequireViewById26, this, 990));
        getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitHomepageScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GP6) obj).LIZIZ;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 434));
        getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitHomepageScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GP6) obj).LIZ;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 435));
        getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitHomepageScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GP6) obj).LIZLLL;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 436));
        LLJJJIL(false);
        getUiActions().LJFF.invoke();
    }

    public final void LLJLLIL(AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum, AiProfileModelResponse aiProfileModelResponse) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        AiPortraitModelStruct model;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        AiPortraitUserModelStruct modelInfoImpl;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        int i = C0GPG.LIZ[aiPortraitTaskStatusEnum.ordinal()];
        if (i != 1) {
            if (i != 3) {
                AiPortraitModelListResponse aiPortraitModelListResponse = getUiStates().getState().LIZJ;
                if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && Intrinsics.areEqual(modelInfoImpl.getHasCreatedModelImpl(), Boolean.TRUE)) {
                    View view = this.f12264t;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("idleTopTv");
                        view = null;
                    }
                    view.setVisibility(8);
                    View view2 = this.u;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("idleMidTv");
                        view2 = null;
                    }
                    view2.setVisibility(8);
                    View view3 = this.v;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("idleBtn");
                        view3 = null;
                    }
                    view3.setVisibility(8);
                    View view4 = this.w;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("idleBottomTv");
                        view4 = null;
                    }
                    view4.setVisibility(8);
                    View view5 = this.x;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitActionPanel");
                        view5 = null;
                    }
                    view5.setVisibility(0);
                    View view6 = this.C;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarCreateTv");
                        view6 = null;
                    }
                    view6.setVisibility(0);
                    ImageView imageView = this.A;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarEmptyIcon");
                        imageView = null;
                    }
                    imageView.setVisibility(0);
                    FrameLayout frameLayout = this.y;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarContainer");
                        frameLayout = null;
                    }
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = this.K;
                    }
                    SmartImageView smartImageView = this.z;
                    if (smartImageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitAvatar");
                        smartImageView = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = this.K;
                    }
                    if (AiPortraitSettings.getSettings().getAiProfilePortraitIdleAvatarBg().length() == 0) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f080395);
                        lightenImageRequestBuilderLoad.LIZLLL = requireActivity();
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                        SmartImageView smartImageView2 = this.z;
                        if (smartImageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatar");
                            smartImageView2 = null;
                        }
                        lightenImageRequestBuilderLoad.into(smartImageView2);
                        lightenImageRequestBuilderLoad.display();
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(AiPortraitSettings.getSettings().getAiProfilePortraitIdleAvatarBg())));
                        lightenImageRequestBuilderLoad2.LIZLLL = requireActivity();
                        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                        SmartImageView smartImageView3 = this.z;
                        if (smartImageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatar");
                            smartImageView3 = null;
                        }
                        lightenImageRequestBuilderLoad2.into(smartImageView3);
                        lightenImageRequestBuilderLoad2.display();
                    }
                    LinearLayout linearLayout = this.D;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitTextContainer");
                        linearLayout = null;
                    }
                    ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                        marginLayoutParams4.topMargin = this.L;
                    }
                    TextView textView = this.E;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitStatusTv");
                        textView = null;
                    }
                    textView.setText(requireActivity().getString(R.string.__res_0x7f1104b2));
                    TextView textView2 = this.G;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitRemainingTimeTv");
                        textView2 = null;
                    }
                    textView2.setVisibility(8);
                    View view7 = this.F;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("portraitArrow");
                        view7 = null;
                    }
                    view7.setVisibility(0);
                    return;
                }
                View view8 = this.f12264t;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("idleTopTv");
                    view8 = null;
                }
                view8.setVisibility(0);
                View view9 = this.u;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("idleMidTv");
                    view9 = null;
                }
                view9.setVisibility(0);
                View view10 = this.v;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("idleBtn");
                    view10 = null;
                }
                view10.setVisibility(0);
                View view11 = this.w;
                if (view11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("idleBottomTv");
                    view11 = null;
                }
                view11.setVisibility(0);
                View view12 = this.x;
                if (view12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("portraitActionPanel");
                    view12 = null;
                }
                view12.setVisibility(8);
                return;
            }
            View view13 = this.f12264t;
            if (view13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idleTopTv");
                view13 = null;
            }
            view13.setVisibility(8);
            View view14 = this.u;
            if (view14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idleMidTv");
                view14 = null;
            }
            view14.setVisibility(8);
            View view15 = this.v;
            if (view15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idleBtn");
                view15 = null;
            }
            view15.setVisibility(8);
            View view16 = this.w;
            if (view16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idleBottomTv");
                view16 = null;
            }
            view16.setVisibility(8);
            View view17 = this.x;
            if (view17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitActionPanel");
                view17 = null;
            }
            view17.setVisibility(0);
            View view18 = this.C;
            if (view18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarCreateTv");
                view18 = null;
            }
            view18.setVisibility(8);
            ImageView imageView2 = this.A;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarEmptyIcon");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
            FrameLayout frameLayout2 = this.y;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarContainer");
                frameLayout2 = null;
            }
            ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = (int) this.f12261J;
            }
            SmartImageView smartImageView4 = this.z;
            if (smartImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitAvatar");
                smartImageView4 = null;
            }
            ViewGroup.LayoutParams layoutParams5 = smartImageView4.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.height = (int) this.f12261J;
            }
            LinearLayout linearLayout2 = this.D;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitTextContainer");
                linearLayout2 = null;
            }
            ViewGroup.LayoutParams layoutParams6 = linearLayout2.getLayoutParams();
            if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                marginLayoutParams3.topMargin = this.M;
            }
            TextView textView3 = this.E;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitStatusTv");
                textView3 = null;
            }
            textView3.setText(requireActivity().getString(R.string.__res_0x7f1104ae));
            if (aiProfileModelResponse != null && (model = aiProfileModelResponse.getModel()) != null) {
                int waitingMinutesImpl = model.getWaitingMinutesImpl();
                TextView textView4 = this.G;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("portraitRemainingTimeTv");
                    textView4 = null;
                }
                textView4.setVisibility(0);
                TextView textView5 = this.G;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("portraitRemainingTimeTv");
                    textView5 = null;
                }
                textView5.setText(requireActivity().getString(R.string.__res_0x7f1104a9, Integer.valueOf(waitingMinutesImpl)));
            } else {
                LinearLayout linearLayout3 = this.D;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("portraitTextContainer");
                    linearLayout3 = null;
                }
                ViewGroup.LayoutParams layoutParams7 = linearLayout3.getLayoutParams();
                if ((layoutParams7 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
                    marginLayoutParams2.topMargin = this.L;
                }
                TextView textView6 = this.G;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("portraitRemainingTimeTv");
                    textView6 = null;
                }
                textView6.setVisibility(8);
            }
            View view19 = this.F;
            if (view19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitArrow");
                view19 = null;
            }
            view19.setVisibility(0);
            return;
        }
        View view20 = this.f12264t;
        if (view20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idleTopTv");
            view20 = null;
        }
        view20.setVisibility(8);
        View view21 = this.u;
        if (view21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idleMidTv");
            view21 = null;
        }
        view21.setVisibility(8);
        View view22 = this.v;
        if (view22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idleBtn");
            view22 = null;
        }
        view22.setVisibility(8);
        View view23 = this.w;
        if (view23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idleBottomTv");
            view23 = null;
        }
        view23.setVisibility(8);
        View view24 = this.x;
        if (view24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitActionPanel");
            view24 = null;
        }
        view24.setVisibility(0);
        View view25 = this.C;
        if (view25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarCreateTv");
            view25 = null;
        }
        view25.setVisibility(8);
        ImageView imageView3 = this.A;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarEmptyIcon");
            imageView3 = null;
        }
        imageView3.setVisibility(8);
        FrameLayout frameLayout3 = this.y;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatarContainer");
            frameLayout3 = null;
        }
        ViewGroup.LayoutParams layoutParams8 = frameLayout3.getLayoutParams();
        if (layoutParams8 != null) {
            layoutParams8.height = (int) this.f12261J;
        }
        SmartImageView smartImageView5 = this.z;
        if (smartImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitAvatar");
            smartImageView5 = null;
        }
        ViewGroup.LayoutParams layoutParams9 = smartImageView5.getLayoutParams();
        if (layoutParams9 != null) {
            layoutParams9.height = (int) this.f12261J;
        }
        LinearLayout linearLayout4 = this.D;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitTextContainer");
            linearLayout4 = null;
        }
        ViewGroup.LayoutParams layoutParams10 = linearLayout4.getLayoutParams();
        if ((layoutParams10 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams10) != null) {
            marginLayoutParams.topMargin = this.L;
        }
        TextView textView7 = this.E;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitStatusTv");
            textView7 = null;
        }
        textView7.setText(requireActivity().getString(R.string.__res_0x7f1104b2));
        TextView textView8 = this.G;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitRemainingTimeTv");
            textView8 = null;
        }
        textView8.setVisibility(8);
        View view26 = this.F;
        if (view26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitArrow");
            view26 = null;
        }
        view26.setVisibility(0);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d73, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0GWa] */
    public AIProfilePortraitHomepageScene(InspireRVFetcher fetcher, C0GWT repo, String creationId, InterfaceC420390GTq aiProfilePortraitInspireApi, InspireCategory category) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(aiProfilePortraitInspireApi, "aiProfilePortraitInspireApi");
        Intrinsics.checkNotNullParameter(category, "category");
        this.a = fetcher;
        this.b = repo;
        this.c = creationId;
        this.d = aiProfilePortraitInspireApi;
        this.e = category;
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.f = LifecycleKt.getCoroutineScope(lifecycle);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 187));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 177));
        this.i = new C1223780hqH();
        this.j = new ArrayList();
        this.k = new InterfaceC1223800hqJ() { // from class: X.0GWa
            @Override // X.InterfaceC1223800hqJ
            public final void LIZJ(int i, boolean z) {
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZIZ(int i) {
                ((ArrayList) this.LIZ.j).remove(Integer.valueOf(i));
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZ(int i, boolean z) {
                MaterialDetail materialDetailLLLLLZL;
                if (((ArrayList) this.LIZ.j).contains(Integer.valueOf(i)) || !z || (materialDetailLLLLLZL = this.LIZ.LLJJIJIIJIL().LLLLLZL(i)) == null) {
                    return;
                }
                this.LIZ.LLJJIJIIJIL().LLLLZLL(this.LIZ.e, i, materialDetailLLLLLZL);
                ((ArrayList) this.LIZ.j).add(Integer.valueOf(i));
            }
        };
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 178));
        this.f12261J = UIUtils.dip2Px(84.0f);
        this.K = (int) UIUtils.dip2Px(79.0f);
        this.L = (int) UIUtils.dip2Px(53.0f);
        this.M = (int) UIUtils.dip2Px(43.0f);
    }
}
