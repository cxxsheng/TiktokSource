package com.bytedance.android.shopping.orderlist.search.widget.linkedlist;

import X.C0E0K;
import X.C0E13;
import X.C0XNL;
import X.C332270Cta;
import X.C362080E1j;
import X.InterfaceC362140E1p;
import android.app.Activity;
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
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchRequestType;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.android.shopping.orderlist.search.widget.gul.OrderSearchResultGULView;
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
public final class OrderSearchResultLinkedScrollView extends BaseLinkedScrollView {
    @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView
    public final boolean LJIIJJI() {
        C0E0K refreshHelper = getRefreshHelper();
        if (refreshHelper == null || !refreshHelper.LIZIZ()) {
            return false;
        }
        return true;
    }

    private final C0E0K getRefreshHelper() {
        OrderSearchResultActivity orderSearchResultActivity;
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = getContext();
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (!(activityLIZ instanceof OrderSearchResultActivity) || (orderSearchResultActivity = (OrderSearchResultActivity) activityLIZ) == null) {
            return null;
        }
        return orderSearchResultActivity.d4();
    }

    private final OrderSearchResultViewModel getViewModel() {
        OrderSearchResultActivity orderSearchResultActivity;
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = getContext();
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (!(activityLIZ instanceof OrderSearchResultActivity) || (orderSearchResultActivity = (OrderSearchResultActivity) activityLIZ) == null) {
            return null;
        }
        return orderSearchResultActivity.j4();
    }

    public final void LJIILLIIL() {
        OrderSearchResultGULView orderSearchResultGULView;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper-onUpScreenFinish", AFLambdaS303S0000000_7.get$arr$(646));
        InterfaceC362140E1p gulContainer = getGulContainer();
        if ((gulContainer instanceof OrderSearchResultGULView) && (orderSearchResultGULView = (OrderSearchResultGULView) gulContainer) != null) {
            orderSearchResultGULView.LJI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC362140E1p LIZLLL() {
        /*
            r3 = this;
            com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel r0 = r3.getViewModel()
            if (r0 == 0) goto L26
            X.0Dzv r0 = r0.b
            if (r0 == 0) goto L26
            com.bytedance.android.shopping.orderlist.search.starter.OrderSearchResultParams r0 = r0.LJ
            if (r0 == 0) goto L26
            boolean r1 = r0.isHideGul()
            r0 = 1
            if (r1 != r0) goto L26
        L15:
            java.lang.String r2 = "getContext(...)"
            if (r0 == 0) goto L28
            X.06RI r1 = new X.06RI
            android.content.Context r0 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r1.<init>(r0)
            return r1
        L26:
            r0 = 0
            goto L15
        L28:
            com.bytedance.android.shopping.orderlist.search.widget.gul.OrderSearchResultGULView r1 = new com.bytedance.android.shopping.orderlist.search.widget.gul.OrderSearchResultGULView
            android.content.Context r0 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.search.widget.linkedlist.OrderSearchResultLinkedScrollView.LIZLLL():X.0E1p");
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.sea.w.lin57.OrderSearchResultLinkedScrollView", "com_bytedance_android_shopping_orderlist_search_widget_linkedlist_OrderSearchResultLinkedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderSearchResultLinkedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView
    public final C0E13 LIZJ(final InterfaceC362140E1p gulContainer, final C362080E1j yataContainer, final OrderCommonRefreshSloganView footContainer) {
        Intrinsics.checkNotNullParameter(gulContainer, "gulContainer");
        Intrinsics.checkNotNullParameter(yataContainer, "yataContainer");
        Intrinsics.checkNotNullParameter(footContainer, "footContainer");
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new BaseLinkedFootHelper(context, this, gulContainer, yataContainer, footContainer) { // from class: X.0E0e
            public final Context LJII;
            public final InterfaceC362140E1p LJIIIIZZ;

            public final C0E0K LJIIIZ() {
                OrderSearchResultActivity orderSearchResultActivity;
                C332270Cta c332270Cta = C332270Cta.LIZ;
                Context context2 = this.LJII;
                c332270Cta.getClass();
                Activity activityLIZ = C332270Cta.LIZ(context2);
                if (!(activityLIZ instanceof OrderSearchResultActivity) || (orderSearchResultActivity = (OrderSearchResultActivity) activityLIZ) == null) {
                    return null;
                }
                return orderSearchResultActivity.d4();
            }

            @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper
            public final void LJI(Function0<Unit> callback) {
                OrderCommonYataPageCallbackImpl orderCommonYataPageCallbackImplLIZ;
                Intrinsics.checkNotNullParameter(callback, "callback");
                C0E0K c0e0kLJIIIZ = LJIIIZ();
                if (c0e0kLJIIIZ != null && (orderCommonYataPageCallbackImplLIZ = c0e0kLJIIIZ.LIZ()) != null) {
                    orderCommonYataPageCallbackImplLIZ.LIZJ.add(callback);
                } else {
                    callback.invoke();
                }
            }

            @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper
            public final void LJII(DownLinkDataResponse resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                C0E0K c0e0kLJIIIZ = LJIIIZ();
                if (c0e0kLJIIIZ != null) {
                    c0e0kLJIIIZ.LIZJ(OrderSearchRequestType.FOOT_REQUEST, resp);
                }
            }

            @Override // com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper
            public final void LJIIIIZZ(Function0 function0, Function1 function1) {
                C0E0K c0e0kLJIIIZ = LJIIIZ();
                if (c0e0kLJIIIZ != null) {
                    c0e0kLJIIIZ.LJIIIZ(OrderSearchRequestType.FOOT_REQUEST, function1, function0);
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
                this.LJII = context;
                this.LJIIIIZZ = gulContainer;
            }
        };
    }
}
