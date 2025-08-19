package com.ss.android.ugc.aweme.dsp.playpage.widget;

import X.C04BE;
import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDMarqueeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class MDMarqueeView extends View {
    public Float a;
    public String b;
    public TextPaint c;
    public final Rect d;
    public boolean e;
    public float f;
    public final ValueAnimator g;
    public boolean h;
    public float i;
    public int j;
    public Paint k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f9639m;
    public final C04BE n;
    public boolean o;
    public int p;

    public final float getMBaseLine() {
        return this.i;
    }

    public final String getMContent() {
        return this.b;
    }

    public final float getMCurrentAnimPercent() {
        return this.f;
    }

    public final Paint getMPaintGradient() {
        return this.k;
    }

    public final TextPaint getMTextPaint() {
        return this.c;
    }

    public final Rect getMTextRect() {
        return this.d;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.g.cancel();
        super.onDetachedFromWindow();
    }

    public final void setMBaseLine(float f) {
        this.i = f;
    }

    public final void setMCurrentAnimPercent(float f) {
        this.f = f;
    }

    public final void setMPaintGradient(Paint paint) {
        this.k = paint;
    }

    public final void setMTextPaint(TextPaint textPaint) {
        this.c = textPaint;
    }

    public final void setMarqueeEnable(boolean z) {
        this.o = z;
    }

    public final void setMarqueeRepeatCount(int i) {
        this.f9639m = i;
    }

    public final void setMContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void setTextSize(float f) {
        this.a = Float.valueOf(f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.h) {
            if (getWidth() < this.p) {
                this.e = true;
                if (this.o) {
                    ValueAnimator valueAnimator = this.g;
                    valueAnimator.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 372));
                    TimonTransmit.android_animation_Animator_removeListener(valueAnimator, this.n);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator, this.n);
                    valueAnimator.setDuration(this.b.length() * 400);
                    valueAnimator.setInterpolator(new LinearInterpolator());
                    valueAnimator.setRepeatCount(this.f9639m);
                    valueAnimator.start();
                    this.h = true;
                }
            } else {
                this.g.cancel();
            }
        }
        if (this.e) {
            LIZ(canvas);
            return;
        }
        this.g.cancel();
        float paddingLeft = getPaddingLeft();
        float height = (getHeight() + this.i) / 2.0f;
        String str = this.b;
        TextPaint textPaint = this.c;
        Intrinsics.checkNotNull(textPaint);
        canvas.drawText(str, paddingLeft, height, textPaint);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getX() <= this.p) {
            zOnTouchEvent = super.onTouchEvent(event);
        } else {
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.w.MDMarqueeView", "com_ss_android_ugc_aweme_dsp_playpage_widget_MDMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setText(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        setContentDescription(content);
        this.b = content;
        this.h = false;
        this.e = false;
        this.g.cancel();
        String string = getContentDescription().toString();
        TextPaint textPaint = this.c;
        if (textPaint != null) {
            textPaint.getTextBounds(string, 0, string.length(), this.d);
        }
        Rect rect = this.d;
        this.p = rect.left + rect.width() + getPaddingLeft() + getPaddingRight();
        invalidate();
    }

    public void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipRect(getPaddingLeft(), 0, getWidth() - getPaddingRight(), getHeight());
        float paddingLeft = getPaddingLeft();
        float height = (getHeight() + this.i) / 2.0f;
        canvas.save();
        canvas.translate((-this.f) * (this.d.width() + 100), 0.0f);
        String str = this.b;
        TextPaint textPaint = this.c;
        Intrinsics.checkNotNull(textPaint);
        canvas.drawText(str, paddingLeft, height, textPaint);
        TextPaint textPaint2 = this.c;
        Intrinsics.checkNotNull(textPaint2);
        canvas.drawText(this.b, paddingLeft + this.d.width() + 100, height, textPaint2);
        canvas.restore();
        float width = (getWidth() - this.j) - getPaddingRight();
        float width2 = getWidth() - getPaddingRight();
        float height2 = getHeight();
        Paint paint = this.k;
        Intrinsics.checkNotNull(paint);
        canvas.drawRect(width, 0.0f, width2, height2, paint);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MDMarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            size = Math.min(this.p, size);
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.04BE] */
    public MDMarqueeView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        float f;
        Paint.FontMetrics fontMetrics;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        float f2 = 0.0f;
        this.a = Float.valueOf(0.0f);
        this.b = "";
        this.d = new Rect();
        this.g = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f9639m = -1;
        this.n = new Animator.AnimatorListener() { // from class: X.04BE
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                MDMarqueeView mDMarqueeView = this.a;
                if (mDMarqueeView.f9639m == 0 && mDMarqueeView.h) {
                    int iCeil = ((int) Math.ceil((mDMarqueeView.getMContent().length() * this.a.getWidth()) / this.a.p)) - 3;
                    if (iCeil < 0) {
                        iCeil = 0;
                    }
                    if (this.a.getMContent().length() >= iCeil) {
                        MDMarqueeView mDMarqueeView2 = this.a;
                        mDMarqueeView2.setMContent(StringsKt__StringsKt.replaceRange((CharSequence) mDMarqueeView2.getMContent(), iCeil, this.a.getMContent().length(), (CharSequence) "...").toString());
                    }
                    MDMarqueeView mDMarqueeView3 = this.a;
                    mDMarqueeView3.e = false;
                    mDMarqueeView3.invalidate();
                }
            }
        };
        this.o = true;
        this.a = Float.valueOf(UIUtils.dip2Px(context, 18.0f));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040da4});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            Float f3 = this.a;
            Intrinsics.checkNotNull(f3);
            this.a = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(0, f3.floatValue()));
            typedArrayObtainStyledAttributes.recycle();
        }
        this.c = new TextPaint();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.white);
        this.l = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        TextPaint textPaint = this.c;
        if (textPaint != null) {
            textPaint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        TextPaint textPaint2 = this.c;
        if (textPaint2 != null) {
            textPaint2.setAntiAlias(true);
        }
        TextPaint textPaint3 = this.c;
        if (textPaint3 != null) {
            textPaint3.setFakeBoldText(true);
        }
        TextPaint textPaint4 = this.c;
        if (textPaint4 != null) {
            Float f4 = this.a;
            Intrinsics.checkNotNull(f4, "null cannot be cast to non-null type kotlin.Float");
            textPaint4.setTextSize(f4.floatValue());
        }
        TextPaint textPaint5 = this.c;
        if (textPaint5 != null) {
            textPaint5.setShadowLayer(UIUtils.dip2Px(context, 1.0f), 0.0f, UIUtils.dip2Px(context, 1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06010e));
        }
        TextPaint textPaint6 = this.c;
        if (textPaint6 != null) {
            textPaint6.setLetterSpacing(0.05f);
        }
        TextPaint textPaint7 = this.c;
        if (textPaint7 != null && (fontMetrics = textPaint7.getFontMetrics()) != null) {
            f = fontMetrics.descent;
            f2 = fontMetrics.ascent;
        } else {
            f = 0.0f;
        }
        this.i = -(f + f2);
        this.j = (int) UIUtils.dip2Px(context, 28.0f);
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.k = paint;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        LinearGradient linearGradient = new LinearGradient((getWidth() - this.j) - getPaddingRight(), 0.0f, getWidth() - getPaddingRight(), 0.0f, new int[]{0, this.l}, (float[]) null, Shader.TileMode.REPEAT);
        Paint paint = this.k;
        if (paint != null) {
            paint.setShader(linearGradient);
        }
    }
}
