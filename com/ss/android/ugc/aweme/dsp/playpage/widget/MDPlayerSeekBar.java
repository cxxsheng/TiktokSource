package com.ss.android.ugc.aweme.dsp.playpage.widget;

import X.InterfaceC836900WlZ;
import X.InterfaceC836910Wla;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class MDPlayerSeekBar extends AppCompatSeekBar {
    public final AUListenerS205S0100000_20 A;
    public boolean B;
    public boolean a;
    public float b;
    public float c;
    public int d;
    public float e;
    public float f;
    public final Paint g;
    public final Paint h;
    public int i;
    public int j;
    public final Rect k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public Rect f9640m;
    public final RectF n;
    public int o;
    public int p;
    public InterfaceC836900WlZ q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f9641t;
    public final Paint u;
    public final RectF v;
    public float w;
    public float x;
    public float y;
    public final ValueAnimator z;

    public final void setSeekInterceptor(InterfaceC836910Wla interfaceC836910Wla) {
    }

    public final boolean getCanSeek() {
        return this.B;
    }

    public final InterfaceC836900WlZ getForbidSeekHandler() {
        return this.q;
    }

    public final int getRadius() {
        return this.r;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        if (isIndeterminate()) {
            return getIndeterminateDrawable();
        }
        return getProgressDrawable();
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        if (isIndeterminate()) {
            return this.s;
        }
        return super.getProgress();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        this.z.removeUpdateListener(this.A);
        super.onDetachedFromWindow();
    }

    public final void setForbidSeekHandler(InterfaceC836900WlZ interfaceC836900WlZ) {
        this.q = interfaceC836900WlZ;
    }

    public final void setRadius(int i) {
        this.r = i;
    }

    public final void setCanSeek(boolean z) {
        this.B = z;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        super.setProgress(i);
        this.s = RangesKt___RangesKt.coerceIn(i, 0, getMax());
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminate(boolean z) {
        Rect bounds;
        Drawable currentDrawable = getCurrentDrawable();
        if (currentDrawable != null) {
            bounds = currentDrawable.getBounds();
        } else {
            bounds = null;
        }
        super.setIndeterminate(z);
        Drawable currentDrawable2 = getCurrentDrawable();
        if (currentDrawable2 != null && bounds != null) {
            currentDrawable2.setBounds(bounds.left, bounds.top, bounds.right, bounds.bottom);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.n;
        int i = this.r;
        canvas.drawRoundRect(rectF, i, i, this.h);
        int i2 = this.f9641t;
        if (i2 >= 0) {
            RectF rectF2 = this.v;
            rectF2.left = i2 - this.y;
            rectF2.bottom = this.x;
            rectF2.top = this.w;
            rectF2.right = i2;
            canvas.drawRect(rectF2, this.u);
        } else if (i2 == -1) {
            RectF rectF3 = this.v;
            rectF3.left = 0.0f;
            rectF3.bottom = this.x;
            rectF3.top = this.w;
            rectF3.right = 0.0f;
            canvas.drawRect(rectF3, this.u);
            this.f9641t = -2;
        }
        canvas.save();
        float f = this.e;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z && f != Float.MIN_VALUE) {
            canvas.clipRect(this.f9640m);
        }
        super.onDraw(canvas);
        canvas.restore();
        float f2 = this.e;
        if (f2 == 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && f2 != Float.MIN_VALUE) {
            Rect rect = this.k;
            canvas.drawCircle((rect.left + rect.right) / 2, (rect.top + rect.bottom) / 2, UIUtils.dip2Px(getContext(), 1.0f), this.g);
        }
        if (this.f != Float.MIN_VALUE) {
            Rect rect2 = this.l;
            canvas.drawCircle((rect2.left + rect2.right) / 2, (rect2.top + rect2.bottom) / 2, UIUtils.dip2Px(getContext(), 1.0f), this.g);
        }
        if (this.B) {
            Rect bounds = getThumb().getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            int paddingTop = ((bounds.top + bounds.bottom) / 2) + getPaddingTop();
            float paddingLeft = ((bounds.left + bounds.right) / 2) + getPaddingLeft();
            float f3 = paddingTop;
            canvas.drawCircle(paddingLeft, f3, this.p, this.g);
            if (this.a) {
                canvas.drawCircle(paddingLeft, f3, this.o, this.g);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b4  */
    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(final android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.widget.MDPlayerSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MDPlayerSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZJ(int i, int i2) {
        int paddingBottom = (i2 - getPaddingBottom()) - getPaddingTop();
        int paddingTop = getPaddingTop();
        int i3 = this.j;
        int i4 = paddingTop + ((paddingBottom - i3) / 2);
        int i5 = i3 + i4;
        Rect rect = this.k;
        rect.top = i4;
        rect.bottom = i5;
        Rect rect2 = this.l;
        rect2.top = i4;
        rect2.bottom = i5;
        Rect bounds = getThumb().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        int iWidth = bounds.width();
        float f = this.e;
        if (f != Float.MIN_VALUE) {
            float paddingLeft = ((f * ((i - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft()) - (iWidth / 2);
            this.k.left = MathKt__MathJVMKt.roundToInt(paddingLeft);
            this.k.right = MathKt__MathJVMKt.roundToInt(this.i + paddingLeft);
        }
        float f2 = this.f;
        if (f2 != Float.MIN_VALUE) {
            float paddingLeft2 = (f2 * ((i - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft();
            if (paddingLeft2 > i - getPaddingRight()) {
                paddingLeft2 = (i - getPaddingRight()) - this.i;
            }
            this.l.left = MathKt__MathJVMKt.roundToInt(paddingLeft2);
            this.l.right = MathKt__MathJVMKt.roundToInt(this.i + paddingLeft2);
        }
        this.f9640m = new Rect(this.k.left, 0, this.l.right, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDPlayerSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 3;
        this.e = Float.MIN_VALUE;
        this.f = Float.MIN_VALUE;
        Paint paint = new Paint();
        this.g = paint;
        Paint paint2 = new Paint();
        this.h = paint2;
        this.k = new Rect();
        this.l = new Rect();
        this.f9640m = new Rect();
        this.n = new RectF();
        new Rect();
        this.q = new InterfaceC836900WlZ() { // from class: X.0WlY
            public long LIZ;

            @Override // X.InterfaceC836900WlZ
            public final void LIZ() {
                if (this.LIZ == 0) {
                    this.LIZ = System.currentTimeMillis();
                } else if (System.currentTimeMillis() - this.LIZ < PageSessionHandleDelay.DEFAULT) {
                    return;
                }
                this.LIZ = System.currentTimeMillis();
            }
        };
        this.f9641t = -1;
        Paint paint3 = new Paint();
        this.u = paint3;
        this.v = new RectF();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        this.z = valueAnimatorOfInt;
        AUListenerS205S0100000_20 aUListenerS205S0100000_20 = new AUListenerS205S0100000_20(this, NitaOptAB.OPEN_ALL);
        this.A = aUListenerS205S0100000_20;
        this.B = true;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        this.i = (int) UIUtils.dip2Px(context, 2.0f);
        this.j = (int) UIUtils.dip2Px(context, 4.0f);
        this.r = (int) UIUtils.dip2Px(context, 2.0f);
        UIUtils.dip2Px(context, 1.0f);
        this.o = (int) UIUtils.dip2Px(context, 6.0f);
        this.p = (int) UIUtils.dip2Px(context, 6.0f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060727));
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.y = UIUtils.dip2Px(context, 60.0f);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060723));
        valueAnimatorOfInt.setDuration(800L);
        valueAnimatorOfInt.setRepeatMode(1);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(aUListenerS205S0100000_20);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZJ(i, i2);
        int paddingBottom = (i2 - getPaddingBottom()) - getPaddingTop();
        float fDip2Px = UIUtils.dip2Px(getContext(), 3.0f);
        float paddingTop = getPaddingTop() + ((paddingBottom - fDip2Px) / 2);
        this.w = paddingTop;
        this.x = paddingTop + UIUtils.dip2Px(getContext(), 2.0f);
        this.n.left = getPaddingLeft();
        this.n.right = i - getPaddingRight();
        RectF rectF = this.n;
        float f = this.w;
        rectF.top = f;
        rectF.bottom = f + fDip2Px;
    }
}
