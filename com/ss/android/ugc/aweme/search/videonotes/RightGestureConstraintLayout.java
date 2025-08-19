package com.ss.android.ugc.aweme.search.videonotes;

import X.C0XNL;
import X.C10747042c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RightGestureConstraintLayout extends ConstraintLayout {
    public float a;
    public float b;
    public Function1<? super Float, Boolean> c;

    public final Function1<Float, Boolean> getOnRightDragging() {
        return this.c;
    }

    public final void setOnRightDragging(Function1<? super Float, Boolean> function1) {
        this.c = function1;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.videonotes.RightGestureConstraintLayout", "com_ss_android_ugc_aweme_search_videonotes_RightGestureConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 0) {
            this.a = ev.getRawX();
            this.b = ev.getRawY();
        }
        float rawX = ev.getRawX() - this.a;
        float rawY = ev.getRawY() - this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onInterceptTouchEvent]: [");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append("], [");
        sb.append(ev.getRawX());
        sb.append(", ");
        sb.append(ev.getRawY());
        sb.append("] diffY[");
        sb.append(ev.getRawY() - this.b);
        sb.append(']');
        C10747042c.LIZ(StringBuilderCache.release(sb));
        if (rawX > rawY) {
            Function1<? super Float, Boolean> function1 = this.c;
            if (function1 != null) {
                zOnInterceptTouchEvent = function1.invoke(Float.valueOf(rawX / getWidth())).booleanValue();
            } else {
                zOnInterceptTouchEvent = false;
            }
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.videonotes.RightGestureConstraintLayout", "com_ss_android_ugc_aweme_search_videonotes_RightGestureConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RightGestureConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setClickable(true);
    }
}
