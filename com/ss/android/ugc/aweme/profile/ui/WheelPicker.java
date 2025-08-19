package com.ss.android.ugc.aweme.profile.ui;

import X.C0X5Z;
import X.C0XNL;
import X.InterfaceC847150X5a;
import X.InterfaceC847160X5b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class WheelPicker extends View implements Runnable {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean H0;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f11905J;
    public int K;
    public int L;
    public boolean L0;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f11906O;
    public int P;
    public boolean P0;
    public int Q;
    public int R;
    public final int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean V0;
    public boolean W;
    public CallbackRunnable _d_p;
    public final TransmitHandler a;
    public final Paint b;
    public boolean b1;
    public final Scroller c;
    public VelocityTracker d;
    public InterfaceC847150X5a e;
    public final Rect f;
    public final Rect g;
    public final Rect h;
    public final Rect i;
    public final Camera j;
    public final Matrix k;
    public final Matrix l;

    /* renamed from: m, reason: collision with root package name */
    public List f11907m;
    public String n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f11908t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public void setOnWheelChangeListener(InterfaceC847160X5b interfaceC847160X5b) {
    }

    public int getCurrentItemPosition() {
        return this.F;
    }

    public int getCurtainColor() {
        return this.y;
    }

    public List getData() {
        return this.f11907m;
    }

    public int getIndicatorColor() {
        return this.x;
    }

    public int getIndicatorSize() {
        return this.w;
    }

    public int getItemAlign() {
        return this.A;
    }

    public int getItemSpace() {
        return this.z;
    }

    public int getItemTextColor() {
        return this.f11908t;
    }

    public int getItemTextSize() {
        return this.v;
    }

    public String getMaximumWidthText() {
        return this.n;
    }

    public int getMaximumWidthTextPosition() {
        return this.P;
    }

    public int getSelectedItemPosition() {
        return this.E;
    }

    public int getSelectedItemTextColor() {
        return this.u;
    }

    public int getVisibleItemCount() {
        return this.o;
    }

    public Typeface getTypeface() {
        Paint paint = this.b;
        if (paint != null) {
            return paint.getTypeface();
        }
        return null;
    }

    public final void LIZ() {
        if (!this.V && this.u == -1) {
            return;
        }
        Rect rect = this.i;
        Rect rect2 = this.f;
        int i = rect2.left;
        int i2 = this.L;
        int i3 = this.C;
        rect.set(i, i2 - i3, rect2.right, i2 + i3);
    }

    public final void LJFF() {
        int i = this.A;
        if (i != 1) {
            if (i != 2) {
                this.b.setTextAlign(Paint.Align.CENTER);
                return;
            } else {
                this.b.setTextAlign(Paint.Align.RIGHT);
                return;
            }
        }
        this.b.setTextAlign(Paint.Align.LEFT);
    }

    public final void LJI() {
        int i = this.o;
        if (i >= 2) {
            if (i % 2 == 0) {
                this.o = i + 1;
            }
            int i2 = this.o + 2;
            this.p = i2;
            this.q = i2 / 2;
            return;
        }
        throw new ArithmeticException("Wheel's visible item count can not be less than 2!");
    }

    public final void LIZIZ() {
        int i = this.A;
        if (i != 1) {
            if (i != 2) {
                this.M = this.K;
            } else {
                this.M = this.f.right;
            }
        } else {
            this.M = this.f.left;
        }
        this.N = (int) (this.L - ((this.b.ascent() + this.b.descent()) / 2.0f));
    }

    public final void LIZJ() {
        int size;
        int i = this.E;
        int i2 = this.B;
        int i3 = i * i2;
        if (this.H0) {
            size = Integer.MIN_VALUE;
        } else {
            size = ((-i2) * (this.f11907m.size() - 1)) + i3;
        }
        this.G = size;
        if (this.H0) {
            i3 = UserPublishActiveness.INVALID_VALUE;
        }
        this.H = i3;
    }

    public final void LIZLLL() {
        if (!this.U) {
            return;
        }
        int i = this.w / 2;
        int i2 = this.L;
        int i3 = this.C;
        int i4 = i2 + i3;
        int i5 = i2 - i3;
        Rect rect = this.g;
        Rect rect2 = this.f;
        rect.set(rect2.left, i4 - i, rect2.right, i4 + i);
        Rect rect3 = this.h;
        Rect rect4 = this.f;
        rect3.set(rect4.left, i5 - i, rect4.right, i5 + i);
    }

    public final void LJ() {
        this.s = 0;
        this.r = 0;
        if (this.T) {
            this.r = (int) this.b.measureText(String.valueOf(this.f11907m.get(0)));
        } else {
            int i = this.P;
            if (i >= 0 && i < this.f11907m.size()) {
                this.r = (int) this.b.measureText(String.valueOf(this.f11907m.get(this.P)));
            } else if (!TextUtils.isEmpty(this.n)) {
                this.r = (int) this.b.measureText(this.n);
            } else {
                Iterator it = this.f11907m.iterator();
                while (it.hasNext()) {
                    this.r = Math.max(this.r, (int) this.b.measureText(String.valueOf(it.next())));
                }
            }
        }
        Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
        this.s = (int) (fontMetrics.bottom - fontMetrics.top);
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f11907m;
        if (list != null && list.size() != 0) {
            if (this.c.isFinished() && !this.V0) {
                int i = this.B;
                if (i == 0) {
                    return;
                }
                int size = (((-this.f11906O) / i) + this.E) % this.f11907m.size();
                if (size < 0) {
                    size += this.f11907m.size();
                }
                this.F = size;
                InterfaceC847150X5a interfaceC847150X5a = this.e;
                if (interfaceC847150X5a != null) {
                    Object obj = this.f11907m.get(size);
                    C0X5Z c0x5z = (C0X5Z) interfaceC847150X5a;
                    int id = getId();
                    if (id == R.id.qfp) {
                        c0x5z.g = size;
                        c0x5z.d.setData(c0x5z.e.getModel().LJIILIIL(size));
                        c0x5z.d.setSelectedItemPosition(0);
                        c0x5z.f = String.valueOf(c0x5z.d.getData().get(0));
                    } else if (id == R.id.qfq) {
                        c0x5z.f = String.valueOf(obj);
                    }
                }
            }
            if (this.c.computeScrollOffset()) {
                this.f11906O = this.c.getCurrY();
                postInvalidate();
                this.a.postDelayed(this, 16L);
            }
        }
    }

    public void setDebug(boolean z) {
        this.b1 = z;
    }

    public void setOnItemSelectedListener(InterfaceC847150X5a interfaceC847150X5a) {
        this.e = interfaceC847150X5a;
    }

    public void setAtmospheric(boolean z) {
        this.W = z;
        invalidate();
    }

    public void setCurtainColor(int i) {
        this.y = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.x = i;
        invalidate();
    }

    public void setItemTextColor(int i) {
        this.f11908t = i;
        invalidate();
    }

    public void setCurtain(boolean z) {
        this.V = z;
        LIZ();
        invalidate();
    }

    public void setCurved(boolean z) {
        this.L0 = z;
        requestLayout();
        invalidate();
    }

    public void setCyclic(boolean z) {
        this.H0 = z;
        LIZJ();
        invalidate();
    }

    public void setIndicator(boolean z) {
        this.U = z;
        LIZLLL();
        invalidate();
    }

    public void setIndicatorSize(int i) {
        this.w = i;
        LIZLLL();
        invalidate();
    }

    public void setItemAlign(int i) {
        this.A = i;
        LJFF();
        LIZIZ();
        invalidate();
    }

    public void setItemSpace(int i) {
        this.z = i;
        requestLayout();
        invalidate();
    }

    public void setSameWidth(boolean z) {
        this.T = z;
        LJ();
        requestLayout();
        invalidate();
    }

    public void setSelectedItemTextColor(int i) {
        this.u = i;
        LIZ();
        invalidate();
    }

    public void setVisibleItemCount(int i) {
        this.o = i;
        LJI();
        requestLayout();
    }

    public void setItemTextSize(int i) {
        this.v = i;
        this.b.setTextSize(i);
        LJ();
        requestLayout();
        invalidate();
    }

    public void setMaximumWidthText(String str) {
        if (str != null) {
            this.n = str;
            LJ();
            requestLayout();
            invalidate();
            return;
        }
        throw new NullPointerException("Maximum width text can not be null!");
    }

    public void setTypeface(Typeface typeface) {
        Paint paint = this.b;
        if (paint != null) {
            paint.setTypeface(typeface);
        }
        LJ();
        requestLayout();
        invalidate();
    }

    public void setData(List list) {
        if (list != null) {
            this.f11907m = list;
            if (this.E <= list.size() - 1 && this.F <= list.size() - 1) {
                this.E = this.F;
            } else {
                int size = list.size() - 1;
                this.F = size;
                this.E = size;
            }
            this.f11906O = 0;
            LJ();
            LIZJ();
            requestLayout();
            invalidate();
            return;
        }
        throw new NullPointerException("WheelPicker's data can not be null!");
    }

    public void setMaximumWidthTextPosition(int i) {
        if (i >= 0 && i < this.f11907m.size()) {
            this.P = i;
            LJ();
            requestLayout();
            invalidate();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Maximum width text Position must in [0, ");
        sb.append(this.f11907m.size());
        sb.append("), but current is ");
        sb.append(i);
        throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public void setSelectedItemPosition(int i) {
        int iMax = Math.max(Math.min(i, this.f11907m.size() - 1), 0);
        this.E = iMax;
        this.F = iMax;
        this.f11906O = 0;
        LIZJ();
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        int i4;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        }
                        VelocityTracker velocityTracker = this.d;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.d = null;
                        }
                    }
                } else if (Math.abs(this.R - motionEvent.getY()) < this.S) {
                    this.P0 = true;
                } else {
                    this.P0 = false;
                    this.d.addMovement(motionEvent);
                    float y = motionEvent.getY() - this.Q;
                    if (Math.abs(y) >= 1.0f) {
                        this.f11906O = (int) (this.f11906O + y);
                        this.Q = (int) motionEvent.getY();
                        invalidate();
                    }
                }
            } else {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                if (!this.P0) {
                    this.d.addMovement(motionEvent);
                    this.d.computeCurrentVelocity(1000, this.f11905J);
                    this.V0 = false;
                    int yVelocity = (int) this.d.getYVelocity();
                    if (Math.abs(yVelocity) > this.I) {
                        this.c.fling(0, this.f11906O, 0, yVelocity, 0, 0, this.G, this.H);
                        Scroller scroller = this.c;
                        int finalY = scroller.getFinalY();
                        int finalY2 = this.c.getFinalY() % this.B;
                        if (Math.abs(finalY2) > this.C) {
                            if (this.f11906O < 0) {
                                i4 = -this.B;
                            } else {
                                i4 = this.B;
                            }
                            i3 = i4 - finalY2;
                        } else {
                            i3 = -finalY2;
                        }
                        scroller.setFinalY(finalY + i3);
                    } else {
                        Scroller scroller2 = this.c;
                        int i5 = this.f11906O;
                        int i6 = i5 % this.B;
                        if (Math.abs(i6) > this.C) {
                            if (this.f11906O < 0) {
                                i2 = -this.B;
                            } else {
                                i2 = this.B;
                            }
                            i = i2 - i6;
                        } else {
                            i = -i6;
                        }
                        scroller2.startScroll(0, i5, 0, i);
                    }
                    if (!this.H0) {
                        int finalY3 = this.c.getFinalY();
                        int i7 = this.H;
                        if (finalY3 > i7) {
                            this.c.setFinalY(i7);
                        } else {
                            int finalY4 = this.c.getFinalY();
                            int i8 = this.G;
                            if (finalY4 < i8) {
                                this.c.setFinalY(i8);
                            }
                        }
                    }
                    this.a.post(this);
                    VelocityTracker velocityTracker2 = this.d;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.d = null;
                    }
                }
            }
        } else {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            VelocityTracker velocityTracker3 = this.d;
            if (velocityTracker3 == null) {
                this.d = VelocityTracker.obtain();
            } else {
                velocityTracker3.clear();
            }
            VelocityTracker velocityTracker4 = this.d;
            if (velocityTracker4 != null) {
                velocityTracker4.addMovement(motionEvent);
            }
            if (!this.c.isFinished()) {
                this.c.abortAnimation();
                this.V0 = true;
            }
            int y2 = (int) motionEvent.getY();
            this.Q = y2;
            this.R = y2;
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.WheelPicker", "com_ss_android_ugc_aweme_profile_ui_WheelPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0203  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.WheelPicker.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.r;
        int i4 = this.s;
        int i5 = this.o;
        int i6 = (i4 * i5) + (this.z * (i5 - 1));
        if (this.L0) {
            i6 = (int) ((i6 * 2) / 3.141592653589793d);
        }
        int paddingLeft = i3 + getPaddingLeft() + getPaddingRight();
        int paddingTop = i6 + getPaddingTop() + getPaddingBottom();
        if (mode != 1073741824) {
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(paddingLeft, size);
            } else {
                size = paddingLeft;
            }
        }
        if (mode2 != 1073741824) {
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(paddingTop, size2);
            } else {
                size2 = paddingTop;
            }
        }
        setMeasuredDimension(size, size2);
    }

    public WheelPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "WheelPicker_<init>_mHandler");
        this.a = transmitHandler;
        this.I = 50;
        this.f11905J = 8000;
        this.S = 8;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040f1f, R.attr.__res_0x7f040f20, R.attr.__res_0x7f040f21, R.attr.__res_0x7f040f22, R.attr.__res_0x7f040f23, R.attr.__res_0x7f040f24, R.attr.__res_0x7f040f25, R.attr.__res_0x7f040f26, R.attr.__res_0x7f040f27, R.attr.__res_0x7f040f28, R.attr.__res_0x7f040f29, R.attr.__res_0x7f040f2a, R.attr.__res_0x7f040f2b, R.attr.__res_0x7f040f2c, R.attr.__res_0x7f040f2d, R.attr.__res_0x7f040f2e, R.attr.__res_0x7f040f2f, R.attr.__res_0x7f040f30, R.attr.__res_0x7f040f32});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f11907m = Arrays.asList(getResources().getStringArray(resourceId == 0 ? R.array.__res_0x7f030035 : resourceId));
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, getResources().getDimensionPixelSize(R.dimen.__res_0x7f070959));
        this.o = typedArrayObtainStyledAttributes.getInt(18, 7);
        this.E = typedArrayObtainStyledAttributes.getInt(16, 0);
        this.T = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.P = typedArrayObtainStyledAttributes.getInt(14, -1);
        this.n = typedArrayObtainStyledAttributes.getString(13);
        this.u = typedArrayObtainStyledAttributes.getColor(17, -1);
        this.f11908t = typedArrayObtainStyledAttributes.getColor(11, -7829368);
        this.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, getResources().getDimensionPixelSize(R.dimen.__res_0x7f070958));
        this.H0 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.U = typedArrayObtainStyledAttributes.getBoolean(6, false);
        this.x = typedArrayObtainStyledAttributes.getColor(7, -1166541);
        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, getResources().getDimensionPixelSize(R.dimen.__res_0x7f070957));
        this.V = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.y = typedArrayObtainStyledAttributes.getColor(2, -1996488705);
        this.W = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.L0 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.A = typedArrayObtainStyledAttributes.getInt(9, 0);
        typedArrayObtainStyledAttributes.recycle();
        LJI();
        Paint paint = new Paint(69);
        this.b = paint;
        paint.setTextSize(this.v);
        LJFF();
        LJ();
        this.c = new Scroller(getContext());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.I = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f11905J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.S = viewConfiguration.getScaledTouchSlop();
        this.f = new Rect();
        this.g = new Rect();
        this.h = new Rect();
        this.i = new Rect();
        this.j = new Camera();
        this.k = new Matrix();
        this.l = new Matrix();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.f.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.K = this.f.centerX();
        this.L = this.f.centerY();
        LIZIZ();
        this.D = this.f.height() / 2;
        int iHeight = this.f.height() / this.o;
        this.B = iHeight;
        this.C = iHeight / 2;
        LIZJ();
        LIZLLL();
        LIZ();
    }
}
