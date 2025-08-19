package com.ss.android.ugc.aweme.search.visualsearch.ui;

import X.C0XNL;
import X.C850710XIs;
import X.InterfaceC836540Wkz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class VisualSearchResultPanelLayout extends LinearLayout {
    public InterfaceC836540Wkz a;
    public float b;
    public float c;
    public final float d;
    public final int e;
    public int f;

    public final void setSlideListener(InterfaceC836540Wkz slideListener) {
        Intrinsics.checkNotNullParameter(slideListener, "slideListener");
        this.a = slideListener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.VisualSearchResultPanelLayout", "com_ss_android_ugc_aweme_search_visualsearch_ui_VisualSearchResultPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        SlideType slideType;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.b = ev.getX();
            this.c = ev.getY();
            this.f = ev.getPointerId(0);
        } else if (action == 1) {
            int iFindPointerIndex = ev.findPointerIndex(this.f);
            if (iFindPointerIndex != -1) {
                float x = ev.getX(iFindPointerIndex) - this.b;
                float y = ev.getY(iFindPointerIndex) - this.c;
                if (Math.abs(y) < this.e && Math.abs(x) > Math.abs(y) && Math.abs(x) > this.d) {
                    if (x > 0.0f) {
                        slideType = SlideType.RIGHT;
                    } else {
                        slideType = SlideType.LEFT;
                    }
                    InterfaceC836540Wkz interfaceC836540Wkz = this.a;
                    if (interfaceC836540Wkz != null) {
                        interfaceC836540Wkz.LIZ(slideType);
                    }
                }
            }
            this.f = -1;
        } else if (action == 3) {
            this.f = -1;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSearchResultPanelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = C850710XIs.LIZIZ(50);
        this.e = ViewConfiguration.get(context).getScaledTouchSlop() * 3;
        this.f = -1;
    }
}
