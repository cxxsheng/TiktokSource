package com.ss.android.ugc.aweme.commerce.sdk.collection.view;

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
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedApiCacheConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedImagePrefetchConfig;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedService;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener;
import com.bytedance.android.shopping.api.mall.feed.SaasGulException;
import com.bytedance.android.shopping.mall.feed.ECMallFeedService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectGoodsGULView extends FrameLayout implements IECMallFeedComponent {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public IECMallFeedComponent d;
    public boolean e;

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

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZ() {
        IECMallFeedComponent iECMallFeedComponent = this.d;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.LIZ();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void refreshLayout() {
        IECMallFeedComponent iECMallFeedComponent = this.d;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.refreshLayout();
        }
    }

    private final boolean getGylStraightOut() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    private final boolean getImagePrefetchEnable() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    private final int getPreloadThreshold() {
        return ((Number) this.a.getValue()).intValue();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public RecyclerView getFeedView() {
        IECMallFeedComponent iECMallFeedComponent = this.d;
        if (iECMallFeedComponent != null) {
            return iECMallFeedComponent.getFeedView();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void initOrRefresh() {
        LJ();
        IECMallFeedComponent iECMallFeedComponent = this.d;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.initOrRefresh();
        }
        LIZ();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void prefetch() throws SaasGulException {
        LJ();
        IECMallFeedComponent iECMallFeedComponent = this.d;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.prefetch();
        }
    }

    public final void LJ() throws SaasGulException {
        if (this.d == null) {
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

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void LIZIZ(Integer num) {
        initOrRefresh();
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public final void initOrRefreshWithBehavior(String behavior) throws SaasGulException {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        LJ();
        IECMallFeedComponent iECMallFeedComponent = this.d;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.initOrRefreshWithBehavior(behavior);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent
    public void setFeedStateListener(IECMallFeedStateListener iECMallFeedStateListener) throws SaasGulException {
        LJ();
        IECMallFeedComponent iECMallFeedComponent = this.d;
        if (iECMallFeedComponent != null) {
            iECMallFeedComponent.setFeedStateListener(iECMallFeedStateListener);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.v.CollectGoodsGULView", "com_ss_android_ugc_aweme_commerce_sdk_collection_view_CollectGoodsGULView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(final C361550Dzi config) {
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
        Intrinsics.checkNotNullParameter(config, "config");
        EntranceLynxEnvHelper.LIZ.getClass();
        EntranceLynxEnvHelper.LIZIZ();
        if (!this.e) {
            this.e = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            IECMallFeedService iECMallFeedServiceLIZJ = ECMallFeedService.LIZJ();
            if (iECMallFeedServiceLIZJ != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String str = config.LJFF;
                if (str == null) {
                    IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                    if (iECHostService != null && (boolValueOf = Boolean.valueOf(iECHostService.getRecommendStatus())) != null && !boolValueOf.booleanValue()) {
                        str = "看了又看";
                    } else {
                        str = "你可能还会喜欢";
                    }
                }
                String str2 = config.LIZ;
                Integer numValueOf = Integer.valueOf(getPreloadThreshold());
                if (getGylStraightOut()) {
                    eCMallFeedApiCacheConfig = new ECMallFeedApiCacheConfig(config.LIZ, 1, null);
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
                IECMallFeedComponent iECMallFeedComponentCreateFeedComponent = iECMallFeedServiceLIZJ.createFeedComponent(context, new ECMallFeedConfig(str2, str, numValueOf, eCMallFeedApiCacheConfig, eCMallFeedImagePrefetchConfig, new C361430DzW(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 24, 12, 16})), null, null, null, 3968), new IECMallFeedContainerAbility(config) { // from class: X.0Dzh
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
                        Intrinsics.checkNotNullParameter(config, "config");
                        this.a = config;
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
                }, config.LJII);
                if (iECMallFeedComponentCreateFeedComponent != null) {
                    this.d = iECMallFeedComponentCreateFeedComponent;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectGoodsGULView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(736));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(734));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(735));
    }
}
