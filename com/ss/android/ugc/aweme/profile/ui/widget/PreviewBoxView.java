package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C0L2T;
import X.C0XNL;
import X.C3101012a;
import Y.AUListenerS197S0100000_12;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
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
import com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class PreviewBoxView extends View {

    /* renamed from: m, reason: collision with root package name */
    public static final float f11921m;
    public boolean a;
    public ValueAnimator b;
    public int c;
    public int d;
    public float e;
    public RectF f;
    public float g;
    public int h;
    public int i;
    public float j;
    public int k;
    public C0L2T l;

    static {
        float f;
        if (C3101012a.LIZ) {
            f = 0.7f;
        } else {
            f = 0.5f;
        }
        f11921m = f;
    }

    public Rect getVisibleRect() {
        Rect rect = new Rect();
        RectF rectF = this.f;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        return rect;
    }

    public final void LIZ() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            this.b.cancel();
        }
        float f = this.g;
        float f2 = f11921m;
        if (Math.abs(f - f2) < Float.MIN_NORMAL) {
            return;
        }
        this.g = f2;
        setAlpha(f2);
        C0L2T c0l2t = this.l;
        if (c0l2t != null) {
            c0l2t.LIZ();
        }
    }

    public final void LIZIZ() {
        if (Math.abs(this.g - this.j) >= Float.MIN_NORMAL && !this.a) {
            this.a = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11921m, this.j);
            this.b = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setEvaluator(new FloatEvaluator());
            this.b.setDuration(300L);
            this.b.addUpdateListener(new AUListenerS197S0100000_12(this, 3));
            TimonTransmit.android_animation_Animator_addListener(this.b, new AnimatorListenerAdapter() { // from class: X.0L2S
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    PreviewBoxView previewBoxView = this.a;
                    previewBoxView.g = previewBoxView.j;
                    previewBoxView.a = false;
                }
            });
            this.b.setStartDelay(300L);
            this.b.start();
        }
    }

    public void setTopOffset(int i) {
        this.k = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        canvas.drawColor(this.h);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        if (this.d == 1) {
            canvas.drawOval(this.f, paint);
        } else {
            canvas.drawRect(this.f, paint);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.PreviewBoxView", "com_ss_android_ugc_aweme_profile_ui_widget_PreviewBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PreviewBoxView(Context context, AttributeSet attributeSet) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        super(context, attributeSet);
        this.e = 0.5625f;
        this.j = 0.85f;
        this.k = -1;
        new Paint().setAntiAlias(true);
        this.c = (int) UIUtils.dip2Px(context, 16.0f);
        float f = f11921m;
        this.g = f;
        setAlpha(f);
        if (C3101012a.LIZ) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E1E1E");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#d9161823");
        }
        this.h = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int width = getWidth() - (this.c * 2);
        int i5 = this.i;
        if (i5 > 0 && width > i5) {
            this.c = (getWidth() - i5) / 2;
            width = i5;
        }
        int i6 = (int) (width * this.e);
        int iMax = this.k;
        if (iMax < 0) {
            iMax = Math.max(0, (getHeight() - i6) / 2);
        }
        this.f = new RectF(this.c, iMax, r0 + width, iMax + i6);
    }
}
