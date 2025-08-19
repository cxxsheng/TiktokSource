package com.bytedance.android.shopping.inflow.promo;

import X.AbstractC334300Cwr;
import X.C0DNT;
import X.C0DOI;
import X.C0DQ5;
import X.C0DQ6;
import X.C0DQ8;
import X.C0DQ9;
import X.C0DQF;
import X.C333640Cvn;
import X.C343040DQd;
import X.C343050DQe;
import X.C343090DQi;
import X.C343150DQo;
import X.C343950DTq;
import X.C357840Dtj;
import X.InterfaceC1217120hfX;
import Y.ACListenerS20S0200000_7;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS147S0100000_7;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardListStyleRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedListStyleCardViewModel;
import com.bytedance.android.shopping.inflow.promo.data.repo.PromoFeedActivityRepository;
import com.bytedance.android.shopping.inflow.promo.viewmodel.PromoCardViewModel;
import com.bytedance.android.shopping.inflow.promo.widget.NestedExpandLayout;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class PromoListStyleProductFeedFragment extends AbstractC334300Cwr {
    public final lifecycleAwareLazy d;
    public final lifecycleAwareLazy e;
    public final lifecycleAwareLazy f;
    public final FpsMonitor g;
    public final FeedCardProductGlobalRecycler h;
    public RecyclerView j;
    public ECDraweeView k;
    public SimpleDraweeView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f7147m;
    public FrameLayout n;
    public C343090DQi o;
    public TextView p;
    public C0DQ5 q;
    public final C343050DQe r;
    public final Function0<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final ASListenerS3S0100000_7 f7148t;

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/inflow/promo/PromoListStyleProductFeedFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PromoListStyleProductFeedFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ImmersionBar.with(this).destroy();
    }

    public final InFeedListStyleCardViewModel uV() {
        return (InFeedListStyleCardViewModel) this.f.getValue();
    }

    public final PromoCardViewModel vV() {
        return (PromoCardViewModel) this.e.getValue();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InFeedListStyleCardViewModel inFeedListStyleCardViewModelUV = uV();
        inFeedListStyleCardViewModelUV.getClass();
        SystemClock.uptimeMillis();
        inFeedListStyleCardViewModelUV.getClass();
        C0DOI.LJIIJ("mall_liststyle_promo_product_feed");
        C0DOI.LJIIIZ("mall_liststyle_promo_product_feed");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        InFeedListStyleCardViewModel inFeedListStyleCardViewModelUV = uV();
        inFeedListStyleCardViewModelUV.getClass();
        SystemClock.uptimeMillis();
        inFeedListStyleCardViewModelUV.getClass();
        C0DOI.LJIIL("mall_liststyle_promo_product_feed");
        C0DOI.LJIIJJI();
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0DQe] */
    public PromoListStyleProductFeedFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(InFeedCardViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 602);
        this.d = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(15), 14));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(PromoCardViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_72 = new ALambdaS838S0100000_7(orCreateKotlinClass2, 603);
        this.e = new lifecycleAwareLazy(this, aLambdaS838S0100000_72, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_72, orCreateKotlinClass2, AFLambdaS420S0000000_7.get$arr$(16), 15));
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(InFeedListStyleCardViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_73 = new ALambdaS838S0100000_7(orCreateKotlinClass3, 604);
        this.f = new lifecycleAwareLazy(this, aLambdaS838S0100000_73, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_73, orCreateKotlinClass3, AFLambdaS420S0000000_7.get$arr$(17), 16));
        this.g = FpsMonitorFactory.Companion.get(MonitorScenes.FPS_SCENE_MALL_PROMO_PRODUCT_FEED_LIST_STYLE);
        this.h = new FeedCardProductGlobalRecycler();
        this.r = new InterfaceC1217120hfX() { // from class: X.0DQe
            @Override // X.InterfaceC1217120hfX
            public final void LIZ() {
                Integer outerCardType;
                TextView textView = this.LIZ.p;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                InFeedParams inFeedParams = ((InFeedCardViewModel) this.LIZ.d.getValue()).b;
                if (inFeedParams != null && (outerCardType = inFeedParams.getOuterCardType()) != null && outerCardType.intValue() == 0) {
                    ImageView imageView = this.LIZ.f7147m;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SimpleDraweeView simpleDraweeView = this.LIZ.l;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(0);
                    }
                }
            }

            @Override // X.InterfaceC1217120hfX
            public final void LIZIZ() {
                Integer outerCardType;
                TextView textView = this.LIZ.p;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                InFeedParams inFeedParams = ((InFeedCardViewModel) this.LIZ.d.getValue()).b;
                if (inFeedParams != null && (outerCardType = inFeedParams.getOuterCardType()) != null && outerCardType.intValue() == 0) {
                    ImageView imageView = this.LIZ.f7147m;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    SimpleDraweeView simpleDraweeView = this.LIZ.l;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(8);
                    }
                }
            }
        };
        this.s = new ALambdaS838S0100000_7(this, 601);
        this.f7148t = new ASListenerS3S0100000_7(this, 28);
    }

    public final void wV() {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        InFeedCardListStyleRepository inFeedCardListStyleRepository;
        MutableLiveData mutableLiveData;
        List list;
        C0DQ9 c0dq9;
        RecyclerView recyclerView = this.j;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) > (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
            return;
        }
        while (true) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                Rect rect = new Rect();
                boolean globalVisibleRect = viewFindViewByPosition.getGlobalVisibleRect(rect);
                if ((viewFindViewByPosition instanceof C0DQ8) && globalVisibleRect && rect.bottom - rect.top >= viewFindViewByPosition.getHeight() && (inFeedCardListStyleRepository = uV().e) != null && (mutableLiveData = inFeedCardListStyleRepository.j) != null && (list = (List) mutableLiveData.getValue()) != null && (c0dq9 = (C0DQ9) CollectionsKt___CollectionsKt.getOrNull(list, iFindFirstVisibleItemPosition)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("c37381.d8748_i");
                    sb.append(iFindFirstVisibleItemPosition + 1);
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
                    btmItemBuilder.withView(viewFindViewByPosition);
                    C0DQ6 c0dq6 = uV().d;
                    if (c0dq6 != null) {
                        c0dq6.LIZ(c0dq9, iFindFirstVisibleItemPosition, btmItemBuilder);
                    }
                }
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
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
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C0DQF c0dqf = new C0DQF(fragmentActivityRequireActivity, this);
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            ((InFeedCardViewModel) this.d.getValue()).dl1(inFeedParams, new InFeedCardActionHelper(fragmentActivityRequireActivity2, this));
            PromoCardViewModel promoCardViewModelVV = vV();
            InFeedCardViewModel inFeedViewModel = (InFeedCardViewModel) this.d.getValue();
            promoCardViewModelVV.getClass();
            Intrinsics.checkNotNullParameter(inFeedViewModel, "inFeedViewModel");
            promoCardViewModelVV.c = inFeedViewModel;
            promoCardViewModelVV.b = C343040DQd.LIZIZ(inFeedParams);
            uV().al1(inFeedParams, c0dqf);
        }
        if (getContext() != null) {
            FeedCardProductGlobalRecycler feedCardProductGlobalRecycler = this.h;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C343950DTq.LIZ(feedCardProductGlobalRecycler, contextRequireContext);
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String activityBg;
        InFeedParams inFeedParamsBl1;
        Integer outerCardType;
        PromoFeedActivityRepository promoFeedActivityRepository;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        Integer outerCardType2;
        String activitySubtitle;
        String activitySubtitleColor;
        Integer outerCardType3;
        C343090DQi c343090DQi;
        View view2;
        String activityTitle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds__res_0x7f0a1cdb);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.titleBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        immersionBarWith.init();
        this.k = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gpj);
        this.l = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gpk);
        this.f7147m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ndw);
        NestedExpandLayout nestedExpandLayout = (NestedExpandLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r3b);
        if (nestedExpandLayout != null) {
            nestedExpandLayout.setInit(this.r);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v36);
        this.p = textView;
        String activityTitle2 = null;
        if (textView != null) {
            InFeedParams inFeedParams = uV().b;
            if (inFeedParams != null) {
                activityTitle = inFeedParams.getActivityTitle();
            } else {
                activityTitle = null;
            }
            textView.setText(activityTitle);
        }
        InFeedParams inFeedParamsBl12 = vV().bl1();
        if (inFeedParamsBl12 != null) {
            activityBg = inFeedParamsBl12.getActivityBg();
        } else {
            activityBg = null;
        }
        if (activityBg != null && activityBg.length() != 0) {
            ECFrescoHelper.bindImage(this.k, activityBg);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iz__res_0x7f0a3da0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 885));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mo8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            C0DNT.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS20S0200000_7(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 29));
        }
        C0DQ5 c0dq5 = new C0DQ5(this, this.h);
        c0dq5.setShowFooter(true);
        c0dq5.LLLLLIL(0, C357840Dtj.LIZIZ(16));
        c0dq5.g = C357840Dtj.LIZIZ(36);
        c0dq5.c = C333640Cvn.LIZIZ(R.color.TextReverse3);
        c0dq5.b = C333640Cvn.LIZIZ(R.color.__res_0x7f061932);
        c0dq5.LLLLJI(C333640Cvn.LIZJ(R.string.__res_0x7f118344));
        c0dq5.LLLLL();
        c0dq5.resetLoadMoreState();
        c0dq5.r = this.s;
        this.q = c0dq5;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wno);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.q);
            final Context contextRequireContext = requireContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(contextRequireContext) { // from class: com.bytedance.android.shopping.inflow.promo.PromoListStyleProductFeedFragment$initView$5$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return false;
                }
            });
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05T7
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.set(0, C357840Dtj.LIZIZ(12), 0, 0);
                }
            });
            this.g.startRecyclerView(recyclerView);
            recyclerView.addOnScrollListener(this.f7148t);
        } else {
            recyclerView = null;
        }
        this.j = recyclerView;
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gdb);
        int i = C343090DQi.h;
        JediView.DefaultImpls.getLifecycleOwner(this);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        C343090DQi c343090DQiLIZ = C343150DQo.LIZ(this, (ViewGroup) view);
        this.o = c343090DQiLIZ;
        View view3 = c343090DQiLIZ.b;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(0, 0, 0, C357840Dtj.LIZIZ(12));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
        }
        FrameLayout frameLayout = this.n;
        if (frameLayout != null) {
            C343090DQi c343090DQi2 = this.o;
            if (c343090DQi2 != null) {
                view2 = c343090DQi2.b;
            } else {
                view2 = null;
            }
            frameLayout.addView(view2);
        }
        InFeedParams inFeedParams2 = uV().b;
        if (inFeedParams2 != null && (outerCardType3 = inFeedParams2.getOuterCardType()) != null && outerCardType3.intValue() == 0 && (c343090DQi = this.o) != null) {
            new Object() { // from class: X.0DR4
            };
            c343090DQi.c.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(7)});
            c343090DQi.d.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(13)});
        }
        C343090DQi c343090DQi3 = this.o;
        if (c343090DQi3 != null) {
            if (inFeedParams2 != null) {
                activityTitle2 = inFeedParams2.getActivityTitle();
                activitySubtitle = inFeedParams2.getActivitySubtitle();
                activitySubtitleColor = inFeedParams2.getActivitySubtitleColor();
            } else {
                activitySubtitle = null;
                activitySubtitleColor = null;
            }
            c343090DQi3.i2(activityTitle2, activitySubtitle, activitySubtitleColor);
        }
        if (inFeedParams2 == null || (outerCardType2 = inFeedParams2.getOuterCardType()) == null || outerCardType2.intValue() != 0) {
            ImageView imageView = this.f7147m;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            SimpleDraweeView simpleDraweeView = this.l;
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(8);
            }
        }
        PromoFeedActivityRepository promoFeedActivityRepository2 = vV().b;
        if (promoFeedActivityRepository2 != null && (mutableLiveData5 = promoFeedActivityRepository2.e) != null) {
            mutableLiveData5.observe(this, new AObjectS147S0100000_7(this, 116));
        }
        PromoFeedActivityRepository promoFeedActivityRepository3 = vV().b;
        if (promoFeedActivityRepository3 != null && (mutableLiveData4 = promoFeedActivityRepository3.f) != null) {
            mutableLiveData4.observe(this, new AObjectS147S0100000_7(this, 117));
        }
        vV().d.observe(this, new AObjectS147S0100000_7(this, 118));
        InFeedCardListStyleRepository inFeedCardListStyleRepository = uV().e;
        if (inFeedCardListStyleRepository != null && (mutableLiveData3 = inFeedCardListStyleRepository.j) != null) {
            mutableLiveData3.observe(this, new AObjectS147S0100000_7(this, 119));
        }
        InFeedCardListStyleRepository inFeedCardListStyleRepository2 = uV().e;
        if (inFeedCardListStyleRepository2 != null && (mutableLiveData2 = inFeedCardListStyleRepository2.h) != null) {
            mutableLiveData2.observe(this, new AObjectS147S0100000_7(this, 120));
        }
        PromoCardViewModel promoCardViewModelVV = vV();
        if (promoCardViewModelVV != null && (inFeedParamsBl1 = promoCardViewModelVV.bl1()) != null && (outerCardType = inFeedParamsBl1.getOuterCardType()) != null && outerCardType.intValue() == 0) {
            PromoCardViewModel promoCardViewModelVV2 = vV();
            PromoFeedActivityRepository promoFeedActivityRepository4 = promoCardViewModelVV2.b;
            if ((promoFeedActivityRepository4 != null && (mutableLiveData = promoFeedActivityRepository4.e) != null && mutableLiveData.getValue() != 0) || (promoFeedActivityRepository = promoCardViewModelVV2.b) == null) {
                return;
            }
            promoFeedActivityRepository.LJJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3456, viewGroup, false);
    }
}
