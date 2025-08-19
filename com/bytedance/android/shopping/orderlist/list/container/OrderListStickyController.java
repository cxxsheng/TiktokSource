package com.bytedance.android.shopping.orderlist.list.container;

import X.C0E0M;
import X.C0E11;
import X.C0E62;
import X.C0E6Y;
import X.HandlerC361130Dz2;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.SlcRootView;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView;
import com.bytedance.commerce.base.view.ViewKt;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS37S2000000_7;
import kotlin.jvm.internal.ALambdaS63S2100000_7;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListStickyController {
    public final OrderListFragment LIZ;
    public final YaTaInstance LIZIZ;
    public final LinearLayout LIZJ;
    public final OrderListLinkedScrollView LIZLLL;
    public final C0E11 LJ;
    public boolean LJFF;
    public boolean LJI;
    public Float LJII;

    public final void LIZIZ() {
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.zV().c, "OrderListStickyController-reset", new ALambdaS838S0100000_7(this, 856));
    }

    public final void LIZJ(String str) {
        String key;
        AbsYataEventCenter absYataEventCenterLJIIJJI;
        List<C0E6Y> listLJIJ;
        C0E6Y c0e6y;
        List<C0E6Y> listLJIJ2;
        C0E6Y c0e6y2;
        YaTaInstance yaTaInstance = this.LIZIZ;
        String key2 = null;
        if (yaTaInstance != null && (listLJIJ2 = yaTaInstance.LJIJ("newer_coupon_sticky")) != null && (c0e6y2 = (C0E6Y) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIJ2)) != null) {
            key = c0e6y2.getKey();
        } else {
            key = null;
        }
        YaTaInstance yaTaInstance2 = this.LIZIZ;
        if (yaTaInstance2 != null && (listLJIJ = yaTaInstance2.LJIJ("newer_coupon")) != null && (c0e6y = (C0E6Y) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIJ)) != null) {
            key2 = c0e6y.getKey();
        }
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListStickyController", new ALambdaS37S2000000_7(key2, key, 8));
        YaTaInstance yaTaInstance3 = this.LIZIZ;
        if (yaTaInstance3 != null && (absYataEventCenterLJIIJJI = yaTaInstance3.LJIIJJI()) != null) {
            absYataEventCenterLJIIJJI.LJII(C0E62.LIZIZ.LIZ(this.LIZIZ, null, key, str, null, "OrderListStickyController_postEvent"));
        }
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZ(this.LIZ, 100L, new ALambdaS63S2100000_7(this, key2, str, 0));
    }

    public final void LIZ(C0E0M c0e0m) {
        Float fValueOf;
        View view;
        float fFloatValue;
        Object objLJIIIIZZ;
        Number number;
        Object obj;
        HashMap map;
        ISlcViewManager slcViewManager;
        Map<String, Object> dataCtx;
        if (!this.LIZ.zV().b.LIZLLL) {
            return;
        }
        C0E11 c0e11 = this.LJ;
        Iterator<T> it = ViewKt.getChildren(c0e11.LIZ.getYataRecyclerView()).iterator();
        while (true) {
            fValueOf = null;
            if (it.hasNext()) {
                view = (View) it.next();
                if ((view instanceof SlcRootView) && view != null) {
                    View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) ViewKt.getChildren(view));
                    if (view2 != null && (slcViewManager = SlcViewExtensionsKt.getSlcViewManager(view2)) != null && (dataCtx = slcViewManager.getDataCtx()) != null) {
                        obj = dataCtx.get("data");
                    } else {
                        obj = null;
                    }
                    if ((obj instanceof HashMap) && (map = (HashMap) obj) != null && map.containsKey("is_newer_coupon_sticky")) {
                        new WeakReference(view);
                        break;
                    }
                }
            } else {
                view = null;
                break;
            }
        }
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, c0e11.LIZJ);
            Integer numValueOf = Integer.valueOf(c0e11.LIZJ[1]);
            if (numValueOf != null) {
                C0E11 c0e112 = this.LJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c0e112.LIZIZ, c0e112.LIZJ);
                if (numValueOf.intValue() <= c0e112.LIZJ[1]) {
                    this.LIZJ.setVisibility(0);
                    if (!this.LJI) {
                        this.LJI = true;
                        LIZJ("scrolledTopToTrigger");
                    }
                } else {
                    this.LIZJ.setVisibility(8);
                }
            }
        }
        float fAbs = Math.abs(c0e0m.LIZIZ);
        Float f = this.LJII;
        if (f == null) {
            YaTaInstance yaTaInstance = this.LIZIZ;
            if (yaTaInstance != null) {
                objLJIIIIZZ = yaTaInstance.LJIIIIZZ("newer_coupon_page_count");
            } else {
                objLJIIIIZZ = null;
            }
            if ((objLJIIIIZZ instanceof Number) && (number = (Number) objLJIIIIZZ) != null) {
                fValueOf = Float.valueOf(number.floatValue());
            }
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListStickyController", new ALambdaS832S0100000_1(fValueOf, 42));
            this.LJII = fValueOf;
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 3.0f;
            }
        } else {
            fFloatValue = f.floatValue();
        }
        if (fAbs >= fFloatValue * this.LIZLLL.getHeight() && !this.LJFF) {
            this.LJFF = true;
            LIZJ("scrolledPagesToTrigger");
        }
    }

    public OrderListStickyController(LinearLayout stickyContainer, YaTaInstance yaTaInstance, OrderListFragment fragment, OrderListLinkedScrollView linkedScrollView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(stickyContainer, "stickyContainer");
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        this.LIZ = fragment;
        this.LIZIZ = yaTaInstance;
        this.LIZJ = stickyContainer;
        this.LIZLLL = linkedScrollView;
        this.LJ = new C0E11(this.LIZLLL, this.LIZJ);
    }
}
