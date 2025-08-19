package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import X.C846700X3h;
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
public class LiveNumberPicker extends View {
    public static final int U = Color.rgb(0, 150, 136);
    public static final int V = Color.rgb(0, 150, 136);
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
    public int f6941J;
    public int K;
    public int L;
    public boolean M;
    public VelocityTracker N;

    /* renamed from: O, reason: collision with root package name */
    public OnValueChangeListener f6942O;
    public ActionListener P;
    public final Set<String> Q;
    public int R;
    public final float S;
    public String[] T;
    public int a;
    public int b;
    public TextPaint c;
    public TextPaint d;
    public TextPaint e;
    public Paint f;
    public Rect g;
    public C846700X3h[] h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f6943m;
    public int n;
    public int o;
    public int p;
    public float q;
    public float r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public String f6944t;
    public int u;
    public float v;
    public int[] w;
    public int x;
    public int y;
    public RectF z;

    public interface ActionListener {
        void onTouchWithDisable();
    }

    public interface OnValueChangeListener {
        void onValueChange(LiveNumberPicker liveNumberPicker, int i, int i2);
    }

    public int getCurrNumIndex() {
        return this.x;
    }

    public int getCurrentNumber() {
        return this.p;
    }

    public void disablePickerFunc() {
        setEnabled(false);
    }

    public String getCurrentText() {
        String[] strArr = this.T;
        if (strArr != null) {
            return strArr[this.p];
        }
        return "";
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

    public final void LJ() {
        int i = 0;
        while (true) {
            C846700X3h[] c846700X3hArr = this.h;
            if (i < c846700X3hArr.length) {
                C846700X3h c846700X3h = new C846700X3h((this.x - 3) + i, this.i + (this.L * i));
                int i2 = c846700X3h.LIZ;
                int[] iArr = this.w;
                if (i2 > iArr.length - 1) {
                    c846700X3h.LIZ = i2 - iArr.length;
                } else if (i2 < 0) {
                    c846700X3h.LIZ = i2 + iArr.length;
                }
                c846700X3hArr[i] = c846700X3h;
                i++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        Scroller scroller = this.D;
        if (scroller.isFinished()) {
            if (this.B != 0) {
                this.B = 0;
            }
            scroller = this.E;
            if (scroller.isFinished()) {
                return;
            }
        }
        scroller.computeScrollOffset();
        int currY = scroller.getCurrY();
        this.f6941J = currY;
        int i = currY - this.I;
        this.K = i;
        LIZIZ(i);
        invalidate();
        this.I = this.f6941J;
    }

    public final void LJFF() {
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
        LJFF();
        LIZLLL();
        this.g = new Rect();
        this.A = new Rect();
        int length = String.valueOf(this.o).length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append("0");
        }
        String string = sb.toString();
        this.c.getTextBounds(string, 0, string.length(), this.g);
        String str = this.f6944t;
        if (str != null) {
            this.d.getTextBounds(str, 0, str.length(), this.A);
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.y = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.F = viewConfiguration.getScaledMinimumFlingVelocity();
        this.G = viewConfiguration.getScaledMaximumFlingVelocity() / 8;
        this.D = new Scroller(getContext(), null);
        this.E = new Scroller(getContext(), new DecelerateInterpolator(2.5f));
        setFocusable(true);
    }

    public final void LIZLLL() {
        TextPaint textPaint = new TextPaint();
        this.c = textPaint;
        textPaint.setTextSize(this.f6943m);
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

    public void setActionListener(ActionListener actionListener) {
        this.P = actionListener;
    }

    public LiveNumberPicker setOnValueChangeListener(OnValueChangeListener onValueChangeListener) {
        this.f6942O = onValueChangeListener;
        return this;
    }

    @Override // android.view.View
    public void setSoundEffectsEnabled(boolean z) {
        super.setSoundEffectsEnabled(z);
    }

    public LiveNumberPicker setCurrentNumber(int i) {
        this.p = i;
        LJFF();
        LJ();
        invalidate();
        return this;
    }

    public LiveNumberPicker setCustomTextArray(String[] strArr) {
        this.T = strArr;
        LJFF();
        invalidate();
        return this;
    }

    public LiveNumberPicker setDividerColor(int i) {
        this.l = i;
        LIZLLL();
        invalidate();
        return this;
    }

    public LiveNumberPicker setEndNumber(int i) {
        this.o = i;
        LJFF();
        LJ();
        invalidate();
        return this;
    }

    public LiveNumberPicker setStartNumber(int i) {
        this.n = i;
        LJFF();
        LJ();
        invalidate();
        return this;
    }

    public LiveNumberPicker setTextColor(int i) {
        this.k = i;
        LIZLLL();
        invalidate();
        return this;
    }

    public LiveNumberPicker setTextSize(float f) {
        this.f6943m = f;
        LIZJ();
        invalidate();
        return this;
    }

    public String getCustomText(int i) {
        String[] strArr = this.T;
        if (strArr != null && i <= this.o && i >= this.n) {
            return strArr[i];
        }
        return "";
    }

    public final void LIZIZ(int i) {
        OnValueChangeListener onValueChangeListener;
        int i2 = 0;
        while (true) {
            C846700X3h[] c846700X3hArr = this.h;
            if (i2 < c846700X3hArr.length) {
                C846700X3h c846700X3h = c846700X3hArr[i2];
                int i3 = c846700X3h.LIZIZ + i;
                c846700X3h.LIZIZ = i3;
                int i4 = this.j;
                int i5 = this.L;
                if (i3 >= i4 + i5) {
                    int i6 = this.R;
                    c846700X3h.LIZIZ = i3 - ((i6 + 2) * i5);
                    c846700X3h.LIZ -= i6 + 2;
                    while (true) {
                        C846700X3h c846700X3h2 = this.h[i2];
                        int i7 = c846700X3h2.LIZ;
                        if (i7 >= 0) {
                            break;
                        } else {
                            c846700X3h2.LIZ = i7 + this.w.length;
                        }
                    }
                }
                C846700X3h c846700X3h3 = this.h[i2];
                int i8 = c846700X3h3.LIZIZ;
                int i9 = this.i;
                int i10 = this.L;
                if (i8 <= i9 - i10) {
                    int i11 = this.R;
                    c846700X3h3.LIZIZ = i8 + ((i11 + 2) * i10);
                    c846700X3h3.LIZ += i11 + 2;
                    while (true) {
                        C846700X3h c846700X3h4 = this.h[i2];
                        int i12 = c846700X3h4.LIZ;
                        int[] iArr = this.w;
                        if (i12 <= iArr.length - 1) {
                            break;
                        } else {
                            c846700X3h4.LIZ = i12 - iArr.length;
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
                    if (i13 != i14 && (onValueChangeListener = this.f6942O) != null) {
                        onValueChangeListener.onValueChange(this, i13, i14);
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
        if (this.f6944t != null) {
            canvas.drawText(this.f6944t, (int) (((this.a + this.g.width()) / 2) + (this.S * 4.0f)), ((this.b / 2) + (this.g.height() / 2)) - 4, this.d);
        }
        int i2 = 0;
        while (true) {
            C846700X3h[] c846700X3hArr = this.h;
            if (i2 >= c846700X3hArr.length) {
                break;
            }
            int i3 = c846700X3hArr[i2].LIZ;
            if (i3 >= 0 && i3 <= this.o - this.n) {
                int[] iArr = this.w;
                if (i3 < iArr.length) {
                    String[] strArr = this.T;
                    if (strArr != null) {
                        strValueOf = strArr[i3];
                    } else {
                        strValueOf = String.valueOf(iArr[i3]);
                    }
                } else {
                    strValueOf = "";
                }
                if (this.h[i2].LIZ == this.x) {
                    textPaint = this.c;
                } else {
                    textPaint = this.e;
                }
                if (!isEnabled()) {
                    textPaint = this.e;
                }
                canvas.drawText(strValueOf, this.a / 2, this.h[i2].LIZIZ + (this.g.height() / 2), textPaint);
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
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!isEnabled()) {
            ActionListener actionListener = this.P;
            if (actionListener != null) {
                actionListener.onTouchWithDisable();
            }
        } else {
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
                    if (this.B != 0) {
                        this.B = 0;
                    }
                }
            } else if (2 == actionMasked) {
                int y = (int) motionEvent.getY();
                this.f6941J = y;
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
                    this.I = this.f6941J;
                    LIZIZ(this.K);
                    if (this.B != 1) {
                        this.B = 1;
                    }
                    invalidate();
                }
            } else if (1 == actionMasked) {
                this.M = false;
                VelocityTracker velocityTracker = this.N;
                velocityTracker.computeCurrentVelocity(1000, this.G);
                int yVelocity = (int) velocityTracker.getYVelocity();
                if (Math.abs(yVelocity) > this.F) {
                    if (yVelocity > 0) {
                        int i4 = (int) (this.f6943m * 10.0f);
                        this.I = 0;
                        this.D.fling(0, 0, 0, yVelocity, 0, 0, 0, i4);
                    } else if (yVelocity < 0) {
                        int i5 = (int) (this.f6943m * 10.0f);
                        this.I = i5;
                        this.D.fling(0, i5, 0, yVelocity, 0, 0, 0, i5);
                    }
                    invalidate();
                    if (this.B != 2) {
                        this.B = 2;
                    }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.LiveNumberPicker", "com_bytedance_android_livesdk_widget_LiveNumberPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LiveNumberPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.C = 3;
        this.Q = new HashSet();
        float f = getResources().getDisplayMetrics().density;
        this.S = f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e4a, R.attr.__res_0x7f040e50, R.attr.__res_0x7f040e51, R.attr.__res_0x7f040e52, R.attr.__res_0x7f040e53, R.attr.__res_0x7f040e54, R.attr.__res_0x7f040e55, R.attr.__res_0x7f040e80, R.attr.__res_0x7f040e82, R.attr.__res_0x7f040e83, R.attr.__res_0x7f040e84, R.attr.__res_0x7f040ea8, R.attr.__res_0x7f040eab, R.attr.__res_0x7f040ec0}, 0, 0);
        int i = U;
        this.k = typedArrayObtainStyledAttributes.getColor(2, i);
        this.f6943m = typedArrayObtainStyledAttributes.getDimension(3, 32.0f * f);
        this.l = typedArrayObtainStyledAttributes.getColor(4, i);
        this.n = typedArrayObtainStyledAttributes.getInteger(12, 0);
        this.o = typedArrayObtainStyledAttributes.getInteger(7, 0);
        this.p = typedArrayObtainStyledAttributes.getInteger(1, 0);
        this.s = (int) typedArrayObtainStyledAttributes.getDimension(13, 16.0f * f);
        this.f6944t = typedArrayObtainStyledAttributes.getString(8);
        this.u = typedArrayObtainStyledAttributes.getColor(9, V);
        this.v = typedArrayObtainStyledAttributes.getDimension(10, 12.0f * f);
        this.H = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.R = typedArrayObtainStyledAttributes.getInteger(11, 5);
        this.q = typedArrayObtainStyledAttributes.getDimension(6, f * 2.0f);
        this.r = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        LIZJ();
        this.h = new C846700X3h[this.R + 4];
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
            LJ();
        }
    }
}
