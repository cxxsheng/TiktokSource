package com.bytedance.android.shopping.orderlist.list.widget.linkedlist;

import X.C0E13;
import X.C0XNL;
import X.C362080E1j;
import X.InterfaceC361880E0p;
import X.InterfaceC362140E1p;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper;
import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonRefreshSloganView;
import com.bytedance.android.shopping.orderlist.common.yata.abilities.OrderCommonYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListLinkedScrollView extends BaseLinkedScrollView {
    public InterfaceC361880E0p l;

    /* renamed from: m, reason: collision with root package name */
    public OrderListViewModel f7211m;
    public OrderListGULView n;

    public final OrderListGULView getGulView() {
        return this.n;
    }

    public final InterfaceC361880E0p getRefreshHelper() {
        return this.l;
    }

    @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView
    public final boolean LJIIJJI() {
        InterfaceC361880E0p interfaceC361880E0p = this.l;
        if (interfaceC361880E0p == null || !interfaceC361880E0p.LIZIZ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC362140E1p LIZLLL() {
        /*
            r3 = this;
            com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel r0 = r3.f7211m
            if (r0 == 0) goto L24
            X.0Dzu r0 = r0.b
            if (r0 == 0) goto L24
            com.bytedance.android.shopping.orderlist.list.starter.OrderListParams r0 = r0.LJ
            if (r0 == 0) goto L24
            boolean r1 = r0.isHideGul()
            r0 = 1
            if (r1 != r0) goto L24
        L13:
            java.lang.String r2 = "getContext(...)"
            if (r0 == 0) goto L26
            X.06RI r1 = new X.06RI
            android.content.Context r0 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r1.<init>(r0)
            return r1
        L24:
            r0 = 0
            goto L13
        L26:
            com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView r1 = new com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULView
            android.content.Context r0 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r1.<init>(r0)
            r3.n = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView.LIZLLL():X.0E1p");
    }

    public final void setRefreshHelper(InterfaceC361880E0p interfaceC361880E0p) {
        this.l = interfaceC361880E0p;
    }

    @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.lis.w.lin57.OrderListLinkedScrollView", "com_bytedance_android_shopping_orderlist_list_widget_linkedlist_OrderListLinkedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListLinkedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIILLIIL(OrderListFragment fragment, Integer num) {
        OrderListGULView orderListGULView;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListRefreshHelper-onUpScreenFinish", AFLambdaS303S0000000_7.get$arr$(598));
        InterfaceC362140E1p gulContainer = getGulContainer();
        if ((gulContainer instanceof OrderListGULView) && (orderListGULView = (OrderListGULView) gulContainer) != null) {
            orderListGULView.LJIIIZ(fragment, num);
        }
    }

    @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView
    public final C0E13 LIZJ(final InterfaceC362140E1p gulContainer, final C362080E1j yataContainer, final OrderCommonRefreshSloganView footContainer) {
        Intrinsics.checkNotNullParameter(gulContainer, "gulContainer");
        Intrinsics.checkNotNullParameter(yataContainer, "yataContainer");
        Intrinsics.checkNotNullParameter(footContainer, "footContainer");
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final InterfaceC361880E0p interfaceC361880E0p = this.l;
        final OrderListViewModel orderListViewModel = this.f7211m;
        return new BaseLinkedFootHelper(context, this, gulContainer, yataContainer, footContainer, interfaceC361880E0p, orderListViewModel) { // from class: X.0E0f
            public final InterfaceC362140E1p LJII;
            public final InterfaceC361880E0p LJIIIIZZ;
            public final OrderListViewModel LJIIIZ;

            @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper
            public final void LJII(DownLinkDataResponse resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                InterfaceC361880E0p interfaceC361880E0p2 = this.LJIIIIZZ;
                if (interfaceC361880E0p2 != null) {
                    interfaceC361880E0p2.LIZLLL(OrderListRequestType.FOOT_REQUEST, resp, null);
                }
            }

            @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper
            public final void LJI(Function0<Unit> callback) {
                OrderCommonYataPageCallbackImpl orderCommonYataPageCallbackImplLIZ;
                Intrinsics.checkNotNullParameter(callback, "callback");
                InterfaceC361880E0p interfaceC361880E0p2 = this.LJIIIIZZ;
                if (interfaceC361880E0p2 != null && (orderCommonYataPageCallbackImplLIZ = interfaceC361880E0p2.LIZ()) != null) {
                    orderCommonYataPageCallbackImplLIZ.LIZJ.add(callback);
                } else {
                    callback.invoke();
                }
            }

            @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper
            public final void LJIIIIZZ(Function0 function0, Function1 function1) {
                InterfaceC361880E0p interfaceC361880E0p2;
                C361670Dzu c361670Dzu;
                OrderListViewModel orderListViewModel2 = this.LJIIIZ;
                if ((orderListViewModel2 == null || (c361670Dzu = orderListViewModel2.b) == null || !c361670Dzu.LJIIJJI) && (interfaceC361880E0p2 = this.LJIIIIZZ) != null) {
                    interfaceC361880E0p2.LIZJ(OrderListRequestType.FOOT_REQUEST);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this, gulContainer, yataContainer, footContainer);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "container");
                Intrinsics.checkNotNullParameter(gulContainer, "gulContainer");
                Intrinsics.checkNotNullParameter(yataContainer, "yataContainer");
                Intrinsics.checkNotNullParameter(footContainer, "footContainer");
                this.LJII = gulContainer;
                this.LJIIIIZZ = interfaceC361880E0p;
                this.LJIIIZ = orderListViewModel;
            }
        };
    }
}
