package com.ss.android.videoshop.layer.widget;

import X.C21413218kJ;
import X.C836690WlE;
import X.InterfaceC836700WlF;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class SSSeekBar extends View {
    public float a;
    public float b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public float h;
    public float i;
    public final float j;
    public final boolean k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f14114m;
    public boolean n;
    public float o;
    public float p;
    public final Paint q;
    public boolean r;
    public List<C836690WlE> s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC836700WlF f14115t;
    public float u;

    public List<C836690WlE> getMarkList() {
        return this.s;
    }

    public int getProgress() {
        return Math.round(this.a);
    }

    public int getSecondaryProgress() {
        return Math.round(this.b);
    }

    public void setOnSSSeekBarChangeListener(InterfaceC836700WlF interfaceC836700WlF) {
        this.f14115t = interfaceC836700WlF;
    }

    public void setBackgroundProgressColor(int i) {
        this.f = i;
        invalidate();
    }

    public void setHideMarks(boolean z) {
        this.r = z;
        invalidate();
    }

    public void setMarkList(List<C836690WlE> list) {
        this.s = list;
        invalidate();
    }

    public void setProgressColor(int i) {
        this.d = i;
        invalidate();
    }

    public void setProgressHeight(int i) {
        this.c = i;
        invalidate();
    }

    public void setSecondaryProgress(float f) {
        this.b = f;
        invalidate();
    }

    public void setSecondaryProgressColor(int i) {
        this.e = i;
        invalidate();
    }

    public void setThumbColor(int i) {
        this.g = i;
        invalidate();
    }

    public void setThumbRadius(float f) {
        this.h = f;
        invalidate();
    }

    public void setThumbRadiusOnDragging(float f) {
        this.i = f;
        requestLayout();
    }

    public void setProgress(float f) {
        if (this.a == f) {
            return;
        }
        this.a = f;
        InterfaceC836700WlF interfaceC836700WlF = this.f14115t;
        if (interfaceC836700WlF != null) {
            ((C21413218kJ) interfaceC836700WlF).LIZ(f, false);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        SSSeekBar sSSeekBar = this;
        super.onDraw(canvas);
        float paddingTop = (sSSeekBar.getPaddingTop() / 2) + (sSSeekBar.getMeasuredHeight() / 2);
        float f2 = sSSeekBar.c;
        float f3 = f2 - 1.0f;
        float f4 = sSSeekBar.a;
        if (f4 != 0.0f) {
            sSSeekBar.l = ((sSSeekBar.f14114m / 100.0f) * f4) + sSSeekBar.o;
        } else {
            sSSeekBar.l = sSSeekBar.o;
        }
        float f5 = sSSeekBar.b;
        if (f5 != 0.0f) {
            f = ((sSSeekBar.f14114m / 100.0f) * f5) + sSSeekBar.o;
        } else {
            f = sSSeekBar.o;
        }
        sSSeekBar.q.setStrokeWidth(f3);
        sSSeekBar.q.setColor(sSSeekBar.f);
        canvas.drawLine(sSSeekBar.o, paddingTop, sSSeekBar.p, paddingTop, sSSeekBar.q);
        if (sSSeekBar.k) {
            sSSeekBar.LIZ(canvas, sSSeekBar.o, sSSeekBar.p, paddingTop, f3);
        }
        sSSeekBar.q.setStrokeWidth(f3);
        sSSeekBar.q.setColor(sSSeekBar.e);
        canvas.drawLine(sSSeekBar.o, paddingTop, f, paddingTop, sSSeekBar.q);
        if (sSSeekBar.k) {
            float f6 = sSSeekBar.o;
            sSSeekBar = sSSeekBar;
            sSSeekBar.LIZ(canvas, f6, f, paddingTop, f3);
        }
        sSSeekBar.q.setStrokeWidth(f2);
        sSSeekBar.q.setColor(sSSeekBar.d);
        canvas.drawLine(sSSeekBar.o, paddingTop, sSSeekBar.l, paddingTop, sSSeekBar.q);
        if (sSSeekBar.k) {
            sSSeekBar.LIZ(canvas, sSSeekBar.o, sSSeekBar.l, paddingTop, f2);
        }
        List<C836690WlE> list = sSSeekBar.s;
        if (list != null && !list.isEmpty() && !sSSeekBar.r) {
            sSSeekBar.getPaddingTop();
            sSSeekBar.getMeasuredHeight();
            Iterator<C836690WlE> it = sSSeekBar.s.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    sSSeekBar.q.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(sSSeekBar.getContext(), 0));
                }
            }
        }
        if (sSSeekBar.n) {
            sSSeekBar.q.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(sSSeekBar.getContext(), R.color.__res_0x7f0616a3));
            sSSeekBar.q.setStrokeWidth(sSSeekBar.j);
            sSSeekBar.q.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(sSSeekBar.l, paddingTop, sSSeekBar.j, sSSeekBar.q);
        }
        sSSeekBar.q.setStyle(Paint.Style.FILL);
        sSSeekBar.q.setColor(sSSeekBar.g);
        sSSeekBar.q.setStrokeWidth(f2);
        canvas.drawCircle(sSSeekBar.l, paddingTop, sSSeekBar.h, sSSeekBar.q);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x01b7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.layer.widget.SSSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iResolveSize = View.resolveSize(getSuggestedMinimumHeight(), i2);
        int paddingTop = (((int) this.i) * 2) + getPaddingTop() + getPaddingBottom();
        if (iResolveSize < paddingTop) {
            iResolveSize = paddingTop;
        }
        setMeasuredDimension(View.resolveSize(getSuggestedMinimumWidth(), i), iResolveSize);
        this.o = getPaddingLeft() + this.j;
        float measuredWidth = (getMeasuredWidth() - getPaddingRight()) - this.j;
        this.p = measuredWidth;
        this.f14114m = measuredWidth - this.o;
    }

    public SSSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040181, R.attr.__res_0x7f040a47, R.attr.__res_0x7f040b42, R.attr.__res_0x7f040bf8, R.attr.__res_0x7f040dc2, R.attr.__res_0x7f040dc3, R.attr.__res_0x7f040dc4, R.attr.__res_0x7f040e1d}, 0, 0);
        this.g = typedArrayObtainStyledAttributes.getColor(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 15);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 20);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 26);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) UIUtils.dip2Px(context, 2.0f));
        this.d = typedArrayObtainStyledAttributes.getColor(7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0616a2));
        this.e = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0624e2));
        this.f = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0624dd));
        this.k = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.q = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
    }

    public final void LIZ(Canvas canvas, float f, float f2, float f3, float f4) {
        float f5 = f4 / 2.0f;
        this.q.setStrokeWidth(0.0f);
        float f6 = f3 - f5;
        float f7 = f3 + f5;
        canvas.drawArc(new RectF(f - f5, f6, f + f5, f7), 90.0f, 180.0f, true, this.q);
        canvas.drawArc(new RectF(f2 - f5, f6, f2 + f5, f7), -90.0f, 180.0f, true, this.q);
        this.q.setStrokeWidth(f4);
    }
}
