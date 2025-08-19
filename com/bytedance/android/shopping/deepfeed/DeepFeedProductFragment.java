package com.bytedance.android.shopping.deepfeed;

import X.AbstractC334300Cwr;
import X.C0BCR;
import X.C0DNT;
import X.C1108004Ex;
import X.C1364290lUu;
import X.C1364420lV7;
import X.C1364440lV9;
import X.C15W6;
import X.C15WB;
import X.C1783550wP8;
import X.C2028807qN;
import X.C20617015fB;
import X.C20617315fE;
import X.C20617415fF;
import X.C20618115fM;
import X.C20618315fO;
import X.C20623915gI;
import X.C333640Cvn;
import X.C337620D5h;
import X.C342290DNg;
import X.C344360DVf;
import X.C357840Dtj;
import X.C437740GzJ;
import X.C596280NKd;
import X.InterfaceC20615715ey;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS54S0200000_42;
import Y.AObjectS147S0100000_7;
import Y.ASListenerS30S0100000_42;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.deepfeed.action.DeepFeedProductActionHelper;
import com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam;
import com.bytedance.android.shopping.deepfeed.data.repo.DeepFeedProductRepository;
import com.bytedance.android.shopping.deepfeed.ui.DeepFeedProductBannerIndicatorAnimator;
import com.bytedance.android.shopping.deepfeed.ui.DeepFeedProductRecyclerview;
import com.bytedance.android.shopping.deepfeed.ui.vh.DeepFeedProductVH;
import com.bytedance.android.shopping.deepfeed.viewmodel.DeepFeedProductViewModel;
import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class DeepFeedProductFragment extends AbstractC334300Cwr {
    public final ASListenerS30S0100000_42 A;
    public final FpsMonitor d = FpsMonitorFactory.Companion.get(MonitorScenes.FPS_SCENE_MALL_DEEP_FEED);
    public final lifecycleAwareLazy e;
    public DeepFeedProductRecyclerview f;
    public final C344360DVf g;
    public C20618115fM h;
    public FrameLayout j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f7102m;
    public int n;
    public boolean o;
    public DeepFeedProductVH p;
    public DeepFeedProductVH q;
    public final Function1<DeepFeedProductVH, Unit> r;
    public final Function1<DeepFeedProductVH, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f7103t;
    public OrientationHelper u;
    public int v;
    public int w;
    public boolean x;
    public final C437740GzJ y;
    public final Function0<Unit> z;

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/deepfeed/DeepFeedProductFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DeepFeedProductFragment";
    }

    public final DeepFeedProductViewModel xV() {
        return (DeepFeedProductViewModel) this.e.getValue();
    }

    public final boolean wV() {
        View view;
        C20618115fM c20618115fM = this.h;
        if (c20618115fM != null) {
            int[] iArr = new int[2];
            C0BCR c0bcr = c20618115fM.q;
            if (c0bcr != null && (view = c0bcr.itemView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            }
            if (iArr.length == 2 && iArr[1] > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean zV() {
        Map<String, Object> abValues;
        DeepFeedQueryParam deepFeedQueryParam = xV().b;
        if (deepFeedQueryParam != null && (abValues = deepFeedQueryParam.getAbValues()) != null) {
            return Intrinsics.areEqual(abValues.get("style_optimize"), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        DeepFeedProductViewModel deepFeedProductViewModelXV = xV();
        deepFeedProductViewModelXV.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        deepFeedProductViewModelXV.i += jUptimeMillis - deepFeedProductViewModelXV.h;
        deepFeedProductViewModelXV.h = jUptimeMillis;
        DeepFeedProductVH deepFeedProductVH = this.p;
        if (deepFeedProductVH != null) {
            DeepFeedProductHeaderView headerView = deepFeedProductVH.b.getHeaderView();
            if (headerView.k >= headerView.getItemCount() - 1) {
                headerView.a.scrollToPosition(headerView.getItemCount() - 1);
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        String strDeepFeedFilters;
        String str;
        C20617415fF c20617415fF = xV().d;
        if (c20617415fF != null) {
            if (this.x) {
                str = "click";
            } else {
                str = "slide";
            }
            c20617415fF.doEventAction("close_inflow_page", TuplesKt.to("close_method", str));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Pair[] pairArr = new Pair[1];
        DeepFeedQueryParam deepFeedQueryParam = xV().b;
        if (deepFeedQueryParam != null) {
            strDeepFeedFilters = deepFeedQueryParam.deepFeedFilters();
        } else {
            strDeepFeedFilters = null;
        }
        pairArr[0] = TuplesKt.to("filters", strDeepFeedFilters);
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.event.deepFeedFilters", "ec_mall_deep_feed", MapsKt__MapsKt.mutableMapOf(pairArr), false, false));
        super.onDestroy();
        EventBusWrapper.unregister(this);
        ImmersionBar.with(this).destroy();
        this.y.LIZIZ();
        LruCache<String, Bitmap> lruCache = C1783550wP8.LIZ;
        C1783550wP8.LJ = false;
        C1783550wP8.LIZ.evictAll();
        C1783550wP8.LIZIZ.evictAll();
        C1108004Ex.LIZJ = null;
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        RecyclerView.LayoutManager layoutManager;
        View viewFindSnapView;
        DeepFeedProductVH deepFeedProductVH;
        C15WB c15wb;
        super.onPause();
        DeepFeedProductRecyclerview deepFeedProductRecyclerview = this.f;
        if (deepFeedProductRecyclerview != null && (layoutManager = deepFeedProductRecyclerview.getLayoutManager()) != null && (viewFindSnapView = findSnapView(layoutManager)) != null) {
            int position = layoutManager.getPosition(viewFindSnapView);
            DeepFeedProductRecyclerview deepFeedProductRecyclerview2 = this.f;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (deepFeedProductRecyclerview2 != null) {
                viewHolderFindViewHolderForAdapterPosition = deepFeedProductRecyclerview2.findViewHolderForAdapterPosition(position);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof DeepFeedProductVH) && (deepFeedProductVH = (DeepFeedProductVH) viewHolderFindViewHolderForAdapterPosition) != null) {
                if (deepFeedProductVH.b.getHeaderView().LIZIZ()) {
                    deepFeedProductVH.b.getHeaderView().LJI();
                }
                DeepFeedProductBannerIndicatorAnimator deepFeedProductBannerIndicatorAnimator = deepFeedProductVH.b.getHeaderView().e;
                deepFeedProductBannerIndicatorAnimator.LIZ().removeAllUpdateListeners();
                deepFeedProductBannerIndicatorAnimator.LIZ().removeAllListeners();
                deepFeedProductBannerIndicatorAnimator.LIZ().cancel();
                C15W6 bannerAdapter = deepFeedProductVH.b.getHeaderView().getBannerAdapter();
                if (bannerAdapter != null) {
                    RecyclerView.ViewHolder viewHolder = bannerAdapter.d;
                    if ((viewHolder instanceof C15WB) && (c15wb = (C15WB) viewHolder) != null) {
                        c15wb.h2();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    public final void vV() {
        RecyclerView.LayoutManager layoutManager;
        View viewFindSnapView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        DeepFeedProductVH deepFeedProductVH;
        DeepFeedProductVH deepFeedProductVHFindViewHolderForAdapterPosition;
        this.k = true;
        this.f7102m = this.n;
        DeepFeedProductRecyclerview deepFeedProductRecyclerview = this.f;
        if (deepFeedProductRecyclerview != null && (layoutManager = deepFeedProductRecyclerview.getLayoutManager()) != null && (viewFindSnapView = findSnapView(layoutManager)) != null) {
            int position = layoutManager.getPosition(viewFindSnapView);
            DeepFeedProductRecyclerview deepFeedProductRecyclerview2 = this.f;
            DeepFeedProductVH deepFeedProductVH2 = null;
            if (deepFeedProductRecyclerview2 != null) {
                viewHolderFindViewHolderForAdapterPosition = deepFeedProductRecyclerview2.findViewHolderForAdapterPosition(position);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof DeepFeedProductVH) {
                deepFeedProductVH = (DeepFeedProductVH) viewHolderFindViewHolderForAdapterPosition;
            } else {
                deepFeedProductVH = null;
            }
            this.p = deepFeedProductVH;
            DeepFeedProductRecyclerview deepFeedProductRecyclerview3 = this.f;
            if (deepFeedProductRecyclerview3 != null) {
                deepFeedProductVHFindViewHolderForAdapterPosition = deepFeedProductRecyclerview3.findViewHolderForAdapterPosition(position + 1);
            } else {
                deepFeedProductVHFindViewHolderForAdapterPosition = null;
            }
            if (deepFeedProductVHFindViewHolderForAdapterPosition instanceof DeepFeedProductVH) {
                deepFeedProductVH2 = deepFeedProductVHFindViewHolderForAdapterPosition;
            }
            this.q = deepFeedProductVH2;
            C20618115fM c20618115fM = this.h;
            if (c20618115fM != null) {
                c20618115fM.LLLLLLLLL(position, viewHolderFindViewHolderForAdapterPosition);
            }
            C20618115fM c20618115fM2 = this.h;
            if (c20618115fM2 != null) {
                c20618115fM2.LLLLLLLLLL(deepFeedProductVHFindViewHolderForAdapterPosition);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0DVf] */
    public DeepFeedProductFragment() {
        IHybridHostABService hostAB;
        Object value;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DeepFeedProductViewModel.class);
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(orCreateKotlinClass, 66);
        this.e = new lifecycleAwareLazy(this, aLambdaS873S0100000_42, new ALambdaS128S0400000_7(this, aLambdaS873S0100000_42, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(10), 9));
        this.g = new PagerSnapHelper() { // from class: X.0DVf
            @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
            public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                int[] iArr = new int[2];
                if (layoutManager.canScrollHorizontally()) {
                    OrientationHelper orientationHelperCreateHorizontalHelper = OrientationHelper.createHorizontalHelper(layoutManager);
                    Intrinsics.checkNotNullExpressionValue(orientationHelperCreateHorizontalHelper, "createHorizontalHelper(...)");
                    iArr[0] = orientationHelperCreateHorizontalHelper.getDecoratedStart(targetView) - orientationHelperCreateHorizontalHelper.getStartAfterPadding();
                } else {
                    iArr[0] = 0;
                }
                if (layoutManager.canScrollVertically()) {
                    OrientationHelper orientationHelperCreateVerticalHelper = OrientationHelper.createVerticalHelper(layoutManager);
                    Intrinsics.checkNotNullExpressionValue(orientationHelperCreateVerticalHelper, "createVerticalHelper(...)");
                    iArr[1] = orientationHelperCreateVerticalHelper.getDecoratedStart(targetView) - orientationHelperCreateVerticalHelper.getStartAfterPadding();
                    return iArr;
                }
                iArr[1] = 0;
                return iArr;
            }
        };
        this.k = true;
        this.o = this.l;
        this.r = new ALambdaS926S0100000_42(this, 85);
        this.s = new ALambdaS926S0100000_42(this, 84);
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_deep_feed_load_more_dismiss", num)) != 0) {
            num = value;
        }
        this.f7103t = num.intValue() == 1;
        this.y = new C437740GzJ(new ALambdaS926S0100000_42(this, 86));
        this.z = new ALambdaS873S0100000_42(this, 65);
        this.A = new ASListenerS30S0100000_42(this, 4);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        RecyclerView.LayoutManager layoutManager;
        View viewFindSnapView;
        DeepFeedProductVH deepFeedProductVH;
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        super.onResume();
        DeepFeedProductViewModel deepFeedProductViewModelXV = xV();
        deepFeedProductViewModelXV.getClass();
        deepFeedProductViewModelXV.h = SystemClock.uptimeMillis();
        DeepFeedProductRecyclerview deepFeedProductRecyclerview = this.f;
        if (deepFeedProductRecyclerview != null && (layoutManager = deepFeedProductRecyclerview.getLayoutManager()) != null && (viewFindSnapView = findSnapView(layoutManager)) != null) {
            int position = layoutManager.getPosition(viewFindSnapView);
            DeepFeedProductRecyclerview deepFeedProductRecyclerview2 = this.f;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (deepFeedProductRecyclerview2 != null) {
                viewHolderFindViewHolderForAdapterPosition = deepFeedProductRecyclerview2.findViewHolderForAdapterPosition(position);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof DeepFeedProductVH) && (deepFeedProductVH = (DeepFeedProductVH) viewHolderFindViewHolderForAdapterPosition) != null) {
                if (deepFeedProductVH.b.getHeaderView().LIZIZ()) {
                    deepFeedProductVH.b.getHeaderView().LIZLLL();
                }
                InFeedProductV2 inFeedProductV2 = deepFeedProductVH.g;
                if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && CollectionsKt___CollectionsKt.firstOrNull((List) products) != null && deepFeedProductVH.h) {
                    deepFeedProductVH.b.getHeaderView().LJFF();
                }
                deepFeedProductVH.b.getHeaderView().getOverScrollSnapHelper().LJ = false;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C1108004Ex c1108004Ex = C1108004Ex.LIZJ;
        if (c1108004Ex != null) {
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            Context context = c1108004Ex.LIZ;
            eCDensityUtil.getClass();
            c1108004Ex.LIZIZ = ECDensityUtil.LJFF(context);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void changeResetScroll(C2028807qN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        OrientationHelper orientationHelper = this.u;
        if (orientationHelper != null) {
            if (this.l) {
                if (uV(this.p, orientationHelper)) {
                    vV();
                }
            } else {
                if (!uV(this.q, orientationHelper)) {
                    return;
                }
                vV();
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Context context;
        DeepFeedQueryParam deepFeedQueryParam;
        DeepFeedQueryParam deepFeedQueryParam2;
        String ecomEntranceForm;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("deep_feed_query_params");
        }
        if ((serializable instanceof DeepFeedQueryParam) && (deepFeedQueryParam = (DeepFeedQueryParam) serializable) != null && (deepFeedQueryParam2 = C20617315fE.LIZ(deepFeedQueryParam).b) != null) {
            DeepFeedProductViewModel deepFeedProductViewModelXV = xV();
            DeepFeedProductActionHelper deepFeedProductActionHelper = new DeepFeedProductActionHelper(getContext(), this);
            deepFeedProductViewModelXV.getClass();
            deepFeedProductViewModelXV.b = deepFeedQueryParam2;
            deepFeedProductViewModelXV.c = deepFeedProductActionHelper;
            if (C337620D5h.LIZJ(deepFeedQueryParam2.getEcomEntranceForm())) {
                ecomEntranceForm = deepFeedQueryParam2.getEcomEntranceForm();
            } else {
                ecomEntranceForm = "guess_you_like";
            }
            C20617415fF c20617415fF = new C20617415fF();
            Map<String, ? extends Object> tracker = deepFeedQueryParam2.getTracker();
            if (tracker == null) {
                tracker = new LinkedHashMap<>();
            }
            c20617415fF.a.LJ(tracker);
            c20617415fF.initEventContext(TuplesKt.to("module_label", "guess_you_like_product"), TuplesKt.to("ecom_entrance_form", ecomEntranceForm), TuplesKt.to("previous_page", deepFeedQueryParam2.getEnterFrom()), TuplesKt.to("page_name", deepFeedQueryParam2.getPageName()), TuplesKt.to("outflow_order", deepFeedQueryParam2.getOutflowRank()), TuplesKt.to("outflow_ecom_type", "product"), TuplesKt.to("outer_reqid", deepFeedQueryParam2.getRequestID()));
            c20617415fF.doEventAction("page_view", TuplesKt.to("page_name", "deep_feed"));
            deepFeedProductViewModelXV.d = c20617415fF;
            DeepFeedProductRepository deepFeedProductRepositoryLIZ = C20617315fE.LIZ(deepFeedQueryParam2);
            deepFeedProductViewModelXV.e = deepFeedProductRepositoryLIZ;
            deepFeedProductRepositoryLIZ.j = deepFeedProductViewModelXV.k;
            if (deepFeedProductRepositoryLIZ.q && (!((ArrayList) deepFeedProductRepositoryLIZ.i).isEmpty())) {
                try {
                    Consumer<C20617015fB> consumer = deepFeedProductRepositoryLIZ.j;
                    if (consumer != null) {
                        consumer.accept(new C20617015fB(true, false, deepFeedProductRepositoryLIZ.i, Boolean.TRUE));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.dat.rep3.DeepFeedProductRepository", "watre", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    ECExceptionMonitor.ensureNotReachHere(message);
                }
            }
        }
        this.y.LIZ(getContext());
        if (zV() && (context = getContext()) != null) {
            C1108004Ex.LIZJ = new C1108004Ex(context);
            getLifecycle().addObserver(new C596280NKd());
        }
    }

    public final boolean uV(DeepFeedProductVH deepFeedProductVH, OrientationHelper orientationHelper) {
        View view;
        if (deepFeedProductVH != null && (view = deepFeedProductVH.itemView) != null) {
            if (orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding() >= 0) {
                if (deepFeedProductVH.getAdapterPosition() != 4 || orientationHelper.getEndAfterPadding() - orientationHelper.getDecoratedStart(view) >= 10) {
                    if (deepFeedProductVH.getAdapterPosition() != 4 && orientationHelper.getEndAfterPadding() - orientationHelper.getDecoratedStart(view) < this.v) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v59, types: [X.0lV9] */
    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1364440lV9 c1364440lV9;
        RecyclerView.LayoutManager layoutManager;
        DeepFeedProductRecyclerview deepFeedProductRecyclerview;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        this.v = ((int) (ScreenUtils.getScreenHeight(getContext()) * 0.11d)) - C20623915gI.LIZ(getContext());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0tq_res_0x7f0aae91);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.titleBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            immersionBarWith.init();
        }
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yg6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 871));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mo8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            DeepFeedProductViewModel deepFeedProductViewModelXV = xV();
            deepFeedProductViewModelXV.getClass();
            C20617415fF c20617415fF = deepFeedProductViewModelXV.d;
            if (c20617415fF != null) {
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("inflow_order", -1));
                C342290DNg.LIZ(view, "c958668.d226180", mapMutableMapOf);
                c20617415fF.LIZ("show_cart_entrance", mapMutableMapOf);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS54S0200000_42(this, view, 10));
            C0DNT.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        this.f = (DeepFeedProductRecyclerview) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r___res_0x7f0a78fb);
        if (zV()) {
            final C1364420lV7 c1364420lV7 = new C1364420lV7(this.f);
            c1364440lV9 = new InterfaceC20615715ey(c1364420lV7) { // from class: X.0lV9
                public static final /* synthetic */ int LIZIZ = 0;
                public final C1364420lV7 LIZ;

                {
                    this.LIZ = c1364420lV7;
                }

                @Override // X.InterfaceC20615715ey
                public final boolean onClick(int i) {
                    RecyclerView.LayoutManager layoutManager2;
                    int iFindFirstVisibleItemPosition;
                    RecyclerView.LayoutManager layoutManager3;
                    int childCount;
                    View childAt;
                    LinearLayoutManager linearLayoutManager;
                    RecyclerView recyclerView = this.LIZ.LIZ;
                    if (i <= 0) {
                        return false;
                    }
                    View view2 = null;
                    if (recyclerView != null) {
                        layoutManager2 = recyclerView.getLayoutManager();
                    } else {
                        layoutManager2 = null;
                    }
                    if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                        iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition < 0) {
                            return false;
                        }
                    } else {
                        iFindFirstVisibleItemPosition = 0;
                    }
                    if (iFindFirstVisibleItemPosition == i - 1 && recyclerView != null && (layoutManager3 = recyclerView.getLayoutManager()) != null && (childCount = layoutManager3.getChildCount()) >= 2) {
                        int i2 = 0;
                        do {
                            if (recyclerView != null) {
                                RecyclerView.LayoutManager layoutManager4 = recyclerView.getLayoutManager();
                                if (layoutManager4 != null && (childAt = layoutManager4.getChildAt(i2)) != null) {
                                    if (recyclerView.getChildAdapterPosition(childAt) == i && view2 != null) {
                                        int height = view2.getHeight();
                                        RecyclerView recyclerView2 = this.LIZ.LIZ;
                                        if (recyclerView2 != null) {
                                            recyclerView2.smoothScrollBy(0, height);
                                            return true;
                                        }
                                        return true;
                                    }
                                    view2 = childAt;
                                }
                            }
                            i2++;
                        } while (i2 < childCount);
                    }
                    return false;
                }
            };
        } else {
            c1364440lV9 = null;
        }
        C20618115fM c20618115fM = new C20618115fM(this, c1364440lV9);
        c20618115fM.setShowFooter(true);
        if (zV()) {
            c20618115fM.F = true;
        }
        Context context = getContext();
        if (context != null) {
            ECDuxLoadingAnimationView eCDuxLoadingAnimationView = new ECDuxLoadingAnimationView(context, null, 6);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDuxLoadingAnimationView, layoutParams);
            c20618115fM.p = eCDuxLoadingAnimationView;
            if (zV() && this.f7103t && (deepFeedProductRecyclerview = this.f) != null) {
                deepFeedProductRecyclerview.setItemAnimator(new C1364290lUu(eCDuxLoadingAnimationView, deepFeedProductRecyclerview));
            }
        }
        c20618115fM.LLLLLIL(0, 0);
        c20618115fM.g = C357840Dtj.LIZIZ(120);
        c20618115fM.c = C333640Cvn.LIZIZ(R.color.__res_0x7f06174f);
        c20618115fM.b = C333640Cvn.LIZIZ(R.color.__res_0x7f061958);
        c20618115fM.LLLLJI(C333640Cvn.LIZJ(R.string.__res_0x7f118344));
        c20618115fM.LLLLL();
        int iLIZIZ = C357840Dtj.LIZIZ(16);
        c20618115fM.l = Integer.valueOf(iLIZIZ);
        TextView textView = c20618115fM.e;
        if (textView != null) {
            textView.setPadding(0, iLIZIZ, 0, 0);
        }
        c20618115fM.resetLoadMoreState();
        c20618115fM.r = this.z;
        c20618115fM.D = this.r;
        c20618115fM.E = this.s;
        this.h = c20618115fM;
        DeepFeedProductRecyclerview deepFeedProductRecyclerview2 = this.f;
        if (deepFeedProductRecyclerview2 != null) {
            deepFeedProductRecyclerview2.setAdapter(c20618115fM);
            deepFeedProductRecyclerview2.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            deepFeedProductRecyclerview2.addOnScrollListener(this.A);
            try {
                attachToRecyclerView(deepFeedProductRecyclerview2);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.DeepFeedProductFragment", "inv", "java/lang/IllegalStateException", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                ECExceptionMonitor.ensureNotReachHere(message);
            }
            this.d.startRecyclerView(deepFeedProductRecyclerview2);
        }
        DeepFeedProductRecyclerview deepFeedProductRecyclerview3 = this.f;
        if (deepFeedProductRecyclerview3 != null && (layoutManager = deepFeedProductRecyclerview3.getLayoutManager()) != null) {
            this.u = OrientationHelper.createVerticalHelper(layoutManager);
        }
        xV().g.observe(getViewLifecycleOwner(), new AObjectS147S0100000_7(this, 95));
        xV().f.observe(getViewLifecycleOwner(), new AObjectS147S0100000_7(this, 96));
        xV().bl1(wV());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3418, viewGroup, false);
    }
}
