package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.view;

import X.C0XNL;
import X.C1322590kPe;
import X.InterpolatorC836940Wld;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.interpolator.EaseOutInterpolator;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HalfPopupSlider extends View {
    public int A;
    public int B;
    public float C;
    public Animator D;
    public final RectF E;
    public boolean F;
    public Function0<Unit> a;
    public C1322590kPe b;
    public final float c;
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
    public float f9242m;
    public float n;
    public final Lazy o;
    public int p;
    public float q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public final List<Pair<String, Float>> f9243t;
    public final Lazy u;
    public float v;
    public float w;
    public String x;
    public float y;
    public float z;

    public final int getCurrentScale() {
        return this.B;
    }

    public final Function0<Unit> getOnScaleChanged() {
        return this.a;
    }

    private final Pair<Float, Float> getBubbleDrawableSize() {
        return (Pair) this.u.getValue();
    }

    private final Pair<Float, Float> getButtonDrawableHalfSize() {
        return (Pair) this.d.getValue();
    }

    private final List<Float> getSliderScaleCenterXPositions() {
        return (List) this.o.getValue();
    }

    public final int getCurrentOptionValue() {
        int iMax = Math.max(this.B, 0);
        C1322590kPe c1322590kPe = this.b;
        C1322590kPe c1322590kPe2 = null;
        if (c1322590kPe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe = null;
        }
        int iMin = Math.min(iMax, c1322590kPe.LJI.size() - 1);
        C1322590kPe c1322590kPe3 = this.b;
        if (c1322590kPe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
        } else {
            c1322590kPe2 = c1322590kPe3;
        }
        return c1322590kPe2.LJI.get(iMin).LIZ;
    }

    public final void setOnScaleChanged(Function0<Unit> function0) {
        this.a = function0;
    }

    public final float LIZJ(int i) {
        if (i >= 0 && i < getSliderScaleCenterXPositions().size()) {
            return getSliderScaleCenterXPositions().get(i).floatValue();
        }
        return 0.0f;
    }

    public final void LIZIZ(boolean z) {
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
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 4));
        valueAnimatorOfFloat.start();
        this.g = valueAnimatorOfFloat;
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
                        LIZLLL(x, true);
                    }
                    zOnTouchEvent = super.onTouchEvent(event);
                } else {
                    LIZIZ(false);
                    LIZLLL(x, true);
                    LIZ(x, 160L, false);
                }
                zOnTouchEvent = true;
            } else {
                if (this.E.contains(x, y)) {
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    LIZIZ(true);
                    Animator animator = this.D;
                    if (animator != null) {
                        animator.cancel();
                    }
                    LIZLLL(x, true);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.v.HalfPopupSlider", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_fasttimemanager_view_HalfPopupSlider_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSave = canvas.save();
        float f = this.z;
        canvas.scale(f, f, getSliderScaleCenterXPositions().get(0).floatValue(), getBubbleDrawableSize().getSecond().floatValue());
        C1322590kPe c1322590kPe = this.b;
        if (c1322590kPe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe = null;
        }
        Drawable drawable = c1322590kPe.LIZ;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        String str = this.x;
        float f2 = this.w;
        float f3 = this.v;
        C1322590kPe c1322590kPe2 = this.b;
        if (c1322590kPe2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe2 = null;
        }
        canvas.drawText(str, f2, f3, c1322590kPe2.LIZIZ);
        canvas.restoreToCount(iSave);
        C1322590kPe c1322590kPe3 = this.b;
        if (c1322590kPe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe3 = null;
        }
        c1322590kPe3.LJII.draw(canvas);
        int iSave2 = canvas.save();
        canvas.clipRect(0, 0, (int) this.C, this.A);
        C1322590kPe c1322590kPe4 = this.b;
        if (c1322590kPe4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe4 = null;
        }
        c1322590kPe4.LJIIIIZZ.draw(canvas);
        canvas.restoreToCount(iSave2);
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(getSliderScaleCenterXPositions());
        int i = 0;
        for (Object obj : getSliderScaleCenterXPositions()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue = ((Number) obj).floatValue();
            if (i != 0 && i != lastIndex) {
                if (i <= this.B) {
                    float f4 = this.p;
                    float f5 = this.r;
                    C1322590kPe c1322590kPe5 = this.b;
                    if (c1322590kPe5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                        c1322590kPe5 = null;
                    }
                    canvas.drawCircle(fFloatValue, f4, f5, c1322590kPe5.LJIIIZ);
                } else {
                    float f6 = this.p;
                    float f7 = this.r;
                    C1322590kPe c1322590kPe6 = this.b;
                    if (c1322590kPe6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                        c1322590kPe6 = null;
                    }
                    canvas.drawCircle(fFloatValue, f6, f7, c1322590kPe6.LJIIJ);
                }
            }
            i = i2;
        }
        int iSave3 = canvas.save();
        float f8 = this.h;
        canvas.scale(f8, f8, this.C, this.p);
        C1322590kPe c1322590kPe7 = this.b;
        if (c1322590kPe7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe7 = null;
        }
        Drawable drawable2 = c1322590kPe7.LIZJ;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        canvas.restoreToCount(iSave3);
        int i3 = 0;
        for (Pair<String, Float> pair : this.f9243t) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Pair<String, Float> pair2 = pair;
            String first = pair2.getFirst();
            float fFloatValue2 = pair2.getSecond().floatValue();
            if (first.length() > 0) {
                if (i3 == this.B) {
                    float f9 = this.s;
                    C1322590kPe c1322590kPe8 = this.b;
                    if (c1322590kPe8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                        c1322590kPe8 = null;
                    }
                    canvas.drawText(first, fFloatValue2, f9, c1322590kPe8.LIZLLL);
                } else {
                    float f10 = this.s;
                    C1322590kPe c1322590kPe9 = this.b;
                    if (c1322590kPe9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                        c1322590kPe9 = null;
                    }
                    canvas.drawText(first, fFloatValue2, f10, c1322590kPe9.LJ);
                }
            }
            i3 = i4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfPopupSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = UIUtils.dip2Px(context, 3.0f);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 143));
        this.h = 1.0f;
        this.i = 1.0f;
        this.k = new Rect();
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(254));
        this.r = UIUtils.dip2Px(context, 2.0f);
        this.s = UIUtils.dip2Px(context, 140.0f);
        this.f9243t = new ArrayList();
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 142));
        this.x = "";
        this.z = 1.0f;
        this.B = -1;
        this.E = new RectF();
    }

    public final void LIZLLL(float f, boolean z) {
        Rect rect = this.k;
        float fMax = Math.max(rect.left, Math.min(f, rect.right));
        this.C = fMax;
        float fFloatValue = getBubbleDrawableSize().getFirst().floatValue();
        float f2 = fMax - fFloatValue;
        float f3 = fFloatValue + fMax;
        float fFloatValue2 = getBubbleDrawableSize().getSecond().floatValue();
        C1322590kPe c1322590kPe = this.b;
        C1322590kPe c1322590kPe2 = null;
        if (c1322590kPe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe = null;
        }
        Drawable drawable = c1322590kPe.LIZ;
        if (drawable != null) {
            drawable.setBounds((int) f2, 0, (int) f3, (int) fFloatValue2);
        }
        float f4 = fMax - this.k.left;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("x ");
        sb.append(f4);
        sb.append(" minimumDeviation ");
        sb.append(this.c);
        sb.append(" 余数 ");
        sb.append(f4 % this.q);
        sb.append(" 第二个余数 ");
        sb.append((this.c + f4) % this.q);
        StringBuilderCache.release(sb);
        float f5 = this.q;
        float f6 = f4 % f5;
        float f7 = this.c;
        if (f6 <= f7 || (f4 + f7) % f5 <= f7) {
            int i = (int) ((f4 + f7) / f5);
            C1322590kPe c1322590kPe3 = this.b;
            if (c1322590kPe3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                c1322590kPe3 = null;
            }
            int iMax = Math.max(Math.min(i, c1322590kPe3.LJI.size() - 1), 0);
            if (iMax != this.B) {
                this.B = iMax;
                Function0<Unit> function0 = this.a;
                if (function0 != null) {
                    function0.invoke();
                }
                C1322590kPe c1322590kPe4 = this.b;
                if (c1322590kPe4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                    c1322590kPe4 = null;
                }
                this.x = c1322590kPe4.LJI.get(iMax).LIZIZ;
                C1322590kPe c1322590kPe5 = this.b;
                if (c1322590kPe5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                    c1322590kPe5 = null;
                }
                this.y = c1322590kPe5.LJI.get(iMax).LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("刻度发生改变 当前刻度 ");
                sb2.append(this.B);
                sb2.append(" 当前文案 ");
                sb2.append(this.x);
                sb2.append(' ');
                StringBuilderCache.release(sb2);
                if (z) {
                    performHapticFeedback(3);
                }
            }
        }
        this.w = fMax - (this.y / 2);
        float fFloatValue3 = getButtonDrawableHalfSize().getFirst().floatValue();
        float fFloatValue4 = getButtonDrawableHalfSize().getSecond().floatValue();
        float f8 = fMax - fFloatValue3;
        float f9 = fMax + fFloatValue3;
        float f10 = this.p;
        float f11 = f10 - fFloatValue4;
        float f12 = f10 + fFloatValue4;
        C1322590kPe c1322590kPe6 = this.b;
        if (c1322590kPe6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
        } else {
            c1322590kPe2 = c1322590kPe6;
        }
        Drawable drawable2 = c1322590kPe2.LIZJ;
        if (drawable2 != null) {
            drawable2.setBounds((int) f8, (int) f11, (int) f9, (int) f12);
        }
        invalidate();
    }

    public final void LIZ(float f, long j, boolean z) {
        TimeInterpolator interpolatorC836940Wld;
        Animator animator = this.D;
        if (animator != null) {
            animator.cancel();
        }
        Rect rect = this.k;
        float fMax = Math.max(rect.left, Math.min(f, rect.right)) - this.k.left;
        float f2 = this.q;
        int size = (int) (fMax / f2);
        if (fMax % f2 > f2 / 2) {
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
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.C, LIZJ(size));
        if (z) {
            interpolatorC836940Wld = new EaseOutInterpolator();
        } else {
            interpolatorC836940Wld = new InterpolatorC836940Wld(0.3f, 0.0f, 0.9f, 0.6f);
        }
        valueAnimatorOfFloat.setInterpolator(interpolatorC836940Wld);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 3));
        valueAnimatorOfFloat.start();
        this.D = valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        this.A = i2;
        int i6 = (int) this.l;
        int i7 = (int) (i - this.f9242m);
        int i8 = (int) this.n;
        int i9 = (int) (i8 + this.j);
        this.i = i7 - i6;
        this.k.set(i6, i8, i7, i9);
        C1322590kPe c1322590kPe = this.b;
        C1322590kPe c1322590kPe2 = null;
        if (c1322590kPe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe = null;
        }
        c1322590kPe.LJII.setBounds(this.k);
        C1322590kPe c1322590kPe3 = this.b;
        if (c1322590kPe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe3 = null;
        }
        c1322590kPe3.LJIIIIZZ.setBounds(this.k);
        int i10 = (i9 + i8) / 2;
        this.p = i10;
        RectF rectF = this.E;
        float f2 = this.f;
        float f3 = i6 - f2;
        float f4 = i10;
        float f5 = this.e;
        rectF.set(f3, f4 - f5, i7 + f2, f4 + f5);
        getSliderScaleCenterXPositions().clear();
        float f6 = this.k.left;
        float f7 = this.i;
        C1322590kPe c1322590kPe4 = this.b;
        if (c1322590kPe4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe4 = null;
        }
        this.q = f7 / (c1322590kPe4.LJI.size() - 1);
        C1322590kPe c1322590kPe5 = this.b;
        if (c1322590kPe5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe5 = null;
        }
        int size = c1322590kPe5.LJI.size();
        for (int i11 = 0; i11 < size; i11++) {
            getSliderScaleCenterXPositions().add(Float.valueOf(f6));
            f6 += this.q;
        }
        ((ArrayList) this.f9243t).clear();
        C1322590kPe c1322590kPe6 = this.b;
        if (c1322590kPe6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
            c1322590kPe6 = null;
        }
        int size2 = c1322590kPe6.LJI.size();
        for (int i12 = 0; i12 < size2; i12++) {
            C1322590kPe c1322590kPe7 = this.b;
            if (c1322590kPe7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                c1322590kPe7 = null;
            }
            String str = c1322590kPe7.LJI.get(i12).LIZLLL;
            C1322590kPe c1322590kPe8 = this.b;
            if (c1322590kPe8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
                c1322590kPe8 = null;
            }
            float f8 = c1322590kPe8.LJI.get(i12).LJ;
            float fFloatValue = getSliderScaleCenterXPositions().get(i12).floatValue();
            if (str.length() > 0) {
                f = fFloatValue - (f8 / 2);
            } else {
                f = 0.0f;
            }
            ((ArrayList) this.f9243t).add(new Pair(str, Float.valueOf(f)));
        }
        float f9 = 2;
        float fFloatValue2 = (getBubbleDrawableSize().getSecond().floatValue() / f9) - UIUtils.dip2Px(getContext(), 1.5f);
        C1322590kPe c1322590kPe9 = this.b;
        if (c1322590kPe9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sliderConfig");
        } else {
            c1322590kPe2 = c1322590kPe9;
        }
        Paint.FontMetrics fontMetrics = c1322590kPe2.LIZIZ.getFontMetrics();
        this.v = (fFloatValue2 - (fontMetrics.top / f9)) - (fontMetrics.bottom / f9);
        if (this.F) {
            i5 = this.B;
        } else {
            MapModeKtxKt.runOnUiThread(this, 300L, new ALambdaS859S0100000_28(this, 148));
            i5 = 0;
        }
        LIZLLL(LIZJ(i5), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged ");
        sb.append(this.F);
        sb.append(" w ");
        sb.append(i);
        sb.append(" h ");
        sb.append(i2);
        sb.append(" oldw ");
        sb.append(i3);
        sb.append(" oldh ");
        sb.append(i4);
        StringBuilderCache.release(sb);
        this.F = true;
    }
}
