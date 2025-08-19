package com.bytedance.android.shopping.orderlist.list.widget.gul;

import X.C0E05;
import X.C0E0M;
import X.C0E1G;
import X.C0XNL;
import X.InterfaceC360590DyA;
import X.InterfaceC361450DzY;
import X.InterfaceC362140E1p;
import X.InterfaceC362150E1q;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.host.api.search.IECHostSearchService;
import com.bytedance.android.ec.host.api.search.MALLSCENE;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import defpackage.v2;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS16S0102000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS63S0001000_4;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderListGULView extends FrameLayout implements InterfaceC362140E1p, InterfaceC360590DyA {
    public final FrameLayout a;
    public OrderListGULComponent b;
    public OrderListFragment c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public InterfaceC361450DzY k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7208m;
    public boolean n;
    public LoadState o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Function0<Unit> f7209t;
    public final CopyOnWriteArrayList<Function0<Unit>> u;

    @Override // X.InterfaceC360590DyA
    public final void LJFF() {
        this.r = true;
    }

    @Override // X.InterfaceC362140E1p
    public View getView() {
        return this;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadState[] $VALUES;
        public static final LoadState LOADING;
        public static final LoadState NONE;
        public static final LoadState SUCCESS;

        public static EnumEntries<LoadState> getEntries() {
            return $ENTRIES;
        }

        public static LoadState[] values() {
            return (LoadState[]) $VALUES.clone();
        }

        static {
            LoadState loadState = new LoadState("NONE", 0);
            NONE = loadState;
            LoadState loadState2 = new LoadState("LOADING", 1);
            LOADING = loadState2;
            LoadState loadState3 = new LoadState("SUCCESS", 2);
            SUCCESS = loadState3;
            LoadState[] loadStateArr = {loadState, loadState2, loadState3};
            $VALUES = loadStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStateArr);
        }

        public static LoadState valueOf(String str) {
            return (LoadState) Enum.valueOf(LoadState.class, str);
        }

        public LoadState(String str, int i) {
        }
    }

    private final int getIgnoreHidGul() {
        return ((Number) this.j.getValue()).intValue();
    }

    private final boolean getMallFeedEnable() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    private final ECMallFeedLinkedScrollListener getMallFeedLinkedScrollListener() {
        return (ECMallFeedLinkedScrollListener) this.f7208m.getValue();
    }

    private final boolean getMallFeedPreloadEnable() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // X.InterfaceC362140E1p
    public final boolean LIZ() {
        if (this.o == LoadState.SUCCESS) {
            return true;
        }
        return false;
    }

    public final OrderCommonBusinessMonitor getBusinessMonitor() {
        C0E05 c0e05;
        OrderListFragment orderListFragment = this.c;
        if (orderListFragment != null && (c0e05 = orderListFragment.I) != null) {
            return c0e05.LIZJ;
        }
        return null;
    }

    public final int getChangeTabPrefetchGyl() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final long getChangeTabPrefetchGylExpired() {
        return ((Number) this.f.getValue()).longValue();
    }

    public final boolean getMallFeedApiCacheEnable() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final IECMallFeedComponent getMallFeedComponent() {
        return (IECMallFeedComponent) this.l.getValue();
    }

    public final int getMonitorOrderListRebuildGyl() {
        return ((Number) this.g.getValue()).intValue();
    }

    @Override // X.InterfaceC362140E1p
    public final boolean isLoading() {
        if (this.o == LoadState.LOADING) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC362140E1p
    public final void release() {
        OrderListGULComponent orderListGULComponent;
        if (!getMallFeedEnable() && (orderListGULComponent = this.b) != null) {
            orderListGULComponent.release();
        }
    }

    @Override // X.InterfaceC362140E1p
    public final void scrollToTop() {
        OrderCommonErrorMonitorKt.LJ(new ALambdaS838S0100000_7(this, 877));
    }

    @Override // X.InterfaceC362140E1p
    public final boolean LIZJ() {
        return ((Boolean) OrderCommonErrorMonitorKt.LIZLLL(Boolean.FALSE, new ALambdaS838S0100000_7(this, 872))).booleanValue();
    }

    @Override // X.InterfaceC362140E1p
    public final boolean LIZLLL() {
        return ((Boolean) OrderCommonErrorMonitorKt.LIZLLL(Boolean.TRUE, new ALambdaS838S0100000_7(this, 873))).booleanValue();
    }

    @Override // X.InterfaceC362140E1p
    public int getGULVerticalOffset() {
        return ((Number) OrderCommonErrorMonitorKt.LIZLLL(0, new ALambdaS838S0100000_7(this, 874))).intValue();
    }

    public final RecyclerView getRecyclerView() {
        if (getMallFeedEnable()) {
            IECMallFeedComponent mallFeedComponent = getMallFeedComponent();
            if (mallFeedComponent != null) {
                return mallFeedComponent.getFeedView();
            }
            return null;
        }
        return LJII(this.a);
    }

    @Override // X.InterfaceC362140E1p
    public final void show() {
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams != null && layoutParams.height == this.p) {
            return;
        }
        LJIIL(this.a, Integer.valueOf(this.p));
    }

    public final void LJIIIIZZ() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListGULView", AFLambdaS303S0000000_7.get$arr$(572));
        scrollToTop();
        this.o = LoadState.SUCCESS;
        Function0<Unit> function0 = this.f7209t;
        if (function0 != null) {
            function0.invoke();
        }
        this.f7209t = null;
        Iterator<Function0<Unit>> it = this.u.iterator();
        while (it.hasNext()) {
            Function0<Unit> next = it.next();
            if (next != null) {
                next.invoke();
            }
        }
        this.u.clear();
    }

    public final void LJIIJ() {
        OrderListGULComponent orderListGULComponent;
        IECLiveHybridComponent iECLiveHybridComponent;
        if (!getMallFeedEnable() && (orderListGULComponent = this.b) != null && (iECLiveHybridComponent = orderListGULComponent.LIZLLL) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", false);
            jSONObject.put("timestamp", System.currentTimeMillis());
            iECLiveHybridComponent.sendJsEvent("H5_visibilityChange", jSONObject);
        }
        LJIILIIL(false);
    }

    public final void LJIIJJI() {
        OrderListGULComponent orderListGULComponent;
        IECLiveHybridComponent iECLiveHybridComponent;
        if (!getMallFeedEnable() && (orderListGULComponent = this.b) != null && (iECLiveHybridComponent = orderListGULComponent.LIZLLL) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", true);
            jSONObject.put("timestamp", System.currentTimeMillis());
            iECLiveHybridComponent.sendJsEvent("H5_visibilityChange", jSONObject);
        }
        LJIILIIL(true);
    }

    @Override // X.InterfaceC362140E1p
    public void setGULHeight(int i) {
        this.p = i;
    }

    public final class ECMallFeedLinkedScrollListener implements InterfaceC362150E1q {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((OrderListGULView$ECMallFeedLinkedScrollListener$methodSetScrollState$2) new Function0<Method>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView$ECMallFeedLinkedScrollListener$methodSetScrollState$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() throws NoSuchMethodException {
                Object obj;
                try {
                    Method declaredMethod = RecyclerView.class.getDeclaredMethod("setScrollState", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    Result.m1866constructorimpl(declaredMethod);
                    obj = declaredMethod;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.lis.w.gul.OrderListGULView$ECMallFeedLinkedScrollListener$methodSetScrollState$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                if (Result.m1869exceptionOrNullimpl(obj) != null) {
                    EnsureManager.ensureNotReachHere("OrderListGULView, reflect setScrollState method failed");
                    if (ECAppInfoService.INSTANCE.isLocalTest()) {
                        throw new NoSuchMethodException("OrderListGULView, reflect setScrollState method failed");
                    }
                }
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj2 = obj;
                if (zM1872isFailureimpl) {
                    obj2 = null;
                }
                return (Method) obj2;
            }
        });

        @Override // X.InterfaceC362150E1q
        public final void LIZ() {
        }

        @Override // X.InterfaceC362150E1q
        public final void LIZIZ(float f) {
        }

        public ECMallFeedLinkedScrollListener() {
        }

        @Override // X.InterfaceC362150E1q
        public final void onScrollStateChanged(int i) throws Throwable {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListGULView", new ALambdaS63S0001000_4(i, 9));
            RecyclerView feedView = null;
            if (i != 0) {
                if (i != 2 && i != 3) {
                    return;
                }
                IECMallFeedComponent mallFeedComponent = OrderListGULView.this.getMallFeedComponent();
                if (mallFeedComponent != null) {
                    feedView = mallFeedComponent.getFeedView();
                }
                LIZLLL(feedView, 1);
                return;
            }
            IECMallFeedComponent mallFeedComponent2 = OrderListGULView.this.getMallFeedComponent();
            if (mallFeedComponent2 != null) {
                feedView = mallFeedComponent2.getFeedView();
            }
            LIZLLL(feedView, 0);
        }

        @Override // X.InterfaceC362150E1q
        public final void LIZJ(int i, C0E0M verticalOffsetInfo) {
            Intrinsics.checkNotNullParameter(verticalOffsetInfo, "verticalOffsetInfo");
        }

        public final void LIZLLL(RecyclerView recyclerView, int i) throws Throwable {
            Object objCreateFailure;
            if (recyclerView == null) {
                return;
            }
            try {
                Method method = (Method) this.LIZ.getValue();
                if (method != null) {
                    objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, recyclerView, new Object[]{Integer.valueOf(i)});
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.lis.w.gul.ord28", "sescr1sta1t", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere("OrderListGULView, reflect invoke setScrollState method failed");
                if (ECAppInfoService.INSTANCE.isLocalTest()) {
                    throw thM1869exceptionOrNullimpl;
                }
            }
        }
    }

    @Override // X.InterfaceC362140E1p
    public final void LIZIZ(Function0<Unit> disposableCallback) {
        Intrinsics.checkNotNullParameter(disposableCallback, "disposableCallback");
        if (this.o == LoadState.SUCCESS) {
            disposableCallback.invoke();
        } else {
            this.f7209t = disposableCallback;
        }
    }

    @Override // X.InterfaceC362140E1p
    public final void LJ(Function0<Unit> disposableCallback) {
        Intrinsics.checkNotNullParameter(disposableCallback, "disposableCallback");
        if (this.o == LoadState.SUCCESS) {
            disposableCallback.invoke();
        } else {
            this.u.add(disposableCallback);
        }
    }

    public static RecyclerView LJII(View view) {
        viewLJII = null;
        if ((view instanceof ViewGroup) && view != null) {
            for (View viewLJII : ViewKt.getChildren(view)) {
                if ((viewLJII instanceof RecyclerView) || (viewLJII = LJII(viewLJII)) != null) {
                    break;
                }
            }
        }
        return (RecyclerView) viewLJII;
    }

    public final void LJIILIIL(boolean z) {
        IECHostSearchService eCHostSearchService;
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        String sceneId = null;
        if (iECHostService != null && (eCHostSearchService = iECHostService.getECHostSearchService()) != null && eCHostSearchService.showWindWane(MALLSCENE.MALLSCENE_ORDER_LIST) && this.s) {
            IECMallFeedComponent mallFeedComponent = getMallFeedComponent();
            if (mallFeedComponent != null) {
                sceneId = mallFeedComponent.getSceneId();
            }
            eCHostSearchService.onUpdatePageState(z, sceneId, MALLSCENE.MALLSCENE_ORDER_LIST);
        }
    }

    @Override // X.InterfaceC362140E1p
    public final void hide(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if ((getIgnoreHidGul() != 1 || !StringsKt__StringsKt.contains$default((CharSequence) tag, (CharSequence) "doRefreshYataUI", false, 2, (Object) null)) && !StringsKt__StringsKt.contains$default((CharSequence) tag, (CharSequence) "doRefreshBeforeGulShow", false, 2, (Object) null)) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            if (layoutParams != null && layoutParams.height == 0) {
                return;
            }
            LJIIL(this.a, 0);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.lis.w.gul.OrderListGULView", "com_bytedance_android_shopping_orderlist_list_widget_gul_OrderListGULView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final class ECMallFeedConfigGenerator {
        public final HashMap<String, Object> LIZ;
        public final Lazy LIZIZ;
        public final boolean LIZJ;

        public ECMallFeedConfigGenerator(OrderListGULView orderListGULView) {
            Object shopSetting;
            Object value;
            Object value2;
            HashMap<String, Object> map = new HashMap<>();
            map.put("api_cache_valid_period", null);
            map.putAll(ECMallFeedService.LIZJ().optServiceForFirstScreen().defaultImagePreloadConfig());
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_order_list_gul_config", HashMap.class, map, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_order_list_gul_config", obj, map);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_order_list_gul_config", HashMap.class, map, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.lis.w.gul.ord19", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                shopSetting = map;
            }
            this.LIZ = (HashMap) shopSetting;
            this.LIZIZ = LazyKt__LazyJVMKt.lazy((OrderListGULView$ECMallFeedConfigGenerator$preloadThreshold$2) new Function0<Integer>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView$ECMallFeedConfigGenerator$preloadThreshold$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    Object value3;
                    Object value4;
                    Object hostSettings = 3;
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService == null || (value4 = iShoppingPerfOptService.getValue("ec_order_list_gul_preload_threshold", hostSettings, true)) == null) {
                            value4 = hostSettings;
                        }
                        hostSettings = OptSettingManager.getHostSettings("ec_order_list_gul_preload_threshold", value4, hostSettings);
                    } else {
                        IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService2 != null && (value3 = iShoppingPerfOptService2.getValue("ec_order_list_gul_preload_threshold", hostSettings, true)) != null) {
                            hostSettings = value3;
                        }
                    }
                    return (Integer) hostSettings;
                }
            });
            Object hostSettings = Boolean.FALSE;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                hostSettings = OptSettingManager.getHostSettings("ec_order_list_gul_image_prefetch_enable", (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_order_list_gul_image_prefetch_enable", hostSettings, true)) == null) ? hostSettings : value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_order_list_gul_image_prefetch_enable", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            this.LIZJ = ((Boolean) hostSettings).booleanValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListGULView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        this.d = LazyKt__LazyJVMKt.lazy((OrderListGULView$mallFeedEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView$mallFeedEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                Object hostSettings = Boolean.FALSE;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("order_list_gyl_saas", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("order_list_gyl_saas", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("order_list_gyl_saas", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Boolean) hostSettings;
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy((OrderListGULView$changeTabPrefetchGyl$2) new Function0<Integer>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView$changeTabPrefetchGyl$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object value;
                Object value2;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_order_list_early_send_mall_request", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("iesec_order_list_early_send_mall_request", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_order_list_early_send_mall_request", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Integer) hostSettings;
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy((OrderListGULView$changeTabPrefetchGylExpired$2) new Function0<Long>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView$changeTabPrefetchGylExpired$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                Object value;
                Object value2;
                Object hostSettings = 0L;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_order_list_cache_refresh_data_valid_time", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("iesec_order_list_cache_refresh_data_valid_time", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_order_list_cache_refresh_data_valid_time", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Long) hostSettings;
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy((OrderListGULView$monitorOrderListRebuildGyl$2) new Function0<Integer>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView$monitorOrderListRebuildGyl$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object value;
                Object value2;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("order_list_monitor_rebuild_gyl", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("order_list_monitor_rebuild_gyl", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("order_list_monitor_rebuild_gyl", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Integer) hostSettings;
            }
        });
        this.h = LazyKt__LazyJVMKt.lazy((OrderListGULView$mallFeedPreloadEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView$mallFeedPreloadEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                Object hostSettings = Boolean.FALSE;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_order_list_gul_preload_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_order_list_gul_preload_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_order_list_gul_preload_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Boolean) hostSettings;
            }
        });
        this.i = LazyKt__LazyJVMKt.lazy((OrderListGULView$mallFeedApiCacheEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView$mallFeedApiCacheEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                Object hostSettings = Boolean.FALSE;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_order_list_gul_api_cache_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_order_list_gul_api_cache_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_order_list_gul_api_cache_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Boolean) hostSettings;
            }
        });
        this.j = LazyKt__LazyJVMKt.lazy((OrderListGULView$ignoreHidGul$2) new Function0<Integer>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView$ignoreHidGul$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object value;
                Object value2;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_ignore_gul_hide", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_ignore_gul_hide", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_ignore_gul_hide", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Integer) hostSettings;
            }
        });
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(context, this, 171));
        this.f7208m = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 876));
        this.o = LoadState.NONE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        this.u = new CopyOnWriteArrayList<>();
    }

    @Override // android.view.View, X.InterfaceC362140E1p
    public final void scrollBy(int i, int i2) throws Exception {
        OrderCommonErrorMonitorKt.LJ(new ALambdaS16S0102000_7(this, i, i2, 5));
    }

    public final void LJIIL(View view, Integer num) {
        int iIntValue = 0;
        if (view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (num != null) {
                iIntValue = num.intValue();
            }
            layoutParams.height = iIntValue;
        } else {
            if (num != null) {
                iIntValue = num.intValue();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, iIntValue));
        }
        view.requestLayout();
        view.invalidate();
    }

    public final void LJIIIZ(OrderListFragment fragment, Integer num) {
        ViewGroup viewGroup;
        OrderListRefreshHelper orderListRefreshHelper;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListGULView", AFLambdaS303S0000000_7.get$arr$(573));
        this.c = fragment;
        if (!this.s && (orderListRefreshHelper = fragment.G) != null) {
            ((ArrayList) orderListRefreshHelper.LJI).add(new C0E1G() { // from class: X.0E0d
                @Override // X.C0E1G
                public final void LIZ(OrderListTracker.ChangeTabType type) {
                    IECMallFeedComponent mallFeedComponent;
                    Intrinsics.checkNotNullParameter(type, "type");
                    if (this.LIZ.getChangeTabPrefetchGyl() == 1) {
                        long changeTabPrefetchGylExpired = this.LIZ.getChangeTabPrefetchGylExpired();
                        IECMallFeedComponent mallFeedComponent2 = this.LIZ.getMallFeedComponent();
                        if (mallFeedComponent2 != null) {
                            mallFeedComponent2.LIZJ(Long.valueOf(changeTabPrefetchGylExpired));
                        }
                    }
                    if (this.LIZ.getMonitorOrderListRebuildGyl() == 1 && (mallFeedComponent = this.LIZ.getMallFeedComponent()) != null) {
                        mallFeedComponent.LIZLLL();
                    }
                }
            });
        }
        if (this.b == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.b = new OrderListGULComponent(context, fragment, this.a);
        }
        this.o = LoadState.LOADING;
        this.s = true;
        if (getMallFeedEnable()) {
            if (!this.q) {
                this.q = true;
                OrderListRefreshHelper orderListRefreshHelper2 = fragment.G;
                if (orderListRefreshHelper2 != null) {
                    ((ArrayList) orderListRefreshHelper2.LJII).add(this);
                }
            }
            IECMallFeedComponent mallFeedComponent = getMallFeedComponent();
            if (mallFeedComponent != null) {
                if (getMallFeedPreloadEnable() && !this.n) {
                    IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
                    if (iECMallFeedServiceLIZJ != null) {
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        iECMallFeedServiceLIZJ.preload(context2, "order_list_page");
                    }
                    this.n = true;
                }
                ViewParent parent = getParent();
                while (true) {
                    if (parent == null) {
                        break;
                    }
                    if (parent instanceof BaseLinkedScrollView) {
                        BaseLinkedScrollView baseLinkedScrollView = (BaseLinkedScrollView) parent;
                        if (baseLinkedScrollView != null) {
                            baseLinkedScrollView.LIZ("ECMallFeed", getMallFeedLinkedScrollListener());
                        }
                    } else {
                        parent = parent.getParent();
                    }
                }
                EnsureManager.ensureNotReachHere("OrderListGULView, can not found BaseLinkedScrollView");
                if (ECAppInfoService.INSTANCE.isLocalTest()) {
                    throw new IllegalStateException("OrderListGULView, can not found BaseLinkedScrollView");
                }
                View view = mallFeedComponent.getView();
                if (!Intrinsics.areEqual(view.getParent(), this.a)) {
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                    this.a.addView(view, new FrameLayout.LayoutParams(-1, -1));
                }
                mallFeedComponent.LIZIZ(num);
            } else {
                EnsureManager.ensureNotReachHere("OrderListGULView, ECMallFeedComponent is null");
                if (ECAppInfoService.INSTANCE.isLocalTest()) {
                    throw new IllegalStateException("OrderListGULView, ECMallFeedComponent is null");
                }
            }
        } else {
            OrderListGULComponent orderListGULComponent = this.b;
            if (orderListGULComponent != null) {
                orderListGULComponent.LIZ(new ALambdaS838S0100000_7(this, 875));
            }
        }
        LJIILIIL(true);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(final boolean z, final int i, final int i2, final int i3, final int i4) throws Exception {
        OrderCommonErrorMonitorKt.LJ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView.onLayout.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                OrderListGULView.super.onLayout(z, i, i2, i3, i4);
                return Unit.INSTANCE;
            }
        });
    }
}
