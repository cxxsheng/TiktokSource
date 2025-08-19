package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C04G0;
import X.C0XNL;
import X.C1670090tS8;
import Y.AUListenerS208S0200000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public final class ChapterNonBlock2StepView extends View {
    public int a;
    public String b;
    public String c;
    public boolean d;
    public boolean e;
    public final Paint f;
    public final Paint g;
    public ValueAnimator h;
    public int i;
    public final Drawable j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f12423m;
    public final float n;
    public final float o;
    public final float p;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.h = null;
    }

    public final void setBottomText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.c = text;
        invalidate();
    }

    public final void setCenterText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.b = text;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.sma.ChapterNonBlock2StepView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_smart_ChapterNonBlock2StepView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setState(int i) {
        if (this.a == i) {
            return;
        }
        this.a = i;
        if (i == 1) {
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.h = null;
            LIZ(this, new Ref.IntRef());
        } else {
            ValueAnimator valueAnimator2 = this.h;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.h = null;
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = this.a;
        int i2 = R.color.white;
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (drawable = this.j) != null) {
                    int width = (getWidth() / 2) - (((int) this.l) / 2);
                    int i3 = (int) this.k;
                    int width2 = getWidth() / 2;
                    int i4 = (int) this.l;
                    int i5 = (int) this.k;
                    drawable.setBounds(width, i3, width2 + (i4 / 2) + i5, i4 + i5);
                    drawable.draw(canvas);
                }
            } else {
                this.f.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624ef));
                this.f.setStyle(Paint.Style.STROKE);
                this.f.setStrokeWidth(this.k);
                float f = this.l;
                float f2 = 2;
                canvas.drawCircle(getWidth() / 2.0f, (f / 2.0f) + this.k, f / f2, this.f);
                this.f.setStyle(Paint.Style.FILL);
                float fLIZ = C04G0.LIZ(1.5f);
                float fLIZ2 = C04G0.LIZ(2.0f);
                int i6 = 0;
                do {
                    Paint paint = this.f;
                    int i7 = this.i;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            if (i6 != 0) {
                                if (i6 != 1) {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
                                } else {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624ef);
                                }
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624f1);
                            }
                        } else if (i6 != 0) {
                            if (i6 != 1) {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624f1);
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
                            }
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624ef);
                        }
                    } else if (i6 != 0) {
                        if (i6 != 1) {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624ef);
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624f1);
                        }
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
                    }
                    paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                    canvas.drawCircle((getWidth() / 2.0f) + ((i6 - 1) * ((f2 * fLIZ) + fLIZ2)), (this.l / f2) + this.k, fLIZ, this.f);
                    i6++;
                } while (i6 < 3);
            }
        } else {
            this.f.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624ef));
            this.f.setStyle(Paint.Style.STROKE);
            this.f.setStrokeWidth(this.k);
            float f3 = this.l / 2.0f;
            canvas.drawCircle(getWidth() / 2.0f, this.k + f3, f3, this.f);
            this.f.setStyle(Paint.Style.FILL);
            this.f.setTextSize(this.f12423m);
            Paint.FontMetrics fontMetrics = this.f.getFontMetrics();
            float f4 = fontMetrics.bottom;
            canvas.drawText(this.b, getWidth() / 2.0f, (this.l / 2.0f) + this.k + (((f4 - fontMetrics.top) / 2) - f4), this.f);
        }
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(this.k);
        boolean z = this.d;
        int i8 = R.color.__res_0x7f0615d8;
        if (z) {
            int i9 = this.a;
            if (i9 != 2 && i9 != 1) {
                this.f.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624ef));
            } else {
                this.f.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0615d8));
            }
            float f5 = this.l / 2.0f;
            canvas.drawLine(0.0f, (this.l / 2.0f) + this.k, ((getWidth() / 2.0f) - f5) - this.p, f5 + this.k, this.f);
        }
        if (this.e) {
            Paint paint2 = this.f;
            Resources resources = getResources();
            if (this.a != 2) {
                i8 = R.color.__res_0x7f0624ef;
            }
            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i8));
            float f6 = this.l / 2.0f;
            canvas.drawLine((getWidth() / 2.0f) + f6 + this.p, f6 + this.k, getWidth(), (this.l / 2.0f) + this.k, this.f);
        }
        Paint paint3 = this.f;
        Resources resources2 = getResources();
        if (this.a != 2) {
            i2 = R.color.__res_0x7f0624ef;
        }
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, i2));
        this.f.setStyle(Paint.Style.FILL);
        this.f.setTextSize(this.n);
        canvas.drawText(this.c, getWidth() / 2.0f, (getHeight() / 2.0f) + (this.l / 2.0f) + this.k + this.o, this.f);
    }

    public static final void LIZ(ChapterNonBlock2StepView chapterNonBlock2StepView, Ref.IntRef intRef) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(chapterNonBlock2StepView, intRef, 39));
        valueAnimatorOfFloat.start();
        chapterNonBlock2StepView.h = valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.g.setTextSize(this.n);
        setMeasuredDimension(View.MeasureSpec.getSize(i), (int) (this.l + this.k + this.o + (this.g.getFontMetrics().descent - this.g.getFontMetrics().ascent)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterNonBlock2StepView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "";
        this.c = "";
        this.d = true;
        this.e = true;
        Paint paint = new Paint(1);
        this.f = paint;
        this.g = new Paint(1);
        this.i = -1;
        this.k = C04G0.LIZ(1.0f);
        this.l = C04G0.LIZ(24.0f);
        this.f12423m = C1670090tS8.LIZLLL(Float.valueOf(C04G0.LIZ(12.0f)));
        this.n = C1670090tS8.LIZLLL(Float.valueOf(C04G0.LIZ(13.0f)));
        this.o = C04G0.LIZ(12.0f);
        this.p = C04G0.LIZ(7.0f);
        this.j = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0826c0);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0624ef));
    }
}
