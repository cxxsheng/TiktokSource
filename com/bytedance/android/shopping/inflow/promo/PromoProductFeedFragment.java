package com.bytedance.android.shopping.inflow.promo;

import X.AbstractC334300Cwr;
import X.C0DNT;
import X.C0DOI;
import X.C1054003xX;
import X.C333640Cvn;
import X.C343040DQd;
import X.C343090DQi;
import X.C343150DQo;
import X.C343940DTp;
import X.C344310DVa;
import X.C357840Dtj;
import Y.ACListenerS20S0200000_7;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS147S0100000_7;
import Y.ASListenerS0S0101000_7;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.common.ui.InFeedCardAdapter;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel;
import com.bytedance.android.shopping.inflow.promo.data.repo.PromoFeedActivityRepository;
import com.bytedance.android.shopping.inflow.promo.viewmodel.PromoCardViewModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class PromoProductFeedFragment extends AbstractC334300Cwr {
    public final lifecycleAwareLazy d;
    public final lifecycleAwareLazy e;
    public final FpsMonitor f;
    public final FeedCardProductGlobalRecycler g;
    public RecyclerView h;
    public ECDraweeView j;
    public ECDraweeView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public SimpleDraweeView f7149m;
    public FrameLayout n;
    public C1054003xX o;
    public C343090DQi p;
    public TextView q;
    public boolean r;
    public InFeedCardAdapter s;

    /* renamed from: t, reason: collision with root package name */
    public final C344310DVa f7150t;
    public final Function0<Unit> u;
    public final ASListenerS0S0101000_7 v;

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/inflow/promo/PromoProductFeedFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PromoProductFeedFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ImmersionBar.with(this).destroy();
    }

    public final InFeedCardViewModel uV() {
        return (InFeedCardViewModel) this.d.getValue();
    }

    public final PromoCardViewModel vV() {
        return (PromoCardViewModel) this.e.getValue();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InFeedCardViewModel inFeedCardViewModelUV = uV();
        inFeedCardViewModelUV.getClass();
        inFeedCardViewModelUV.i = SystemClock.uptimeMillis();
        C0DOI.LJIIJ("mall_mixInflow_feed");
        C0DOI.LJIIIZ("mall_mixInflow_feed");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        InFeedCardViewModel inFeedCardViewModelUV = uV();
        inFeedCardViewModelUV.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        inFeedCardViewModelUV.j += jUptimeMillis - inFeedCardViewModelUV.i;
        inFeedCardViewModelUV.i = jUptimeMillis;
        C0DOI.LJIIL("mall_mixInflow_feed");
        C0DOI.LJIIJJI();
    }

    public PromoProductFeedFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(InFeedCardViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 606);
        this.d = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(18), 17));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(PromoCardViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_72 = new ALambdaS838S0100000_7(orCreateKotlinClass2, 607);
        this.e = new lifecycleAwareLazy(this, aLambdaS838S0100000_72, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_72, orCreateKotlinClass2, AFLambdaS420S0000000_7.get$arr$(19), 18));
        this.f = FpsMonitorFactory.Companion.get(MonitorScenes.FPS_SCENE_MALL_PROMO_PRODUCT_FEED);
        this.g = new FeedCardProductGlobalRecycler();
        this.f7150t = new C344310DVa();
        this.u = new ALambdaS838S0100000_7(this, 605);
        this.v = new ASListenerS0S0101000_7(this, 1);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        TextView textView = this.q;
        boolean z = false;
        if (textView != null && CJPayKotlinExtensionsKt.isVisible(textView)) {
            z = true;
        }
        outState.putBoolean("tool_bar_title_visible", z);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InFeedParams inFeedParams;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("inflow_feed_params");
        }
        if ((serializable instanceof InFeedParams) && (inFeedParams = (InFeedParams) serializable) != null && getActivity() != null) {
            InFeedCardViewModel inFeedCardViewModelUV = uV();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            inFeedCardViewModelUV.dl1(inFeedParams, new InFeedCardActionHelper(fragmentActivityRequireActivity, this));
            PromoCardViewModel promoCardViewModelVV = vV();
            InFeedCardViewModel inFeedViewModel = uV();
            promoCardViewModelVV.getClass();
            Intrinsics.checkNotNullParameter(inFeedViewModel, "inFeedViewModel");
            promoCardViewModelVV.c = inFeedViewModel;
            promoCardViewModelVV.b = C343040DQd.LIZIZ(inFeedParams);
        }
        if (getContext() != null) {
            FeedCardProductGlobalRecycler feedCardProductGlobalRecycler = this.g;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C343940DTp.LIZ(feedCardProductGlobalRecycler, contextRequireContext);
        }
        if (bundle != null) {
            this.r = bundle.getBoolean("tool_bar_title_visible");
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [X.03xX, android.view.View] */
    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String activityBg;
        PromoFeedActivityRepository promoFeedActivityRepository;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        String activitySubtitle;
        String activitySubtitleColor;
        View view2;
        C1054003xX c1054003xX;
        TextView textView;
        String activityTitle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds__res_0x7f0a1cdb);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.titleBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        immersionBarWith.init();
        this.j = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gpj);
        ECDraweeView eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gpq);
        this.k = eCDraweeView;
        if (eCDraweeView != null) {
            eCDraweeView.setAlpha(0.0f);
        }
        this.f7149m = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gpk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iz__res_0x7f0a3da0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v36);
        this.q = textView2;
        String activityTitle2 = null;
        if (textView2 != null) {
            InFeedParams inFeedParams = uV().b;
            if (inFeedParams != null) {
                activityTitle = inFeedParams.getActivityTitle();
            } else {
                activityTitle = null;
            }
            textView2.setText(activityTitle);
        }
        if (this.r && (textView = this.q) != null) {
            textView.setVisibility(0);
        }
        InFeedParams inFeedParamsBl1 = vV().bl1();
        if (inFeedParamsBl1 != null) {
            activityBg = inFeedParamsBl1.getActivityBg();
        } else {
            activityBg = null;
        }
        if (activityBg != null && activityBg.length() != 0) {
            ECFrescoHelper.bindImage(this.j, activityBg);
            ECFrescoHelper.bindImage(this.k, activityBg);
        }
        ECDraweeView eCDraweeView2 = this.k;
        if (eCDraweeView2 != null) {
            eCDraweeView2.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 886));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mo8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            C0DNT.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS20S0200000_7(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 30));
        }
        InFeedCardAdapter inFeedCardAdapter = new InFeedCardAdapter(this, this.g);
        inFeedCardAdapter.setShowFooter(true);
        inFeedCardAdapter.LLLLLIL(0, C357840Dtj.LIZIZ(16));
        inFeedCardAdapter.g = C357840Dtj.LIZIZ(186);
        inFeedCardAdapter.c = C333640Cvn.LIZIZ(R.color.TextReverse3);
        inFeedCardAdapter.b = C333640Cvn.LIZIZ(R.color.__res_0x7f061958);
        inFeedCardAdapter.LLLLJI(C333640Cvn.LIZJ(R.string.__res_0x7f118344));
        inFeedCardAdapter.LLLLL();
        inFeedCardAdapter.resetLoadMoreState();
        inFeedCardAdapter.r = this.u;
        this.s = inFeedCardAdapter;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wno);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.s);
            final Context contextRequireContext = requireContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(contextRequireContext) { // from class: com.bytedance.android.shopping.inflow.promo.PromoProductFeedFragment$initView$5$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return false;
                }
            });
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05SZ
                public final int a = C357840Dtj.LIZIZ(12);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view3) > 0) {
                        int i = this.a;
                        outRect.set(i, i, i, 0);
                    }
                }
            });
            this.f.startRecyclerView(recyclerView);
            this.f7150t.attachToRecyclerView(recyclerView);
            recyclerView.addOnScrollListener(this.v);
        } else {
            recyclerView = null;
        }
        this.h = recyclerView;
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gdb);
        final Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? r6 = new FrameLayout(context) { // from class: X.03xX
            public int a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro131.w.MaxHeightFrameLayout", "com_bytedance_android_shopping_inflow_promo_widget_MaxHeightFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                super.onMeasure(i, i2);
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(getMeasuredHeight(), this.a);
                this.a = iCoerceAtLeast;
                setMeasuredDimension(getMeasuredWidth(), iCoerceAtLeast);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, new ViewGroup.LayoutParams(-1, -2));
        this.o = r6;
        int i = C343090DQi.h;
        JediView.DefaultImpls.getLifecycleOwner(this);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        this.p = C343150DQo.LIZ(this, (ViewGroup) view);
        InFeedCardAdapter inFeedCardAdapter2 = this.s;
        if (inFeedCardAdapter2 != null && (c1054003xX = this.o) != null) {
            inFeedCardAdapter2.f1519t = c1054003xX;
            inFeedCardAdapter2.notifyItemInserted(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._47q_res_0x7f0ac9fd);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setAlpha(0.0f);
        }
        C1054003xX c1054003xX2 = this.o;
        if (c1054003xX2 != null) {
            C343090DQi c343090DQi = this.p;
            if (c343090DQi != null) {
                view2 = c343090DQi.b;
            } else {
                view2 = null;
            }
            c1054003xX2.addView(view2);
        }
        InFeedParams inFeedParams2 = uV().b;
        C343090DQi c343090DQi2 = this.p;
        if (c343090DQi2 != null) {
            if (inFeedParams2 != null) {
                activityTitle2 = inFeedParams2.getActivityTitle();
                activitySubtitle = inFeedParams2.getActivitySubtitle();
                activitySubtitleColor = inFeedParams2.getActivitySubtitleColor();
            } else {
                activitySubtitle = null;
                activitySubtitleColor = null;
            }
            c343090DQi2.i2(activityTitle2, activitySubtitle, activitySubtitleColor);
        }
        PromoFeedActivityRepository promoFeedActivityRepository2 = vV().b;
        if (promoFeedActivityRepository2 != null && (mutableLiveData3 = promoFeedActivityRepository2.e) != null) {
            mutableLiveData3.observe(this, new AObjectS147S0100000_7(this, BuildConfig.VERSION_CODE));
        }
        PromoFeedActivityRepository promoFeedActivityRepository3 = vV().b;
        if (promoFeedActivityRepository3 != null && (mutableLiveData2 = promoFeedActivityRepository3.f) != null) {
            mutableLiveData2.observe(this, new AObjectS147S0100000_7(this, 122));
        }
        vV().d.observe(this, new AObjectS147S0100000_7(this, 123));
        uV().g.observe(this, new AObjectS147S0100000_7(this, 124));
        uV().e.observe(this, new AObjectS147S0100000_7(this, 125));
        uV().h.observe(this, new AObjectS147S0100000_7(this, 126));
        uV().cl1();
        PromoCardViewModel promoCardViewModelVV = vV();
        PromoFeedActivityRepository promoFeedActivityRepository4 = promoCardViewModelVV.b;
        if ((promoFeedActivityRepository4 != null && (mutableLiveData = promoFeedActivityRepository4.e) != null && mutableLiveData.getValue() != 0) || (promoFeedActivityRepository = promoCardViewModelVV.b) == null) {
            return;
        }
        promoFeedActivityRepository.LJJ();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3457, viewGroup, false);
    }
}
