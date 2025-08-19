package com.ss.android.ugc.aweme.shortvideo.followingshoot;

import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LineToRectView extends View {
    public final Paint a;
    public float b;
    public boolean c;
    public boolean d;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.fol67.LineToRectView", "com_ss_android_ugc_aweme_shortvideo_followingshoot_LineToRectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.d) {
            if (this.c) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), this.b, this.a);
                return;
            } else {
                canvas.drawRect(0.0f, getHeight() - this.b, getWidth(), getHeight(), this.a);
                return;
            }
        }
        if (this.c) {
            canvas.drawRect(0.0f, getHeight() - this.b, getWidth(), getHeight(), this.a);
        } else {
            canvas.drawRect(0.0f, 0.0f, getWidth(), this.b, this.a);
        }
    }

    public LineToRectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = true;
        this.d = true;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.FILL);
    }

    public final void LIZ(boolean z, boolean z2) {
        ValueAnimator valueAnimatorOfFloat;
        this.c = z;
        this.d = z2;
        if (z2) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, getHeight());
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(getHeight(), 0.0f);
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
        }
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 249));
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b = 0.0f;
    }
}
