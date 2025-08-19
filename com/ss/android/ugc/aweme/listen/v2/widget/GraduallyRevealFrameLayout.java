package com.ss.android.ugc.aweme.listen.v2.widget;

import X.C0XNL;
import X.C565650M0i;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class GraduallyRevealFrameLayout extends FrameLayout {
    public float a;

    public final float getDrawPercent() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight() * this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.GraduallyRevealFrameLayout", "com_ss_android_ugc_aweme_listen_v2_widget_GraduallyRevealFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDrawPercent(float f) {
        this.a = f;
        invalidate();
        Drawable background = getBackground();
        if (background != null) {
            background.setLevel((int) (f * 10000));
        }
        Drawable background2 = getBackground();
        Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.listen.v2.widget.SkylightBGDrawable");
        SkylightBGDrawable skylightBGDrawable = (SkylightBGDrawable) background2;
        skylightBGDrawable.c = this.a;
        skylightBGDrawable.invalidateSelf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraduallyRevealFrameLayout(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable background = getBackground();
        if (background != null) {
            if (C565650M0i.LIZIZ()) {
                i = 16;
            } else {
                i = 24;
            }
            setBackground(new SkylightBGDrawable(background, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
    }
}
