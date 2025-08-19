package com.bytedance.android.shopping.collect.custom_view;

import X.C0XNL;
import X.C361430DzW;
import X.C361550Dzi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedApiCacheConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedImagePrefetchConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedState;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener;
import com.bytedance.android.shopping.api.mall.feed.SaasGulException;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectGoodsGULView extends FrameLayout implements IECMallFeedComponent {
    public LifecycleOwner a;
    public CollectParams b;
    public YaTaInstance c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public IECMallFeedComponent g;
    public boolean h;
    public Function1<? super RecyclerView, Unit> i;

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZJ(Long l) {
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZLLL() {
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public String getSceneId() {
        return "";
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public View getView() {
        return this;
    }

    public final CollectParams getCollectParams() {
        return this.b;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.a;
    }

    public final Function1<RecyclerView, Unit> getSetUpCallBack() {
        return this.i;
    }

    public final YaTaInstance getYaTaInstance() {
        return this.c;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZ() {
        IECMallFeedComponent iECMallFeedComponent = this.g;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.LIZ();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void refreshLayout() {
        IECMallFeedComponent iECMallFeedComponent = this.g;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.refreshLayout();
        }
    }

    private final boolean getGylStraightOut() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    private final boolean getImagePrefetchEnable() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    private final int getPreloadThreshold() {
        return ((Number) this.d.getValue()).intValue();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public RecyclerView getFeedView() {
        IECMallFeedComponent iECMallFeedComponent = this.g;
        if (iECMallFeedComponent != null) {
            return iECMallFeedComponent.getFeedView();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void initOrRefresh() throws SaasGulException {
        LJ();
        IECMallFeedComponent iECMallFeedComponent = this.g;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.initOrRefresh();
        }
        LIZ();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void prefetch() throws SaasGulException {
        LJ();
        IECMallFeedComponent iECMallFeedComponent = this.g;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.prefetch();
        }
    }

    public final void LJ() throws SaasGulException {
        if (this.g == null) {
            SaasGulException saasGulException = new SaasGulException("feed component is null, need init");
            String message = saasGulException.getMessage();
            if (message != null) {
                EnsureManager.ensureNotReachHere(message);
            }
            if (ECAppInfoService.INSTANCE.isLocalTest()) {
                throw saasGulException;
            }
        }
    }

    public final void LJFF() {
        CollectParams collectParams = this.b;
        if (collectParams != null && collectParams.isFromPersonal()) {
            return;
        }
        setShow(false);
        setSafeHeight(0);
    }

    public final void LJI() {
        RecyclerView.Adapter adapter;
        setShow(true);
        setSafeHeight(ScreenUtils.getScreenHeight(getContext()));
        RecyclerView feedView = getFeedView();
        if (feedView != null && (adapter = feedView.getAdapter()) != null) {
            Integer numValueOf = Integer.valueOf(adapter.getItemCount());
            if (numValueOf.intValue() > 0) {
                numValueOf.intValue();
                feedView.scrollToPosition(0);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0DtO] */
    public final void LJII() throws SaasGulException {
        String previousPage;
        String previousPage2;
        String ecomSceneId;
        boolean z;
        String str;
        ECMallFeedApiCacheConfig eCMallFeedApiCacheConfig;
        ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig;
        ViewGroup viewGroup;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Number number;
        Number number2;
        Number number3;
        Boolean boolValueOf;
        CollectParams collectParams;
        CollectParams collectParams2 = this.b;
        if (collectParams2 != null && collectParams2.isFromPersonal()) {
            return;
        }
        CollectParams collectParams3 = this.b;
        if (collectParams3 != null) {
            previousPage = collectParams3.getPreviousPage();
        } else {
            previousPage = null;
        }
        if (StringUtils.isEmpty(previousPage)) {
            previousPage2 = "personal_homepage";
        } else {
            CollectParams collectParams4 = this.b;
            if (collectParams4 != null) {
                previousPage2 = collectParams4.getPreviousPage();
            } else {
                previousPage2 = null;
            }
        }
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner != null) {
            CollectParams collectParams5 = this.b;
            if (collectParams5 != null) {
                ecomSceneId = collectParams5.getEcomSceneId();
            } else {
                ecomSceneId = null;
            }
            final YaTaInstance yaTaInstance = this.c;
            final ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 529);
            ?? r3 = new IECMallFeedStateListener(yaTaInstance, aLambdaS838S0100000_7) { // from class: X.0DtO
                public final YaTaInstance LIZ;
                public final Function0<Unit> LIZIZ;
                public boolean LIZJ;

                @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener
                public final void onFeedStateChanged(ECMallFeedState state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    switch (C588320Mvb.LIZ[state.ordinal()]) {
                        case 1:
                        case 2:
                            this.LIZJ = false;
                            break;
                        case 3:
                        case 4:
                        case 5:
                            if (!this.LIZJ) {
                                if (!C357000DsN.LIZ(this.LIZ)) {
                                    this.LIZIZ.invoke();
                                }
                                this.LIZJ = true;
                                break;
                            }
                            break;
                        case 6:
                        case 7:
                            this.LIZJ = false;
                            break;
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(aLambdaS838S0100000_7, "showGULView");
                    this.LIZ = yaTaInstance;
                    this.LIZIZ = aLambdaS838S0100000_7;
                }
            };
            if (ECAppInfoService.INSTANCE.isNightMode() && (collectParams = this.b) != null && collectParams.isFromPersonal()) {
                z = true;
            } else {
                z = false;
            }
            final C361550Dzi c361550Dzi = new C361550Dzi(previousPage2, ecomSceneId, z, lifecycleOwner, r3, 304);
            ECSdk eCSdk = ECSdk.INSTANCE;
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
            if (iEShoppingHostService != null) {
                iEShoppingHostService.tryInitLynxEnv();
            }
            if (!this.h) {
                this.h = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
                if (iECMallFeedServiceLIZJ != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    IECHostService iECHostService = (IECHostService) eCSdk.getService(IECHostService.class);
                    if (iECHostService != null && (boolValueOf = Boolean.valueOf(iECHostService.getRecommendStatus())) != null && !boolValueOf.booleanValue()) {
                        str = "看了又看";
                    } else {
                        str = "你可能还会喜欢";
                    }
                    String str2 = c361550Dzi.LIZ;
                    Integer numValueOf = Integer.valueOf(getPreloadThreshold());
                    if (getGylStraightOut()) {
                        eCMallFeedApiCacheConfig = new ECMallFeedApiCacheConfig(c361550Dzi.LIZ, 1, null);
                    } else {
                        eCMallFeedApiCacheConfig = null;
                    }
                    if (getImagePrefetchEnable()) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.putAll(ECMallFeedService.LIZJ().optServiceForFirstScreen().defaultImagePreloadConfig());
                        Object obj = linkedHashMap.get("image_prefetch_first_screen_enable");
                        if (!(obj instanceof Boolean)) {
                            obj = null;
                        }
                        Boolean bool = Boolean.TRUE;
                        boolean zAreEqual = Intrinsics.areEqual(obj, bool);
                        Object obj2 = linkedHashMap.get("image_prefetch_first_screen_count");
                        if ((obj2 instanceof Number) && (number3 = (Number) obj2) != null) {
                            iIntValue = number3.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Object obj3 = linkedHashMap.get("image_prefetch_load_more_enable");
                        if (!(obj3 instanceof Boolean)) {
                            obj3 = null;
                        }
                        boolean zAreEqual2 = Intrinsics.areEqual(obj3, bool);
                        Object obj4 = linkedHashMap.get("image_prefetch_load_more_count");
                        if ((obj4 instanceof Number) && (number2 = (Number) obj4) != null) {
                            iIntValue2 = number2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        Object obj5 = linkedHashMap.get("image_prefetch_load_more_immediate");
                        if ((obj5 instanceof Number) && (number = (Number) obj5) != null) {
                            iIntValue3 = number.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        eCMallFeedImagePrefetchConfig = new ECMallFeedImagePrefetchConfig(zAreEqual, iIntValue, zAreEqual2, iIntValue2, iIntValue3);
                    } else {
                        eCMallFeedImagePrefetchConfig = null;
                    }
                    C361430DzW c361430DzW = new C361430DzW(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 24, 12, 16}));
                    String pageName = c361550Dzi.LIZ;
                    Intrinsics.checkNotNullParameter(pageName, "pageName");
                    IECMallFeedComponent iECMallFeedComponentCreateFeedComponent = iECMallFeedServiceLIZJ.createFeedComponent(context, new ECMallFeedConfig(str2, str, numValueOf, eCMallFeedApiCacheConfig, eCMallFeedImagePrefetchConfig, c361430DzW, null, null, null, 3584), new IECMallFeedContainerAbility(c361550Dzi) { // from class: X.0Dzg
                        public final C361550Dzi a;
                        public Map<String, Object> b;

                        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                        public final boolean By() {
                            return false;
                        }

                        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                        public final boolean isDarkMode() {
                            return this.a.LIZLLL;
                        }

                        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                        public final LifecycleOwner lifecycleOwner() {
                            return this.a.LJI;
                        }

                        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                        public final InterfaceC587300Mtx mB() {
                            return this.a.LJIIIIZZ;
                        }

                        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                        public final Map<String, Object> getGlobalProps() {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.putAll(LIZ());
                            return linkedHashMap2;
                        }

                        public final Map<String, Object> LIZ() {
                            if (this.b == null) {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("page_name", this.a.LIZ);
                                String str3 = this.a.LIZJ;
                                if (str3 != null) {
                                    linkedHashMap2.put("ecom_scene_id", str3);
                                }
                                String str4 = this.a.LIZIZ;
                                if (str4 != null) {
                                    linkedHashMap2.put("enter_from", str4);
                                }
                                Map<String, Object> map = this.a.LJ;
                                if (map != null) {
                                    linkedHashMap2.putAll(map);
                                }
                                this.b = linkedHashMap2;
                            }
                            Map<String, Object> map2 = this.b;
                            if (map2 == null) {
                                return new LinkedHashMap();
                            }
                            return map2;
                        }

                        {
                            Intrinsics.checkNotNullParameter(c361550Dzi, "config");
                            this.a = c361550Dzi;
                        }

                        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                        public final Map Ft(int i, String apiKey) {
                            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                            return null;
                        }

                        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                        public final Map Xq(int i, String apiKey) {
                            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                            return null;
                        }

                        @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
                        public final void updateGlobalProps(Map<String, ? extends Object> map, Set<String> set) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.putAll(LIZ());
                            if (set != null) {
                                Iterator<T> it = set.iterator();
                                while (it.hasNext()) {
                                    linkedHashMap2.remove(it.next());
                                }
                            }
                            if (map != null) {
                                linkedHashMap2.putAll(map);
                            }
                            this.b = linkedHashMap2;
                        }
                    }, c361550Dzi.LJII);
                    if (iECMallFeedComponentCreateFeedComponent != null) {
                        this.g = iECMallFeedComponentCreateFeedComponent;
                        View view = iECMallFeedComponentCreateFeedComponent.getView();
                        ViewParent parent = view.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                        }
                        addView(view, new FrameLayout.LayoutParams(-1, ScreenUtils.getScreenHeight(getContext())));
                    }
                }
            }
        }
        initOrRefresh();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZIZ(Integer num) throws SaasGulException {
        initOrRefresh();
    }

    public final void setCollectParams(CollectParams collectParams) {
        this.b = collectParams;
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.a = lifecycleOwner;
    }

    public final void setSetUpCallBack(Function1<? super RecyclerView, Unit> function1) {
        this.i = function1;
    }

    public final void setYaTaInstance(YaTaInstance yaTaInstance) {
        this.c = yaTaInstance;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void initOrRefreshWithBehavior(String behavior) throws SaasGulException {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        LJ();
        IECMallFeedComponent iECMallFeedComponent = this.g;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.initOrRefreshWithBehavior(behavior);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public void setFeedStateListener(IECMallFeedStateListener iECMallFeedStateListener) throws SaasGulException {
        LJ();
        IECMallFeedComponent iECMallFeedComponent = this.g;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.setFeedStateListener(iECMallFeedStateListener);
        }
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

    private final void setShow(boolean z) {
        Function1<? super RecyclerView, Unit> function1;
        if (z) {
            RecyclerView feedView = getFeedView();
            if (feedView != null && (function1 = this.i) != null) {
                function1.invoke(feedView);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.col.cus5.CollectGoodsGULView", "com_bytedance_android_shopping_collect_custom_view_CollectGoodsGULView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectGoodsGULView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(352));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(350));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(351));
    }
}
