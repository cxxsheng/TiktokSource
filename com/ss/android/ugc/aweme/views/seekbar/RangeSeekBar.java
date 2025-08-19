package com.ss.android.ugc.aweme.views.seekbar;

import X.C0X2B;
import X.C0XNL;
import X.C2370351Hjq;
import X.InterfaceC2370381Hjt;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class RangeSeekBar extends View {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public float F;
    public float G;
    public boolean H;
    public final List<Bitmap> H0;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f13688J;
    public float K;
    public boolean L;
    public int L0;
    public final Paint M;
    public final RectF N;

    /* renamed from: O, reason: collision with root package name */
    public final RectF f13689O;
    public final Rect P;
    public InterfaceC2370381Hjt P0;
    public final RectF Q;
    public final Rect R;
    public SeekBar S;
    public SeekBar T;
    public SeekBar U;
    public Bitmap V;
    public boolean V0;
    public Bitmap W;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence[] f13690m;
    public float n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f13691t;
    public float u;
    public int v;
    public int w;
    public float x;
    public float y;
    public float z;

    public void getStep() {
    }

    public void setEnableThumbOverlap(boolean z) {
    }

    public int getGravity() {
        return this.v;
    }

    public SeekBar getLeftSeekBar() {
        return this.S;
    }

    public float getMaxProgress() {
        return this.G;
    }

    public float getMinInterval() {
        return this.u;
    }

    public float getMinProgress() {
        return this.F;
    }

    public int getProgressBottom() {
        return this.b;
    }

    public int getProgressColor() {
        return this.o;
    }

    public int getProgressDefaultColor() {
        return this.p;
    }

    public int getProgressDefaultDrawableId() {
        return this.r;
    }

    public int getProgressDrawableId() {
        return this.q;
    }

    public int getProgressHeight() {
        return this.s;
    }

    public int getProgressLeft() {
        return this.c;
    }

    public int getProgressPaddingRight() {
        return this.L0;
    }

    public float getProgressRadius() {
        return this.n;
    }

    public int getProgressRight() {
        return this.d;
    }

    public int getProgressTop() {
        return this.a;
    }

    public int getProgressWidth() {
        return this.f13691t;
    }

    public SeekBar getRightSeekBar() {
        return this.T;
    }

    public int getSeekBarMode() {
        return this.e;
    }

    public int getStepCount() {
        return this.A;
    }

    public List<Bitmap> getStepsBitmaps() {
        return this.H0;
    }

    public int getStepsColor() {
        return this.w;
    }

    public int getStepsDrawableId() {
        return this.E;
    }

    public float getStepsHeight() {
        return this.y;
    }

    public float getStepsRadius() {
        return this.z;
    }

    public float getStepsWidth() {
        return this.x;
    }

    public int getTickMarkGravity() {
        return this.i;
    }

    public int getTickMarkInRangeTextColor() {
        return this.l;
    }

    public int getTickMarkLayoutGravity() {
        return this.j;
    }

    public int getTickMarkMode() {
        return this.f;
    }

    public CharSequence[] getTickMarkTextArray() {
        return this.f13690m;
    }

    public int getTickMarkTextColor() {
        return this.k;
    }

    public int getTickMarkTextMargin() {
        return this.g;
    }

    public int getTickMarkTextSize() {
        return this.h;
    }

    public final boolean LJIIL() {
        if (this.A >= 1 && this.y > 0.0f && this.x > 0.0f) {
            return true;
        }
        return false;
    }

    public int getTickMarkRawHeight() {
        CharSequence[] charSequenceArr = this.f13690m;
        if (charSequenceArr == null || charSequenceArr.length <= 0) {
            return 0;
        }
        return this.g + C0X2B.LJ(this.h, String.valueOf(charSequenceArr[0])).height() + 3;
    }

    public final void LIZLLL() {
        if (this.V == null) {
            this.V = C0X2B.LIZLLL(getContext(), this.f13691t, this.s, this.q);
        }
        if (this.W == null) {
            this.W = C0X2B.LIZLLL(getContext(), this.f13691t, this.s, this.r);
        }
    }

    public final void LJ() throws Resources.NotFoundException {
        if (LJIIL() && this.E != 0 && this.H0.isEmpty()) {
            Bitmap bitmapLIZLLL = C0X2B.LIZLLL(getContext(), (int) this.x, (int) this.y, this.E);
            for (int i = 0; i <= this.A; i++) {
                this.H0.add(bitmapLIZLLL);
            }
        }
    }

    public final void LJII() {
        SeekBar seekBar = this.U;
        if (seekBar != null && seekBar.LJIJJ > 1.0f && this.L) {
            this.L = false;
            seekBar.LJJJJ = seekBar.LJIJ;
            seekBar.LJJJJI = seekBar.LJIJI;
            int progressBottom = seekBar.LJJIJL.getProgressBottom();
            int i = seekBar.LJJJJI;
            int i2 = i / 2;
            seekBar.LJJ = progressBottom - i2;
            seekBar.LJJI = progressBottom + i2;
            seekBar.LJIILIIL(seekBar.LJIILLIIL, seekBar.LJJJJ, i);
        }
    }

    public final void LJIIIIZZ() {
        SeekBar seekBar = this.U;
        if (seekBar != null && seekBar.LJIJJ > 1.0f && !this.L) {
            this.L = true;
            seekBar.LJJJJ = (int) seekBar.LJII();
            seekBar.LJJJJI = (int) seekBar.LJI();
            int progressBottom = seekBar.LJJIJL.getProgressBottom();
            int i = seekBar.LJJJJI;
            int i2 = i / 2;
            seekBar.LJJ = progressBottom - i2;
            seekBar.LJJI = progressBottom + i2;
            seekBar.LJIILIIL(seekBar.LJIILLIIL, seekBar.LJJJJ, i);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.F;
        savedState.b = this.G;
        savedState.c = this.u;
        C2370351Hjq[] rangeSeekBarState = getRangeSeekBarState();
        savedState.e = rangeSeekBarState[0].LIZIZ;
        savedState.f = rangeSeekBarState[1].LIZIZ;
        return savedState;
    }

    public C2370351Hjq[] getRangeSeekBarState() {
        C2370351Hjq c2370351Hjq = new C2370351Hjq();
        float fLJ = this.S.LJ();
        c2370351Hjq.LIZIZ = fLJ;
        c2370351Hjq.LIZ = String.valueOf(fLJ);
        if (C0X2B.LIZ(c2370351Hjq.LIZIZ, this.F) == 0) {
            c2370351Hjq.LIZJ = true;
        } else if (C0X2B.LIZ(c2370351Hjq.LIZIZ, this.G) == 0) {
            c2370351Hjq.LIZLLL = true;
        }
        C2370351Hjq c2370351Hjq2 = new C2370351Hjq();
        if (this.e == 2) {
            float fLJ2 = this.T.LJ();
            c2370351Hjq2.LIZIZ = fLJ2;
            c2370351Hjq2.LIZ = String.valueOf(fLJ2);
            if (C0X2B.LIZ(this.T.LJJIFFI, this.F) == 0) {
                c2370351Hjq2.LIZJ = true;
            } else if (C0X2B.LIZ(this.T.LJJIFFI, this.G) == 0) {
                c2370351Hjq2.LIZLLL = true;
            }
        }
        return new C2370351Hjq[]{c2370351Hjq, c2370351Hjq2};
    }

    public float getRawHeight() {
        if (this.e == 1) {
            float fLJI = r2.LIZLLL + r2.LJII + r2.LJFF + this.S.LJI();
            if (this.j == 1 && this.f13690m != null) {
                return (fLJI - (this.S.LJI() / 2.0f)) + (this.s / 2.0f) + Math.max((this.S.LJI() - this.s) / 2.0f, getTickMarkRawHeight());
            }
            return fLJI;
        }
        float fMax = Math.max(r2.LIZLLL + r2.LJII + r2.LJFF + this.S.LJI(), r2.LIZLLL + r2.LJII + r2.LJFF + this.T.LJI());
        if (this.j != 1 || this.f13690m == null) {
            return fMax;
        }
        float fMax2 = Math.max(this.S.LJI(), this.T.LJI());
        return (fMax - (fMax2 / 2.0f)) + (this.s / 2.0f) + Math.max((fMax2 - this.s) / 2.0f, getTickMarkRawHeight());
    }

    public void setGravity(int i) {
        this.v = i;
    }

    public void setOnRangeChangedListener(InterfaceC2370381Hjt interfaceC2370381Hjt) {
        this.P0 = interfaceC2370381Hjt;
    }

    public void setProgressBottom(int i) {
        this.b = i;
    }

    public void setProgressColor(int i) {
        this.o = i;
    }

    public void setProgressDefaultColor(int i) {
        this.p = i;
    }

    public void setProgressHeight(int i) {
        this.s = i;
    }

    public void setProgressLeft(int i) {
        this.c = i;
    }

    public void setProgressRadius(float f) {
        this.n = f;
    }

    public void setProgressRight(int i) {
        this.d = i;
    }

    public void setProgressTop(int i) {
        this.a = i;
    }

    public void setProgressWidth(int i) {
        this.f13691t = i;
    }

    public void setStepCount(int i) {
        this.A = i;
    }

    public void setStepsAutoBonding(boolean z) {
        this.C = z;
    }

    public void setStepsColor(int i) {
        this.w = i;
    }

    public void setStepsHeight(float f) {
        this.y = f;
    }

    public void setStepsRadius(float f) {
        this.z = f;
    }

    public void setStepsWidth(float f) {
        this.x = f;
    }

    public void setTickMarkGravity(int i) {
        this.i = i;
    }

    public void setTickMarkInRangeTextColor(int i) {
        this.l = i;
    }

    public void setTickMarkLayoutGravity(int i) {
        this.j = i;
    }

    public void setTickMarkMode(int i) {
        this.f = i;
    }

    public void setTickMarkTextArray(CharSequence[] charSequenceArr) {
        this.f13690m = charSequenceArr;
    }

    public void setTickMarkTextColor(int i) {
        this.k = i;
    }

    public void setTickMarkTextMargin(int i) {
        this.g = i;
    }

    public void setTickMarkTextSize(int i) {
        this.h = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.H = z;
    }

    public void setProgress(float f) {
        LJIIIZ(f, this.G);
    }

    public void setTypeface(Typeface typeface) {
        this.M.setTypeface(typeface);
    }

    public void setIndicatorText(String str) {
        this.S.LJJIJIIJI = str;
        if (this.e == 2) {
            this.T.LJJIJIIJI = str;
        }
    }

    public void setIndicatorTextStringFormat(String str) {
        this.S.LJJIJLIJ = str;
        if (this.e == 2) {
            this.T.LJJIJLIJ = str;
        }
    }

    public void setProgressDefaultDrawableId(int i) {
        this.r = i;
        this.W = null;
        LIZLLL();
    }

    public void setProgressDrawableId(int i) {
        this.q = i;
        this.V = null;
        LIZLLL();
    }

    public void setSeekBarMode(int i) {
        this.e = i;
        SeekBar seekBar = this.T;
        boolean z = true;
        if (i == 1) {
            z = false;
        }
        seekBar.LJJIJIL = z;
    }

    public void setStep(int i) {
        int i2 = this.A;
        if (i2 <= 0) {
            return;
        }
        setProgress((i * 100.0f) / i2);
    }

    public void setStepsDrawableId(int i) throws Resources.NotFoundException {
        ((ArrayList) this.H0).clear();
        this.E = i;
        LJ();
    }

    public void setIndicatorTextDecimalFormat(String str) {
        SeekBar seekBar = this.S;
        seekBar.getClass();
        seekBar.LJJJIL = new DecimalFormat(str);
        if (this.e == 2) {
            SeekBar seekBar2 = this.T;
            seekBar2.getClass();
            seekBar2.LJJJIL = new DecimalFormat(str);
        }
    }

    public final void LIZIZ(boolean z) {
        SeekBar seekBar;
        SeekBar seekBar2;
        SeekBar seekBar3;
        SeekBar seekBar4;
        boolean z2 = false;
        if (z && (seekBar2 = this.U) != null && (seekBar3 = this.S) != null) {
            if (seekBar2 == seekBar3) {
                z2 = true;
            }
            seekBar3.LJJIJIIJIL = z2;
            if (this.e == 2 && (seekBar4 = this.T) != null) {
                seekBar4.LJJIJIIJIL = !z2;
                return;
            }
            return;
        }
        SeekBar seekBar5 = this.S;
        if (seekBar5 != null) {
            seekBar5.LJJIJIIJIL = false;
        }
        if (this.e != 2 || (seekBar = this.T) == null) {
            return;
        }
        seekBar.LJJIJIIJIL = false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        try {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            LJIIJJI(savedState.a, savedState.b, savedState.c);
            LJIIIZ(savedState.e, savedState.f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.see.ran1", "ores7ins1sta1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setStepsBitmaps(List<Bitmap> list) {
        if (list != null && !list.isEmpty() && list.size() > this.A) {
            ((ArrayList) this.H0).clear();
            ((ArrayList) this.H0).addAll(list);
            return;
        }
        throw new IllegalArgumentException("stepsBitmaps must > stepCount !");
    }

    public final float LIZ(float f) {
        float f2 = 0.0f;
        if (this.U == null) {
            return 0.0f;
        }
        float progressLeft = ((f - getProgressLeft()) * 1.0f) / this.f13691t;
        if (f >= getProgressLeft()) {
            if (f > getProgressRight()) {
                f2 = 1.0f;
            } else {
                f2 = progressLeft;
            }
        }
        if (this.e == 2) {
            SeekBar seekBar = this.U;
            SeekBar seekBar2 = this.S;
            if (seekBar == seekBar2) {
                SeekBar seekBar3 = this.T;
                if (seekBar3 != null) {
                    float f3 = seekBar3.LJJIFFI;
                    float f4 = this.K;
                    if (f2 > f3 - f4) {
                        return f3 - f4;
                    }
                    return f2;
                }
                return f2;
            }
            if (seekBar2 == null || seekBar != this.T) {
                return f2;
            }
            float f5 = seekBar2.LJJIFFI;
            float f6 = this.K;
            if (f2 >= f5 + f6) {
                return f2;
            }
            return f5 + f6;
        }
        return f2;
    }

    public void setStepsDrawable(List<Integer> list) {
        if (list != null && !list.isEmpty() && list.size() > this.A) {
            if (LJIIL()) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < list.size(); i++) {
                    arrayList.add(C0X2B.LIZLLL(getContext(), (int) this.x, (int) this.y, list.get(i).intValue()));
                }
                setStepsBitmaps(arrayList);
                return;
            }
            throw new IllegalArgumentException("stepsWidth must > 0, stepsHeight must > 0,stepCount must > 0 First!!");
        }
        throw new IllegalArgumentException("stepsDrawableIds must > stepCount !");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws NumberFormatException {
        float f;
        float fWidth;
        int progressBottom;
        int progressLeft;
        super.onDraw(canvas);
        Paint paint = this.M;
        CharSequence[] charSequenceArr = this.f13690m;
        if (charSequenceArr != null) {
            int length = this.f13691t / (charSequenceArr.length - 1);
            int i = 0;
            while (true) {
                CharSequence[] charSequenceArr2 = this.f13690m;
                if (i >= charSequenceArr2.length) {
                    break;
                }
                String string = charSequenceArr2[i].toString();
                if (!TextUtils.isEmpty(string)) {
                    paint.getTextBounds(string, 0, string.length(), this.R);
                    paint.setColor(this.k);
                    if (this.f == 1) {
                        int i2 = this.i;
                        if (i2 == 2) {
                            progressLeft = (getProgressLeft() + (i * length)) - this.R.width();
                        } else if (i2 == 1) {
                            fWidth = (getProgressLeft() + (i * length)) - (this.R.width() / 2.0f);
                        } else {
                            progressLeft = getProgressLeft() + (i * length);
                        }
                        fWidth = progressLeft;
                    } else {
                        try {
                            f = Float.parseFloat(string);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.see.Utils", "pafl", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            f = 0.0f;
                        }
                        C2370351Hjq[] rangeSeekBarState = getRangeSeekBarState();
                        if (C0X2B.LIZ(f, rangeSeekBarState[0].LIZIZ) != -1 && C0X2B.LIZ(f, rangeSeekBarState[1].LIZIZ) != 1 && this.e == 2) {
                            paint.setColor(this.l);
                        }
                        float progressLeft2 = getProgressLeft();
                        float f2 = this.f13691t;
                        float f3 = this.F;
                        fWidth = (progressLeft2 + ((f2 * (f - f3)) / (this.G - f3))) - (this.R.width() / 2.0f);
                    }
                    if (this.j == 0) {
                        progressBottom = getProgressTop() - this.g;
                    } else {
                        progressBottom = getProgressBottom() + this.g + this.R.height();
                    }
                    canvas.drawText(string, fWidth, progressBottom, paint);
                }
                i++;
            }
        }
        if (this.D) {
            LJFF(canvas, this.M);
            LJI(canvas, this.M);
        } else {
            LJI(canvas, this.M);
            LJFF(canvas, this.M);
        }
        SeekBar seekBar = this.S;
        if (seekBar.LIZ == 3) {
            seekBar.LJIIL(true);
        }
        this.S.LIZIZ(canvas);
        if (this.e == 2) {
            SeekBar seekBar2 = this.T;
            if (seekBar2.LIZ == 3) {
                seekBar2.LJIIL(true);
            }
            this.T.LIZIZ(canvas);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = true;
        if (this.H) {
            int action = motionEvent.getAction();
            float f = 1.0f;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            if (this.e == 2) {
                                this.T.LJIIL(false);
                            }
                            SeekBar seekBar = this.U;
                            if (seekBar == this.S || seekBar == this.T) {
                                LJII();
                            }
                            this.S.LJIIL(false);
                            LIZJ(motionEvent.getX(), false);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            LIZIZ(false);
                        }
                    } else {
                        float x = motionEvent.getX();
                        if (Math.abs(x - this.I) <= Math.abs(motionEvent.getY() - this.f13688J) && !this.V0) {
                            zOnTouchEvent = false;
                        } else {
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                this.V0 = true;
                            }
                            if (this.e == 2 && this.S.LJJIFFI == this.T.LJJIFFI) {
                                this.U.LJIIJ();
                                InterfaceC2370381Hjt interfaceC2370381Hjt = this.P0;
                                if (interfaceC2370381Hjt != null) {
                                    interfaceC2370381Hjt.LIZIZ(this);
                                }
                                if (x - this.I > 0.0f) {
                                    SeekBar seekBar2 = this.U;
                                    if (seekBar2 != this.T) {
                                        seekBar2.LJIIL(false);
                                        LJII();
                                        this.U = this.T;
                                    }
                                } else {
                                    SeekBar seekBar3 = this.U;
                                    if (seekBar3 != this.S) {
                                        seekBar3.LJIIL(false);
                                        LJII();
                                        this.U = this.S;
                                    }
                                }
                                InterfaceC2370381Hjt interfaceC2370381Hjt2 = this.P0;
                                if (interfaceC2370381Hjt2 != null) {
                                    interfaceC2370381Hjt2.onStartTrackingTouch();
                                }
                            }
                            LJIIIIZZ();
                            SeekBar seekBar4 = this.U;
                            float f2 = seekBar4.LJJII;
                            if (f2 < 1.0f) {
                                f = 0.1f + f2;
                            }
                            seekBar4.LJJII = f;
                            this.I = x;
                            seekBar4.LJIILJJIL(LIZ(x));
                            this.U.LJIIL(true);
                            LIZJ(x, true);
                            invalidate();
                            LIZIZ(true);
                        }
                    }
                } else {
                    float fLIZ = LIZ(motionEvent.getX());
                    if (LJIIL() && this.C) {
                        this.U.LJIILJJIL(new BigDecimal(fLIZ / r4).setScale(0, RoundingMode.HALF_UP).intValue() * (1.0f / this.A));
                    } else {
                        this.U.LJIILJJIL(fLIZ);
                    }
                    if (this.e == 2) {
                        this.T.LJIIL(false);
                    }
                    this.S.LJIIL(false);
                    this.U.LJIIJ();
                    LJII();
                    LIZJ(motionEvent.getX(), false);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    InterfaceC2370381Hjt interfaceC2370381Hjt3 = this.P0;
                    if (interfaceC2370381Hjt3 != null) {
                        interfaceC2370381Hjt3.LIZIZ(this);
                    }
                    LIZIZ(false);
                }
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                this.I = motionEvent.getX();
                this.f13688J = motionEvent.getY();
                this.V0 = false;
                if (this.e == 2) {
                    if (this.T.LJJIFFI >= 1.0f && this.S.LIZ(motionEvent.getX(), motionEvent.getY())) {
                        this.U = this.S;
                        LJIIIIZZ();
                    } else if (this.T.LIZ(motionEvent.getX(), motionEvent.getY())) {
                        this.U = this.T;
                        LJIIIIZZ();
                    } else {
                        float progressLeft = ((this.I - getProgressLeft()) * 1.0f) / this.f13691t;
                        if (Math.abs(this.S.LJJIFFI - progressLeft) < Math.abs(this.T.LJJIFFI - progressLeft)) {
                            this.U = this.S;
                        } else {
                            this.U = this.T;
                        }
                        this.U.LJIILJJIL(LIZ(this.I));
                    }
                } else {
                    this.U = this.S;
                    LJIIIIZZ();
                }
                InterfaceC2370381Hjt interfaceC2370381Hjt4 = this.P0;
                if (interfaceC2370381Hjt4 != null) {
                    interfaceC2370381Hjt4.onStartTrackingTouch();
                }
                LIZIZ(true);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.see.ran1", "com_ss_android_ugc_aweme_views_seekbar_RangeSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJ(float f, float f2) {
        LJIIJJI(f, f2, this.u);
    }

    public final void LIZJ(float f, boolean z) {
        if (this.P0 == null) {
            return;
        }
        if (LJIIL() && this.C) {
            new BigDecimal(LIZ(f) / (1.0f / this.A)).setScale(0, RoundingMode.HALF_UP).intValue();
            this.P0.LIZ();
        }
        this.P0.LIZJ(getRangeSeekBarState()[0].LIZIZ);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float rawHeight;
        int iMakeMeasureSpec;
        float rawHeight2;
        float fMax;
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        } else if (mode == Integer.MIN_VALUE && (getParent() instanceof ViewGroup) && size == -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((View) getParent()).getMeasuredHeight(), Integer.MIN_VALUE);
        } else {
            if (this.v == 2) {
                if (this.f13690m != null && this.j == 1) {
                    rawHeight2 = getRawHeight();
                    fMax = getTickMarkRawHeight();
                } else {
                    rawHeight2 = getRawHeight();
                    fMax = Math.max(this.S.LJI(), this.T.LJI()) / 2.0f;
                }
                rawHeight = (rawHeight2 - fMax) * 2.0f;
            } else {
                rawHeight = getRawHeight();
            }
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) rawHeight, 1073741824);
        }
        super.onMeasure(i, iMakeMeasureSpec);
    }

    public final void LJIIIZ(float f, float f2) {
        float fMax = Math.max(f, this.F);
        float fMin = Math.min(f2, this.G);
        float fMin2 = Math.min(fMax, fMin);
        float fMax2 = Math.max(fMin2, fMin);
        float f3 = fMax2 - fMin2;
        float f4 = this.u;
        if (f3 < f4) {
            fMin2 = fMax2 - f4;
        }
        float f5 = this.F;
        if (fMin2 >= f5) {
            float f6 = this.G;
            if (fMax2 <= f6) {
                float f7 = f6 - f5;
                this.S.LJJIFFI = Math.abs(fMin2 - f5) / f7;
                if (this.e == 2) {
                    this.T.LJJIFFI = Math.abs(fMax2 - this.F) / f7;
                }
                invalidate();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setProgress() max > (preset max - offsetValue) . #max:");
            sb.append(fMax2);
            sb.append(" #preset max:");
            sb.append(fMax2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setProgress() min < (preset min - offsetValue) . #min:");
        sb2.append(fMin2);
        sb2.append(" #preset min:");
        sb2.append(fMax2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public final void LJFF(Canvas canvas, Paint paint) {
        boolean z;
        Bitmap bitmap = this.W;
        if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.drawBitmap(this.W, (Rect) null, this.N, paint);
        } else {
            paint.setColor(this.p);
            RectF rectF = this.N;
            float f = this.n;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        if (this.e == 2) {
            this.f13689O.top = getProgressTop();
            this.f13689O.left = r1.LJIJJLI + (this.S.LJII() / 2.0f) + (this.f13691t * this.S.LJJIFFI);
            this.f13689O.right = r1.LJIJJLI + (this.T.LJII() / 2.0f) + (this.f13691t * this.T.LJJIFFI);
            this.f13689O.bottom = getProgressBottom();
        } else {
            this.f13689O.top = getProgressTop();
            this.f13689O.left = r4.LJIJJLI + (this.S.LJII() / 2.0f);
            this.f13689O.right = r1.LJIJJLI + (this.S.LJII() / 2.0f) + (this.f13691t * this.S.LJJIFFI);
            this.f13689O.bottom = getProgressBottom();
        }
        Bitmap bitmap2 = this.V;
        if (bitmap2 != null && !bitmap2.isRecycled() && bitmap2.getWidth() > 0 && bitmap2.getHeight() > 0) {
            Rect rect = this.P;
            rect.top = 0;
            rect.bottom = this.V.getHeight();
            int width = this.V.getWidth();
            if (this.e == 2) {
                Rect rect2 = this.P;
                float f2 = width;
                rect2.left = (int) (this.S.LJJIFFI * f2);
                rect2.right = (int) (f2 * this.T.LJJIFFI);
            } else {
                Rect rect3 = this.P;
                rect3.left = 0;
                rect3.right = (int) (width * this.S.LJJIFFI);
            }
            canvas.drawBitmap(this.V, this.P, this.f13689O, (Paint) null);
            return;
        }
        paint.setColor(this.o);
        RectF rectF2 = this.f13689O;
        float f3 = this.n;
        canvas.drawRoundRect(rectF2, f3, f3, paint);
    }

    public final void LJI(Canvas canvas, Paint paint) {
        int i = 0;
        if (LJIIL()) {
            float progressWidth = (getProgressWidth() * 1.0f) / this.A;
            float progressHeight = (this.y - getProgressHeight()) / 2.0f;
            while (i <= this.A) {
                float progressLeft = (getProgressLeft() + (i * progressWidth)) - (this.x / 2.0f);
                this.Q.set(progressLeft, getProgressTop() - progressHeight, this.x + progressLeft, getProgressBottom() + progressHeight);
                if (!((ArrayList) this.H0).isEmpty() && ((ArrayList) this.H0).size() > i) {
                    canvas.drawBitmap((Bitmap) ((ArrayList) this.H0).get(i), (Rect) null, this.Q, paint);
                } else {
                    paint.setColor(this.w);
                    if (this.D) {
                        canvas.drawCircle(progressLeft + (this.x / 2.0f), (getProgressTop() + getProgressBottom()) / 2.0f, this.x, paint);
                    } else {
                        RectF rectF = this.Q;
                        float f = this.z;
                        canvas.drawRoundRect(rectF, f, f, paint);
                    }
                }
                i++;
            }
            return;
        }
        if (this.B) {
            float progressHeight2 = (this.y - getProgressHeight()) / 2.0f;
            do {
                float progressLeft2 = (getProgressLeft() + (getProgressWidth() * i)) - (this.x / 2.0f);
                this.Q.set(progressLeft2, getProgressTop() - progressHeight2, this.x + progressLeft2, getProgressBottom() + progressHeight2);
                if (!((ArrayList) this.H0).isEmpty() && ((ArrayList) this.H0).size() > i) {
                    canvas.drawBitmap((Bitmap) ((ArrayList) this.H0).get(i), (Rect) null, this.Q, paint);
                } else {
                    paint.setColor(this.w);
                    if (this.D) {
                        canvas.drawCircle(progressLeft2 + (this.x / 2.0f), (getProgressTop() + getProgressBottom()) / 2.0f, this.x, paint);
                    } else {
                        RectF rectF2 = this.Q;
                        float f2 = this.z;
                        canvas.drawRoundRect(rectF2, f2, f2, paint);
                    }
                }
                i++;
            } while (i <= 1);
        }
    }

    public RangeSeekBar(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.H = true;
        this.M = new Paint();
        this.N = new RectF();
        this.f13689O = new RectF();
        this.P = new Rect();
        this.Q = new RectF();
        this.R = new Rect();
        this.H0 = new ArrayList();
        this.V0 = false;
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b49, R.attr.__res_0x7f040b4c, R.attr.__res_0x7f040b4e, R.attr.__res_0x7f040b50, R.attr.__res_0x7f040b51, R.attr.__res_0x7f040b52, R.attr.__res_0x7f040b55, R.attr.__res_0x7f040b56, R.attr.__res_0x7f040b57, R.attr.__res_0x7f040b58, R.attr.__res_0x7f040b59, R.attr.__res_0x7f040b5c, R.attr.__res_0x7f040b5e, R.attr.__res_0x7f040b5f, R.attr.__res_0x7f040b61, R.attr.__res_0x7f040b64, R.attr.__res_0x7f040b65, R.attr.__res_0x7f040b66, R.attr.__res_0x7f040b67, R.attr.__res_0x7f040b68, R.attr.__res_0x7f040b6b, R.attr.__res_0x7f040b6c, R.attr.__res_0x7f040b6e, R.attr.__res_0x7f040b6f, R.attr.__res_0x7f040b70, R.attr.__res_0x7f040b71, R.attr.__res_0x7f040b72, R.attr.__res_0x7f040b73, R.attr.__res_0x7f040b74, R.attr.__res_0x7f040b75, R.attr.__res_0x7f040b76, R.attr.__res_0x7f040b77, R.attr.__res_0x7f040b79, R.attr.__res_0x7f040b7a, R.attr.__res_0x7f040b7b, R.attr.__res_0x7f040b7c, R.attr.__res_0x7f040b7d, R.attr.__res_0x7f040b7e, R.attr.__res_0x7f040b7f, R.attr.__res_0x7f040b80, R.attr.__res_0x7f040b81, R.attr.__res_0x7f040b82, R.attr.__res_0x7f040b83, R.attr.__res_0x7f040b84, R.attr.__res_0x7f040b85, R.attr.__res_0x7f040b86, R.attr.__res_0x7f040b87, R.attr.__res_0x7f040b88, R.attr.__res_0x7f040b89, R.attr.__res_0x7f040b8a});
            this.e = typedArrayObtainStyledAttributes.getInt(20, 2);
            this.F = typedArrayObtainStyledAttributes.getFloat(18, 0.0f);
            this.G = typedArrayObtainStyledAttributes.getFloat(17, 100.0f);
            this.u = typedArrayObtainStyledAttributes.getFloat(19, 0.0f);
            this.v = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.o = typedArrayObtainStyledAttributes.getColor(21, -11806366);
            this.n = (int) typedArrayObtainStyledAttributes.getDimension(26, -1.0f);
            this.p = typedArrayObtainStyledAttributes.getColor(22, -2631721);
            this.q = typedArrayObtainStyledAttributes.getResourceId(23, 0);
            this.r = typedArrayObtainStyledAttributes.getResourceId(24, 0);
            this.s = (int) typedArrayObtainStyledAttributes.getDimension(25, C0X2B.LIZIZ(getContext(), 2.0f));
            this.f = typedArrayObtainStyledAttributes.getInt(44, 0);
            this.i = typedArrayObtainStyledAttributes.getInt(41, 1);
            this.j = typedArrayObtainStyledAttributes.getInt(43, 0);
            this.f13690m = typedArrayObtainStyledAttributes.getTextArray(46);
            this.g = (int) typedArrayObtainStyledAttributes.getDimension(48, C0X2B.LIZIZ(getContext(), 7.0f));
            this.h = (int) typedArrayObtainStyledAttributes.getDimension(49, C0X2B.LIZIZ(getContext(), 12.0f));
            this.k = typedArrayObtainStyledAttributes.getColor(47, this.p);
            this.l = typedArrayObtainStyledAttributes.getColor(47, this.o);
            this.A = typedArrayObtainStyledAttributes.getInt(35, 0);
            this.B = typedArrayObtainStyledAttributes.getBoolean(33, false);
            this.w = typedArrayObtainStyledAttributes.getColor(29, -6447715);
            this.z = typedArrayObtainStyledAttributes.getDimension(32, 0.0f);
            this.x = typedArrayObtainStyledAttributes.getDimension(34, 0.0f);
            this.y = typedArrayObtainStyledAttributes.getDimension(31, 0.0f);
            this.E = typedArrayObtainStyledAttributes.getResourceId(30, 0);
            this.C = typedArrayObtainStyledAttributes.getBoolean(27, true);
            this.D = typedArrayObtainStyledAttributes.getBoolean(28, false);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.see.ran1", "inatt6", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.M.setFlags(1);
        this.M.setStyle(Paint.Style.FILL);
        this.M.setColor(this.p);
        this.M.setTextSize(this.h);
        this.S = new SeekBar(this, attributeSet, true);
        SeekBar seekBar = new SeekBar(this, attributeSet, false);
        this.T = seekBar;
        seekBar.LJJIJIL = this.e != 1;
        LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(float r7, float r8, float r9) {
        /*
            r6 = this;
            int r0 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r0 <= 0) goto L82
            r5 = 0
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 < 0) goto L6c
            float r3 = r8 - r7
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r0 >= 0) goto L4e
            r6.G = r8
            r6.F = r7
            r6.u = r9
            float r9 = r9 / r3
            r6.K = r9
            int r1 = r6.e
            r0 = 2
            if (r1 != r0) goto L36
            com.ss.android.ugc.aweme.views.seekbar.SeekBar r3 = r6.S
            float r4 = r3.LJJIFFI
            float r1 = r4 + r9
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L3a
            float r2 = r4 + r9
            com.ss.android.ugc.aweme.views.seekbar.SeekBar r1 = r6.T
            float r0 = r1.LJJIFFI
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3a
            float r4 = r4 + r9
            r1.LJJIFFI = r4
        L36:
            r6.invalidate()
            return
        L3a:
            com.ss.android.ugc.aweme.views.seekbar.SeekBar r0 = r6.T
            float r1 = r0.LJJIFFI
            float r0 = r1 - r9
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto L36
            float r0 = r1 - r9
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L36
            float r1 = r1 - r9
            r3.LJJIFFI = r1
            goto L36
        L4e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setRange() interval must be less than (max - min) ! #minInterval:"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = " #max - min:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L6c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setRange() interval must be greater than zero ! #minInterval:"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L82:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setRange() max must be greater than min ! #max:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = " #min:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.views.seekbar.RangeSeekBar.LJIIJJI(float, float, float):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float fMax;
        super.onSizeChanged(i, i2, i3, i4);
        int paddingBottom = (i2 - getPaddingBottom()) - getPaddingTop();
        if (i2 > 0) {
            int i5 = this.v;
            if (i5 == 0) {
                SeekBar seekBar = this.S;
                if (seekBar.LIZ == 1 && this.T.LIZ == 1) {
                    fMax = 0.0f;
                } else {
                    fMax = Math.max(seekBar.LIZLLL(), this.T.LIZLLL());
                }
                float fMax2 = Math.max(this.S.LJI(), this.T.LJI());
                float f = this.s;
                float f2 = fMax2 - (f / 2.0f);
                this.a = (int) (((f2 - f) / 2.0f) + fMax);
                if (this.f13690m != null && this.j == 0) {
                    this.a = (int) Math.max(getTickMarkRawHeight(), fMax + ((f2 - this.s) / 2.0f));
                }
                this.b = this.a + this.s;
            } else if (i5 == 1) {
                if (this.f13690m != null && this.j == 1) {
                    this.b = paddingBottom - getTickMarkRawHeight();
                } else {
                    this.b = (int) ((paddingBottom - (Math.max(this.S.LJI(), this.T.LJI()) / 2.0f)) + (this.s / 2.0f));
                }
                this.a = this.b - this.s;
            } else {
                int i6 = this.s;
                int i7 = (paddingBottom - i6) / 2;
                this.a = i7;
                this.b = i7 + i6;
            }
            int iMax = ((int) Math.max(this.S.LJII(), this.T.LJII())) / 2;
            this.c = getPaddingLeft() + iMax;
            int paddingRight = (i - iMax) - getPaddingRight();
            this.d = paddingRight;
            this.f13691t = paddingRight - this.c;
            this.N.set(getProgressLeft(), getProgressTop(), getProgressRight(), getProgressBottom());
            this.L0 = i - this.d;
            if (this.n <= 0.0f) {
                this.n = (int) ((getProgressBottom() - getProgressTop()) * 0.45f);
            }
            LIZLLL();
        }
        LJIIJJI(this.F, this.G, this.u);
        int progressBottom = (getProgressBottom() + getProgressTop()) / 2;
        this.S.LJIIJJI(getProgressLeft(), progressBottom);
        if (this.e == 2) {
            this.T.LJIIJJI(getProgressLeft(), progressBottom);
        }
    }
}
