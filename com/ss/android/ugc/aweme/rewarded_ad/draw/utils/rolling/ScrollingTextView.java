package com.ss.android.ugc.aweme.rewarded_ad.draw.utils.rolling;

import X.C0XNL;
import X.C1392530mES;
import X.C1392540mET;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class ScrollingTextView extends View {
    public int a;
    public int b;
    public final Paint c;
    public final C1392530mES d;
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

    public final int getTextColor() {
        return this.k;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.dra3.ut.rolling.ScrollingTextView", "com_ss_android_ugc_aweme_rewarded_ad_draw_utils_rolling_ScrollingTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextSizeDip(float f) {
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem;
        Context context = getContext();
        if (context == null || (resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = context.getResources()) == null) {
            resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "getSystem(...)");
        }
        this.c.setTextSize(TypedValue.applyDimension(1, f, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics()));
        this.d.LIZJ();
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        float fLIZ = this.d.LIZ();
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
            f2 = this.f.left + ((iWidth - fLIZ) / 2.0f);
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
            f2 = this.f.left + (iWidth - fLIZ);
        }
        canvas.translate(f2, f);
        canvas.clipRect(0.0f, 0.0f, fLIZ, f3);
        canvas.translate(0.0f, this.d.LJ);
        C1392530mES c1392530mES = this.d;
        c1392530mES.getClass();
        Iterator it = ((ArrayList) c1392530mES.LIZJ).iterator();
        while (it.hasNext()) {
            C1392540mET c1392540mET = (C1392540mET) it.next();
            c1392540mET.getClass();
            int iSave = canvas.save();
            Rect clipBounds = canvas.getClipBounds();
            Intrinsics.checkNotNullExpressionValue(clipBounds, "getClipBounds(...)");
            canvas.clipRect(0, clipBounds.top, (int) c1392540mET.LIZJ, clipBounds.bottom);
            if (c1392540mET.LJFF.length() == 0) {
                c1392540mET.LIZ(canvas, Character.valueOf(c1392540mET.LJ), (float) c1392540mET.LJIIIIZZ);
            } else {
                c1392540mET.LIZ(canvas, StringsKt___StringsKt.getOrNull(c1392540mET.LJFF, c1392540mET.LJIIIZ + 1), ((float) c1392540mET.LJIIIIZZ) + c1392540mET.LIZ.LIZLLL);
                c1392540mET.LIZ(canvas, StringsKt___StringsKt.getOrNull(c1392540mET.LJFF, c1392540mET.LJIIIZ), (float) c1392540mET.LJIIIIZZ);
            }
            canvas.restoreToCount(iSave);
            canvas.translate(c1392540mET.LIZJ, 0.0f);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = ((int) this.d.LIZ()) + getPaddingLeft() + getPaddingRight();
        this.b = ((int) this.d.LIZLLL) + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSize(this.a, i), View.resolveSize(this.b, i2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
        paint.setTypeface(fontSync == null ? Typeface.DEFAULT : fontSync);
        this.c = paint;
        this.d = new C1392530mES(paint);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
        this.e = valueAnimatorOfFloat;
        this.f = new Rect();
        this.g = 8388613;
        this.h = "";
        this.i = 1000L;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0mEU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Iterator it = ((ArrayList) this.a.d.LIZJ).iterator();
                while (it.hasNext()) {
                    C1392540mET c1392540mET = (C1392540mET) it.next();
                    c1392540mET.LIZLLL = c1392540mET.LJ;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Iterator it = ((ArrayList) this.a.d.LIZJ).iterator();
                while (it.hasNext()) {
                    C1392540mET c1392540mET = (C1392540mET) it.next();
                    c1392540mET.LIZLLL = c1392540mET.LJ;
                }
            }
        });
        this.j = new AccelerateDecelerateInterpolator();
        this.k = ViewCompat.MEASURED_STATE_MASK;
    }

    public final void LIZ(CharSequence text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.h = text;
        if (z) {
            this.d.LIZIZ(text);
            final ValueAnimator valueAnimator = this.e;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            valueAnimator.setDuration(this.i);
            valueAnimator.setInterpolator(this.j);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lJJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    valueAnimator.start();
                }
            });
            return;
        }
        this.d.LIZIZ(text);
        Iterator it = ((ArrayList) this.d.LIZJ).iterator();
        while (it.hasNext()) {
            C1392540mET c1392540mET = (C1392540mET) it.next();
            c1392540mET.LIZLLL = c1392540mET.LJ;
        }
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
    }
}
