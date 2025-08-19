package com.bytedance.android.shopping.orderlist.common.widgets.linkedlist;

import X.C0E0M;
import X.C0E13;
import X.C0E2O;
import X.C0XNL;
import X.C362080E1j;
import X.C362130E1o;
import X.InterfaceC362140E1p;
import X.InterfaceC362150E1q;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonRefreshSloganView;
import com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS119S0110000_4;
import kotlin.jvm.internal.ALambdaS121S0110000_7;
import kotlin.jvm.internal.ALambdaS1S0103000_7;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class BaseLinkedScrollView extends FrameLayout {
    public final C362080E1j a;
    public final Lazy b;
    public View c;
    public final OrderCommonRefreshSloganView d;
    public final Lazy e;
    public final TouchHelper f;
    public final LinkedScrollFlingHelper g;
    public int h;
    public int i;
    public final ConcurrentHashMap<String, InterfaceC362150E1q> j;
    public final C362130E1o k;

    public abstract C0E13 LIZJ(InterfaceC362140E1p interfaceC362140E1p, C362080E1j c362080E1j, OrderCommonRefreshSloganView orderCommonRefreshSloganView);

    public abstract InterfaceC362140E1p LIZLLL();

    public abstract boolean LJIIJJI();

    public final RecyclerView getYataRecyclerView() {
        return this.a.getYataRecyclerView();
    }

    public final boolean LIZIZ() {
        if (this.a.c) {
            return false;
        }
        return LJIIJJI();
    }

    public final C0E13 getFootRefreshHelper() {
        return (C0E13) this.e.getValue();
    }

    public final InterfaceC362140E1p getGulContainer() {
        return (InterfaceC362140E1p) this.b.getValue();
    }

    public final void LJIILIIL() {
        this.g.LIZ();
        setScrollY(0);
        this.a.LIZLLL();
        getGulContainer().scrollToTop();
        this.k.LIZ();
    }

    public final C0E0M getVerticalOffset() {
        return new C0E0M(this.a.getYataRecyclerView().computeVerticalScrollOffset(), getGulContainer().getGULVerticalOffset(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
    }

    @Override // android.view.View
    public final void computeScroll() {
        LinkedScrollFlingHelper linkedScrollFlingHelper = this.g;
        linkedScrollFlingHelper.getClass();
        try {
            if (linkedScrollFlingHelper.LIZLLL.computeScrollOffset()) {
                int currY = linkedScrollFlingHelper.LIZLLL.getCurrY();
                linkedScrollFlingHelper.LIZIZ.invoke(Integer.valueOf(currY - linkedScrollFlingHelper.LJFF));
                linkedScrollFlingHelper.LJFF = currY;
                linkedScrollFlingHelper.LIZ.invalidate();
            } else {
                linkedScrollFlingHelper.LIZJ.invoke();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.com.wid.lin57.lin58", "com8scr1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIIZ(String str) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("BaseLinkedScrollView", new ALambdaS105S1000000_7(str, 67));
    }

    public final void LJFF(boolean z) {
        OrderCommonErrorMonitorKt.LIZJ(null, "BaseLinkedScrollView-handleYataExpandErrorCase", new ALambdaS121S0110000_7(z, this, 1));
    }

    public final void LJIILL(Function0<Unit> disposableCallback) {
        Intrinsics.checkNotNullParameter(disposableCallback, "disposableCallback");
        getGulContainer().LIZIZ(disposableCallback);
    }

    public final void setErrorRetryListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.a.setErrorRetryListener(action);
    }

    public final void LJI(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ(tag, AFLambdaS303S0000000_7.get$arr$(508));
        getGulContainer().hide(tag);
    }

    public final boolean LJII(OrderCommonRefreshSloganView orderCommonRefreshSloganView) throws Exception {
        if (orderCommonRefreshSloganView.getMeasuredHeight() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(orderCommonRefreshSloganView, this.d)) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= 0) {
                return false;
            }
            return true;
        }
        throw new Exception("view must in (footContainer)");
    }

    public final void LJIIL(float f) {
        this.g.LIZ();
        setScrollY(0);
        this.a.LIZJ();
        LJ((int) (getHeight() * f));
        this.k.LIZIZ(f);
    }

    public final void LJIILJJIL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ(tag, AFLambdaS303S0000000_7.get$arr$(509));
        getGulContainer().show();
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (i > 0) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < this.h) {
                return true;
            }
            return false;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ(Object obj) throws Exception {
        if (!(obj instanceof View)) {
            return false;
        }
        View view = (View) obj;
        if (view.getMeasuredHeight() == 0) {
            return false;
        }
        if (!Intrinsics.areEqual(obj, this.a) && !Intrinsics.areEqual(obj, getGulContainer())) {
            if (Intrinsics.areEqual(obj, this.d)) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < this.d.getMeasuredHeight() && (view.getTop() < getTop() || view.getBottom() > getBottom())) {
                    return false;
                }
                return true;
            }
            throw new Exception("view must in (yataContainer or footContainer or gulContainer)");
        }
        if (view.getTop() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("BaseLinkedScrollView", new ALambdaS835S0100000_4(event, 52));
        this.f.LIZ(event, null);
        LinkedScrollFlingHelper linkedScrollFlingHelper = this.g;
        linkedScrollFlingHelper.getClass();
        OrderCommonLog.LIZ("LinkedScrollFlingHelper", new ALambdaS838S0100000_7(event, 804));
        if (event.getAction() == 0 || event.getAction() == 3) {
            linkedScrollFlingHelper.LIZ();
            linkedScrollFlingHelper.LJ.clear();
        }
        TouchHelper.TouchIntent touchIntent = this.f.LIZLLL;
        if (touchIntent == TouchHelper.TouchIntent.V_MOVING_UP || touchIntent == TouchHelper.TouchIntent.V_MOVING_DOWN) {
            OrderCommonLog.LIZ("BaseLinkedScrollView", AFLambdaS303S0000000_7.get$arr$(506));
            if (!canScrollVertically(-1) && !this.a.LIZ() && !getGulContainer().LIZJ()) {
                getParent().requestDisallowInterceptTouchEvent(false);
            } else {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(event);
        OrderCommonLog.LIZ("BaseLinkedScrollView", new ALambdaS119S0110000_4(event, zDispatchTouchEvent, 2));
        return zDispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        boolean z;
        final String str;
        Intrinsics.checkNotNullParameter(e, "e");
        TouchHelper.TouchIntent touchIntent = this.f.LIZLLL;
        final boolean z2 = true;
        final boolean z3 = false;
        if (touchIntent == TouchHelper.TouchIntent.DOWN_STATE) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Lazy lazy = OrderCommonLog.LIZ;
            final String str2 = "手指按下";
            OrderCommonLog.LIZ("BaseLinkedScrollView", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView$logOnInterceptTouchEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    String str3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInterceptTouch(");
                    if (z3) {
                        str3 = "拦截";
                    } else {
                        str3 = "不拦截";
                    }
                    sb.append(str3);
                    sb.append("  ");
                    sb.append(str2);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
            });
            if (this.i == 0) {
                z2 = false;
            }
        } else if (touchIntent != TouchHelper.TouchIntent.V_MOVING_DOWN && touchIntent != TouchHelper.TouchIntent.V_MOVING_UP) {
            final boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(e);
            if (e.getAction() == 1) {
                str = "手指抬起";
            } else {
                str = "其他事件";
            }
            Lazy lazy2 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("BaseLinkedScrollView", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView$logOnInterceptTouchEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    String str3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInterceptTouch(");
                    if (zOnInterceptTouchEvent) {
                        str3 = "拦截";
                    } else {
                        str3 = "不拦截";
                    }
                    sb.append(str3);
                    sb.append("  ");
                    sb.append(str);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
            });
            z2 = zOnInterceptTouchEvent;
        } else {
            Lazy lazy3 = OrderCommonLog.LIZ;
            final String str3 = "上下滑动中";
            OrderCommonLog.LIZ("BaseLinkedScrollView", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView$logOnInterceptTouchEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    String str32;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInterceptTouch(");
                    if (z2) {
                        str32 = "拦截";
                    } else {
                        str32 = "不拦截";
                    }
                    sb.append(str32);
                    sb.append("  ");
                    sb.append(str3);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
            });
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.com.wid.lin57.BaseLinkedScrollView", "com_bytedance_android_shopping_orderlist_common_widgets_linkedlist_BaseLinkedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent e) {
        float fAbs;
        Intrinsics.checkNotNullParameter(e, "e");
        LinkedScrollFlingHelper linkedScrollFlingHelper = this.g;
        linkedScrollFlingHelper.getClass();
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("LinkedScrollFlingHelper", new ALambdaS838S0100000_7(e, 805));
        int action = e.getAction();
        boolean zOnTouchEvent = true;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    linkedScrollFlingHelper.LJ.addMovement(e);
                }
            } else {
                linkedScrollFlingHelper.LJ.addMovement(e);
                linkedScrollFlingHelper.LJ.computeCurrentVelocity(1000);
                int i = -((int) linkedScrollFlingHelper.LJ.getYVelocity());
                OrderCommonLog.LIZ("LinkedScrollFlingHelper", AFLambdaS303S0000000_7.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
                linkedScrollFlingHelper.LJFF = 0;
                linkedScrollFlingHelper.LIZLLL.fling(0, 0, 0, i, 0, 0, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
                linkedScrollFlingHelper.LIZ.invalidate();
                OrderCommonLog.LIZ("LinkedScrollFlingHelper", AFLambdaS303S0000000_7.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
            }
        } else {
            linkedScrollFlingHelper.LIZ();
            linkedScrollFlingHelper.LJ.clear();
            linkedScrollFlingHelper.LJ.addMovement(e);
        }
        if (e.getAction() == 0) {
            LJIIJ("手指按下", true);
        } else if (e.getAction() == 2) {
            TouchHelper touchHelper = this.f;
            TouchHelper.TouchIntent touchIntent = touchHelper.LIZLLL;
            if (touchIntent == TouchHelper.TouchIntent.V_MOVING_UP) {
                C0E2O c0e2o = touchHelper.LIZJ;
                fAbs = Math.abs(c0e2o.LIZIZ - c0e2o.LIZLLL);
            } else if (touchIntent == TouchHelper.TouchIntent.V_MOVING_DOWN) {
                C0E2O c0e2o2 = touchHelper.LIZJ;
                fAbs = -Math.abs(c0e2o2.LIZIZ - c0e2o2.LIZLLL);
            } else {
                fAbs = 0.0f;
            }
            LJ((int) fAbs);
            LJIIJ("移动分发", true);
        } else if (e.getAction() == 1) {
            LJIIJ("手指抬起", true);
        } else {
            zOnTouchEvent = super.onTouchEvent(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("其他 ");
            sb.append(e.getAction());
            LJIIJ(StringBuilderCache.release(sb), zOnTouchEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.com.wid.lin57.BaseLinkedScrollView", "com_bytedance_android_shopping_orderlist_common_widgets_linkedlist_BaseLinkedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(int i) {
        if (i == 0) {
            return;
        }
        this.k.LIZJ(i, getVerticalOffset());
        if (i > 0) {
            boolean zLJIIIIZZ = LJIIIIZZ(this.a);
            boolean zLJIIIIZZ2 = LJIIIIZZ(getGulContainer());
            boolean zLJIIIIZZ3 = LJIIIIZZ(this.d);
            boolean zLJII = LJII(this.d);
            if (zLJIIIIZZ) {
                if (this.a.LIZIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Yata完全展示 && Yata可以上滑]->Yata消费上滑 ");
                    sb.append(i);
                    LJIIIZ(StringBuilderCache.release(sb));
                    this.a.scrollBy(0, i);
                    this.k.onScrollStateChanged(1);
                    return;
                }
                if (!this.a.LIZIZ() && LIZIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[Yata完全展示 && Yata不可以上滑  && Yata需要加载更多]->[启动YataFootRefresh, 容器消费滑动]  ");
                    sb2.append(i);
                    LJIIIZ(StringBuilderCache.release(sb2));
                    getFootRefreshHelper().LJ();
                    scrollBy(0, i);
                    this.k.onScrollStateChanged(3);
                    return;
                }
                if (!this.a.LIZIZ() && !LIZIZ() && getGulContainer().isLoading()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[Yata完全展示 && Yata不可以上滑 && Yata不需要加载更多 && GUL正在加载]->[显示Foot,容器消费滑动]  ");
                    sb3.append(i);
                    LJIIIZ(StringBuilderCache.release(sb3));
                    getFootRefreshHelper().LIZLLL();
                    scrollBy(0, i);
                    getGulContainer().LJ(new ALambdaS838S0100000_7(this, 800));
                    this.k.onScrollStateChanged(3);
                    return;
                }
                if (!this.a.LIZIZ() && !LIZIZ() && getGulContainer().LIZ()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[Yata完全展示 && Yata不可以上滑 && Yata不需要加载更多 && GUL加载完成]->[隐藏Foot，展示GUL，容器消费滑动]  ");
                    sb4.append(i);
                    LJIIIZ(StringBuilderCache.release(sb4));
                    getFootRefreshHelper().LIZJ();
                    getGulContainer().show();
                    scrollBy(0, i);
                    this.k.onScrollStateChanged(3);
                    return;
                }
            }
            if (zLJIIIIZZ3) {
                if (LIZIZ()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[Foot完全展示到底 && Yata需要加载更多]->[启动yataFootRefresh，Foot到底部无消费]  ");
                    sb5.append(i);
                    LJIIIZ(StringBuilderCache.release(sb5));
                    getFootRefreshHelper().LJ();
                    this.g.LIZ();
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("[Foot完全展示到底 && Yata不需要加载更多]->[兜底启动gulFootRefresh，Foot到底部无消费]  ");
                    sb6.append(i);
                    LJIIIZ(StringBuilderCache.release(sb6));
                    getFootRefreshHelper().LIZ();
                    this.g.LIZ();
                }
                this.k.onScrollStateChanged(0);
                return;
            }
            if (zLJII) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("[Foot部分展示]->[容器消费滑动]  ");
                sb7.append(i);
                LJIIIZ(StringBuilderCache.release(sb7));
                scrollBy(0, i);
                this.k.onScrollStateChanged(3);
                return;
            }
            if (zLJIIIIZZ2 && getGulContainer().LIZLLL()) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("[GUL完全展示 && GUL可以上滑]->[GUL消费滑动]  ");
                sb8.append(i);
                LJIIIZ(StringBuilderCache.release(sb8));
                getGulContainer().scrollBy(0, i);
                this.k.onScrollStateChanged(2);
                return;
            }
            if (canScrollVertically(i)) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("[兜底逻辑，容器可以滑动]->[容器消费滑动]  ");
                sb9.append(i);
                LJIIIZ(StringBuilderCache.release(sb9));
                scrollBy(0, i);
                this.k.onScrollStateChanged(3);
                return;
            }
            if (canScrollVertically(i)) {
                return;
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("[兜底逻辑，容器不能滑动]->[无消费]  ");
            sb10.append(i);
            LJIIIZ(StringBuilderCache.release(sb10));
            this.g.LIZ();
            this.k.onScrollStateChanged(0);
            return;
        }
        boolean zLJIIIIZZ4 = LJIIIIZZ(this.a);
        if (LJIIIIZZ(getGulContainer()) && getGulContainer().LIZJ()) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("[GUL完全展示 && GUL可以下滑]->[GUL消费滑动]  ");
            sb11.append(i);
            LJIIIZ(StringBuilderCache.release(sb11));
            getGulContainer().scrollBy(0, i);
            this.k.onScrollStateChanged(2);
            return;
        }
        if (zLJIIIIZZ4 && this.a.LIZ()) {
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("[Yata完全展示 && Yata可以下滑]->[Yata消费滑动]  ");
            sb12.append(i);
            LJIIIZ(StringBuilderCache.release(sb12));
            this.a.scrollBy(0, i);
            this.k.onScrollStateChanged(1);
            return;
        }
        if (canScrollVertically(i)) {
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("[兜底逻辑，容器可以下滑]->[容器消费滑动]  ");
            sb13.append(i);
            LJIIIZ(StringBuilderCache.release(sb13));
            scrollBy(0, i);
            this.k.onScrollStateChanged(3);
            return;
        }
        if (canScrollVertically(i)) {
            return;
        }
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("[兜底逻辑，容器不能滑动]->[无消费]  ");
        sb14.append(i);
        LJIIIZ(StringBuilderCache.release(sb14));
        this.g.LIZ();
        this.k.onScrollStateChanged(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseLinkedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void LJIIJ(final String str, final boolean z) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("BaseLinkedScrollView", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView$logOnTouchEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String str2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTouchEvent(");
                if (z) {
                    str2 = "消费";
                } else {
                    str2 = "不消费";
                }
                sb.append(str2);
                sb.append("  ");
                sb.append(str);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
    }

    public final void LIZ(String tag, InterfaceC362150E1q scrollListener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        this.j.put(tag, scrollListener);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else {
            int i3 = this.h;
            if (i2 > i3) {
                i2 = i3;
            }
        }
        super.scrollTo(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(final int i, final int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        getGulContainer().setGULHeight(getMeasuredHeight());
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("BaseLinkedScrollView", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView.onMeasure.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMeasure  width:");
                sb.append(i);
                sb.append("  height:");
                sb.append(i2);
                return StringBuilderCache.release(sb);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLinkedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        C362080E1j c362080E1j = new C362080E1j(context);
        this.a = c362080E1j;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 803));
        OrderCommonRefreshSloganView orderCommonRefreshSloganView = new OrderCommonRefreshSloganView(context, null, 6);
        this.d = orderCommonRefreshSloganView;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 802));
        this.f = new TouchHelper(context);
        this.g = new LinkedScrollFlingHelper(context, this, new ALambdaS891S0100000_7(this, 430), new ALambdaS838S0100000_7(this, 801));
        this.j = new ConcurrentHashMap<>();
        this.k = new C362130E1o(this);
        Intrinsics.checkNotNull(c362080E1j, "null cannot be cast to non-null type android.view.View");
        addView(c362080E1j, new FrameLayout.LayoutParams(-1, -2));
        addView(orderCommonRefreshSloganView, new FrameLayout.LayoutParams(-1, 0));
        Object gulContainer = getGulContainer();
        Intrinsics.checkNotNull(gulContainer, "null cannot be cast to non-null type android.view.View");
        addView((View) gulContainer, new FrameLayout.LayoutParams(-1, -2));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C362080E1j c362080E1j = this.a;
        Intrinsics.checkNotNull(c362080E1j, "null cannot be cast to non-null type android.view.View");
        int measuredHeight = c362080E1j.getMeasuredHeight();
        int measuredHeight2 = this.d.getMeasuredHeight();
        int measuredHeight3 = getGulContainer().getView().getMeasuredHeight();
        this.a.layout(i, 0, i3, measuredHeight);
        int i5 = measuredHeight + measuredHeight2;
        this.d.layout(i, measuredHeight, i3, i5);
        getGulContainer().getView().layout(i, i5, i3, i5 + measuredHeight3);
        this.h = Math.max(0, ((measuredHeight + measuredHeight3) + measuredHeight2) - getHeight());
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("BaseLinkedScrollView", new ALambdaS1S0103000_7(measuredHeight, measuredHeight2, measuredHeight3, this, 0));
    }
}
