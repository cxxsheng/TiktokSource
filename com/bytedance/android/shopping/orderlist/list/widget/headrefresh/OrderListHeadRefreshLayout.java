package com.bytedance.android.shopping.orderlist.list.widget.headrefresh;

import X.C0DV5;
import X.C0E2L;
import X.C0XNL;
import X.C337620D5h;
import X.C362170E1s;
import X.C363000E4x;
import X.InterfaceC362180E1t;
import X.InterfaceC362410E2q;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonRefreshSloganView;
import com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper;
import com.bytedance.android.shopping.orderlist.list.widget.headrefresh.OrderListHeadRefreshLayout;
import com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListHeadRefreshLayout extends ViewGroup implements InterfaceC362410E2q {
    public final /* synthetic */ C0DV5 a;
    public OrderCommonRefreshSloganView b;
    public OrderListLinkedScrollView c;
    public final TouchHelper d;
    public InterfaceC362180E1t e;
    public boolean f;
    public MoveState g;

    @Override // X.InterfaceC362410E2q
    public final void LJLLILLLL() {
        this.a.LJLLILLLL();
    }

    @Override // X.InterfaceC362410E2q
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final InterfaceC362180E1t getHeadRefreshHelper() {
        return this.e;
    }

    @Override // android.view.View
    public final void computeScroll() {
        InterfaceC362180E1t interfaceC362180E1t = this.e;
        if (interfaceC362180E1t != null) {
            interfaceC362180E1t.computeScroll();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MoveState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MoveState[] $VALUES;
        public static final MoveState DOWN;
        public static final MoveState IDLE;
        public static final MoveState V_MOVING_CONTENT;
        public static final MoveState V_MOVING_CONTENT_UP_OR_CANCEL;
        public static final MoveState V_MOVING_HEAD;
        public static final MoveState V_MOVING_HEAD_UP_OR_CANCEL;

        public static EnumEntries<MoveState> getEntries() {
            return $ENTRIES;
        }

        public static MoveState[] values() {
            return (MoveState[]) $VALUES.clone();
        }

        static {
            MoveState moveState = new MoveState("IDLE", 0);
            IDLE = moveState;
            MoveState moveState2 = new MoveState("DOWN", 1);
            DOWN = moveState2;
            MoveState moveState3 = new MoveState("V_MOVING_HEAD", 2);
            V_MOVING_HEAD = moveState3;
            MoveState moveState4 = new MoveState("V_MOVING_CONTENT", 3);
            V_MOVING_CONTENT = moveState4;
            MoveState moveState5 = new MoveState("V_MOVING_HEAD_UP_OR_CANCEL", 4);
            V_MOVING_HEAD_UP_OR_CANCEL = moveState5;
            MoveState moveState6 = new MoveState("V_MOVING_CONTENT_UP_OR_CANCEL", 5);
            V_MOVING_CONTENT_UP_OR_CANCEL = moveState6;
            MoveState[] moveStateArr = {moveState, moveState2, moveState3, moveState4, moveState5, moveState6};
            $VALUES = moveStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(moveStateArr);
        }

        public static MoveState valueOf(String str) {
            return (MoveState) Enum.valueOf(MoveState.class, str);
        }

        public MoveState(String str, int i) {
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        OrderCommonRefreshSloganView orderCommonRefreshSloganView;
        super.onFinishInflate();
        View viewLIZJ = C363000E4x.LIZJ(0, this);
        OrderListLinkedScrollView orderListLinkedScrollView = null;
        if (viewLIZJ instanceof OrderCommonRefreshSloganView) {
            orderCommonRefreshSloganView = (OrderCommonRefreshSloganView) viewLIZJ;
        } else {
            orderCommonRefreshSloganView = null;
        }
        this.b = orderCommonRefreshSloganView;
        View viewLIZJ2 = C363000E4x.LIZJ(1, this);
        if (viewLIZJ2 instanceof OrderListLinkedScrollView) {
            orderListLinkedScrollView = (OrderListLinkedScrollView) viewLIZJ2;
        }
        this.c = orderListLinkedScrollView;
    }

    public final void setHeadRefreshHelper(InterfaceC362180E1t interfaceC362180E1t) {
        this.e = interfaceC362180E1t;
    }

    public final void LIZ(String str) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListHeadRefreshLayout", new ALambdaS183S1100000_7(this, str, 25));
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.lis.w.headrefresh.OrderListHeadRefreshLayout", "com_bytedance_android_shopping_orderlist_list_widget_headrefresh_OrderListHeadRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Integer numValueOf;
        InterfaceC362180E1t interfaceC362180E1t;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.f) {
            return super.dispatchTouchEvent(event);
        }
        InterfaceC362180E1t interfaceC362180E1t2 = this.e;
        if (interfaceC362180E1t2 != null && interfaceC362180E1t2.LIZJ()) {
            return true;
        }
        this.d.LIZ(event, new C0E2L() { // from class: X.0E1r
            @Override // X.C0E2L
            public final void onCancel() {
            }

            @Override // X.C0E2L
            public final void onClick() {
            }

            @Override // X.C0E2L
            public final void LJFF() {
                OrderListHeadRefreshLayout orderListHeadRefreshLayout = this.LIZ;
                orderListHeadRefreshLayout.g = OrderListHeadRefreshLayout.MoveState.DOWN;
                orderListHeadRefreshLayout.LIZ("[onDownState]->[下发事件]->[手指处于按下状态]");
            }

            @Override // X.C0E2L
            public final void LIZJ(C0E2J downToMoveInfo, C0E2O moveToMoveInfo) {
                Intrinsics.checkNotNullParameter(downToMoveInfo, "downToMoveInfo");
                Intrinsics.checkNotNullParameter(moveToMoveInfo, "moveToMoveInfo");
            }

            @Override // X.C0E2L
            public final void LIZLLL(C0E2J downToMoveInfo, C0E2O moveToMoveInfo) {
                Intrinsics.checkNotNullParameter(downToMoveInfo, "downToMoveInfo");
                Intrinsics.checkNotNullParameter(moveToMoveInfo, "moveToMoveInfo");
            }

            @Override // X.C0E2L
            public final void LJI(C0E2J downToMoveInfo, C0E2O moveToMoveInfo) {
                Intrinsics.checkNotNullParameter(downToMoveInfo, "downToMoveInfo");
                Intrinsics.checkNotNullParameter(moveToMoveInfo, "moveToMoveInfo");
            }

            @Override // X.C0E2L
            public final void LIZIZ(C0E2J downToMoveInfo, C0E2O moveToMoveInfo) {
                Intrinsics.checkNotNullParameter(downToMoveInfo, "downToMoveInfo");
                Intrinsics.checkNotNullParameter(moveToMoveInfo, "moveToMoveInfo");
                InterfaceC362180E1t headRefreshHelper = this.LIZ.getHeadRefreshHelper();
                if (headRefreshHelper != null && headRefreshHelper.LJI()) {
                    OrderListHeadRefreshLayout orderListHeadRefreshLayout = this.LIZ;
                    orderListHeadRefreshLayout.g = OrderListHeadRefreshLayout.MoveState.V_MOVING_HEAD_UP_OR_CANCEL;
                    orderListHeadRefreshLayout.LIZ("[竖向滑动抬起]->[不下发事件]->[Head可见]");
                } else {
                    OrderListHeadRefreshLayout orderListHeadRefreshLayout2 = this.LIZ;
                    orderListHeadRefreshLayout2.g = OrderListHeadRefreshLayout.MoveState.V_MOVING_CONTENT_UP_OR_CANCEL;
                    orderListHeadRefreshLayout2.LIZ("[竖向滑动抬起]->[下发事件]->[Head不可见]");
                }
            }

            @Override // X.C0E2L
            public final void LJ(C0E2J downToMoveInfo, C0E2O moveToMoveInfo) {
                Intrinsics.checkNotNullParameter(downToMoveInfo, "downToMoveInfo");
                Intrinsics.checkNotNullParameter(moveToMoveInfo, "moveToMoveInfo");
                InterfaceC362180E1t headRefreshHelper = this.LIZ.getHeadRefreshHelper();
                if (headRefreshHelper != null && headRefreshHelper.LJI()) {
                    OrderListHeadRefreshLayout orderListHeadRefreshLayout = this.LIZ;
                    orderListHeadRefreshLayout.g = OrderListHeadRefreshLayout.MoveState.V_MOVING_HEAD;
                    orderListHeadRefreshLayout.LIZ("[上滑]->[不下发事件]->[Head正在展示]->[当前处于Head上拉状态，需要持续响应Move事件，同时需要计算Head的动画效果]");
                } else {
                    OrderListHeadRefreshLayout orderListHeadRefreshLayout2 = this.LIZ;
                    orderListHeadRefreshLayout2.g = OrderListHeadRefreshLayout.MoveState.V_MOVING_CONTENT;
                    orderListHeadRefreshLayout2.LIZ("[上滑]->[下发事件]->[其他情况]->[内容上滑]");
                }
            }

            @Override // X.C0E2L
            public final void LIZ(C0E2J downToMoveInfo, C0E2O moveToMoveInfo) {
                OrderListLinkedScrollView orderListLinkedScrollView;
                Intrinsics.checkNotNullParameter(downToMoveInfo, "downToMoveInfo");
                Intrinsics.checkNotNullParameter(moveToMoveInfo, "moveToMoveInfo");
                InterfaceC362180E1t headRefreshHelper = this.LIZ.getHeadRefreshHelper();
                if (headRefreshHelper != null && headRefreshHelper.LJI()) {
                    OrderListHeadRefreshLayout orderListHeadRefreshLayout = this.LIZ;
                    orderListHeadRefreshLayout.g = OrderListHeadRefreshLayout.MoveState.V_MOVING_HEAD;
                    orderListHeadRefreshLayout.LIZ("[下滑]->[不下发事件]->[Head正在展示]->[当前处于Head下拉状态，需要持续响应Move事件，同时需要计算Head的动画效果]");
                    return;
                }
                OrderListLinkedScrollView orderListLinkedScrollView2 = this.LIZ.c;
                if (orderListLinkedScrollView2 != null && orderListLinkedScrollView2.LJIIIIZZ(orderListLinkedScrollView2.a) && (orderListLinkedScrollView = this.LIZ.c) != null && !orderListLinkedScrollView.a.LIZ()) {
                    OrderListHeadRefreshLayout orderListHeadRefreshLayout2 = this.LIZ;
                    orderListHeadRefreshLayout2.g = OrderListHeadRefreshLayout.MoveState.V_MOVING_HEAD;
                    orderListHeadRefreshLayout2.LIZ("[下滑]->[不下发事件]->[当前Yata完全展示 && Yata无法下滑]->[响应Head下拉]");
                } else {
                    OrderListHeadRefreshLayout orderListHeadRefreshLayout3 = this.LIZ;
                    orderListHeadRefreshLayout3.g = OrderListHeadRefreshLayout.MoveState.V_MOVING_CONTENT;
                    orderListHeadRefreshLayout3.LIZ("[下滑]->[下发事件]->[其他情况]->[内容下滑]");
                }
            }
        });
        MoveState moveState = this.g;
        int[] iArr = C362170E1s.LIZ;
        int i = iArr[moveState.ordinal()];
        if (i != 1) {
            if (i == 2 && (interfaceC362180E1t = this.e) != null) {
                interfaceC362180E1t.LIZLLL();
            }
        } else {
            InterfaceC362180E1t interfaceC362180E1t3 = this.e;
            if (interfaceC362180E1t3 != null) {
                numValueOf = Integer.valueOf(interfaceC362180E1t3.LIZIZ(this.d.LIZJ));
            } else {
                numValueOf = null;
            }
            scrollBy(0, C337620D5h.LJI(numValueOf));
        }
        int i2 = iArr[this.g.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return true;
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListHeadRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C0DV5();
        this.d = new TouchHelper(context);
        this.f = true;
        this.g = MoveState.IDLE;
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        InterfaceC362180E1t interfaceC362180E1t = this.e;
        if (interfaceC362180E1t != null) {
            interfaceC362180E1t.LJFF(i2);
        }
        if (i2 == 0) {
            if (this.g == MoveState.V_MOVING_HEAD_UP_OR_CANCEL) {
                this.g = MoveState.IDLE;
            }
        } else if (i2 > 0) {
            i2 = 0;
        }
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        int measuredHeight2;
        OrderCommonRefreshSloganView orderCommonRefreshSloganView = this.b;
        if (orderCommonRefreshSloganView != null) {
            measuredHeight = orderCommonRefreshSloganView.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        OrderListLinkedScrollView orderListLinkedScrollView = this.c;
        if (orderListLinkedScrollView != null) {
            measuredHeight2 = orderListLinkedScrollView.getMeasuredHeight();
        } else {
            measuredHeight2 = 0;
        }
        OrderCommonRefreshSloganView orderCommonRefreshSloganView2 = this.b;
        if (orderCommonRefreshSloganView2 != null) {
            orderCommonRefreshSloganView2.layout(i, -measuredHeight, i3, 0);
        }
        OrderListLinkedScrollView orderListLinkedScrollView2 = this.c;
        if (orderListLinkedScrollView2 != null) {
            orderListLinkedScrollView2.layout(i, 0, i3, measuredHeight2);
        }
    }
}
