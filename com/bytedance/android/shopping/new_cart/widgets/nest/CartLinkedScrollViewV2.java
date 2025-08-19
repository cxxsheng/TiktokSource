package com.bytedance.android.shopping.new_cart.widgets.nest;

import X.C0XNL;
import X.C359780Dwr;
import X.C360400Dxr;
import X.C360930Dyi;
import X.InterfaceC360640DyF;
import X.RunnableC360500Dy1;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.components.CartBackToTopBtnManageComponent;
import com.bytedance.android.shopping.new_cart.components.CartLoadMoreComponent;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.CartGULView;
import com.bytedance.android.shopping.new_cart.widgets.LoadMoreFooterView;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CartLinkedScrollViewV2 extends CartTwoRevNestedScrollView implements InterfaceC360640DyF {
    public final RecyclerView p;
    public final CartGULView q;
    public final LoadMoreFooterView r;
    public C360930Dyi s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7201t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public int x;
    public final Rect y;
    public final Function2<String, Double, Unit> z;

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
    }

    @Override // X.InterfaceC360640DyF
    public RecyclerView getCartRev() {
        return this.p;
    }

    public final CartGULView getGul() {
        return this.q;
    }

    public final LoadMoreFooterView getLoadingFooter() {
        return this.r;
    }

    public final int getOuterHeight() {
        return this.x;
    }

    public RecyclerView getYataBody() {
        return this.p;
    }

    @Override // X.InterfaceC360640DyF
    public final void LIZ() {
        int top = this.q.getTop();
        if (top > 0) {
            scrollBy(0, top);
        }
    }

    public final CartBackToTopBtnManageComponent getCartBackToTopBtnManageComponent() {
        return (CartBackToTopBtnManageComponent) this.w.getValue();
    }

    public final CartLoadMoreComponent getCartLoadMoreComponent() {
        return (CartLoadMoreComponent) this.f7201t.getValue();
    }

    public final CartViewModel getCartVM() {
        return (CartViewModel) this.v.getValue();
    }

    @Override // com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView
    public String getSessionId() {
        C359780Dwr c359780Dwr;
        String str;
        C360930Dyi c360930Dyi = this.s;
        if (c360930Dyi == null || (c359780Dwr = c360930Dyi.LIZIZ) == null || (str = c359780Dwr.LJII) == null) {
            return "";
        }
        return str;
    }

    public final CartSliceCustomWidgetAdapterComponent getSliceCustomWidgetAdapterComponent() {
        return (CartSliceCustomWidgetAdapterComponent) this.u.getValue();
    }

    @Override // X.InterfaceC360640DyF
    public final void LIZIZ() {
        this.p.stopScroll();
        RecyclerView gULRecyclerView = this.q.getGULRecyclerView();
        if (gULRecyclerView != null) {
            gULRecyclerView.stopScroll();
        }
        RecyclerView gULRecyclerView2 = this.q.getGULRecyclerView();
        if (gULRecyclerView2 != null) {
            gULRecyclerView2.scrollToPosition(0);
        }
        scrollTo(0, 0);
    }

    @Override // X.InterfaceC360640DyF
    public int getOffsetToBottomScreen() {
        if (getGlobalVisibleRect(this.y)) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            return ScreenUtils.getScreenHeight(getContext()) - this.y.bottom;
        }
        return 0;
    }

    @Override // X.InterfaceC360640DyF
    public final void LIZLLL() {
        RecyclerView gULRecyclerView;
        try {
            if (canScrollVertically(1) && (gULRecyclerView = this.q.getGULRecyclerView()) != null) {
                C360400Dxr.LIZ.LIZLLL(new RunnableC360500Dy1(gULRecyclerView), "scrollToTop");
            }
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            scrollBy(0, -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            this.p.startNestedScroll(2, 0);
            this.p.scrollBy(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.wid.nes3.car57", "jus", "java/lang/Throwable", ProfileManager.VERSION);
            CartViewModel cartVM = getCartVM();
            if (cartVM != null) {
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                C360400Dxr.LJI(cartVM, "justify", th.getMessage(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("location", "justifyList()")));
            }
        }
    }

    @Override // com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView
    public final void LJI(final int i) {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0DxI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CartLoadMoreComponent cartLoadMoreComponent;
                C359780Dwr c359780Dwr;
                Function0<YaTaInstance> function0;
                YaTaInstance yaTaInstanceInvoke;
                C358740DvB c358740DvB;
                CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.a;
                cartLinkedScrollViewV2.getClass();
                TimonTransmit.android_view_View_post(cartLinkedScrollViewV2, new RunnableC360060DxJ(cartLinkedScrollViewV2));
                CartSliceCustomWidgetAdapterComponent sliceCustomWidgetAdapterComponent = this.a.getSliceCustomWidgetAdapterComponent();
                if (sliceCustomWidgetAdapterComponent != null && sliceCustomWidgetAdapterComponent.LJ) {
                    CartViewModel cartVM = this.a.getCartVM();
                    if (cartVM != null && (c358740DvB = cartVM.a) != null) {
                        c358740DvB.LIZ(Boolean.FALSE);
                    }
                    CartSliceCustomWidgetAdapterComponent sliceCustomWidgetAdapterComponent2 = this.a.getSliceCustomWidgetAdapterComponent();
                    if (sliceCustomWidgetAdapterComponent2 != null) {
                        sliceCustomWidgetAdapterComponent2.LJ = false;
                    }
                    C358900DvR.LIZJ(this.a);
                    C360930Dyi c360930Dyi = this.a.s;
                    if (c360930Dyi != null && (c359780Dwr = c360930Dyi.LIZIZ) != null && (function0 = c359780Dwr.LIZ) != null && (yaTaInstanceInvoke = function0.invoke()) != null) {
                        yaTaInstanceInvoke.LJIJJLI(null, Strategy.Adjust.INSTANCE, null, null);
                    }
                }
                if (i > 0 && (cartLoadMoreComponent = this.a.getCartLoadMoreComponent()) != null) {
                    CartLinkedScrollViewV2 cartLinkedScrollViewV22 = this.a;
                    cartLoadMoreComponent.LJIILIIL(cartLinkedScrollViewV22, true, cartLinkedScrollViewV22.getLoadingFooter());
                }
            }
        });
    }

    public final void setCartObjectContainer(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.s = objectContainer;
        this.q.setObjectContainer(objectContainer);
    }

    public final void setTopView(View view) {
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.p);
        ViewGroup innerLayout = getInnerLayout();
        if (innerLayout != null) {
            innerLayout.addView(view, 0);
        }
    }

    @Override // com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView
    public final RecyclerView.OnScrollListener LJFF(final String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!ECSettingKeys.getAB_CART_FPS_ANR()) {
            FpsTracer fpsTracer = new FpsTracer("yata_cart", true);
            fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0Dy3
                @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
                public final void fpsCallBack(double d) {
                    this.LIZ.z.invoke(type, Double.valueOf(d));
                }
            });
            return new ASListenerS3S0100000_7(fpsTracer, 32);
        }
        return new RecyclerView.OnScrollListener() { // from class: X.0Dy0
            public final FpsTracer a = new FpsTracer("yata_cart", true);

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (i == 0) {
                    this.a.stop();
                    return;
                }
                this.a.stop();
                FpsTracer fpsTracer2 = this.a;
                final CartLinkedScrollViewV2 cartLinkedScrollViewV2 = this.b;
                final String str = type;
                fpsTracer2.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0Dy4
                    @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
                    public final void fpsCallBack(double d) {
                        cartLinkedScrollViewV2.z.invoke(str, Double.valueOf(d));
                    }
                });
                this.a.start();
            }
        };
    }

    @Override // com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView, androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.nes3.car57", "com_bytedance_android_shopping_new_cart_widgets_nest_CartLinkedScrollViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setOuterHeight(int i) {
        MaxHeightRecyclerView maxHeightRecyclerView;
        if (this.x != i) {
            RecyclerView recyclerView = this.p;
            if ((recyclerView instanceof MaxHeightRecyclerView) && (maxHeightRecyclerView = (MaxHeightRecyclerView) recyclerView) != null) {
                maxHeightRecyclerView.setMaxHeight(i);
            }
            this.q.setOuterHeight(i);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
            }
        }
        this.x = i;
    }

    @Override // com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView
    public final void LJ(int i) {
        View view;
        CartBackToTopBtnManageComponent cartBackToTopBtnManageComponent = getCartBackToTopBtnManageComponent();
        if (cartBackToTopBtnManageComponent != null && ((Boolean) cartBackToTopBtnManageComponent.LJ.getValue()).booleanValue() && (view = cartBackToTopBtnManageComponent.LIZJ) != null && view.getVisibility() == 0) {
            if (i != 0) {
                if (i == 2) {
                    final View view2 = cartBackToTopBtnManageComponent.LIZJ;
                    view2.animate().cancel();
                    view2.setAlpha(0.5f);
                    view2.animate().alpha(0.5f).setDuration(300L).withStartAction(new Runnable() { // from class: X.0Dy8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final View view3 = view2;
                            TimonTransmit.android_view_View_postOnAnimation(view3, new Runnable() { // from class: X.0Dy9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    view3.invalidate();
                                }
                            });
                        }
                    }).start();
                    return;
                }
                return;
            }
            View view3 = cartBackToTopBtnManageComponent.LIZJ;
            view3.animate().cancel();
            view3.animate().alpha(1.0f).setStartDelay(1000L).setDuration(500L).start();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CartLinkedScrollViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartLinkedScrollViewV2(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7201t = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 745));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 747));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 746));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 744));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26fa, this, true);
        setInnerLayout((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v66);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        LJII(recyclerView, "rev1");
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.p = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r3i);
        CartGULView cartGULView = (CartGULView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        cartGULView.setSetUpCallBack(new ALambdaS891S0100000_7(this, 421));
        cartGULView.setOuterScrollView(this);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.q = cartGULView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pwg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.r = (LoadMoreFooterView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(MonitorScenes.FPS_SCENE_EC_CART_LIST.getSceneName(), null);
        companion.getClass();
        FpsMonitorFactory.Companion.LIZJ(monitorSceneWrapper).startRecyclerView(recyclerView);
        this.y = new Rect();
        this.z = new ALambdaS944S0100000_7(this, 115);
    }
}
