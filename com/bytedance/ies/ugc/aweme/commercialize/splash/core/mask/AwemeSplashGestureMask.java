package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask;

import X.C0XNL;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AwemeSplashGestureMask extends ConstraintLayout {
    public final PointF a;
    public Function2<? super Float, ? super Float, Unit> b;
    public Function2<? super Float, ? super Float, Unit> c;
    public int d;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c = null;
        this.b = null;
    }

    public final void setDefaultClickListener(Function2<? super Float, ? super Float, Unit> clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.c = clickListener;
    }

    public final void setSlideUpListener(Function2<? super Float, ? super Float, Unit> slideUpListener) {
        Intrinsics.checkNotNullParameter(slideUpListener, "slideUpListener");
        this.b = slideUpListener;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        boolean zOnTouchEvent = true;
        if (action != 0) {
            if (action != 1) {
                zOnTouchEvent = super.onTouchEvent(ev);
            } else if (this.a.y - ev.getRawY() > this.d) {
                Function2<? super Float, ? super Float, Unit> function2 = this.b;
                if (function2 != null) {
                    function2.invoke(Float.valueOf(this.a.x), Float.valueOf(this.a.y));
                }
            } else {
                Function2<? super Float, ? super Float, Unit> function22 = this.c;
                if (function22 != null) {
                    function22.invoke(Float.valueOf(ev.getRawY()), Float.valueOf(ev.getRawY()));
                }
            }
        } else {
            this.a.x = ev.getRawX();
            this.a.y = ev.getRawY();
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.mas.awe118", "com_bytedance_ies_ugc_aweme_commercialize_splash_core_mask_AwemeSplashGestureMask_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeSplashGestureMask(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new PointF();
    }
}
