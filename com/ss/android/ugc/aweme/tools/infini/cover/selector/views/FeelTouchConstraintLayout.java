package com.ss.android.ugc.aweme.tools.infini.cover.selector.views;

import X.C0SOF;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FeelTouchConstraintLayout extends ConstraintLayout {
    public float a;
    public float b;
    public final int c;
    public final int d;
    public Function1<? super ScrollDirection, Unit> e;

    public final void setOnScrollListener(Function1<? super ScrollDirection, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                float x = event.getX();
                float y = event.getY();
                float f = x - this.a;
                float f2 = y - this.b;
                if (Math.abs(f) > this.d || Math.abs(f2) > this.c) {
                    if (Math.abs(f) > Math.abs(f2)) {
                        if (f > 0.0f) {
                            this.e.invoke(ScrollDirection.SLIDE_RIGHT);
                        } else {
                            this.e.invoke(ScrollDirection.SLIDE_LEFT);
                        }
                    } else if (f2 > 0.0f) {
                        this.e.invoke(ScrollDirection.SLIDE_DOWN);
                    } else {
                        this.e.invoke(ScrollDirection.SLIDE_UP);
                    }
                }
            }
        } else {
            this.a = event.getX();
            this.b = event.getY();
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.e.invoke(ScrollDirection.TOUCH_DOWN);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.sel.vie3.FeelTouchConstraintLayout", "com_ss_android_ugc_aweme_tools_infini_cover_selector_views_FeelTouchConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeelTouchConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeelTouchConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = C0SOF.LIZ(5);
        this.d = C0SOF.LIZ(10);
        this.e = AFLambdaS375S0000000_18.get$arr$(210);
    }
}
