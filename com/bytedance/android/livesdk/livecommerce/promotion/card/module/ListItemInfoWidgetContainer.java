package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import X.C0XNL;
import X.InterfaceC622950OOs;
import X.InterfaceC623140OPl;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ListItemInfoWidgetContainer extends LinearLayout implements InterfaceC623140OPl {
    @Override // X.InterfaceC623140OPl
    public final void LIZ() {
        LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    @Override // X.InterfaceC623140OPl
    public final boolean LIZIZ() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC623140OPl
    public final void hide() {
        if (getVisibility() != 8) {
            setVisibility(8);
        }
    }

    @Override // X.InterfaceC623140OPl
    public final void show() {
        if (getVisibility() != 0) {
            setVisibility(0);
        }
    }

    @Override // X.InterfaceC623140OPl
    public InterfaceC622950OOs getCurrentWidget() {
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ViewKt.getChildren(this));
        if (objFirstOrNull instanceof InterfaceC622950OOs) {
            return (InterfaceC622950OOs) objFirstOrNull;
        }
        return null;
    }

    public final void LIZLLL() {
        List<View> children = ViewKt.getChildren(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (obj instanceof InterfaceC622950OOs) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC622950OOs) it.next()).release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC623140OPl
    public final void LIZJ(InterfaceC622950OOs widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget instanceof View) {
            addView((View) widget, new ViewGroup.LayoutParams(-1, -2));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.mod.ListItemInfoWidgetContainer", "com_bytedance_android_livesdk_livecommerce_promotion_card_module_ListItemInfoWidgetContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemInfoWidgetContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
