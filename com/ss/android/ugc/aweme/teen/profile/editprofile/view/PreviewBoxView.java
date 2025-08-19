package com.ss.android.ugc.aweme.teen.profile.editprofile.view;

import X.C0L2Q;
import X.C0XNL;
import Y.AUListenerS197S0100000_12;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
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
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.PreviewBoxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class PreviewBoxView extends View {
    public Paint a;
    public boolean b;
    public ValueAnimator c;
    public int d;
    public int e;
    public float f;
    public RectF g;
    public Bitmap h;
    public float i;
    public int j;
    public C0L2Q k;

    public Rect getVisibleRect() {
        Rect rect = new Rect();
        RectF rectF = this.g;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        return rect;
    }

    public final void LIZ() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            this.c.cancel();
        }
        if (Math.abs(this.i - 0.5f) < Float.MIN_NORMAL) {
            return;
        }
        this.i = 0.5f;
        setAlpha(0.5f);
        C0L2Q c0l2q = this.k;
        if (c0l2q != null) {
            c0l2q.LIZ();
        }
    }

    public final void LIZIZ() {
        if (Math.abs(this.i - 0.85f) >= Float.MIN_NORMAL && !this.b) {
            this.b = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.5f, 0.85f);
            this.c = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setEvaluator(new FloatEvaluator());
            this.c.setDuration(300L);
            this.c.addUpdateListener(new AUListenerS197S0100000_12(this, 7));
            TimonTransmit.android_animation_Animator_addListener(this.c, new AnimatorListenerAdapter() { // from class: X.0L2R
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    PreviewBoxView previewBoxView = this.a;
                    previewBoxView.i = 0.85f;
                    previewBoxView.b = false;
                }
            });
            this.c.setStartDelay(300L);
            this.c.start();
        }
    }

    public void setTopOffset(int i) {
        this.j = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.v.PreviewBoxView", "com_ss_android_ugc_aweme_teen_profile_editprofile_view_PreviewBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        if (this.g == null) {
            return;
        }
        if (this.h == null) {
            int width = getWidth();
            int height = getHeight();
            RectF rectF = this.g;
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#d9161823");
            if (this.e == 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_4444);
            Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas2.drawColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            if (z) {
                canvas2.drawOval(rectF, paint);
            } else {
                canvas2.drawRect(rectF, paint);
            }
            this.h = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        canvas.drawBitmap(this.h, 0.0f, 0.0f, this.a);
    }

    public PreviewBoxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = 0.5625f;
        this.j = -1;
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.d = (int) UIUtils.dip2Px(context, 16.0f);
        this.i = 0.5f;
        setAlpha(0.5f);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int width = (int) ((getWidth() - (this.d * 2)) * this.f);
        int iMax = this.j;
        if (iMax < 0) {
            iMax = Math.max(0, (getHeight() - width) / 2);
        }
        this.g = new RectF(this.d, iMax, r0 + r7, iMax + width);
    }
}
