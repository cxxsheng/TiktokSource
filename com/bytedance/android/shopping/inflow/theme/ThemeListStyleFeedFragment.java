package com.bytedance.android.shopping.inflow.theme;

import X.AbstractC334300Cwr;
import X.C0DOI;
import X.C0DQ5;
import X.C0DQ6;
import X.C0DQ8;
import X.C0DQ9;
import X.C0DQF;
import X.C333640Cvn;
import X.C343950DTq;
import X.C357840Dtj;
import Y.ACListenerS20S0200000_7;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS147S0100000_7;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardListStyleRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedListStyleCardViewModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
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
public final class ThemeListStyleFeedFragment extends AbstractC334300Cwr {
    public final lifecycleAwareLazy d;
    public final FpsMonitor e;
    public final FeedCardProductGlobalRecycler f;
    public RecyclerView g;
    public ECDraweeView h;
    public ImageView j;
    public TextView k;
    public C0DQ5 l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<Unit> f7152m;
    public final ASListenerS3S0100000_7 n;

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/inflow/theme/ThemeListStyleFeedFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ThemeListStyleFeedFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ImmersionBar.with(this).destroy();
    }

    public final InFeedListStyleCardViewModel uV() {
        return (InFeedListStyleCardViewModel) this.d.getValue();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InFeedListStyleCardViewModel inFeedListStyleCardViewModelUV = uV();
        inFeedListStyleCardViewModelUV.getClass();
        SystemClock.uptimeMillis();
        inFeedListStyleCardViewModelUV.getClass();
        C0DOI.LJIIJ("mall_liststyle_theme_product_feed");
        C0DOI.LJIIIZ("mall_liststyle_theme_product_feed");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        InFeedListStyleCardViewModel inFeedListStyleCardViewModelUV = uV();
        inFeedListStyleCardViewModelUV.getClass();
        SystemClock.uptimeMillis();
        inFeedListStyleCardViewModelUV.getClass();
        C0DOI.LJIIL("mall_liststyle_theme_product_feed");
        C0DOI.LJIIJJI();
    }

    public ThemeListStyleFeedFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(InFeedListStyleCardViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 611);
        this.d = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(21), 20));
        this.e = FpsMonitorFactory.Companion.get(MonitorScenes.FPS_SCENE_MALL_THEME_PRODUCT_FEED_LIST_STYLE);
        this.f = new FeedCardProductGlobalRecycler();
        this.f7152m = new ALambdaS838S0100000_7(this, 610);
        this.n = new ASListenerS3S0100000_7(this, 30);
    }

    public final void vV() {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        MutableLiveData mutableLiveData;
        List list;
        C0DQ9 c0dq9;
        C0DQ6 c0dq6;
        RecyclerView recyclerView = this.g;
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
                if ((viewFindViewByPosition instanceof C0DQ8) && globalVisibleRect && rect.bottom - rect.top >= viewFindViewByPosition.getHeight()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("c37381.d8748_i");
                    sb.append(iFindFirstVisibleItemPosition + 1);
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
                    btmItemBuilder.withView(viewFindViewByPosition);
                    InFeedListStyleCardViewModel inFeedListStyleCardViewModelUV = uV();
                    InFeedCardListStyleRepository inFeedCardListStyleRepository = inFeedListStyleCardViewModelUV.e;
                    if (inFeedCardListStyleRepository != null && (mutableLiveData = inFeedCardListStyleRepository.j) != null && (list = (List) mutableLiveData.getValue()) != null && (c0dq9 = (C0DQ9) CollectionsKt___CollectionsKt.getOrNull(list, iFindFirstVisibleItemPosition)) != null && (c0dq6 = inFeedListStyleCardViewModelUV.d) != null) {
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
            InFeedListStyleCardViewModel inFeedListStyleCardViewModelUV = uV();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            inFeedListStyleCardViewModelUV.al1(inFeedParams, new C0DQF(fragmentActivityRequireActivity, this));
        }
        if (getContext() != null) {
            FeedCardProductGlobalRecycler feedCardProductGlobalRecycler = this.f;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C343950DTq.LIZ(feedCardProductGlobalRecycler, contextRequireContext);
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String themeBg;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        String themeLabel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds__res_0x7f0a1cdb);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.titleBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        immersionBarWith.init();
        this.h = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gpp);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3gh_res_0x7f0abf5d);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqm);
        InFeedParams inFeedParams = uV().b;
        if (inFeedParams != null) {
            themeBg = inFeedParams.getThemeBg();
        } else {
            themeBg = null;
        }
        if (themeBg != null && themeBg.length() != 0) {
            ECFrescoHelper.bindImage(this.h, themeBg);
        }
        InFeedParams inFeedParams2 = uV().b;
        if (inFeedParams2 != null && (themeLabel = inFeedParams2.getThemeLabel()) != null && themeLabel.length() != 0) {
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.getVisibility();
            }
            TextView textView = this.k;
            if (textView != null) {
                textView.getVisibility();
            }
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setText(themeLabel);
            }
        } else {
            ImageView imageView2 = this.j;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            TextView textView3 = this.k;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 890));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mo8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS20S0200000_7(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 32));
        }
        C0DQ5 c0dq5 = new C0DQ5(this, this.f);
        c0dq5.setShowFooter(true);
        c0dq5.LLLLLIL(0, C357840Dtj.LIZIZ(16));
        c0dq5.g = C357840Dtj.LIZIZ(36);
        c0dq5.c = C333640Cvn.LIZIZ(R.color.TextReverse3);
        c0dq5.b = C333640Cvn.LIZIZ(R.color.__res_0x7f061932);
        c0dq5.LLLLJI(C333640Cvn.LIZJ(R.string.__res_0x7f118344));
        c0dq5.LLLLL();
        c0dq5.resetLoadMoreState();
        c0dq5.r = this.f7152m;
        this.l = c0dq5;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.l);
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05T9
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.set(0, C357840Dtj.LIZIZ(12), 0, 0);
                }
            });
            this.e.startRecyclerView(recyclerView);
            recyclerView.setOnScrollListener(this.n);
        } else {
            recyclerView = null;
        }
        this.g = recyclerView;
        InFeedCardListStyleRepository inFeedCardListStyleRepository = uV().e;
        if (inFeedCardListStyleRepository != null && (mutableLiveData2 = inFeedCardListStyleRepository.j) != null) {
            mutableLiveData2.observe(this, new AObjectS147S0100000_7(this, NitaOptAB.OPEN_ALL));
        }
        InFeedCardListStyleRepository inFeedCardListStyleRepository2 = uV().e;
        if (inFeedCardListStyleRepository2 != null && (mutableLiveData = inFeedCardListStyleRepository2.h) != null) {
            mutableLiveData.observe(this, new AObjectS147S0100000_7(this, 128));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d345a, viewGroup, false);
    }
}
