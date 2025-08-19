package com.bytedance.android.shopping.inflow.product;

import X.AbstractC334300Cwr;
import X.C0DN1;
import X.C0DNT;
import X.C0DOI;
import X.C0DQM;
import X.C333640Cvn;
import X.C342070DMk;
import X.C342200DMx;
import X.C343940DTp;
import X.C357840Dtj;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS44S0100000_7;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedState;
import com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class ProductFeedFragment extends AbstractC334300Cwr {
    public final lifecycleAwareLazy d;
    public RecyclerView e;
    public C0DN1 f;
    public final FpsMonitor g;
    public final PagerSnapHelper h;
    public final FeedCardProductGlobalRecycler j;
    public final Function0<Unit> k;
    public final ASListenerS3S0100000_7 l;

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/inflow/product/ProductFeedFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProductFeedFragment";
    }

    public final ProductFeedViewModel uV() {
        return (ProductFeedViewModel) this.d.getValue();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        ProductFeedViewModel productFeedViewModelUV = uV();
        productFeedViewModelUV.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        productFeedViewModelUV.e += jUptimeMillis - productFeedViewModelUV.d;
        productFeedViewModelUV.d = jUptimeMillis;
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ProductFeedViewModel productFeedViewModelUV = uV();
        productFeedViewModelUV.getClass();
        productFeedViewModelUV.d = SystemClock.uptimeMillis();
        C0DOI.LJIIJ("mall_mixInflow_feed");
        C0DOI.LJIIIZ("mall_mixInflow_feed");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ProductFeedViewModel productFeedViewModelUV = uV();
        productFeedViewModelUV.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        productFeedViewModelUV.e += jUptimeMillis - productFeedViewModelUV.d;
        productFeedViewModelUV.d = jUptimeMillis;
        C0DOI.LJIIL("mall_mixInflow_feed");
        C0DOI.LJIIJJI();
    }

    public ProductFeedFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ProductFeedViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 600);
        this.d = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(14), 13));
        this.g = FpsMonitorFactory.Companion.get(MonitorScenes.FPS_SCENE_MALL_INFLOW_PRODUCT_FEED);
        this.h = new PagerSnapHelper();
        this.j = new FeedCardProductGlobalRecycler();
        this.k = new ALambdaS838S0100000_7(this, 599);
        this.l = new ASListenerS3S0100000_7(this, 26);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getContext() != null) {
            FeedCardProductGlobalRecycler feedCardProductGlobalRecycler = this.j;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C343940DTp.LIZ(feedCardProductGlobalRecycler, contextRequireContext);
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        InFeedParams inFeedParams = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("inflow_feed_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof InFeedParams) {
            inFeedParams = (InFeedParams) serializable;
        }
        if (inFeedParams != null && getActivity() != null) {
            ProductFeedViewModel productFeedViewModelUV = uV();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
            C342070DMk c342070DMk = new C342070DMk(activity, this);
            productFeedViewModelUV.getClass();
            productFeedViewModelUV.a = inFeedParams;
            productFeedViewModelUV.b = c342070DMk;
            C342200DMx c342200DMx = new C342200DMx();
            c342200DMx.LIZJ(inFeedParams.getTracker());
            c342200DMx.initEventContext(TuplesKt.to("ecom_type", "product"), TuplesKt.to("module_label", "guess_you_like_product"), TuplesKt.to("ecom_entrance_form", "guess_you_like"));
            productFeedViewModelUV.c = c342200DMx;
            InFeedCardRepository inFeedCardRepositoryLIZLLL = C0DQM.LIZLLL(inFeedParams);
            productFeedViewModelUV.f = inFeedCardRepositoryLIZLLL;
            inFeedCardRepositoryLIZLLL.LJJII(productFeedViewModelUV.g);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 884));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mo8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS44S0100000_7(this, 38));
            C0DNT.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        C0DN1 c0dn1 = new C0DN1(this, uV(), this.j);
        c0dn1.setShowFooter(true);
        c0dn1.LLLLLIL(C357840Dtj.LIZIZ(20), C357840Dtj.LIZIZ(16));
        c0dn1.c = C333640Cvn.LIZIZ(R.color.TextReverse3);
        c0dn1.b = C333640Cvn.LIZIZ(R.color.__res_0x7f061958);
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        c0dn1.LLLLJI(companion.getString(contextRequireContext, R.string.__res_0x7f1182f6, new Object[0]));
        c0dn1.resetLoadMoreState();
        c0dn1.r = this.k;
        this.f = c0dn1;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.f);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLz
                public final int a;
                public final int b;
                public final int c;

                {
                    ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                    this.a = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), 12.0f);
                    this.b = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), 12.0f);
                    this.c = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), 12.0f);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.set(this.b, 0, this.c, this.a);
                }
            });
            recyclerView.addOnScrollListener(this.l);
            this.g.startRecyclerView(recyclerView);
            this.e = recyclerView;
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            this.h.attachToRecyclerView(recyclerView2);
            RecyclerView recyclerView3 = this.e;
            if (recyclerView3 != null) {
                recyclerView3.addOnScrollListener(new ASListenerS3S0100000_7(this, 27));
            }
        }
        C342200DMx c342200DMx2 = uV().c;
        if (c342200DMx2 != null) {
            c342200DMx2.LJIIJJI(new BtmItemBuilder("c9107.d72361", Boolean.FALSE));
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, uV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.inflow.product.ProductFeedFragment.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProductFeedState) obj).getLoadingMore());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.inflow.product.ProductFeedFragment.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProductFeedState) obj).getHasMore());
            }
        }, null, new ALambdaS995S0100000_7(this, 14), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, uV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.inflow.product.ProductFeedFragment.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProductFeedState) obj).getInflowList();
            }
        }, null, new ALambdaS944S0100000_7(this, 108), 2, null);
        uV().bl1();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3455, viewGroup, false);
    }
}
