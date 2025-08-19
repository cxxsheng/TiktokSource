package com.bytedance.android.shopping.orderlist.common.controller;

import X.C0E10;
import X.C0E62;
import X.C0E6Y;
import X.C337620D5h;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class OrderBottomBarHandler {
    public final OrderListFragment LIZ;
    public final YaTaInstance LIZIZ;
    public final OrderListLinkedScrollView LIZJ;
    public final LinearLayout LIZLLL;
    public Disposable LJ;
    public boolean LJFF;
    public boolean LJI;
    public C0E10 LJII;

    public final void LIZJ() {
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.zV().c, "OrderBottomBarController-init", new ALambdaS838S0100000_7(this, 760));
    }

    public final void LIZIZ() {
        Object objLJIIIIZZ;
        Map map;
        List<C0E6Y> listLJIJI;
        AbsYataEventCenter absYataEventCenterLJIIJJI;
        if (!this.LJFF) {
            return;
        }
        YaTaInstance yaTaInstance = this.LIZIZ;
        C0E10 c0e10 = null;
        if (yaTaInstance != null && (listLJIJI = yaTaInstance.LJIJI(AFLambdaS359S0000000_7.get$arr$(243))) != null) {
            for (C0E6Y c0e6y : listLJIJI) {
                YaTaInstance yaTaInstance2 = this.LIZIZ;
                if (yaTaInstance2 != null && (absYataEventCenterLJIIJJI = yaTaInstance2.LJIIJJI()) != null) {
                    absYataEventCenterLJIIJJI.LJII(C0E62.LIZIZ.LIZ(this.LIZIZ, null, c0e6y.LJIJJ(), "showBottomBar", null, "handleProtocolReload"));
                }
            }
        }
        if (this.LJII == null) {
            YaTaInstance yaTaInstance3 = this.LIZIZ;
            if (yaTaInstance3 != null) {
                objLJIIIIZZ = yaTaInstance3.LJIIIIZZ("mall_banner_show_config");
            } else {
                objLJIIIIZZ = null;
            }
            if ((objLJIIIIZZ instanceof Map) && (map = (Map) objLJIIIIZZ) != null) {
                c0e10 = new C0E10(C337620D5h.LJIILJJIL(String.valueOf(map.get("not_click_times_for_shield")), 3), C337620D5h.LJIILJJIL(String.valueOf(map.get("shield_num_of_days")), 604800), C337620D5h.LJIILJJIL(String.valueOf(map.get("top_residence_size")), LivePhotoEditExperiments.DEFAULT), C337620D5h.LJIILJJIL(String.valueOf(map.get("top_residence_time")), 3));
            }
            this.LJII = c0e10;
        }
    }

    public final void LIZ(final boolean z) {
        TimonTransmit.android_view_View_post(this.LIZLLL, new Runnable() { // from class: X.0E1B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    this.LIZLLL.animate().setInterpolator(new LinearInterpolator()).setDuration(250L).translationY(-this.LIZLLL.getHeight()).start();
                } else {
                    this.LIZLLL.animate().translationY(0.0f).setDuration(250L).setInterpolator(new LinearInterpolator()).start();
                }
            }
        });
    }

    public OrderBottomBarHandler(LinearLayout barContainer, YaTaInstance yaTaInstance, OrderListFragment fragment, OrderListLinkedScrollView listLinkedScrollView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(listLinkedScrollView, "listLinkedScrollView");
        Intrinsics.checkNotNullParameter(barContainer, "barContainer");
        this.LIZ = fragment;
        this.LIZIZ = yaTaInstance;
        this.LIZJ = listLinkedScrollView;
        this.LIZLLL = barContainer;
        this.LJI = true;
    }
}
