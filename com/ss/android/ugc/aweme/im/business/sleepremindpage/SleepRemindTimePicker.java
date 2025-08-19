package com.ss.android.ugc.aweme.im.business.sleepremindpage;

import X.C0OBT;
import X.C0XNL;
import X.InterfaceC1449105f4;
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
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public class SleepRemindTimePicker extends View {
    public static final int K = Color.rgb(0, 150, 136);
    public static final int L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1618230D");
    public int A;
    public boolean B;
    public VelocityTracker C;
    public Rect D;
    public Rect E;
    public C0OBT[] F;
    public RectF G;
    public InterfaceC1449105f4 H;
    public final Set<String> I;

    /* renamed from: J, reason: collision with root package name */
    public final float f10556J;
    public int a;
    public int b;
    public TextPaint c;
    public TextPaint d;
    public Paint e;
    public int f;
    public int g;
    public int h;
    public float i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int[] f10557m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public Scroller s;

    /* renamed from: t, reason: collision with root package name */
    public Scroller f10558t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public final void LIZ() {
        if (this.f10558t.isFinished()) {
            this.x = 0;
            int iRound = (this.f + (Math.round((this.F[0].LIZIZ - this.f) / this.A) * this.A)) - this.F[0].LIZIZ;
            if (iRound != 0) {
                this.f10558t.startScroll(0, 0, 0, iRound, 300);
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        Scroller scroller = this.s;
        if (scroller != null) {
            if (scroller.isFinished()) {
                if (this.q != 0) {
                    this.q = 0;
                }
                scroller = this.f10558t;
                if (scroller.isFinished()) {
                    return;
                }
            }
            scroller.computeScrollOffset();
            int currY = scroller.getCurrY();
            this.y = currY;
            int i = currY - this.x;
            this.z = i;
            LIZJ(i);
            invalidate();
            this.x = this.y;
        }
    }

    public final String LIZIZ(int i) {
        String strValueOf;
        Object objValueOf;
        int i2 = i * this.p;
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        if (!String.valueOf(i4).equals("0")) {
            strValueOf = String.valueOf(i4);
        } else {
            strValueOf = "00";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        if (i3 / 10 == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("0");
            sb2.append(i3);
            objValueOf = StringBuilderCache.release(sb2);
        } else {
            objValueOf = Integer.valueOf(i3);
        }
        sb.append(objValueOf);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(strValueOf);
        return StringBuilderCache.release(sb);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String strLIZIZ;
        TextPaint textPaint;
        RectF rectF = this.G;
        float f = this.f10556J;
        canvas.drawRoundRect(rectF, f, f, this.e);
        int i = 0;
        while (true) {
            C0OBT[] c0obtArr = this.F;
            if (i >= c0obtArr.length) {
                break;
            }
            int i2 = c0obtArr[i].LIZ;
            if (i2 >= 0 && i2 <= 1440 / this.p) {
                int[] iArr = this.f10557m;
                if (i2 <= iArr.length) {
                    strLIZIZ = LIZIZ(iArr[i2]);
                } else {
                    strLIZIZ = "";
                }
                float f2 = this.a / 2;
                float fHeight = this.F[i].LIZIZ + (this.D.height() / 2);
                if (this.F[i].LIZ == this.n) {
                    textPaint = this.c;
                } else {
                    textPaint = this.d;
                }
                canvas.drawText(strLIZIZ, f2, fHeight, textPaint);
                ((HashSet) this.I).add(strLIZIZ);
            }
            i++;
        }
        ((HashSet) this.I).clear();
        if (1 == this.r && this.s.isFinished()) {
            LIZ();
        }
    }

    public final void LIZJ(int i) {
        InterfaceC1449105f4 interfaceC1449105f4;
        int i2 = 0;
        while (true) {
            C0OBT[] c0obtArr = this.F;
            if (i2 < c0obtArr.length) {
                C0OBT c0obt = c0obtArr[i2];
                int i3 = c0obt.LIZIZ + i;
                c0obt.LIZIZ = i3;
                int i4 = this.g;
                int i5 = this.A;
                if (i3 >= i4 + i5) {
                    int i6 = this.k + 2;
                    c0obt.LIZIZ = i3 - (i5 * i6);
                    c0obt.LIZ -= i6;
                    while (true) {
                        C0OBT c0obt2 = this.F[i2];
                        int i7 = c0obt2.LIZ;
                        if (i7 >= 0) {
                            break;
                        } else {
                            c0obt2.LIZ = i7 + this.f10557m.length;
                        }
                    }
                }
                C0OBT c0obt3 = this.F[i2];
                int i8 = c0obt3.LIZIZ;
                int i9 = this.f;
                int i10 = this.A;
                if (i8 <= i9 - i10) {
                    int i11 = this.k + 2;
                    c0obt3.LIZIZ = i8 + (i10 * i11);
                    c0obt3.LIZ += i11;
                    while (true) {
                        C0OBT c0obt4 = this.F[i2];
                        int i12 = c0obt4.LIZ;
                        int[] iArr = this.f10557m;
                        if (i12 <= iArr.length - 1) {
                            break;
                        } else {
                            c0obt4.LIZ = i12 - iArr.length;
                        }
                    }
                }
                if (Math.abs(this.F[i2].LIZIZ - (this.b / 2)) < this.A / 4) {
                    int iMin = Math.min(this.F[i2].LIZ, this.f10557m.length - 1);
                    this.n = iMin;
                    int i13 = this.o;
                    if (iMin >= 0) {
                        this.o = this.f10557m[iMin];
                    }
                    if (i13 != this.o && (interfaceC1449105f4 = this.H) != null) {
                        LIZIZ(i13);
                        interfaceC1449105f4.LIZ(LIZIZ(this.o));
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (isEnabled()) {
            if (this.C == null) {
                this.C = VelocityTracker.obtain();
            }
            this.C.addMovement(motionEvent);
            int action = motionEvent.getAction();
            this.r = action;
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.x = (int) motionEvent.getY();
                if (!this.s.isFinished() || !this.f10558t.isFinished()) {
                    this.s.forceFinished(true);
                    this.f10558t.forceFinished(true);
                    if (this.q != 0) {
                        this.q = 0;
                    }
                }
            } else if (2 == action) {
                int y = (int) motionEvent.getY();
                this.y = y;
                int i = y - this.x;
                this.z = i;
                if (this.B || Math.abs(i) >= this.u) {
                    this.B = true;
                    int i2 = this.z;
                    int i3 = this.u;
                    if (i2 > i3) {
                        this.z = i2 - i3;
                    } else if (i2 < (-i3)) {
                        this.z = i2 + i3;
                    }
                    this.x = this.y;
                    LIZJ(this.z);
                    if (this.q != 1) {
                        this.q = 1;
                    }
                    invalidate();
                }
            } else if (1 == action) {
                this.B = false;
                VelocityTracker velocityTracker = this.C;
                velocityTracker.computeCurrentVelocity(1000, this.w);
                int yVelocity = (int) velocityTracker.getYVelocity();
                if (Math.abs(yVelocity) > this.v) {
                    if (yVelocity > 0) {
                        int i4 = (int) (this.i * 10.0f);
                        this.x = 0;
                        this.s.fling(0, 0, 0, yVelocity, 0, 0, 0, i4);
                    } else if (yVelocity < 0) {
                        int i5 = (int) (this.i * 10.0f);
                        this.x = i5;
                        this.s.fling(0, i5, 0, yVelocity, 0, 0, 0, i5);
                    }
                    invalidate();
                    if (this.q != 2) {
                        this.q = 2;
                    }
                } else {
                    LIZ();
                    invalidate();
                }
                this.C.recycle();
                this.C = null;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.sleepremindpage.SleepRemindTimePicker", "com_ss_android_ugc_aweme_im_business_sleepremindpage_SleepRemindTimePicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
            this.a = this.D.width() + getPaddingLeft() + getPaddingRight() + this.E.width();
        }
        if (mode2 == 1073741824) {
            this.b = size2;
        } else {
            this.b = (this.k * this.D.height()) + ((this.k - 1) * this.l) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(this.a, this.b);
        RectF rectF = this.G;
        if (rectF == null || rectF.right > this.a) {
            RectF rectF2 = new RectF();
            this.G = rectF2;
            rectF2.left = 0.0f;
            rectF2.right = this.a;
            rectF2.top = ((this.b - this.D.height()) - this.l) >> 1;
            RectF rectF3 = this.G;
            int iHeight = this.b + this.D.height();
            int i3 = this.l;
            rectF3.bottom = (iHeight + i3) >> 1;
            int iHeight2 = i3 + this.D.height();
            this.A = iHeight2;
            int i4 = this.b;
            this.f = (i4 / 2) - (iHeight2 * 3);
            this.g = (i4 / 2) + (iHeight2 * 3);
            int i5 = 0;
            while (true) {
                C0OBT[] c0obtArr = this.F;
                if (i5 < c0obtArr.length) {
                    C0OBT c0obt = new C0OBT((this.n - 3) + i5, this.f + (this.A * i5));
                    int i6 = c0obt.LIZ;
                    int[] iArr = this.f10557m;
                    if (i6 > iArr.length - 1) {
                        c0obt.LIZ = i6 - iArr.length;
                    } else if (i6 < 0) {
                        c0obt.LIZ = i6 + iArr.length;
                    }
                    c0obtArr[i5] = c0obt;
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public SleepRemindTimePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.r = 3;
        this.I = new HashSet();
        float f = getResources().getDisplayMetrics().density;
        this.f10556J = UIUtils.dip2Px(context, 4.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040495, R.attr.__res_0x7f040b47, R.attr.__res_0x7f040c01, R.attr.__res_0x7f040dc8, R.attr.__res_0x7f040dc9, R.attr.__res_0x7f040dca, R.attr.__res_0x7f040eec}, 0, 0);
        this.h = typedArrayObtainStyledAttributes.getColor(4, K);
        this.i = typedArrayObtainStyledAttributes.getDimension(5, f * 34.0f);
        this.o = typedArrayObtainStyledAttributes.getInteger(0, 2200);
        this.j = typedArrayObtainStyledAttributes.getColor(2, L);
        this.p = typedArrayObtainStyledAttributes.getInteger(3, 15);
        this.k = typedArrayObtainStyledAttributes.getInteger(1, 3);
        this.l = (int) typedArrayObtainStyledAttributes.getDimension(6, 16.0f);
        typedArrayObtainStyledAttributes.recycle();
        int i = this.p;
        if (i > 0 && i <= 480) {
            if (this.o < 0) {
                this.o = 0;
            }
            int i2 = 1440 / i;
            if (this.o > i2) {
                this.o = i2;
            }
            this.f10557m = new int[i2];
            int i3 = 0;
            while (true) {
                int[] iArr = this.f10557m;
                if (i3 >= iArr.length) {
                    break;
                }
                iArr[i3] = i3;
                i3++;
            }
            int i4 = this.o;
            this.n = ((i4 / 100) * 60) + (i4 % 100);
            TextPaint textPaint = new TextPaint();
            this.c = textPaint;
            textPaint.setTextSize(this.i);
            this.c.setColor(this.h);
            this.c.setFlags(1);
            this.c.setTextAlign(Paint.Align.CENTER);
            TextPaint textPaint2 = new TextPaint(this.c);
            this.d = textPaint2;
            textPaint2.setColor(Color.argb((int) (Color.alpha(this.h) * 0.3f), Color.red(this.h), Color.green(this.h), Color.blue(this.h)));
            Paint paint = new Paint();
            this.e = paint;
            paint.setColor(this.j);
            this.e.setAntiAlias(true);
            this.e.setStyle(Paint.Style.FILL);
            this.D = new Rect();
            this.E = new Rect();
            int length = String.valueOf(2200).length();
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < length; i5++) {
                sb.append("0");
            }
            String string = sb.toString();
            this.c.getTextBounds(string, 0, string.length(), this.D);
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            this.u = viewConfiguration.getScaledPagingTouchSlop();
            this.v = viewConfiguration.getScaledMinimumFlingVelocity();
            this.w = viewConfiguration.getScaledMaximumFlingVelocity() / 8;
            this.s = new Scroller(getContext(), null);
            this.f10558t = new Scroller(getContext(), new DecelerateInterpolator(2.5f));
            this.F = new C0OBT[this.k + 4];
            return;
        }
        throw new IllegalArgumentException("interval must in 1~480min");
    }
}
