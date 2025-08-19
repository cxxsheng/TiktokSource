package com.ss.android.ugc.aweme.search.component.ui.widget;

import X.C0XNL;
import X.InterfaceC1055103xi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DispatchTouchEventConstraintLayout extends ConstraintLayout {
    public final ArrayList<InterfaceC1055103xi> a;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean zDispatchTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        } catch (IllegalArgumentException e) {
            e = e;
            zDispatchTouchEvent = false;
        }
        try {
            Iterator<InterfaceC1055103xi> it = this.a.iterator();
            while (it.hasNext()) {
                InterfaceC1055103xi next = it.next();
                if (next != null) {
                    next.onDispatchTouchEvent(ev);
                }
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.w.DispatchTouchEventConstraintLayout", "dis2toe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zDispatchTouchEvent;
        }
        return zDispatchTouchEvent;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.w.DispatchTouchEventConstraintLayout", "com_ss_android_ugc_aweme_search_component_ui_widget_DispatchTouchEventConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DispatchTouchEventConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DispatchTouchEventConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
    }
}
