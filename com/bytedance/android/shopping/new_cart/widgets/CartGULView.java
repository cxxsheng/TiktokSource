package com.bytedance.android.shopping.new_cart.widgets;

import X.C0XNL;
import X.C357840Dtj;
import X.C358900DvR;
import X.C360400Dxr;
import X.C360620DyD;
import X.C360930Dyi;
import X.InterfaceC360640DyF;
import X.RunnableC360500Dy1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.android.shopping.new_cart.widgets.CartGULView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CartGULView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public boolean e;
    public C360930Dyi f;
    public final Lazy g;
    public IECLiveHybridComponent h;
    public Function1<? super RecyclerView, Unit> i;
    public boolean j;
    public InterfaceC360640DyF k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f7200m;

    public final IECLiveHybridComponent getLiveComponent() {
        return this.h;
    }

    public final C360930Dyi getObjectContainer() {
        return this.f;
    }

    public final int getOuterHeight() {
        return this.f7200m;
    }

    public final InterfaceC360640DyF getOuterScrollView() {
        return this.k;
    }

    public final Function1<RecyclerView, Unit> getSetUpCallBack() {
        return this.i;
    }

    public final boolean getUseListV2Feat() {
        return this.j;
    }

    public final void LIZLLL() {
        setShow(false);
        setSafeHeight(0);
    }

    public final RecyclerView getGULRecyclerView() {
        return C358900DvR.LIZIZ(this);
    }

    private final CartSliceCustomWidgetAdapterComponent getSliceCustomWidgetAdapterComponent() {
        return (CartSliceCustomWidgetAdapterComponent) this.g.getValue();
    }

    public final boolean getMallFeedApiCacheEnable() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final IECMallFeedComponent getMallFeedComponent() {
        return (IECMallFeedComponent) this.d.getValue();
    }

    public final boolean getMallFeedEnable() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final boolean getMallFeedPreloadEnable() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final void LIZJ() {
        setSafeHeight(C357840Dtj.LIZIZ(12));
        setShow(false);
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LJ(5L, new Runnable() { // from class: X.0DyB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ViewGroup viewGroup;
                Lifecycle lifecycle;
                ComponentActivity componentActivity;
                IECLiveHybridComponent iECLiveHybridComponent = null;
                if (!this.a.getMallFeedEnable()) {
                    if (this.a.getLiveComponent() == null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
                        CartGULView cartGULView = this.a;
                        Context context = cartGULView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        String strLIZ = this.a.LIZ();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("module_param", new JSONObject());
                        jSONObject.put("mob_data", new JSONObject());
                        Map<String, Object> mapLIZIZ = C396401Zf.LIZIZ(jSONObject);
                        CartGULView cartGULView2 = this.a;
                        ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
                        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                            lifecycle = componentActivity.getLifecycle();
                        } else {
                            lifecycle = null;
                        }
                        IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, strLIZ, mapLIZIZ, cartGULView2, null, hybridType, lifecycle, true, false, null, null);
                        if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
                            final CartGULView cartGULView3 = this.a;
                            iECLiveHybridComponentCreateLiveHybridComponent.registerMethod("x.publishEvent", new BaseStatefulMethod.Provider() { // from class: X.0DyE
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                public final BaseStatefulMethod provideMethod() {
                                    return cartGULView3.getMethod();
                                }
                            });
                            iECLiveHybridComponent = iECLiveHybridComponentCreateLiveHybridComponent;
                        }
                        cartGULView.setLiveComponent(iECLiveHybridComponent);
                        this.a.LIZIZ(true);
                        return;
                    }
                    IECLiveHybridComponent liveComponent = this.a.getLiveComponent();
                    if (liveComponent != null) {
                        liveComponent.loadUrl(this.a.LIZ());
                    }
                    this.a.LIZIZ(true);
                    return;
                }
                IECMallFeedComponent mallFeedComponent = this.a.getMallFeedComponent();
                if (mallFeedComponent != null) {
                    CartGULView cartGULView4 = this.a;
                    if (cartGULView4.getMallFeedPreloadEnable() && !cartGULView4.e) {
                        IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
                        if (iECMallFeedServiceLIZJ != null) {
                            Context context2 = cartGULView4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            iECMallFeedServiceLIZJ.preload(context2, "product_cart_page");
                        }
                        cartGULView4.e = true;
                    }
                    View view = mallFeedComponent.getView();
                    if (!Intrinsics.areEqual(view.getParent(), cartGULView4)) {
                        ViewParent parent = view.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                        }
                        cartGULView4.addView(view, new FrameLayout.LayoutParams(-1, -1));
                    }
                    mallFeedComponent.initOrRefresh();
                    return;
                }
                EnsureManager.ensureNotReachHere("YATACartGULView, ECMallFeedComponent is null");
                if (!ECAppInfoService.INSTANCE.isLocalTest()) {
                } else {
                    throw new IllegalStateException("YATACartGULView, ECMallFeedComponent is null");
                }
            }
        });
    }

    public final C360620DyD getStickyConfig() {
        return new C360620DyD(new ALambdaS838S0100000_7(this, 736), new ALambdaS838S0100000_7(this, 737));
    }

    public final void LJ() {
        setShow(true);
        if (this.j) {
            setSafeHeight(this.f7200m);
        } else {
            setSafeHeight(-1);
        }
        RecyclerView gULRecyclerView = getGULRecyclerView();
        if (gULRecyclerView != null) {
            C360400Dxr.LIZ.LIZLLL(new RunnableC360500Dy1(gULRecyclerView), "scrollToTop");
        }
    }

    public final BaseStatefulMethod<JSONObject, Object> getMethod() {
        IExternalJsBridgeMethodInjectorAdapter externalJsBridgeMethodInjectorAdapter;
        IExternalHybridServiceAdapter iExternaHybridService = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getIExternaHybridService();
        if (iExternaHybridService != null && (externalJsBridgeMethodInjectorAdapter = iExternaHybridService.getExternalJsBridgeMethodInjectorAdapter()) != null) {
            return externalJsBridgeMethodInjectorAdapter.liveBridgeMethodAdapter(new ECBaseBridgeMethod() { // from class: X.0DyC
                public final String a = "x.publishEvent";

                @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
                public final String getName() {
                    return this.a;
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
                public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                    YaTaInstance yaTaInstanceInvoke;
                    C359780Dwr c359780Dwr;
                    Function0<YaTaInstance> function0;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    if (Intrinsics.areEqual(params.optString("eventName"), "cart_gul_show")) {
                        C360930Dyi objectContainer = this.b.getObjectContainer();
                        if (objectContainer != null && (c359780Dwr = objectContainer.LIZIZ) != null && (function0 = c359780Dwr.LIZ) != null) {
                            yaTaInstanceInvoke = function0.invoke();
                        } else {
                            yaTaInstanceInvoke = null;
                        }
                        if (!Intrinsics.areEqual(C359900Dx3.LIZ(yaTaInstanceInvoke, null), Boolean.TRUE)) {
                            this.b.LJ();
                        }
                    }
                }
            });
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r5 = this;
            java.lang.String r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_CART_GUL_URL()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r4 = r0.buildUpon()
            X.0Dyi r0 = r5.f
            if (r0 == 0) goto L42
            X.0Dwr r0 = r0.LIZIZ
            if (r0 == 0) goto L42
            com.bytedance.android.shopping.new_cart.params.CartParams r0 = r0.LJIIL
            if (r0 == 0) goto L42
            java.util.HashMap r0 = r0.getSchemaParams()
            if (r0 == 0) goto L42
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L26:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r4.appendQueryParameter(r1, r0)
            goto L26
        L42:
            X.0Dyi r0 = r5.f
            if (r0 == 0) goto L59
            X.0Dwr r0 = r0.LIZIZ
            if (r0 == 0) goto L59
            com.bytedance.android.shopping.new_cart.params.CartParams r0 = r0.LJIIL
            if (r0 == 0) goto L59
            java.lang.String r1 = r0.getHistoryPath()
            if (r1 == 0) goto L59
            java.lang.String r0 = "enter_from"
            r4.appendQueryParameter(r0, r1)
        L59:
            com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent r0 = r5.getSliceCustomWidgetAdapterComponent()
            if (r0 == 0) goto L63
            java.lang.String r1 = r0.LIZLLL
            if (r1 != 0) goto L65
        L63:
            java.lang.String r1 = ""
        L65:
            java.lang.String r0 = "current_tab"
            r4.appendQueryParameter(r0, r1)
            boolean r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_CART_GUL_BOTTOM_EXPLORE()
            if (r0 == 0) goto L95
            X.0DyF r0 = r5.k
            if (r0 == 0) goto L95
            int r0 = r0.getOffsetToBottomScreen()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = X.C357840Dtj.LIZLLL(r0)
            if (r0 == 0) goto L95
            java.lang.Integer r0 = X.C358900DvR.LIZ(r0)
            if (r0 == 0) goto L95
            int r0 = r0.intValue()
            java.lang.String r1 = "bottom_offset"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r4.appendQueryParameter(r1, r0)
        L95:
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r3 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            boolean r0 = r3.isLegou()
            if (r0 == 0) goto Laa
            X.0Dyi r2 = r5.f
            if (r2 == 0) goto Ld3
            X.0Dwr r0 = r2.LIZIZ
            if (r0 == 0) goto Lbf
            boolean r1 = r0.LJFF
            r0 = 1
            if (r1 != r0) goto Lbf
        Laa:
            java.lang.String r1 = "technology"
            java.lang.String r0 = "YATA_Android"
            r4.appendQueryParameter(r1, r0)
            android.net.Uri r0 = r4.build()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Lbf:
            X.0Dwr r1 = r2.LIZIZ
            if (r1 == 0) goto Ld3
            boolean r0 = r3.isLegou()
            if (r0 == 0) goto Ld0
            boolean r0 = r1.LJFF
            if (r0 != 0) goto Ld0
            java.lang.String r1 = "b98956"
            goto Ld4
        Ld0:
            java.lang.String r1 = "b4001"
            goto Ld4
        Ld3:
            r1 = 0
        Ld4:
            java.lang.String r0 = "btmb"
            r4.appendQueryParameter(r0, r1)
            goto Laa
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.new_cart.widgets.CartGULView.LIZ():java.lang.String");
    }

    public final void setLiveComponent(IECLiveHybridComponent iECLiveHybridComponent) {
        this.h = iECLiveHybridComponent;
    }

    public final void setObjectContainer(C360930Dyi c360930Dyi) {
        this.f = c360930Dyi;
    }

    public final void setOuterScrollView(InterfaceC360640DyF interfaceC360640DyF) {
        this.k = interfaceC360640DyF;
    }

    public final void setSetUpCallBack(Function1<? super RecyclerView, Unit> function1) {
        this.i = function1;
    }

    public final void setUseListV2Feat(boolean z) {
        this.j = z;
    }

    private final void setSafeHeight(int i) {
        if (getLayoutParams() != null) {
            getLayoutParams().height = i;
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, i));
        }
        requestLayout();
        invalidate();
    }

    public final void setOuterHeight(int i) {
        this.f7200m = i;
        if (this.l && getLayoutParams().height != i) {
            getLayoutParams().height = i;
            requestLayout();
        }
    }

    public final void setShow(boolean z) {
        Function1<? super RecyclerView, Unit> function1;
        this.l = z;
        if (z) {
            RecyclerView gULRecyclerView = getGULRecyclerView();
            if (gULRecyclerView != null && (function1 = this.i) != null) {
                function1.invoke(gULRecyclerView);
                return;
            }
            return;
        }
        Function1<? super RecyclerView, Unit> function12 = this.i;
        if (function12 == null) {
            return;
        }
        function12.invoke(null);
    }

    public final void LIZIZ(boolean z) throws JSONException {
        IECLiveHybridComponent iECLiveHybridComponent;
        if (ECSettingKeys.INSTANCE.getYATA_CART_GUL_EXPOSURE() && (iECLiveHybridComponent = this.h) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            jSONObject.put("timestamp", System.currentTimeMillis());
            iECLiveHybridComponent.sendJsEvent("H5_visibilityChange", jSONObject);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.CartGULView", "com_bytedance_android_shopping_new_cart_widgets_CartGULView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartGULView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy((CartGULView$mallFeedEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.new_cart.widgets.CartGULView$mallFeedEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                Object hostSettings = Boolean.FALSE;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_cart_gul_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_cart_gul_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_cart_gul_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Boolean) hostSettings;
            }
        });
        this.b = LazyKt__LazyJVMKt.lazy((CartGULView$mallFeedPreloadEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.new_cart.widgets.CartGULView$mallFeedPreloadEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                Object hostSettings = Boolean.FALSE;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_cart_gul_preload_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_cart_gul_preload_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_cart_gul_preload_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Boolean) hostSettings;
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy((CartGULView$mallFeedApiCacheEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.new_cart.widgets.CartGULView$mallFeedApiCacheEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                Object hostSettings = Boolean.FALSE;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_cart_gul_api_cache_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_cart_gul_api_cache_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_cart_gul_api_cache_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return (Boolean) hostSettings;
            }
        });
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(context, this, 144));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 739));
        this.j = true;
    }
}
