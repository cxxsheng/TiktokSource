package com.bytedance.android.shopping.infeed;

import X.AbstractC334300Cwr;
import X.C0BCR;
import X.C0DNT;
import X.C2028807qN;
import X.C20617115fC;
import X.C20617215fD;
import X.C20617715fI;
import X.C20618315fO;
import X.C20623915gI;
import X.C333640Cvn;
import X.C337620D5h;
import X.C342290DNg;
import X.C344350DVe;
import X.C357840Dtj;
import Y.ACListenerS54S0200000_42;
import Y.ACListenerS79S0100000_42;
import Y.AConsumerS129S0100000_42;
import Y.AObjectS147S0100000_7;
import Y.AObjectS179S0100000_42;
import Y.ASListenerS30S0100000_42;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.android.shopping.infeed.action.InFeedProductActionHelperV2;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.repo.InFeedProductRepository;
import com.bytedance.android.shopping.infeed.ui.InFeedProductAdapter;
import com.bytedance.android.shopping.infeed.ui.InFeedProductBannerIndicatorAnimator;
import com.bytedance.android.shopping.infeed.ui.InFeedProductRecyclerview;
import com.bytedance.android.shopping.infeed.ui.vh.InFeedProductVH;
import com.bytedance.android.shopping.infeed.viewmodel.InFeedProductViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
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
public final class InFeedProductFragment extends AbstractC334300Cwr {
    public final Function0<Unit> A;
    public final ASListenerS30S0100000_42 B;
    public final FpsMonitor d = FpsMonitorFactory.Companion.get(MonitorScenes.FPS_SCENE_MALL_IMMERSION_PRODUCT_FEED);
    public InFeedQueryParam e;
    public final lifecycleAwareLazy f;
    public ImageView g;
    public TextView h;
    public InFeedProductRecyclerview j;
    public final C344350DVe k;
    public InFeedProductAdapter l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f7132m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public boolean r;
    public InFeedProductVH s;

    /* renamed from: t, reason: collision with root package name */
    public InFeedProductVH f7133t;
    public final Function1<InFeedProductVH, Unit> u;
    public final Function1<InFeedProductVH, Unit> v;
    public OrientationHelper w;
    public int x;
    public int y;
    public final Lazy z;

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/infeed/InFeedProductFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InFeedProductFragment";
    }

    public final InFeedProductViewModel xV() {
        return (InFeedProductViewModel) this.f.getValue();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (((Boolean) this.z.getValue()).booleanValue()) {
            EventBusWrapper.unregister(this);
        } else {
            EventBusWrapper.register(this);
        }
        ImmersionBar.with(this).destroy();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        InFeedProductViewModel inFeedProductViewModelXV = xV();
        inFeedProductViewModelXV.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        inFeedProductViewModelXV.j += jUptimeMillis - inFeedProductViewModelXV.i;
        inFeedProductViewModelXV.i = jUptimeMillis;
    }

    public final boolean wV() {
        View view;
        InFeedProductAdapter inFeedProductAdapter = this.l;
        if (inFeedProductAdapter != null) {
            int[] iArr = new int[2];
            C0BCR c0bcr = inFeedProductAdapter.q;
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

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0DVe] */
    public InFeedProductFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(InFeedProductViewModel.class);
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(orCreateKotlinClass, 69);
        this.f = new lifecycleAwareLazy(this, aLambdaS873S0100000_42, new ALambdaS128S0400000_7(this, aLambdaS873S0100000_42, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(12), 11));
        this.k = new PagerSnapHelper() { // from class: X.0DVe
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
        this.n = true;
        this.r = this.o;
        this.u = new ALambdaS926S0100000_42(this, 96);
        this.v = new ALambdaS926S0100000_42(this, 95);
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(209));
        this.A = new ALambdaS873S0100000_42(this, 68);
        this.B = new ASListenerS30S0100000_42(this, 6);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        RecyclerView.LayoutManager layoutManager;
        View viewFindSnapView;
        InFeedProductVH inFeedProductVH;
        super.onPause();
        InFeedProductRecyclerview inFeedProductRecyclerview = this.j;
        if (inFeedProductRecyclerview != null && (layoutManager = inFeedProductRecyclerview.getLayoutManager()) != null && (viewFindSnapView = findSnapView(layoutManager)) != null) {
            int position = layoutManager.getPosition(viewFindSnapView);
            InFeedProductRecyclerview inFeedProductRecyclerview2 = this.j;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (inFeedProductRecyclerview2 != null) {
                viewHolderFindViewHolderForAdapterPosition = inFeedProductRecyclerview2.findViewHolderForAdapterPosition(position);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof InFeedProductVH) && (inFeedProductVH = (InFeedProductVH) viewHolderFindViewHolderForAdapterPosition) != null) {
                if (inFeedProductVH.b.getHeaderView().LIZIZ()) {
                    inFeedProductVH.b.getHeaderView().LJFF();
                }
                InFeedProductBannerIndicatorAnimator inFeedProductBannerIndicatorAnimator = inFeedProductVH.b.getHeaderView().f;
                inFeedProductBannerIndicatorAnimator.LIZ().removeAllUpdateListeners();
                inFeedProductBannerIndicatorAnimator.LIZ().removeAllListeners();
                inFeedProductBannerIndicatorAnimator.LIZ().cancel();
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        RecyclerView.LayoutManager layoutManager;
        View viewFindSnapView;
        InFeedProductVH inFeedProductVH;
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        super.onResume();
        InFeedProductViewModel inFeedProductViewModelXV = xV();
        inFeedProductViewModelXV.getClass();
        inFeedProductViewModelXV.i = SystemClock.uptimeMillis();
        InFeedProductRecyclerview inFeedProductRecyclerview = this.j;
        if (inFeedProductRecyclerview != null && (layoutManager = inFeedProductRecyclerview.getLayoutManager()) != null && (viewFindSnapView = findSnapView(layoutManager)) != null) {
            int position = layoutManager.getPosition(viewFindSnapView);
            InFeedProductRecyclerview inFeedProductRecyclerview2 = this.j;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (inFeedProductRecyclerview2 != null) {
                viewHolderFindViewHolderForAdapterPosition = inFeedProductRecyclerview2.findViewHolderForAdapterPosition(position);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof InFeedProductVH) && (inFeedProductVH = (InFeedProductVH) viewHolderFindViewHolderForAdapterPosition) != null) {
                if (inFeedProductVH.b.getHeaderView().LIZIZ()) {
                    inFeedProductVH.b.getHeaderView().LIZLLL();
                }
                InFeedProductV2 inFeedProductV2 = inFeedProductVH.g;
                if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && CollectionsKt___CollectionsKt.firstOrNull((List) products) != null && inFeedProductVH.h) {
                    inFeedProductVH.b.getHeaderView().LJ();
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
        InFeedProductVH inFeedProductVH;
        InFeedProductVH inFeedProductVHFindViewHolderForAdapterPosition;
        this.n = true;
        this.p = this.q;
        InFeedProductRecyclerview inFeedProductRecyclerview = this.j;
        if (inFeedProductRecyclerview != null && (layoutManager = inFeedProductRecyclerview.getLayoutManager()) != null && (viewFindSnapView = findSnapView(layoutManager)) != null) {
            int position = layoutManager.getPosition(viewFindSnapView);
            InFeedProductRecyclerview inFeedProductRecyclerview2 = this.j;
            InFeedProductVH inFeedProductVH2 = null;
            if (inFeedProductRecyclerview2 != null) {
                viewHolderFindViewHolderForAdapterPosition = inFeedProductRecyclerview2.findViewHolderForAdapterPosition(position);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof InFeedProductVH) {
                inFeedProductVH = (InFeedProductVH) viewHolderFindViewHolderForAdapterPosition;
            } else {
                inFeedProductVH = null;
            }
            this.s = inFeedProductVH;
            InFeedProductRecyclerview inFeedProductRecyclerview3 = this.j;
            if (inFeedProductRecyclerview3 != null) {
                inFeedProductVHFindViewHolderForAdapterPosition = inFeedProductRecyclerview3.findViewHolderForAdapterPosition(position + 1);
            } else {
                inFeedProductVHFindViewHolderForAdapterPosition = null;
            }
            if (inFeedProductVHFindViewHolderForAdapterPosition instanceof InFeedProductVH) {
                inFeedProductVH2 = inFeedProductVHFindViewHolderForAdapterPosition;
            }
            this.f7133t = inFeedProductVH2;
            InFeedProductAdapter inFeedProductAdapter = this.l;
            if (inFeedProductAdapter != null) {
                inFeedProductAdapter.LLLLLLL(position, viewHolderFindViewHolderForAdapterPosition);
            }
            InFeedProductAdapter inFeedProductAdapter2 = this.l;
            if (inFeedProductAdapter2 != null) {
                inFeedProductAdapter2.LLLLLLLLL(inFeedProductVHFindViewHolderForAdapterPosition);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void changeResetScroll(C2028807qN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        OrientationHelper orientationHelper = this.w;
        if (orientationHelper != null) {
            if (this.o) {
                if (uV(this.s, orientationHelper)) {
                    vV();
                }
            } else {
                if (!uV(this.f7133t, orientationHelper)) {
                    return;
                }
                vV();
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        String ecomEntranceForm;
        HashMap map;
        InFeedQueryParam inFeedQueryParam;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        InFeedQueryParam inFeedQueryParam2 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("inflow_feed_query_params");
        } else {
            serializable = null;
        }
        if ((serializable instanceof InFeedQueryParam) && (inFeedQueryParam = (InFeedQueryParam) serializable) != null) {
            inFeedQueryParam2 = C20617215fD.LIZ(inFeedQueryParam).b;
        }
        this.e = inFeedQueryParam2;
        if (inFeedQueryParam2 != null) {
            InFeedProductViewModel inFeedProductViewModelXV = xV();
            InFeedProductActionHelperV2 inFeedProductActionHelperV2 = new InFeedProductActionHelperV2(getContext(), this);
            inFeedProductViewModelXV.getClass();
            inFeedProductViewModelXV.b = inFeedQueryParam2;
            inFeedProductViewModelXV.c = inFeedProductActionHelperV2;
            if (C337620D5h.LIZJ(inFeedQueryParam2.getEcomEntranceForm())) {
                ecomEntranceForm = inFeedQueryParam2.getEcomEntranceForm();
            } else {
                ecomEntranceForm = "guess_you_like";
            }
            if (C337620D5h.LIZJ(inFeedQueryParam2.getInnerTitle())) {
                Map<String, Object> tracker = inFeedQueryParam2.getTracker();
                if ((tracker instanceof HashMap) && (map = (HashMap) tracker) != null) {
                    map.remove("label_info");
                }
            }
            C20617715fI c20617715fI = new C20617715fI();
            Map<String, ? extends Object> paramsMap = inFeedQueryParam2.getTracker();
            Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
            c20617715fI.a.LJ(paramsMap);
            c20617715fI.initEventContext(TuplesKt.to("module_label", "guess_you_like_product"), TuplesKt.to("ecom_entrance_form", ecomEntranceForm), TuplesKt.to("previous_page", inFeedQueryParam2.getEnterFrom()), TuplesKt.to("page_name", inFeedQueryParam2.getPageName()), TuplesKt.to("outflow_order", inFeedQueryParam2.getOutflowRank()), TuplesKt.to("outflow_ecom_type", "product"), TuplesKt.to("outer_reqid", inFeedQueryParam2.getRequestID()));
            c20617715fI.doEventAction("page_view", TuplesKt.to("page_name", "topic_activity_inflow"));
            inFeedProductViewModelXV.d = c20617715fI;
            InFeedProductRepository inFeedProductRepositoryLIZ = C20617215fD.LIZ(inFeedQueryParam2);
            inFeedProductViewModelXV.e = inFeedProductRepositoryLIZ;
            AConsumerS129S0100000_42 aConsumerS129S0100000_42 = inFeedProductViewModelXV.l;
            AConsumerS129S0100000_42 topTitleConsumer = inFeedProductViewModelXV.f7138m;
            Intrinsics.checkNotNullParameter(topTitleConsumer, "topTitleConsumer");
            inFeedProductRepositoryLIZ.l = aConsumerS129S0100000_42;
            inFeedProductRepositoryLIZ.f7134m = topTitleConsumer;
            String str = "";
            if (inFeedProductRepositoryLIZ.z && (!((ArrayList) inFeedProductRepositoryLIZ.j).isEmpty())) {
                try {
                    Consumer<C20617115fC> consumer = inFeedProductRepositoryLIZ.l;
                    if (consumer != null) {
                        consumer.accept(new C20617115fC(true, false, inFeedProductRepositoryLIZ.j, Boolean.TRUE));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.dat.rep3.inf18", "watre", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    ECExceptionMonitor.ensureNotReachHere(message);
                }
            }
            if (inFeedProductRepositoryLIZ.z && inFeedProductRepositoryLIZ.k.length() > 0) {
                try {
                    Consumer<String> consumer2 = inFeedProductRepositoryLIZ.f7134m;
                    if (consumer2 != null) {
                        consumer2.accept(inFeedProductRepositoryLIZ.k);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.sh.inf8.dat.rep3.inf18", "watre", "java/lang/Exception", ProfileManager.VERSION);
                    String message2 = e2.getMessage();
                    if (message2 != null) {
                        str = message2;
                    }
                    ECExceptionMonitor.ensureNotReachHere(str);
                }
            }
        }
    }

    public final boolean uV(InFeedProductVH inFeedProductVH, OrientationHelper orientationHelper) {
        View view;
        if (inFeedProductVH != null && (view = inFeedProductVH.itemView) != null) {
            if (orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding() >= 0) {
                if (inFeedProductVH.getAdapterPosition() != 4 || orientationHelper.getEndAfterPadding() - orientationHelper.getDecoratedStart(view) >= 10) {
                    if (inFeedProductVH.getAdapterPosition() != 4 && orientationHelper.getEndAfterPadding() - orientationHelper.getDecoratedStart(view) < this.x) {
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

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String productActivityType;
        String innerTitle;
        RecyclerView.LayoutManager layoutManager;
        String currentSecUserId;
        String outflowEcomType;
        IHybridHostUserService iHybridHostUserService;
        String outflowEcomType2;
        TextView textView;
        String innerTitle2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.x = ((int) (ScreenUtils.getScreenHeight(getContext()) * 0.11d)) - C20623915gI.LIZ(getContext());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0tq_res_0x7f0aae91);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.titleBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            immersionBarWith.init();
        }
        this.f7132m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yg6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS79S0100000_42(this, 17));
        }
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.np3);
        InFeedQueryParam inFeedQueryParam = this.e;
        InFeedProductRecyclerview inFeedProductRecyclerview = null;
        if (inFeedQueryParam != null) {
            productActivityType = inFeedQueryParam.getProductActivityType();
        } else {
            productActivityType = null;
        }
        if (Intrinsics.areEqual(productActivityType, "2")) {
            ImageView imageView = this.g;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f085b0f);
            }
        } else {
            ImageView imageView2 = this.g;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f085b13);
            }
        }
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        InFeedQueryParam inFeedQueryParam2 = this.e;
        if (inFeedQueryParam2 != null) {
            innerTitle = inFeedQueryParam2.getInnerTitle();
        } else {
            innerTitle = null;
        }
        if (C337620D5h.LIZJ(innerTitle) && (textView = this.h) != null) {
            InFeedQueryParam inFeedQueryParam3 = this.e;
            if (inFeedQueryParam3 != null) {
                innerTitle2 = inFeedQueryParam3.getInnerTitle();
            } else {
                innerTitle2 = null;
            }
            textView.setText(innerTitle2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mo8);
        String str = "";
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            InFeedProductViewModel inFeedProductViewModelXV = xV();
            inFeedProductViewModelXV.getClass();
            C20617715fI c20617715fI = inFeedProductViewModelXV.d;
            if (c20617715fI != null) {
                InFeedQueryParam inFeedQueryParam4 = inFeedProductViewModelXV.b;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("inflow_order", -1);
                if (inFeedQueryParam4 == null || (outflowEcomType2 = inFeedQueryParam4.getOutflowEcomType()) == null) {
                    outflowEcomType2 = "";
                }
                pairArr[1] = TuplesKt.to("outflow_ecom_type", outflowEcomType2);
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                C342290DNg.LIZ(view, "c9107.d72361", mapMutableMapOf);
                c20617715fI.LIZ("show_cart_entrance", mapMutableMapOf);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS54S0200000_42(this, view, 11));
            C0DNT.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kcj);
        if (imageView3 != null) {
            InFeedProductViewModel inFeedProductViewModelXV2 = xV();
            inFeedProductViewModelXV2.getClass();
            C20617715fI c20617715fI2 = inFeedProductViewModelXV2.d;
            if (c20617715fI2 != null) {
                InFeedQueryParam inFeedQueryParam5 = inFeedProductViewModelXV2.b;
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService == null || (iHybridHostUserService = iHybridHostServiceObtainECHostService.getIHybridHostUserService()) == null || (currentSecUserId = iHybridHostUserService.getCurrentSecUserId()) == null) {
                    currentSecUserId = "";
                }
                Pair[] pairArr2 = new Pair[4];
                pairArr2[0] = TuplesKt.to("inflow_order", -1);
                if (inFeedQueryParam5 == null || (outflowEcomType = inFeedQueryParam5.getOutflowEcomType()) == null) {
                    outflowEcomType = "";
                }
                pairArr2[1] = TuplesKt.to("outflow_ecom_type", outflowEcomType);
                pairArr2[2] = TuplesKt.to("share_content", "product_detail");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(currentSecUserId);
                sb.append("_request_page_1004");
                pairArr2[3] = TuplesKt.to("share_id", StringBuilderCache.release(sb));
                Map<String, ? extends Object> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                C342290DNg.LIZ(view, "c9107.d837166", mapMutableMapOf2);
                c20617715fI2.LIZ("ecom_share_button_show", mapMutableMapOf2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS54S0200000_42(this, imageView3, 12));
        }
        InFeedProductAdapter inFeedProductAdapter = new InFeedProductAdapter(this);
        inFeedProductAdapter.setShowFooter(true);
        inFeedProductAdapter.LLLLLIL(0, 0);
        inFeedProductAdapter.g = C357840Dtj.LIZIZ(100);
        inFeedProductAdapter.c = C333640Cvn.LIZIZ(R.color.TextReverse3);
        inFeedProductAdapter.b = C333640Cvn.LIZIZ(R.color.__res_0x7f061958);
        inFeedProductAdapter.LLLLJI(C333640Cvn.LIZJ(R.string.__res_0x7f118344));
        inFeedProductAdapter.LLLLL();
        int iLIZIZ = C357840Dtj.LIZIZ(16);
        inFeedProductAdapter.l = Integer.valueOf(iLIZIZ);
        TextView textView2 = inFeedProductAdapter.e;
        if (textView2 != null) {
            textView2.setPadding(0, iLIZIZ, 0, 0);
        }
        inFeedProductAdapter.resetLoadMoreState();
        inFeedProductAdapter.r = this.A;
        inFeedProductAdapter.C = this.u;
        inFeedProductAdapter.D = this.v;
        this.l = inFeedProductAdapter;
        InFeedProductRecyclerview inFeedProductRecyclerview2 = (InFeedProductRecyclerview) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r___res_0x7f0a78fb);
        if (inFeedProductRecyclerview2 != null) {
            inFeedProductRecyclerview2.setAdapter(this.l);
            inFeedProductRecyclerview2.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            inFeedProductRecyclerview2.addOnScrollListener(this.B);
            try {
                attachToRecyclerView(inFeedProductRecyclerview2);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.inf99", "inv", "java/lang/IllegalStateException", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null) {
                    str = message;
                }
                ECExceptionMonitor.ensureNotReachHere(str);
            }
            this.d.startRecyclerView(inFeedProductRecyclerview2);
            inFeedProductRecyclerview = inFeedProductRecyclerview2;
        }
        this.j = inFeedProductRecyclerview;
        if (inFeedProductRecyclerview != null && (layoutManager = inFeedProductRecyclerview.getLayoutManager()) != null) {
            this.w = OrientationHelper.createVerticalHelper(layoutManager);
        }
        xV().g.observe(this, new AObjectS179S0100000_42(this, 55));
        xV().f.observe(this, new AObjectS147S0100000_7(this, 112));
        xV().h.observe(this, new AObjectS179S0100000_42(this, 56));
        xV().bl1(wV());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3449, viewGroup, false);
    }
}
