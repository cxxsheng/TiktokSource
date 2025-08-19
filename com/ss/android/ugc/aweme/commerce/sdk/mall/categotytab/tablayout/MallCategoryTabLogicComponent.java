package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout;

import X.C0N6B;
import X.C0N7W;
import X.C0N8K;
import X.C508830Jqg;
import X.C591760N2t;
import X.C592890N7c;
import X.C592950N7i;
import X.C592990N7m;
import X.C593000N7n;
import X.C593050N7s;
import X.C858520XfL;
import X.C863303Iu;
import Y.AObjectS739S0100000_14;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.model.AutoNewNodeMap;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLogicComponent;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallCategoryTabLogicComponent implements ViewModelStoreOwner {
    public static final /* synthetic */ int p = 0;
    public final Fragment a;
    public final MCTFMiddleware b;
    public final Map<String, C593050N7s> c;
    public final Set<String> d;
    public final Function0<Boolean> e;
    public final Map<String, Boolean> f;
    public final ViewModelStore g;
    public C593000N7n h;
    public final C592990N7m i;
    public final Lazy j;
    public final MallCategoryTabLayout k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9101m;
    public boolean n;
    public final Set<String> o;

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return this.g;
    }

    public final List<MallCategoryTab> LIZJ() {
        return (List) LIZLLL().b.getValue();
    }

    public final C0N7W LIZLLL() {
        return (C0N7W) this.j.getValue();
    }

    public final void LJ() {
        int size;
        if (C592890N7c.LIZ()) {
            EventActionImpl eventAction = this.b.LJIILJJIL;
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("btm", "c698880.d15391");
            eventAction.LIZ("mall_biz_tab_panel_entrance_show", linkedHashMap, true);
        }
        EventActionImpl eventAction2 = this.b.LJIILJJIL;
        List<MallCategoryTab> listLIZJ = LIZJ();
        if (listLIZJ != null) {
            size = listLIZJ.size();
        } else {
            size = 0;
        }
        Intrinsics.checkNotNullParameter(eventAction2, "eventAction");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("tab_count", Integer.valueOf(size));
        linkedHashMap2.put("btm", "c698880.d15391");
        eventAction2.LIZ("mall_biz_tab_category_show", linkedHashMap2, true);
    }

    public final boolean LIZ(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (C591760N2t.LIZIZ.getIHybridHostUserService().isLogin()) {
            return true;
        }
        ThreadExtensionKt.postOnUiThread(new ALambdaS190S1100000_14(this, enterMethod, 35));
        return false;
    }

    public final View LIZIZ(int i) {
        RecyclerView.LayoutManager layoutManager = this.k.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            return layoutManager.findViewByPosition(i);
        }
        return null;
    }

    public final void LJFF(EnterPageType enterPageType, String tabId, boolean z) {
        ActivityResultCaller activityResultCallerL;
        C0N8K c0n8k;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        LIZLLL().Yk1(enterPageType, tabId, z);
        C0N6B c0n6bLIZJ = this.b.LIZIZ.LIZJ();
        if (z) {
            if (c0n6bLIZJ != null) {
                activityResultCallerL = c0n6bLIZJ.L();
            } else {
                activityResultCallerL = null;
            }
            if ((activityResultCallerL instanceof C0N8K) && (c0n8k = (C0N8K) activityResultCallerL) != null) {
                c0n8k.rD(RefreshType.CHANNEL_FORCE_REFRESH, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [X.0N7n, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public MallCategoryTabLogicComponent(Context context, Fragment fragment, ViewGroup parent, MCTFMiddleware middleware, AutoNewNodeMap tabNodeMap, Set enteredTabSet, Function0 isClickable, Map tabRedBadgeShowMap, C592950N7i tabBenefitShowListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        Intrinsics.checkNotNullParameter(tabNodeMap, "tabNodeMap");
        Intrinsics.checkNotNullParameter(enteredTabSet, "enteredTabSet");
        Intrinsics.checkNotNullParameter(isClickable, "isClickable");
        Intrinsics.checkNotNullParameter(tabRedBadgeShowMap, "tabRedBadgeShowMap");
        Intrinsics.checkNotNullParameter(tabBenefitShowListener, "tabBenefitShowListener");
        this.a = fragment;
        this.b = middleware;
        this.c = tabNodeMap;
        this.d = enteredTabSet;
        this.e = isClickable;
        this.f = tabRedBadgeShowMap;
        this.g = new ViewModelStore();
        C592990N7m c592990N7m = new C592990N7m();
        this.i = c592990N7m;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 890));
        final MallCategoryTabLayout mallCategoryTabLayout = new MallCategoryTabLayout(context);
        this.k = mallCategoryTabLayout;
        this.o = new LinkedHashSet();
        middleware.LJFF.observe(fragment, new C508830Jqg(new ALambdaS898S0100000_14(this, 551)));
        mallCategoryTabLayout.setEnteredTabSet(enteredTabSet);
        mallCategoryTabLayout.setTabNodeMap(tabNodeMap);
        mallCategoryTabLayout.setTabRedBadgeShowMap(tabRedBadgeShowMap);
        mallCategoryTabLayout.setTabBenefitShowListener(tabBenefitShowListener);
        mallCategoryTabLayout.setTabAnimationController(c592990N7m);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mallCategoryTabLayout, new ViewGroup.LayoutParams(-1, -2));
        parent.addView(mallCategoryTabLayout);
        mallCategoryTabLayout.LIZIZ(CollectionsKt__CollectionsKt.emptyList());
        C863303Iu.LIZ(fragment, LIZLLL().d, new ALambdaS898S0100000_14(this, 553));
        LIZLLL().b.observe(fragment, new C508830Jqg(new ALambdaS898S0100000_14(this, 554)));
        mallCategoryTabLayout.setTabClickListener(new ALambdaS898S0100000_14(this, 552));
        mallCategoryTabLayout.getRecyclerView().addOnItemTouchListener(new C858520XfL() { // from class: X.0N7k
            public float a = -1.0f;
            public boolean b;

            @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                int size;
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
                int action = e.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2 && e.getRawX() != this.a) {
                            this.b = true;
                        }
                        return false;
                    }
                    if (this.b) {
                        MallCategoryTabLogicComponent mallCategoryTabLogicComponent = this.c;
                        EventActionImpl eventAction = mallCategoryTabLogicComponent.b.LJIILJJIL;
                        List<MallCategoryTab> listLIZJ = mallCategoryTabLogicComponent.LIZJ();
                        if (listLIZJ != null) {
                            size = listLIZJ.size();
                        } else {
                            size = 0;
                        }
                        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("tab_count", Integer.valueOf(size));
                        linkedHashMap.put("btm", "c698880.d15391");
                        eventAction.LIZ("mall_biz_tab_category_scroll", linkedHashMap, true);
                    }
                    this.a = -1.0f;
                    this.b = false;
                    return false;
                }
                this.a = e.getRawX();
                this.b = false;
                return false;
            }
        });
        final AObjectS739S0100000_14 aObjectS739S0100000_14 = new AObjectS739S0100000_14(this, 1);
        mallCategoryTabLayout.getRecyclerView().addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0N7o
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                aObjectS739S0100000_14.invoke(Integer.valueOf(mallCategoryTabLayout.getRecyclerView().getChildAdapterPosition(view)), 0);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                aObjectS739S0100000_14.invoke(Integer.valueOf(mallCategoryTabLayout.getRecyclerView().getChildAdapterPosition(view)), 1);
            }
        });
        mallCategoryTabLayout.setOnItemShowListener(new ALambdaS951S0100000_14(this, 60));
        if (this.h == null) {
            ?? r1 = new JsEventSubscriber() { // from class: X.0N7n
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    String strOptStringOrNull;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params != null && (strOptStringOrNull = XCollectionsKt.optStringOrNull(params, "tabId", "")) != null) {
                        XReadableMap params2 = jsEvent.getParams();
                        boolean z = false;
                        if (params2 != null && XCollectionsKt.optBoolean(params2, "force_refresh", false)) {
                            z = true;
                        }
                        this.a.LJFF(EnterPageType.MALL_TAB_PANEL, strOptStringOrNull, z);
                    }
                }
            };
            EventCenter.registerJsEventSubscriber("ec.mallSelectCategoryTab", r1);
            this.h = r1;
        }
    }
}
