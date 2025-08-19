package com.bytedance.android.shopping.orderlist.search.widget.gul;

import X.C0E1C;
import X.C0XNL;
import X.C332270Cta;
import X.C359640Dwd;
import X.InterfaceC362140E1p;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderSearchResultGULView extends FrameLayout implements InterfaceC362140E1p {
    public final FrameLayout a;
    public final Lazy b;
    public LoadState c;
    public int d;
    public Function0<Unit> e;
    public final CopyOnWriteArrayList<Function0<Unit>> f;

    @Override // X.InterfaceC362140E1p
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC362140E1p
    public final void release() {
        getGulComponent().release();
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

    private final C0E1C getGulComponent() {
        return (C0E1C) this.b.getValue();
    }

    @Override // X.InterfaceC362140E1p
    public final boolean LIZ() {
        if (this.c == LoadState.SUCCESS) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC362140E1p
    public final boolean LIZJ() {
        WebView webViewLJFF = LJFF(this.a);
        if (webViewLJFF != null) {
            return webViewLJFF.canScrollVertically(-1);
        }
        return false;
    }

    @Override // X.InterfaceC362140E1p
    public final boolean LIZLLL() {
        WebView webViewLJFF = LJFF(this.a);
        if (webViewLJFF == null) {
            return true;
        }
        return webViewLJFF.canScrollVertically(1);
    }

    @Override // X.InterfaceC362140E1p
    public int getGULVerticalOffset() {
        WebView webViewLJFF = LJFF(this.a);
        if (webViewLJFF != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(webViewLJFF);
        }
        return 0;
    }

    @Override // X.InterfaceC362140E1p
    public final boolean isLoading() {
        if (this.c == LoadState.LOADING) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC362140E1p
    public final void show() {
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams != null && layoutParams.height == this.d) {
            return;
        }
        LJII(this.a, Integer.valueOf(this.d));
    }

    public final void LJI() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultGULView", AFLambdaS303S0000000_7.get$arr$(644));
        this.c = LoadState.LOADING;
        getGulComponent().LIZ(new ALambdaS838S0100000_7(this, 921));
    }

    @Override // X.InterfaceC362140E1p
    public final void scrollToTop() {
        OrderSearchResultActivity orderSearchResultActivity;
        OrderSearchResultViewModel orderSearchResultViewModelJ4;
        WebView webViewLJFF = LJFF(this.a);
        if (webViewLJFF != null) {
            C332270Cta c332270Cta = C332270Cta.LIZ;
            Context context = webViewLJFF.getContext();
            c332270Cta.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            C359640Dwd c359640Dwd = null;
            if ((activityLIZ instanceof OrderSearchResultActivity) && (orderSearchResultActivity = (OrderSearchResultActivity) activityLIZ) != null && (orderSearchResultViewModelJ4 = orderSearchResultActivity.j4()) != null) {
                c359640Dwd = orderSearchResultViewModelJ4.d;
            }
            OrderCommonErrorMonitorKt.LIZJ(c359640Dwd, "OrderSearchResultGULView-scrollToTop", new ALambdaS838S0100000_7(webViewLJFF, 922));
        }
    }

    @Override // X.InterfaceC362140E1p
    public void setGULHeight(int i) {
        this.d = i;
    }

    @Override // X.InterfaceC362140E1p
    public final void LIZIZ(Function0<Unit> disposableCallback) {
        Intrinsics.checkNotNullParameter(disposableCallback, "disposableCallback");
        if (this.c == LoadState.SUCCESS) {
            disposableCallback.invoke();
        } else {
            this.e = disposableCallback;
        }
    }

    @Override // X.InterfaceC362140E1p
    public final void LJ(Function0<Unit> disposableCallback) {
        Intrinsics.checkNotNullParameter(disposableCallback, "disposableCallback");
        if (this.c == LoadState.SUCCESS) {
            disposableCallback.invoke();
        } else {
            this.f.add(disposableCallback);
        }
    }

    @Override // X.InterfaceC362140E1p
    public final void hide(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams != null && layoutParams.height == 0) {
            return;
        }
        LJII(this.a, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderSearchResultGULView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(context, this, 181));
        this.c = LoadState.NONE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        this.f = new CopyOnWriteArrayList<>();
    }

    public static WebView LJFF(View view) {
        viewLJFF = null;
        if ((view instanceof ViewGroup) && view != null) {
            for (View viewLJFF : ViewKt.getChildren(view)) {
                if ((viewLJFF instanceof WebView) || (viewLJFF = LJFF(viewLJFF)) != null) {
                    break;
                }
            }
        }
        return (WebView) viewLJFF;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.sea.w.gul.OrderSearchResultGULView", "com_bytedance_android_shopping_orderlist_search_widget_gul_OrderSearchResultGULView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, X.InterfaceC362140E1p
    public final void scrollBy(int i, int i2) {
        WebView webViewLJFF = LJFF(this.a);
        if (webViewLJFF != null) {
            webViewLJFF.scrollBy(i, i2);
        }
    }

    public final void LJII(View view, Integer num) {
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
}
