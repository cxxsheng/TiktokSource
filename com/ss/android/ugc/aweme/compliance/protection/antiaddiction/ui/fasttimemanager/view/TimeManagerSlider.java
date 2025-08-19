package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.view;

import X.C0XNL;
import X.C1322580kPd;
import X.InterpolatorC836940Wld;
import Y.AUListenerS204S0100000_19;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TimeManagerSlider extends View {
    public final Lazy A;
    public float B;
    public float C;
    public String D;
    public float E;
    public int F;
    public int G;
    public float H;
    public Animator I;

    /* renamed from: J, reason: collision with root package name */
    public final RectF f9244J;
    public boolean K;
    public C1322580kPd a;
    public final float b;
    public final Lazy c;
    public final Lazy d;
    public float e;
    public float f;
    public Animator g;
    public float h;
    public float i;
    public float j;
    public final Rect k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f9245m;
    public float n;
    public final Lazy o;
    public int p;
    public float q;
    public final Lazy r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public final float f9246t;
    public final float u;
    public final float v;
    public final Lazy w;
    public final float x;
    public final List<Pair<String, Float>> y;
    public final Lazy z;

    public final int getCurrentScale() {
        return this.G;
    }

    private final Drawable getBubbleDrawable() {
        return (Drawable) this.z.getValue();
    }

    private final Pair<Float, Float> getBubbleDrawableSize() {
        return (Pair) this.A.getValue();
    }

    private final Drawable getButtonDrawable() {
        return (Drawable) this.c.getValue();
    }

    private final Pair<Float, Float> getButtonDrawableHalfSize() {
        return (Pair) this.d.getValue();
    }

    private final List<Float> getSliderScaleCenterXPositions() {
        return (List) this.o.getValue();
    }

    private final Paint getSliderScalePaint() {
        return (Paint) this.w.getValue();
    }

    private final List<RectF> getSliderScalePositionRectFs() {
        return (List) this.r.getValue();
    }

    public final float LIZIZ(int i) {
        if (i >= 0 && i < getSliderScaleCenterXPositions().size()) {
            return getSliderScaleCenterXPositions().get(i).floatValue();
        }
        return 0.0f;
    }

    public final void LIZ(boolean z) {
        float f;
        Animator animator = this.g;
        if (animator != null) {
            animator.cancel();
        }
        if (z) {
            f = 1.1f;
        } else {
            f = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.h, f);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.3f, 0.0f, 0.9f, 0.6f));
        valueAnimatorOfFloat.setDuration(160L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 6));
        valueAnimatorOfFloat.start();
        this.g = valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Drawable bubbleDrawable = getBubbleDrawable();
        if (bubbleDrawable != null) {
            bubbleDrawable.draw(canvas);
        }
        String str = this.D;
        float f = this.C;
        float f2 = this.B;
        C1322580kPd c1322580kPd = this.a;
        if (c1322580kPd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322580kPd = null;
        }
        canvas.drawText(str, f, f2, c1322580kPd.LJ);
        C1322580kPd c1322580kPd2 = this.a;
        if (c1322580kPd2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322580kPd2 = null;
        }
        c1322580kPd2.LIZJ.draw(canvas);
        int iSave = canvas.save();
        canvas.clipRect(0, 0, (int) this.H, this.F);
        C1322580kPd c1322580kPd3 = this.a;
        if (c1322580kPd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322580kPd3 = null;
        }
        c1322580kPd3.LIZLLL.draw(canvas);
        canvas.restoreToCount(iSave);
        for (RectF rectF : getSliderScalePositionRectFs()) {
            float f3 = this.s;
            canvas.drawRoundRect(rectF, f3, f3, getSliderScalePaint());
        }
        int iSave2 = canvas.save();
        float f4 = this.h;
        canvas.scale(f4, f4, this.H, this.p);
        Drawable buttonDrawable = getButtonDrawable();
        if (buttonDrawable != null) {
            buttonDrawable.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
        for (Pair<String, Float> pair : this.y) {
            String first = pair.getFirst();
            float fFloatValue = pair.getSecond().floatValue();
            float f5 = this.x;
            C1322580kPd c1322580kPd4 = this.a;
            if (c1322580kPd4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                c1322580kPd4 = null;
            }
            canvas.drawText(first, fFloatValue, f5, c1322580kPd4.LJFF);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = false;
        if (isEnabled()) {
            float x = event.getX();
            float y = event.getY();
            int actionMasked = event.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        LIZJ(x, true);
                    }
                    zOnTouchEvent = super.onTouchEvent(event);
                } else {
                    LIZ(false);
                    LIZJ(x, true);
                    Animator animator = this.I;
                    if (animator != null) {
                        animator.cancel();
                    }
                    Rect rect = this.k;
                    float fMax = Math.max(rect.left, Math.min(x, rect.right)) - this.k.left;
                    float f = this.q;
                    int size = (int) (fMax / f);
                    if (fMax % f > f / 2) {
                        size++;
                    }
                    if (size < 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("松手后，计算 target 刻度异常 ");
                        sb.append(0);
                        StringBuilderCache.release(sb);
                        size = 0;
                    } else if (size >= getSliderScaleCenterXPositions().size()) {
                        size = getSliderScaleCenterXPositions().size() - 1;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("松手后，计算 target 刻度异常 ");
                        sb2.append(size);
                        StringBuilderCache.release(sb2);
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.H, LIZIZ(size));
                    valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.3f, 0.0f, 0.9f, 0.6f));
                    valueAnimatorOfFloat.setDuration(160L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS204S0100000_19(this, 5));
                    valueAnimatorOfFloat.start();
                    this.I = valueAnimatorOfFloat;
                }
                zOnTouchEvent = true;
            } else {
                if (this.f9244J.contains(x, y)) {
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    LIZ(true);
                    Animator animator2 = this.I;
                    if (animator2 != null) {
                        animator2.cancel();
                    }
                    LIZJ(x, true);
                    zOnTouchEvent = true;
                }
                zOnTouchEvent = super.onTouchEvent(event);
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.v.TimeManagerSlider", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_fasttimemanager_view_TimeManagerSlider_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeManagerSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = UIUtils.dip2Px(context, 3.0f);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(context, 304));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 145));
        this.h = 1.0f;
        this.i = 1.0f;
        this.k = new Rect();
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(255));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(154));
        this.s = UIUtils.dip2Px(context, 1.0f);
        this.f9246t = UIUtils.dip2Px(context, 3.0f);
        this.u = UIUtils.dip2Px(context, 6.0f);
        this.v = UIUtils.dip2Px(context, 1.0f);
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(256));
        this.x = UIUtils.dip2Px(context, 140.0f);
        this.y = new ArrayList();
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(context, 303));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 144));
        this.D = "";
        this.G = -1;
        this.f9244J = new RectF();
    }

    public final void LIZJ(float f, boolean z) {
        Rect rect = this.k;
        float fMax = Math.max(rect.left, Math.min(f, rect.right));
        this.H = fMax;
        float fFloatValue = getBubbleDrawableSize().getFirst().floatValue();
        float f2 = fMax - fFloatValue;
        float f3 = fFloatValue + fMax;
        float fFloatValue2 = getBubbleDrawableSize().getSecond().floatValue();
        Drawable bubbleDrawable = getBubbleDrawable();
        if (bubbleDrawable != null) {
            bubbleDrawable.setBounds((int) f2, 0, (int) f3, (int) fFloatValue2);
        }
        float f4 = fMax - this.k.left;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("x ");
        sb.append(f4);
        sb.append(" minimumDeviation ");
        sb.append(this.b);
        sb.append(" 余数 ");
        sb.append(f4 % this.q);
        sb.append(" 第二个余数 ");
        sb.append((this.b + f4) % this.q);
        StringBuilderCache.release(sb);
        float f5 = this.q;
        float f6 = f4 % f5;
        float f7 = this.b;
        if (f6 <= f7 || (f4 + f7) % f5 <= f7) {
            int i = (int) ((f4 + f7) / f5);
            C1322580kPd c1322580kPd = this.a;
            C1322580kPd c1322580kPd2 = null;
            if (c1322580kPd == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                c1322580kPd = null;
            }
            int iMax = Math.max(Math.min(i, c1322580kPd.LIZ.size() - 1), 0);
            if (iMax != this.G) {
                this.G = iMax;
                C1322580kPd c1322580kPd3 = this.a;
                if (c1322580kPd3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                    c1322580kPd3 = null;
                }
                this.D = c1322580kPd3.LIZ.get(iMax).LIZJ;
                C1322580kPd c1322580kPd4 = this.a;
                if (c1322580kPd4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                } else {
                    c1322580kPd2 = c1322580kPd4;
                }
                this.E = c1322580kPd2.LIZ.get(iMax).LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("刻度发生改变 当前刻度 ");
                sb2.append(this.G);
                sb2.append(" 当前文案 ");
                sb2.append(this.D);
                sb2.append(' ');
                StringBuilderCache.release(sb2);
                if (z) {
                    performHapticFeedback(3);
                }
            }
        }
        this.C = fMax - (this.E / 2);
        float fFloatValue3 = getButtonDrawableHalfSize().getFirst().floatValue();
        float fFloatValue4 = getButtonDrawableHalfSize().getSecond().floatValue();
        float f8 = fMax - fFloatValue3;
        float f9 = fMax + fFloatValue3;
        float f10 = this.p;
        float f11 = f10 - fFloatValue4;
        float f12 = f10 + fFloatValue4;
        Drawable buttonDrawable = getButtonDrawable();
        if (buttonDrawable != null) {
            buttonDrawable.setBounds((int) f8, (int) f11, (int) f9, (int) f12);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        float f;
        float f2;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.a == null) {
            this.a = new C1322580kPd(CollectionsKt__CollectionsKt.emptyList(), 0, new GradientDrawable(), new GradientDrawable(), new TextPaint(), new TextPaint());
        }
        this.F = i2;
        int i7 = (int) this.l;
        int i8 = (int) (i - this.f9245m);
        int i9 = (int) this.n;
        int i10 = (int) (i9 + this.j);
        this.i = i8 - i7;
        this.k.set(i7, i9, i8, i10);
        C1322580kPd c1322580kPd = this.a;
        C1322580kPd c1322580kPd2 = null;
        if (c1322580kPd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322580kPd = null;
        }
        c1322580kPd.LIZJ.setBounds(this.k);
        C1322580kPd c1322580kPd3 = this.a;
        if (c1322580kPd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322580kPd3 = null;
        }
        c1322580kPd3.LIZLLL.setBounds(this.k);
        int i11 = (i10 + i9) / 2;
        this.p = i11;
        RectF rectF = this.f9244J;
        float f3 = this.f;
        float f4 = i7 - f3;
        float f5 = i11;
        float f6 = this.e;
        rectF.set(f4, f5 - f6, i8 + f3, f5 + f6);
        getSliderScaleCenterXPositions().clear();
        getSliderScalePositionRectFs().clear();
        float f7 = this.k.left;
        float f8 = this.i;
        C1322580kPd c1322580kPd4 = this.a;
        if (c1322580kPd4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322580kPd4 = null;
        }
        this.q = f8 / (c1322580kPd4.LIZ.size() - 1);
        C1322580kPd c1322580kPd5 = this.a;
        if (c1322580kPd5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322580kPd5 = null;
        }
        int size = c1322580kPd5.LIZ.size();
        for (int i12 = 0; i12 < size; i12++) {
            getSliderScaleCenterXPositions().add(Float.valueOf(f7));
            f7 += this.q;
        }
        int size2 = getSliderScaleCenterXPositions().size();
        for (int i13 = 0; i13 < size2; i13++) {
            if (i13 != 0 && i13 != getSliderScaleCenterXPositions().size() - 1) {
                float fFloatValue = getSliderScaleCenterXPositions().get(i13).floatValue();
                RectF rectF2 = new RectF();
                float f9 = this.v;
                float f10 = fFloatValue - f9;
                float f11 = fFloatValue + f9;
                if (i13 % 2 == 0) {
                    i6 = this.p;
                    f = i6;
                    f2 = this.u;
                } else {
                    i6 = this.p;
                    f = i6;
                    f2 = this.f9246t;
                }
                rectF2.set(f10, f - f2, f11, i6 + f2);
                getSliderScalePositionRectFs().add(rectF2);
            }
        }
        ((ArrayList) this.y).clear();
        C1322580kPd c1322580kPd6 = this.a;
        if (c1322580kPd6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322580kPd6 = null;
        }
        int size3 = c1322580kPd6.LIZ.size();
        for (int i14 = 0; i14 < size3; i14++) {
            C1322580kPd c1322580kPd7 = this.a;
            if (c1322580kPd7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                c1322580kPd7 = null;
            }
            float f12 = c1322580kPd7.LIZ.get(i14).LIZIZ;
            C1322580kPd c1322580kPd8 = this.a;
            if (c1322580kPd8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                c1322580kPd8 = null;
            }
            String str = c1322580kPd8.LIZ.get(i14).LIZ;
            if (f12 != 0.0f) {
                ((ArrayList) this.y).add(new Pair(str, Float.valueOf(getSliderScaleCenterXPositions().get(i14).floatValue() - (f12 / 2))));
            }
        }
        float f13 = 2;
        float fFloatValue2 = (getBubbleDrawableSize().getSecond().floatValue() / f13) - UIUtils.dip2Px(getContext(), 1.5f);
        C1322580kPd c1322580kPd9 = this.a;
        if (c1322580kPd9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322580kPd9 = null;
        }
        Paint.FontMetrics fontMetrics = c1322580kPd9.LJ.getFontMetrics();
        this.B = (fFloatValue2 - (fontMetrics.top / f13)) - (fontMetrics.bottom / f13);
        if (this.K) {
            i5 = this.G;
        } else {
            C1322580kPd c1322580kPd10 = this.a;
            if (c1322580kPd10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            } else {
                c1322580kPd2 = c1322580kPd10;
            }
            i5 = c1322580kPd2.LIZIZ;
        }
        LIZJ(LIZIZ(i5), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged ");
        sb.append(this.K);
        sb.append(" w ");
        sb.append(i);
        sb.append(" h ");
        sb.append(i2);
        sb.append(" oldw ");
        sb.append(i3);
        sb.append(" oldh ");
        sb.append(i4);
        StringBuilderCache.release(sb);
        this.K = true;
    }
}
