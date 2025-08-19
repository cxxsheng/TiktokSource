package com.bytedance.android.livesdk.widget.rollingTextView;

import X.C0XNL;
import X.C1392560mEV;
import X.C1392570mEW;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class RollingTextView extends View {
    public int a;
    public int b;
    public final Paint c;
    public final C1392560mEV d;
    public final ValueAnimator e;
    public final Rect f;
    public final int g;
    public CharSequence h;
    public long i;
    public Interpolator j;
    public int k;

    public final long getAnimationDuration() {
        return this.i;
    }

    public final Interpolator getAnimationInterpolator() {
        return this.j;
    }

    public final CharSequence getText() {
        return this.h;
    }

    public final int getTextColor() {
        return this.k;
    }

    public final char[] getCurrentText() {
        return this.d.LIZ();
    }

    public final float getTextSize() {
        return this.c.getTextSize();
    }

    @Override // android.view.View
    public int getBaseline() {
        Paint.FontMetrics fontMetrics = this.c.getFontMetrics();
        float f = 2;
        float f2 = this.d.LIZLLL / f;
        float f3 = fontMetrics.descent;
        return (int) (f2 + (((f3 - fontMetrics.ascent) / f) - f3));
    }

    public final void setAnimationDuration(long j) {
        this.i = j;
    }

    public final void setAnimationInterpolator(Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        this.j = interpolator;
    }

    public final void setTextSize(float f) {
        LIZIZ(2, f);
    }

    public final void setTextColor(int i) {
        if (this.k != i) {
            this.k = i;
            this.c.setColor(i);
            invalidate();
        }
    }

    public final void setText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        LIZ(text, !TextUtils.isEmpty(this.h));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.rollingTextView.RollingTextView", "com_bytedance_android_livesdk_widget_rollingTextView_RollingTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        float fLIZIZ = this.d.LIZIZ();
        float f3 = this.d.LIZLLL;
        int iWidth = this.f.width();
        int iHeight = this.f.height();
        int i = this.g;
        if ((i & 16) == 16) {
            f = this.f.top + ((iHeight - f3) / 2.0f);
        } else {
            f = 0.0f;
        }
        if ((i & 1) == 1) {
            f2 = this.f.left + ((iWidth - fLIZIZ) / 2.0f);
        } else {
            f2 = 0.0f;
        }
        if ((i & 48) == 48) {
            f = this.f.top;
        }
        if ((i & 80) == 80) {
            f = this.f.top + (iHeight - f3);
        }
        if ((i & 8388611) == 8388611) {
            f2 = this.f.left;
        }
        if ((i & 8388613) == 8388613) {
            f2 = this.f.left + (iWidth - fLIZIZ);
        }
        canvas.translate(f2, f);
        canvas.clipRect(0.0f, 0.0f, fLIZIZ, f3);
        canvas.translate(0.0f, this.d.LJ);
        C1392560mEV c1392560mEV = this.d;
        c1392560mEV.getClass();
        Iterator it = ((ArrayList) c1392560mEV.LIZJ).iterator();
        while (it.hasNext()) {
            C1392570mEW c1392570mEW = (C1392570mEW) it.next();
            c1392570mEW.getClass();
            int iSave = canvas.save();
            Rect clipBounds = canvas.getClipBounds();
            Intrinsics.checkNotNullExpressionValue(clipBounds, "getClipBounds(...)");
            canvas.clipRect(0, clipBounds.top, (int) c1392570mEW.LIZLLL, clipBounds.bottom);
            canvas.drawText(new char[]{c1392570mEW.LJFF}, 0, 1, 0.0f, ((float) c1392570mEW.LJIIIIZZ) - (c1392570mEW.LIZ.LIZLLL * c1392570mEW.LIZJ.getValue()), c1392570mEW.LIZIZ);
            canvas.drawText(new char[]{c1392570mEW.LJ}, 0, 1, 0.0f, (float) c1392570mEW.LJIIIIZZ, c1392570mEW.LIZIZ);
            canvas.restoreToCount(iSave);
            canvas.translate(c1392570mEW.LIZLLL, 0.0f);
        }
        canvas.restore();
    }

    public final void LIZ(CharSequence text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.h = text;
        if (z) {
            this.d.LIZLLL(text);
            final ValueAnimator valueAnimator = this.e;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            valueAnimator.setDuration(this.i);
            valueAnimator.setInterpolator(this.j);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lJG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    valueAnimator.start();
                }
            });
            return;
        }
        this.d.LIZLLL(text);
        this.d.LIZJ();
        requestLayout();
        invalidate();
    }

    public final void LIZIZ(int i, float f) {
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem;
        Context context = getContext();
        if (context == null || (resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = context.getResources()) == null) {
            resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "getSystem(...)");
        }
        this.c.setTextSize(TypedValue.applyDimension(i, f, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics()));
        this.d.LJ();
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = ((int) this.d.LIZIZ()) + getPaddingLeft() + getPaddingRight();
        this.b = ((int) this.d.LIZLLL) + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSize(this.a, i), View.resolveSize(this.b, i2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RollingTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.c = paint;
        this.d = new C1392560mEV(paint);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
        this.e = valueAnimatorOfFloat;
        this.f = new Rect();
        this.g = 8388613;
        this.h = "";
        this.i = 750L;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 123));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0mEX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.d.LIZJ();
            }
        });
        this.j = new LinearInterpolator();
        this.k = ViewCompat.MEASURED_STATE_MASK;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
    }
}
