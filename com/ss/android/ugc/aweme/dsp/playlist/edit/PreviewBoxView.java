package com.ss.android.ugc.aweme.dsp.playlist.edit;

import X.C0XNL;
import Y.AUListenerS197S0100000_12;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.playlist.edit.PreviewBoxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class PreviewBoxView extends View {
    public Paint a;
    public boolean b;
    public ValueAnimator c;
    public int d;
    public int e;
    public float f;
    public float g;
    public RectF h;
    public Bitmap i;
    public float j;
    public int k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9626m;
    public int n;

    public final void LIZ() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            Intrinsics.checkNotNull(valueAnimator);
            if (valueAnimator.isStarted()) {
                ValueAnimator valueAnimator2 = this.c;
                Intrinsics.checkNotNull(valueAnimator2);
                valueAnimator2.cancel();
            }
        }
        if (Math.abs(this.j - 0.5f) < Float.MIN_NORMAL) {
            return;
        }
        this.j = 0.5f;
        setAlpha(0.5f);
    }

    public final Rect getVisibleRect() {
        Rect rect = new Rect();
        RectF rectF = this.h;
        Intrinsics.checkNotNull(rectF);
        int i = (int) rectF.left;
        RectF rectF2 = this.h;
        Intrinsics.checkNotNull(rectF2);
        int i2 = (int) rectF2.top;
        RectF rectF3 = this.h;
        Intrinsics.checkNotNull(rectF3);
        int i3 = (int) rectF3.right;
        RectF rectF4 = this.h;
        Intrinsics.checkNotNull(rectF4);
        rect.set(i, i2, i3, (int) rectF4.bottom);
        return rect;
    }

    public final void LIZIZ() {
        if (Math.abs(this.j - this.l) >= Float.MIN_NORMAL && !this.b) {
            this.b = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.5f, this.l);
            this.c = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setEvaluator(new FloatEvaluator());
            }
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.setDuration(300L);
            }
            ValueAnimator valueAnimator2 = this.c;
            if (valueAnimator2 != null) {
                valueAnimator2.addUpdateListener(new AUListenerS197S0100000_12(this, 1));
            }
            ValueAnimator valueAnimator3 = this.c;
            if (valueAnimator3 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.0L2U
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        PreviewBoxView previewBoxView = this.a;
                        previewBoxView.j = previewBoxView.l;
                        previewBoxView.b = false;
                    }
                });
            }
            ValueAnimator valueAnimator4 = this.c;
            if (valueAnimator4 != null) {
                valueAnimator4.setStartDelay(300L);
            }
            ValueAnimator valueAnimator5 = this.c;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.i;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.a);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Integer numValueOf;
        if (configuration != null && (numValueOf = Integer.valueOf(configuration.orientation)) != null && this.n != numValueOf.intValue()) {
            this.n = numValueOf.intValue();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, event, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.edi.PreviewBoxView", "com_ss_android_ugc_aweme_dsp_playlist_edit_PreviewBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewBoxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 0.5625f;
        this.g = 32.0f;
        this.l = 1.0f;
        this.f9626m = -1;
        this.n = 1;
        Paint paint = new Paint();
        this.a = paint;
        Intrinsics.checkNotNull(paint);
        paint.setAntiAlias(true);
        this.d = (int) UIUtils.dip2Px(context, 16.0f);
        this.j = 0.5f;
        setAlpha(0.5f);
        this.n = context.getResources().getConfiguration().orientation;
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0612d5);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int height;
        float f;
        if (z) {
            if (this.n == 1) {
                width = getHeight();
            } else {
                width = getWidth();
            }
            if (this.n == 1) {
                height = getWidth();
            } else {
                height = getHeight();
            }
            if (this.n == 1) {
                f = this.f;
            } else {
                f = 1 / this.f;
            }
            int i5 = height - (this.d * 2);
            int i6 = (int) (i5 * f);
            if (i6 > width) {
                i5 = (int) (width / f);
                this.d = (height - i5) / 2;
                i6 = width;
            }
            int iMax = this.f9626m;
            boolean z2 = false;
            if (iMax < 0) {
                iMax = Math.max(0, (width - i6) / 2);
            }
            if (this.n == 1) {
                this.h = new RectF(this.d, iMax, r0 + i5, iMax + i6);
            } else {
                this.h = new RectF(iMax, this.d, iMax + i6, r0 + i5);
            }
            int width2 = getWidth();
            int height2 = getHeight();
            RectF rectF = this.h;
            int i7 = this.k;
            if (this.e == 1) {
                z2 = true;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width2, height2, Bitmap.Config.ARGB_4444);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawColor(i7);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            if (z2) {
                Intrinsics.checkNotNull(rectF);
                canvas.drawOval(rectF, paint);
            } else {
                Intrinsics.checkNotNull(rectF);
                float f2 = this.g;
                canvas.drawRoundRect(rectF, f2, f2, paint);
            }
            this.i = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            invalidate();
        }
    }
}
