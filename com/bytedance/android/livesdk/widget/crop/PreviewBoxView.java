package com.bytedance.android.livesdk.widget.crop;

import X.C0XNL;
import X.C1621630sBy;
import X.C2232351CIs;
import Y.AUListenerS229S0100000_47;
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
import com.bytedance.android.livesdk.widget.crop.PreviewBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class PreviewBoxView extends View {
    public Paint a;
    public boolean b;
    public ValueAnimator c;
    public int d;
    public ShapeType e;
    public float f;
    public RectF g;
    public boolean h;
    public Bitmap i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public int f6954m;
    public Bitmap n;
    public RectF o;

    public enum ShapeType {
        RECTANGLE,
        OVAL,
        ROUND_RECTANGLE
    }

    public Rect getVisibleRect() {
        Rect rect = new Rect();
        RectF rectF = this.g;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        return rect;
    }

    public final void LIZ() {
        int width = (int) ((getWidth() - (this.d * 2)) * this.f);
        int iMax = this.f6954m;
        if (iMax < 0) {
            iMax = Math.max(0, (getHeight() - width) / 2);
        }
        this.g = new RectF(this.d, iMax, r0 + r7, iMax + width);
    }

    public final void LIZIZ() {
        if (Math.abs(this.j - this.k) >= Float.MIN_NORMAL && !this.b) {
            this.b = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.7f, this.k);
            this.c = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setEvaluator(new FloatEvaluator());
            this.c.setDuration(300L);
            this.c.addUpdateListener(new AUListenerS229S0100000_47(this, 1));
            TimonTransmit.android_animation_Animator_addListener(this.c, new AnimatorListenerAdapter() { // from class: X.1CIr
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    PreviewBoxView previewBoxView = this.a;
                    previewBoxView.j = previewBoxView.k;
                    previewBoxView.b = false;
                }
            });
            this.c.setStartDelay(300L);
            this.c.start();
        }
    }

    public void setTopOffset(int i) {
        this.f6954m = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.PreviewBoxView", "com_bytedance_android_livesdk_widget_crop_PreviewBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.g == null) {
            return;
        }
        if (this.i == null) {
            int width = getWidth();
            int height = getHeight();
            RectF rectF = this.g;
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0f0f0f");
            ShapeType shapeType = this.e;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_4444);
            Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas2.drawColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            int[] iArr = C2232351CIs.LIZ;
            int i = iArr[shapeType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        float f = this.l;
                        canvas2.drawRoundRect(rectF, f, f, paint);
                    }
                } else {
                    canvas2.drawOval(rectF, paint);
                }
            } else {
                canvas2.drawRect(rectF, paint);
            }
            if (this.h) {
                paint.setXfermode(null);
                paint.setStrokeWidth(C1621630sBy.LIZJ(1.5f));
                paint.setColor(-1);
                paint.setStyle(Paint.Style.STROKE);
                int i2 = iArr[shapeType.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            float f2 = this.l;
                            canvas2.drawRoundRect(rectF, f2, f2, paint);
                        }
                    } else {
                        canvas2.drawOval(rectF, paint);
                    }
                } else {
                    canvas2.drawRect(rectF, paint);
                }
            }
            if (this.n != null && this.o != null) {
                float fWidth = this.g.width() / 343.0f;
                RectF rectF2 = this.o;
                float f3 = rectF2.left * fWidth;
                float f4 = this.d;
                float f5 = rectF2.top * fWidth;
                float f6 = this.f6954m;
                canvas2.drawBitmap(this.n, (Rect) null, new RectF(f3 + f4, f5 + f6, (rectF2.right * fWidth) + f4, (rectF2.bottom * fWidth) + f6), this.a);
            }
            this.i = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        canvas.drawBitmap(this.i, 0.0f, 0.0f, this.a);
    }

    public PreviewBoxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = ShapeType.RECTANGLE;
        this.f = 0.5625f;
        this.k = 0.85f;
        this.f6954m = -1;
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.d = (int) UIUtils.dip2Px(context, 16.0f);
        this.j = 0.7f;
        setAlpha(0.7f);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
    }
}
