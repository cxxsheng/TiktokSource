package com.ss.android.ugc.aweme.common.widget.datepicker;

import X.C0X4H;
import X.C0X4L;
import X.C0X4M;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes14.dex */
public class NumberPicker extends View {
    public Rect A;
    public int B;
    public int C;
    public Scroller D;
    public Scroller E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f9224J;
    public int K;
    public int L;
    public boolean M;
    public VelocityTracker N;

    /* renamed from: O, reason: collision with root package name */
    public C0X4L f9225O;
    public C0X4M P;
    public final Set<String> Q;
    public int R;
    public final float S;
    public String[] T;
    public String U;
    public int a;
    public int b;
    public TextPaint c;
    public TextPaint d;
    public TextPaint e;
    public Paint f;
    public Rect g;
    public C0X4H[] h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f9226m;
    public int n;
    public int o;
    public int p;
    public float q;
    public float r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public String f9227t;
    public int u;
    public float v;
    public int[] w;
    public int x;
    public int y;
    public RectF z;
    public static final int V = Color.rgb(0, 150, 136);
    public static final int W = Color.rgb(0, 150, 136);
    public static final int H0 = Color.rgb(255, 255, 255);

    public int getCurrentNumber() {
        return this.p;
    }

    public final void LIZ() {
        if (this.E.isFinished()) {
            this.I = 0;
            int iRound = (this.i + (Math.round((this.h[0].LIZIZ - this.i) / this.L) * this.L)) - this.h[0].LIZIZ;
            if (iRound != 0) {
                this.E.startScroll(0, 0, 0, iRound, 300);
            }
        }
    }

    public void LIZLLL() {
        int i = 0;
        while (true) {
            C0X4H[] c0x4hArr = this.h;
            if (i < c0x4hArr.length) {
                C0X4H c0x4h = new C0X4H((this.x - 3) + i, this.i + (this.L * i));
                int i2 = c0x4h.LIZ;
                int[] iArr = this.w;
                if (i2 > iArr.length - 1) {
                    c0x4h.LIZ = i2 - iArr.length;
                } else if (i2 < 0) {
                    c0x4h.LIZ = i2 + iArr.length;
                }
                c0x4hArr[i] = c0x4h;
                i++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        Scroller scroller = this.D;
        if (scroller != null && scroller.isFinished()) {
            LJ(0);
            scroller = this.E;
            if (scroller.isFinished()) {
                return;
            }
        }
        scroller.computeScrollOffset();
        int currY = scroller.getCurrY();
        this.f9224J = currY;
        int i = currY - this.I;
        this.K = i;
        LIZIZ(i);
        invalidate();
        this.I = this.f9224J;
    }

    public final void LJIIIIZZ() {
        int i;
        int i2 = this.n;
        if (i2 >= 0 && (i = this.o) >= 0) {
            if (i2 > i) {
                this.o = i2;
            }
            if (this.p < i2) {
                this.p = i2;
            }
            int i3 = this.p;
            int i4 = this.o;
            if (i3 > i4) {
                this.p = i4;
            }
            String[] strArr = this.T;
            if (strArr != null) {
                this.w = new int[strArr.length];
            } else {
                this.w = new int[(i4 - i2) + 1];
            }
            int i5 = 0;
            while (true) {
                int[] iArr = this.w;
                if (i5 < iArr.length) {
                    iArr[i5] = this.n + i5;
                    i5++;
                } else {
                    this.x = this.p - this.n;
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("number can not be negative");
        }
    }

    public final void LIZJ() {
        TextPaint textPaint = new TextPaint();
        this.c = textPaint;
        textPaint.setTextSize(this.f9226m);
        this.c.setColor(this.k);
        this.c.setFlags(1);
        this.c.setTextAlign(Paint.Align.CENTER);
        TextPaint textPaint2 = new TextPaint(this.c);
        this.e = textPaint2;
        textPaint2.setColor(Color.argb((int) (Color.alpha(this.k) * 0.3f), Color.red(this.k), Color.green(this.k), Color.blue(this.k)));
        TextPaint textPaint3 = new TextPaint();
        this.d = textPaint3;
        textPaint3.setTextSize(this.v);
        this.d.setColor(this.u);
        this.d.setFlags(1);
        this.d.setTextAlign(Paint.Align.LEFT);
        Paint paint = new Paint();
        this.f = paint;
        paint.setColor(this.l);
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(this.q);
    }

    public void setNumberFormat(String str) {
        this.U = str;
    }

    @Override // android.view.View
    public void setSoundEffectsEnabled(boolean z) {
        super.setSoundEffectsEnabled(z);
    }

    public final void LJ(int i) {
        if (this.B == i) {
            return;
        }
        this.B = i;
        C0X4L c0x4l = this.f9225O;
        if (c0x4l != null) {
            c0x4l.LLLL(i);
        }
    }

    public final void LJFF(int i) {
        this.p = i;
        LJIIIIZZ();
        LIZLLL();
        invalidate();
    }

    public final void LJI(int i) {
        this.o = i;
        LJIIIIZZ();
        LIZLLL();
        invalidate();
    }

    public final void LJII(int i) {
        this.n = i;
        LJIIIIZZ();
        LIZLLL();
        invalidate();
    }

    public void LIZIZ(int i) {
        C0X4M c0x4m;
        int i2 = 0;
        while (true) {
            C0X4H[] c0x4hArr = this.h;
            if (i2 < c0x4hArr.length) {
                C0X4H c0x4h = c0x4hArr[i2];
                int i3 = c0x4h.LIZIZ + i;
                c0x4h.LIZIZ = i3;
                int i4 = this.j;
                int i5 = this.L;
                if (i3 >= i4 + i5) {
                    int i6 = this.R;
                    c0x4h.LIZIZ = i3 - ((i6 + 2) * i5);
                    c0x4h.LIZ -= i6 + 2;
                    while (true) {
                        C0X4H c0x4h2 = this.h[i2];
                        int i7 = c0x4h2.LIZ;
                        if (i7 >= 0) {
                            break;
                        } else {
                            c0x4h2.LIZ = i7 + this.w.length;
                        }
                    }
                }
                C0X4H c0x4h3 = this.h[i2];
                int i8 = c0x4h3.LIZIZ;
                int i9 = this.i;
                int i10 = this.L;
                if (i8 <= i9 - i10) {
                    int i11 = this.R;
                    c0x4h3.LIZIZ = i8 + ((i11 + 2) * i10);
                    c0x4h3.LIZ += i11 + 2;
                    while (true) {
                        C0X4H c0x4h4 = this.h[i2];
                        int i12 = c0x4h4.LIZ;
                        int[] iArr = this.w;
                        if (i12 <= iArr.length - 1) {
                            break;
                        } else {
                            c0x4h4.LIZ = i12 - iArr.length;
                        }
                    }
                }
                if (Math.abs(this.h[i2].LIZIZ - (this.b / 2)) < this.L / 4) {
                    int iMin = Math.min(this.h[i2].LIZ, this.w.length - 1);
                    this.x = iMin;
                    int i13 = this.p;
                    if (iMin >= 0) {
                        this.p = this.w[iMin];
                    }
                    int i14 = this.p;
                    if (i13 != i14 && (c0x4m = this.P) != null) {
                        c0x4m.LIZ(this, i13, i14);
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String strValueOf;
        TextPaint textPaint;
        canvas.drawColor(this.H);
        if (this.r == 0.0f) {
            this.r = this.a;
        }
        float f = this.r;
        int i = this.a;
        if (f > i) {
            f = i;
        }
        float f2 = f / 2.0f;
        float f3 = (i / 2) - f2;
        float f4 = f2 + (i / 2);
        float f5 = this.z.top;
        canvas.drawLine(f3, f5, f4, f5, this.f);
        float f6 = this.z.bottom;
        canvas.drawLine(f3, f6, f4, f6, this.f);
        if (this.f9227t != null) {
            canvas.drawText(this.f9227t, (int) (((this.a + this.g.width()) / 2) + (this.S * 4.0f)), ((this.b / 2) + (this.g.height() / 2)) - 4, this.d);
        }
        int i2 = 0;
        while (true) {
            C0X4H[] c0x4hArr = this.h;
            if (i2 >= c0x4hArr.length) {
                break;
            }
            int i3 = c0x4hArr[i2].LIZ;
            if (i3 >= 0 && i3 <= this.o - this.n) {
                int[] iArr = this.w;
                if (i3 < iArr.length) {
                    String[] strArr = this.T;
                    if (strArr != null) {
                        strValueOf = strArr[i3];
                    } else {
                        String str = this.U;
                        if (str != null) {
                            strValueOf = String.format(str, Integer.valueOf(iArr[i3]));
                        } else {
                            strValueOf = String.valueOf(iArr[i3]);
                        }
                    }
                } else {
                    strValueOf = "";
                }
                float f7 = this.a / 2;
                float fHeight = this.h[i2].LIZIZ + (this.g.height() / 2);
                if (this.h[i2].LIZ == this.x) {
                    textPaint = this.c;
                } else {
                    textPaint = this.e;
                }
                canvas.drawText(strValueOf, f7, fHeight, textPaint);
                ((HashSet) this.Q).add(strValueOf);
            }
            i2++;
        }
        ((HashSet) this.Q).clear();
        if (1 == this.C && this.D.isFinished()) {
            LIZ();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (isEnabled()) {
            if (this.N == null) {
                this.N = VelocityTracker.obtain();
            }
            this.N.addMovement(motionEvent);
            int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
            this.C = actionMasked;
            if (actionMasked == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.I = (int) motionEvent.getY();
                if (!this.D.isFinished() || !this.E.isFinished()) {
                    this.D.forceFinished(true);
                    this.E.forceFinished(true);
                    LJ(0);
                }
            } else if (2 == actionMasked) {
                int y = (int) motionEvent.getY();
                this.f9224J = y;
                int i = y - this.I;
                this.K = i;
                if (this.M || Math.abs(i) >= this.y) {
                    this.M = true;
                    int i2 = this.K;
                    int i3 = this.y;
                    if (i2 > i3) {
                        this.K = i2 - i3;
                    } else if (i2 < (-i3)) {
                        this.K = i2 + i3;
                    }
                    this.I = this.f9224J;
                    LIZIZ(this.K);
                    LJ(1);
                    invalidate();
                }
            } else if (1 == actionMasked) {
                this.M = false;
                VelocityTracker velocityTracker = this.N;
                velocityTracker.computeCurrentVelocity(1000, this.G);
                int yVelocity = (int) velocityTracker.getYVelocity();
                if (Math.abs(yVelocity) > this.F) {
                    if (yVelocity > 0) {
                        int i4 = (int) (this.f9226m * 10.0f);
                        this.I = 0;
                        this.D.fling(0, 0, 0, yVelocity, 0, 0, 0, i4);
                    } else if (yVelocity < 0) {
                        int i5 = (int) (this.f9226m * 10.0f);
                        this.I = i5;
                        this.D.fling(0, i5, 0, yVelocity, 0, 0, 0, i5);
                    }
                    invalidate();
                    LJ(2);
                } else {
                    LIZ();
                    invalidate();
                }
                this.N.recycle();
                this.N = null;
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.dat58.NumberPicker", "com_ss_android_ugc_aweme_common_widget_datepicker_NumberPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            this.a = size;
        } else {
            this.a = this.g.width() + getPaddingLeft() + getPaddingRight() + this.A.width() + 6;
        }
        if (mode2 == 1073741824) {
            this.b = size2;
        } else {
            this.b = (this.R * this.g.height()) + ((this.R - 1) * this.s) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(this.a, this.b);
        if (this.z == null) {
            RectF rectF = new RectF();
            this.z = rectF;
            rectF.left = 0.0f;
            rectF.right = this.a;
            rectF.top = ((this.b - this.g.height()) - this.s) / 2;
            RectF rectF2 = this.z;
            int iHeight = this.b + this.g.height();
            int i3 = this.s;
            rectF2.bottom = (iHeight + i3) / 2;
            int iHeight2 = i3 + this.g.height();
            this.L = iHeight2;
            int i4 = this.b;
            this.i = (i4 / 2) - (iHeight2 * 3);
            this.j = (i4 / 2) + (iHeight2 * 3);
            LIZLLL();
        }
    }

    public NumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.C = 3;
        this.Q = new HashSet();
        float f = getResources().getDisplayMetrics().density;
        this.S = f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04017a, R.attr.__res_0x7f040495, R.attr.__res_0x7f0404b4, R.attr.__res_0x7f0404b5, R.attr.__res_0x7f0404fe, R.attr.__res_0x7f040503, R.attr.__res_0x7f040507, R.attr.__res_0x7f040591, R.attr.__res_0x7f0405d3, R.attr.__res_0x7f0405d4, R.attr.__res_0x7f0405d5, R.attr.__res_0x7f040b47, R.attr.__res_0x7f040cf8, R.attr.__res_0x7f040eec}, 0, 0);
        int i = V;
        this.k = typedArrayObtainStyledAttributes.getColor(2, i);
        this.f9226m = typedArrayObtainStyledAttributes.getDimension(3, 32.0f * f);
        this.l = typedArrayObtainStyledAttributes.getColor(4, i);
        this.n = typedArrayObtainStyledAttributes.getInteger(12, 0);
        this.o = typedArrayObtainStyledAttributes.getInteger(7, 0);
        this.p = typedArrayObtainStyledAttributes.getInteger(1, 0);
        this.s = (int) typedArrayObtainStyledAttributes.getDimension(13, 16.0f * f);
        this.f9227t = typedArrayObtainStyledAttributes.getString(8);
        this.u = typedArrayObtainStyledAttributes.getColor(9, W);
        this.v = typedArrayObtainStyledAttributes.getDimension(10, 12.0f * f);
        this.H = typedArrayObtainStyledAttributes.getColor(0, H0);
        this.R = typedArrayObtainStyledAttributes.getInteger(11, 5);
        this.q = typedArrayObtainStyledAttributes.getDimension(6, f * 2.0f);
        this.r = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        LJIIIIZZ();
        LIZJ();
        this.g = new Rect();
        this.A = new Rect();
        int length = String.valueOf(this.o).length();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < length; i2++) {
            sb.append("0");
        }
        String string = sb.toString();
        this.c.getTextBounds(string, 0, string.length(), this.g);
        String str = this.f9227t;
        if (str != null) {
            this.d.getTextBounds(str, 0, str.length(), this.A);
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.y = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.F = viewConfiguration.getScaledMinimumFlingVelocity();
        this.G = viewConfiguration.getScaledMaximumFlingVelocity() / 8;
        this.D = new Scroller(getContext(), null);
        this.E = new Scroller(getContext(), new DecelerateInterpolator(2.5f));
        this.h = new C0X4H[this.R + 4];
    }
}
