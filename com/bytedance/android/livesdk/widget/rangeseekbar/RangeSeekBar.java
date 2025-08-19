package com.bytedance.android.livesdk.widget.rangeseekbar;

import X.C0X2A;
import X.C0XNL;
import X.C2370341Hjp;
import android.content.Context;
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
    public float A;
    public int B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public float G;
    public float H;
    public Bitmap H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public float f6956J;
    public float K;
    public float L;
    public final List<Bitmap> L0;
    public boolean M;
    public final Paint N;

    /* renamed from: O, reason: collision with root package name */
    public final RectF f6957O;
    public final RectF P;
    public int P0;
    public final Rect Q;
    public final RectF R;
    public final Rect S;
    public SeekBar T;
    public SeekBar U;
    public SeekBar V;
    public OnRangeChangedListener V0;
    public Bitmap W;
    public int a;
    public int b;
    public boolean b1;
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
    public CharSequence[] f6958m;
    public float n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6959t;
    public float u;
    public int v;
    public int w;
    public int x;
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
        return this.T;
    }

    public float getMaxProgress() {
        return this.H;
    }

    public float getMinInterval() {
        return this.u;
    }

    public float getMinProgress() {
        return this.G;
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
        return this.P0;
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
        return this.f6959t;
    }

    public SeekBar getRightSeekBar() {
        return this.U;
    }

    public int getSeekBarMode() {
        return this.e;
    }

    public int getStepCount() {
        return this.B;
    }

    public List<Bitmap> getStepsBitmaps() {
        return this.L0;
    }

    public int getStepsCircleBorderColor() {
        return this.w;
    }

    public int getStepsColor() {
        return this.x;
    }

    public int getStepsDrawableId() {
        return this.F;
    }

    public float getStepsHeight() {
        return this.z;
    }

    public float getStepsRadius() {
        return this.A;
    }

    public float getStepsWidth() {
        return this.y;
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
        return this.f6958m;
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

    public final boolean LJIIJJI() {
        if (this.B >= 1 && this.z > 0.0f && this.y > 0.0f) {
            return true;
        }
        return false;
    }

    public int getTickMarkRawHeight() {
        CharSequence[] charSequenceArr = this.f6958m;
        if (charSequenceArr == null || charSequenceArr.length <= 0) {
            return 0;
        }
        return this.g + C0X2A.LJ(this.h, String.valueOf(charSequenceArr[0])).height() + 3;
    }

    public final void LIZLLL() {
        if (this.W == null) {
            this.W = C0X2A.LIZLLL(getContext(), this.f6959t, this.s, this.q);
        }
        if (this.H0 == null) {
            this.H0 = C0X2A.LIZLLL(getContext(), this.f6959t, this.s, this.r);
        }
    }

    public final void LJ() {
        if (LJIIJJI() && this.F != 0 && this.L0.isEmpty()) {
            Bitmap bitmapLIZLLL = C0X2A.LIZLLL(getContext(), (int) this.y, (int) this.z, this.F);
            for (int i = 0; i <= this.B; i++) {
                this.L0.add(bitmapLIZLLL);
            }
        }
    }

    public final void LJII() {
        SeekBar seekBar = this.V;
        if (seekBar != null && seekBar.LJIJJLI > 1.0f && this.M) {
            this.M = false;
            seekBar.LJJJJI = seekBar.LJIJ;
            seekBar.LJJJJIZL = seekBar.LJIJI;
            int progressBottom = seekBar.LJJIJLIJ.getProgressBottom();
            int i = seekBar.LJJJJIZL;
            int i2 = i / 2;
            seekBar.LJJI = progressBottom - i2;
            seekBar.LJJIFFI = progressBottom + i2;
            seekBar.LJIIL(seekBar.LJIILLIIL, seekBar.LJJJJI, i);
        }
    }

    public final void LJIIIIZZ() {
        SeekBar seekBar = this.V;
        if (seekBar != null && seekBar.LJIJJLI > 1.0f && !this.M) {
            this.M = true;
            seekBar.LJJJJI = (int) seekBar.LJI();
            seekBar.LJJJJIZL = (int) seekBar.LJFF();
            int progressBottom = seekBar.LJJIJLIJ.getProgressBottom();
            int i = seekBar.LJJJJIZL;
            int i2 = i / 2;
            seekBar.LJJI = progressBottom - i2;
            seekBar.LJJIFFI = progressBottom + i2;
            seekBar.LJIIL(seekBar.LJIILLIIL, seekBar.LJJJJI, i);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.G;
        savedState.b = this.H;
        savedState.c = this.u;
        C2370341Hjp[] rangeSeekBarState = getRangeSeekBarState();
        savedState.e = rangeSeekBarState[0].LIZIZ;
        savedState.f = rangeSeekBarState[1].LIZIZ;
        return savedState;
    }

    public C2370341Hjp[] getRangeSeekBarState() {
        C2370341Hjp c2370341Hjp = new C2370341Hjp();
        SeekBar seekBar = this.T;
        float minProgress = seekBar.LJJIJLIJ.getMinProgress() + ((seekBar.LJJIJLIJ.getMaxProgress() - seekBar.LJJIJLIJ.getMinProgress()) * seekBar.LJJII);
        c2370341Hjp.LIZIZ = minProgress;
        c2370341Hjp.LIZ = String.valueOf(minProgress);
        if (C0X2A.LIZ(c2370341Hjp.LIZIZ, this.G) == 0) {
            c2370341Hjp.LIZJ = true;
        } else if (C0X2A.LIZ(c2370341Hjp.LIZIZ, this.H) == 0) {
            c2370341Hjp.LIZLLL = true;
        }
        C2370341Hjp c2370341Hjp2 = new C2370341Hjp();
        if (this.e == 2) {
            SeekBar seekBar2 = this.U;
            float minProgress2 = seekBar2.LJJIJLIJ.getMinProgress() + ((seekBar2.LJJIJLIJ.getMaxProgress() - seekBar2.LJJIJLIJ.getMinProgress()) * seekBar2.LJJII);
            c2370341Hjp2.LIZIZ = minProgress2;
            c2370341Hjp2.LIZ = String.valueOf(minProgress2);
            if (C0X2A.LIZ(this.U.LJJII, this.G) == 0) {
                c2370341Hjp2.LIZJ = true;
            } else if (C0X2A.LIZ(this.U.LJJII, this.H) == 0) {
                c2370341Hjp2.LIZLLL = true;
            }
        }
        return new C2370341Hjp[]{c2370341Hjp, c2370341Hjp2};
    }

    public float getRawHeight() {
        if (this.e == 1) {
            float fLJFF = r2.LIZLLL + r2.LJII + r2.LJFF + this.T.LJFF();
            if (this.j == 1 && this.f6958m != null) {
                return (fLJFF - (this.T.LJFF() / 2.0f)) + (this.s / 2.0f) + Math.max((this.T.LJFF() - this.s) / 2.0f, getTickMarkRawHeight());
            }
            return fLJFF;
        }
        float fMax = Math.max(r2.LIZLLL + r2.LJII + r2.LJFF + this.T.LJFF(), r2.LIZLLL + r2.LJII + r2.LJFF + this.U.LJFF());
        if (this.j != 1 || this.f6958m == null) {
            return fMax;
        }
        float fMax2 = Math.max(this.T.LJFF(), this.U.LJFF());
        return (fMax - (fMax2 / 2.0f)) + (this.s / 2.0f) + Math.max((fMax2 - this.s) / 2.0f, getTickMarkRawHeight());
    }

    public void setGravity(int i) {
        this.v = i;
    }

    public void setOnRangeChangedListener(OnRangeChangedListener onRangeChangedListener) {
        this.V0 = onRangeChangedListener;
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
        this.f6959t = i;
    }

    public void setStepCircleStyle(boolean z) {
        this.E = z;
    }

    public void setStepCount(int i) {
        this.B = i;
    }

    public void setStepsAutoBonding(boolean z) {
        this.D = z;
    }

    public void setStepsCircleBorderColor(int i) {
        this.w = i;
    }

    public void setStepsColor(int i) {
        this.x = i;
    }

    public void setStepsHeight(float f) {
        this.z = f;
    }

    public void setStepsRadius(float f) {
        this.A = f;
    }

    public void setStepsWidth(float f) {
        this.y = f;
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
        this.f6958m = charSequenceArr;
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
        this.I = z;
    }

    public void setProgress(float f) {
        LJIIIZ(f, this.H);
    }

    public void setTypeface(Typeface typeface) {
        this.N.setTypeface(typeface);
    }

    public void setIndicatorText(String str) {
        this.T.LJJIJIIJIL = str;
        if (this.e == 2) {
            this.U.LJJIJIIJIL = str;
        }
    }

    public void setIndicatorTextStringFormat(String str) {
        this.T.LJJIL = str;
        if (this.e == 2) {
            this.U.LJJIL = str;
        }
    }

    public void setProgressDefaultDrawableId(int i) {
        this.r = i;
        this.H0 = null;
        LIZLLL();
    }

    public void setProgressDrawableId(int i) {
        this.q = i;
        this.W = null;
        LIZLLL();
    }

    public void setSeekBarMode(int i) {
        this.e = i;
        SeekBar seekBar = this.U;
        boolean z = true;
        if (i == 1) {
            z = false;
        }
        seekBar.LJJIJL = z;
    }

    public void setStep(int i) {
        int i2 = this.B;
        if (i2 <= 0) {
            return;
        }
        setProgress((i * 100.0f) / i2);
    }

    public void setStepsDrawableId(int i) {
        ((ArrayList) this.L0).clear();
        this.F = i;
        LJ();
    }

    public void setIndicatorTextDecimalFormat(String str) {
        SeekBar seekBar = this.T;
        seekBar.getClass();
        seekBar.LJJJJ = new DecimalFormat(str);
        if (this.e == 2) {
            SeekBar seekBar2 = this.U;
            seekBar2.getClass();
            seekBar2.LJJJJ = new DecimalFormat(str);
        }
    }

    public final void LIZIZ(boolean z) {
        SeekBar seekBar;
        boolean z2 = false;
        if (z && (seekBar = this.V) != null) {
            SeekBar seekBar2 = this.T;
            if (seekBar == seekBar2) {
                z2 = true;
            }
            seekBar2.LJJIJIL = z2;
            if (this.e == 2) {
                this.U.LJJIJIL = !z2;
                return;
            }
            return;
        }
        this.T.LJJIJIL = false;
        if (this.e != 2) {
            return;
        }
        this.U.LJJIJIL = false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        try {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            LJIIJ(savedState.a, savedState.b, savedState.c);
            LJIIIZ(savedState.e, savedState.f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.ran.ran1", "ores7ins1sta1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setStepsBitmaps(List<Bitmap> list) {
        if (list != null && !list.isEmpty() && list.size() > this.B) {
            ((ArrayList) this.L0).clear();
            ((ArrayList) this.L0).addAll(list);
            return;
        }
        throw new IllegalArgumentException("stepsBitmaps must > stepCount !");
    }

    public final float LIZ(float f) {
        float f2 = 0.0f;
        if (this.V == null) {
            return 0.0f;
        }
        float progressLeft = ((f - getProgressLeft()) * 1.0f) / this.f6959t;
        if (f >= getProgressLeft()) {
            if (f > getProgressRight()) {
                f2 = 1.0f;
            } else {
                f2 = progressLeft;
            }
        }
        if (this.e == 2) {
            SeekBar seekBar = this.V;
            SeekBar seekBar2 = this.T;
            if (seekBar == seekBar2) {
                float f3 = this.U.LJJII;
                float f4 = this.L;
                if (f2 > f3 - f4) {
                    return f3 - f4;
                }
                return f2;
            }
            if (seekBar != this.U) {
                return f2;
            }
            float f5 = seekBar2.LJJII;
            float f6 = this.L;
            if (f2 >= f5 + f6) {
                return f2;
            }
            return f5 + f6;
        }
        return f2;
    }

    public void setStepsDrawable(List<Integer> list) {
        if (list != null && !list.isEmpty() && list.size() > this.B) {
            if (LJIIJJI()) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < list.size(); i++) {
                    arrayList.add(C0X2A.LIZLLL(getContext(), (int) this.y, (int) this.z, list.get(i).intValue()));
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
        Paint paint = this.N;
        CharSequence[] charSequenceArr = this.f6958m;
        if (charSequenceArr != null) {
            int length = this.f6959t / (charSequenceArr.length - 1);
            int i = 0;
            while (true) {
                CharSequence[] charSequenceArr2 = this.f6958m;
                if (i >= charSequenceArr2.length) {
                    break;
                }
                String string = charSequenceArr2[i].toString();
                if (!TextUtils.isEmpty(string)) {
                    paint.getTextBounds(string, 0, string.length(), this.S);
                    paint.setColor(this.k);
                    if (this.f == 1) {
                        int i2 = this.i;
                        if (i2 == 2) {
                            progressLeft = (getProgressLeft() + (i * length)) - this.S.width();
                        } else if (i2 == 1) {
                            fWidth = (getProgressLeft() + (i * length)) - (this.S.width() / 2.0f);
                        } else {
                            progressLeft = getProgressLeft() + (i * length);
                        }
                        fWidth = progressLeft;
                    } else {
                        try {
                            f = Float.parseFloat(string);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.w.ran.Utils", "pafl", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            f = 0.0f;
                        }
                        C2370341Hjp[] rangeSeekBarState = getRangeSeekBarState();
                        if (C0X2A.LIZ(f, rangeSeekBarState[0].LIZIZ) != -1 && C0X2A.LIZ(f, rangeSeekBarState[1].LIZIZ) != 1 && this.e == 2) {
                            paint.setColor(this.l);
                        }
                        float progressLeft2 = getProgressLeft();
                        float f2 = this.f6959t;
                        float f3 = this.G;
                        fWidth = (progressLeft2 + ((f2 * (f - f3)) / (this.H - f3))) - (this.S.width() / 2.0f);
                    }
                    if (this.j == 0) {
                        progressBottom = getProgressTop() - this.g;
                    } else {
                        progressBottom = getProgressBottom() + this.g + this.S.height();
                    }
                    canvas.drawText(string, fWidth, progressBottom, paint);
                }
                i++;
            }
        }
        if (this.E) {
            LJFF(canvas, this.N);
            LJI(canvas, this.N);
        } else {
            LJI(canvas, this.N);
            LJFF(canvas, this.N);
        }
        SeekBar seekBar = this.T;
        if (seekBar.LIZ == 3) {
            seekBar.LJIIJJI(true);
        }
        this.T.LIZIZ(canvas);
        if (this.e == 2) {
            SeekBar seekBar2 = this.U;
            if (seekBar2.LIZ == 3) {
                seekBar2.LJIIJJI(true);
            }
            this.U.LIZIZ(canvas);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean zOnTouchEvent = true;
        if (this.I) {
            int action = motionEvent.getAction();
            float f = 1.0f;
            boolean z2 = false;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            if (this.e == 2) {
                                this.U.LJIIJJI(false);
                            }
                            SeekBar seekBar = this.V;
                            if (seekBar == this.T || seekBar == this.U) {
                                LJII();
                            }
                            this.T.LJIIJJI(false);
                            LIZJ(motionEvent.getX(), false);
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            LIZIZ(false);
                        }
                    } else {
                        float x = motionEvent.getX();
                        if (Math.abs(x - this.f6956J) <= Math.abs(motionEvent.getY() - this.K) && !this.b1) {
                            zOnTouchEvent = false;
                        } else {
                            if (getParent() != null) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                this.b1 = true;
                            }
                            if (this.e == 2 && this.T.LJJII == this.U.LJJII) {
                                this.V.LJIIIZ();
                                OnRangeChangedListener onRangeChangedListener = this.V0;
                                if (onRangeChangedListener != null) {
                                    if (this.V == this.T) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    onRangeChangedListener.onStopTrackingTouch(this, z);
                                }
                                if (x - this.f6956J > 0.0f) {
                                    SeekBar seekBar2 = this.V;
                                    if (seekBar2 != this.U) {
                                        seekBar2.LJIIJJI(false);
                                        LJII();
                                        this.V = this.U;
                                    }
                                } else {
                                    SeekBar seekBar3 = this.V;
                                    if (seekBar3 != this.T) {
                                        seekBar3.LJIIJJI(false);
                                        LJII();
                                        this.V = this.T;
                                    }
                                }
                                OnRangeChangedListener onRangeChangedListener2 = this.V0;
                                if (onRangeChangedListener2 != null) {
                                    if (this.V == this.T) {
                                        z2 = true;
                                    }
                                    onRangeChangedListener2.onStartTrackingTouch(this, z2);
                                }
                            }
                            LJIIIIZZ();
                            SeekBar seekBar4 = this.V;
                            float f2 = seekBar4.LJJIII;
                            if (f2 < 1.0f) {
                                f = 0.1f + f2;
                            }
                            seekBar4.LJJIII = f;
                            this.f6956J = x;
                            seekBar4.LJIILIIL(LIZ(x));
                            this.V.LJIIJJI(true);
                            LIZJ(x, true);
                            invalidate();
                            LIZIZ(true);
                        }
                    }
                } else {
                    float fLIZ = LIZ(motionEvent.getX());
                    if (LJIIJJI() && this.D) {
                        this.V.LJIILIIL(new BigDecimal(fLIZ / r5).setScale(0, RoundingMode.HALF_UP).intValue() * (1.0f / this.B));
                    } else {
                        this.V.LJIILIIL(fLIZ);
                    }
                    if (this.e == 2) {
                        this.U.LJIIJJI(false);
                    }
                    this.T.LJIIJJI(false);
                    this.V.LJIIIZ();
                    LJII();
                    LIZJ(motionEvent.getX(), false);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    OnRangeChangedListener onRangeChangedListener3 = this.V0;
                    if (onRangeChangedListener3 != null) {
                        if (this.V != this.T) {
                            zOnTouchEvent = false;
                        }
                        onRangeChangedListener3.onStopTrackingTouch(this, zOnTouchEvent);
                    }
                    LIZIZ(false);
                }
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                this.f6956J = motionEvent.getX();
                this.K = motionEvent.getY();
                this.b1 = false;
                if (this.e == 2) {
                    if (this.U.LJJII >= 1.0f && this.T.LIZ(motionEvent.getX(), motionEvent.getY())) {
                        this.V = this.T;
                        LJIIIIZZ();
                    } else if (this.U.LIZ(motionEvent.getX(), motionEvent.getY())) {
                        this.V = this.U;
                        LJIIIIZZ();
                    } else {
                        float progressLeft = ((this.f6956J - getProgressLeft()) * 1.0f) / this.f6959t;
                        if (Math.abs(this.T.LJJII - progressLeft) < Math.abs(this.U.LJJII - progressLeft)) {
                            this.V = this.T;
                        } else {
                            this.V = this.U;
                        }
                        this.V.LJIILIIL(LIZ(this.f6956J));
                    }
                } else {
                    this.V = this.T;
                    LJIIIIZZ();
                }
                OnRangeChangedListener onRangeChangedListener4 = this.V0;
                if (onRangeChangedListener4 != null) {
                    if (this.V == this.T) {
                        z2 = true;
                    }
                    onRangeChangedListener4.onStartTrackingTouch(this, z2);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ran.ran1", "com_bytedance_android_livesdk_widget_rangeseekbar_RangeSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(float f, boolean z) {
        if (this.V0 == null) {
            return;
        }
        if (LJIIJJI() && this.D) {
            this.V0.onStep(this, new BigDecimal(LIZ(f) / (1.0f / this.B)).setScale(0, RoundingMode.HALF_UP).intValue(), z);
        }
        C2370341Hjp[] rangeSeekBarState = getRangeSeekBarState();
        this.V0.onRangeChanged(this, rangeSeekBarState[0].LIZIZ, rangeSeekBarState[1].LIZIZ, z);
    }

    public final void LJIIIZ(float f, float f2) {
        float fMin = Math.min(f, f2);
        float fMax = Math.max(fMin, f2);
        float f3 = fMax - fMin;
        float f4 = this.u;
        if (f3 < f4) {
            fMin = fMax - f4;
        }
        float f5 = this.G;
        if (fMin >= f5) {
            float f6 = this.H;
            if (fMax <= f6) {
                float f7 = f6 - f5;
                this.T.LJJII = Math.abs(fMin - f5) / f7;
                if (this.e == 2) {
                    this.U.LJJII = Math.abs(fMax - this.G) / f7;
                }
                invalidate();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setProgress() max > (preset max - offsetValue) . #max:");
            sb.append(fMax);
            sb.append(" #preset max:");
            sb.append(fMax);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setProgress() min < (preset min - offsetValue) . #min:");
        sb2.append(fMin);
        sb2.append(" #preset min:");
        sb2.append(fMax);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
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
                if (this.f6958m != null && this.j == 1) {
                    rawHeight2 = getRawHeight();
                    fMax = getTickMarkRawHeight();
                } else {
                    rawHeight2 = getRawHeight();
                    fMax = Math.max(this.T.LJFF(), this.U.LJFF()) / 2.0f;
                }
                rawHeight = (rawHeight2 - fMax) * 2.0f;
            } else {
                rawHeight = getRawHeight();
            }
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) rawHeight, 1073741824);
        }
        super.onMeasure(i, iMakeMeasureSpec);
    }

    public final void LJFF(Canvas canvas, Paint paint) {
        boolean z;
        Bitmap bitmap = this.H0;
        if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.drawBitmap(this.H0, (Rect) null, this.f6957O, paint);
        } else {
            paint.setColor(this.p);
            RectF rectF = this.f6957O;
            float f = this.n;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        if (this.e == 2) {
            this.P.top = getProgressTop();
            this.P.left = r1.LJIL + (this.T.LJI() / 2.0f) + (this.f6959t * this.T.LJJII);
            this.P.right = r1.LJIL + (this.U.LJI() / 2.0f) + (this.f6959t * this.U.LJJII);
            this.P.bottom = getProgressBottom();
        } else {
            this.P.top = getProgressTop();
            this.P.left = r4.LJIL + (this.T.LJI() / 2.0f);
            this.P.right = r1.LJIL + (this.T.LJI() / 2.0f) + (this.f6959t * this.T.LJJII);
            this.P.bottom = getProgressBottom();
        }
        Bitmap bitmap2 = this.W;
        if (bitmap2 != null && !bitmap2.isRecycled() && bitmap2.getWidth() > 0 && bitmap2.getHeight() > 0) {
            Rect rect = this.Q;
            rect.top = 0;
            rect.bottom = this.W.getHeight();
            int width = this.W.getWidth();
            if (this.e == 2) {
                Rect rect2 = this.Q;
                float f2 = width;
                rect2.left = (int) (this.T.LJJII * f2);
                rect2.right = (int) (f2 * this.U.LJJII);
            } else {
                Rect rect3 = this.Q;
                rect3.left = 0;
                rect3.right = (int) (width * this.T.LJJII);
            }
            canvas.drawBitmap(this.W, this.Q, this.P, (Paint) null);
            return;
        }
        paint.setColor(this.o);
        RectF rectF2 = this.P;
        float f3 = this.n;
        canvas.drawRoundRect(rectF2, f3, f3, paint);
    }

    public final void LJI(Canvas canvas, Paint paint) {
        int i = 0;
        if (LJIIJJI()) {
            float progressWidth = (getProgressWidth() * 1.0f) / this.B;
            float progressHeight = (this.z - getProgressHeight()) / 2.0f;
            while (i <= this.B) {
                float progressLeft = (getProgressLeft() + (i * progressWidth)) - (this.y / 2.0f);
                this.R.set(progressLeft, getProgressTop() - progressHeight, this.y + progressLeft, getProgressBottom() + progressHeight);
                if (!((ArrayList) this.L0).isEmpty() && ((ArrayList) this.L0).size() > i) {
                    canvas.drawBitmap((Bitmap) ((ArrayList) this.L0).get(i), (Rect) null, this.R, paint);
                } else {
                    int i2 = this.w;
                    if (i2 != 0) {
                        paint.setColor(i2);
                        float f = progressLeft + (this.y / 2.0f);
                        float progressTop = (getProgressTop() + getProgressBottom()) / 2.0f;
                        canvas.drawCircle(f, progressTop, this.y, paint);
                        paint.setColor(this.x);
                        if (this.E) {
                            canvas.drawCircle(f, progressTop, this.y - 1.0f, paint);
                        } else {
                            RectF rectF = this.R;
                            float f2 = this.A;
                            canvas.drawRoundRect(rectF, f2, f2, paint);
                        }
                    } else {
                        paint.setColor(this.x);
                        if (this.E) {
                            canvas.drawCircle(progressLeft + (this.y / 2.0f), (getProgressTop() + getProgressBottom()) / 2.0f, this.y, paint);
                        } else {
                            RectF rectF2 = this.R;
                            float f3 = this.A;
                            canvas.drawRoundRect(rectF2, f3, f3, paint);
                        }
                    }
                }
                i++;
            }
            return;
        }
        if (this.C) {
            float progressHeight2 = (this.z - getProgressHeight()) / 2.0f;
            do {
                float progressLeft2 = (getProgressLeft() + (getProgressWidth() * i)) - (this.y / 2.0f);
                this.R.set(progressLeft2, getProgressTop() - progressHeight2, this.y + progressLeft2, getProgressBottom() + progressHeight2);
                if (!((ArrayList) this.L0).isEmpty() && ((ArrayList) this.L0).size() > i) {
                    canvas.drawBitmap((Bitmap) ((ArrayList) this.L0).get(i), (Rect) null, this.R, paint);
                } else {
                    paint.setColor(this.x);
                    if (this.E) {
                        canvas.drawCircle(progressLeft2 + (this.y / 2.0f), (getProgressTop() + getProgressBottom()) / 2.0f, this.y, paint);
                    } else {
                        RectF rectF3 = this.R;
                        float f4 = this.A;
                        canvas.drawRoundRect(rectF3, f4, f4, paint);
                    }
                }
                i++;
            } while (i <= 1);
        }
    }

    public RangeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = true;
        this.N = new Paint();
        this.f6957O = new RectF();
        this.P = new RectF();
        this.Q = new Rect();
        this.R = new RectF();
        this.S = new Rect();
        this.L0 = new ArrayList();
        this.b1 = false;
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b49, R.attr.__res_0x7f040b4c, R.attr.__res_0x7f040b4e, R.attr.__res_0x7f040b50, R.attr.__res_0x7f040b51, R.attr.__res_0x7f040b52, R.attr.__res_0x7f040b55, R.attr.__res_0x7f040b56, R.attr.__res_0x7f040b57, R.attr.__res_0x7f040b58, R.attr.__res_0x7f040b59, R.attr.__res_0x7f040b5c, R.attr.__res_0x7f040b5e, R.attr.__res_0x7f040b5f, R.attr.__res_0x7f040b61, R.attr.__res_0x7f040b64, R.attr.__res_0x7f040b65, R.attr.__res_0x7f040b66, R.attr.__res_0x7f040b67, R.attr.__res_0x7f040b68, R.attr.__res_0x7f040b6b, R.attr.__res_0x7f040b6c, R.attr.__res_0x7f040b6e, R.attr.__res_0x7f040b6f, R.attr.__res_0x7f040b70, R.attr.__res_0x7f040b71, R.attr.__res_0x7f040b72, R.attr.__res_0x7f040b73, R.attr.__res_0x7f040b74, R.attr.__res_0x7f040b75, R.attr.__res_0x7f040b76, R.attr.__res_0x7f040b77, R.attr.__res_0x7f040b79, R.attr.__res_0x7f040b7a, R.attr.__res_0x7f040b7b, R.attr.__res_0x7f040b7c, R.attr.__res_0x7f040b7d, R.attr.__res_0x7f040b7e, R.attr.__res_0x7f040b7f, R.attr.__res_0x7f040b80, R.attr.__res_0x7f040b81, R.attr.__res_0x7f040b82, R.attr.__res_0x7f040b83, R.attr.__res_0x7f040b84, R.attr.__res_0x7f040b85, R.attr.__res_0x7f040b86, R.attr.__res_0x7f040b87, R.attr.__res_0x7f040b88, R.attr.__res_0x7f040b89, R.attr.__res_0x7f040b8a});
            this.e = typedArrayObtainStyledAttributes.getInt(20, 2);
            this.G = typedArrayObtainStyledAttributes.getFloat(18, 0.0f);
            this.H = typedArrayObtainStyledAttributes.getFloat(17, 100.0f);
            this.u = typedArrayObtainStyledAttributes.getFloat(19, 0.0f);
            this.v = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.o = typedArrayObtainStyledAttributes.getColor(21, -11806366);
            this.n = (int) typedArrayObtainStyledAttributes.getDimension(26, -1.0f);
            this.p = typedArrayObtainStyledAttributes.getColor(22, -2631721);
            this.q = typedArrayObtainStyledAttributes.getResourceId(23, 0);
            this.r = typedArrayObtainStyledAttributes.getResourceId(24, 0);
            this.s = (int) typedArrayObtainStyledAttributes.getDimension(25, C0X2A.LIZIZ(getContext(), 2.0f));
            this.f = typedArrayObtainStyledAttributes.getInt(44, 0);
            this.i = typedArrayObtainStyledAttributes.getInt(41, 1);
            this.j = typedArrayObtainStyledAttributes.getInt(43, 0);
            this.f6958m = typedArrayObtainStyledAttributes.getTextArray(46);
            this.g = (int) typedArrayObtainStyledAttributes.getDimension(48, C0X2A.LIZIZ(getContext(), 7.0f));
            this.h = (int) typedArrayObtainStyledAttributes.getDimension(49, C0X2A.LIZIZ(getContext(), 12.0f));
            this.k = typedArrayObtainStyledAttributes.getColor(47, this.p);
            this.l = typedArrayObtainStyledAttributes.getColor(47, this.o);
            this.B = typedArrayObtainStyledAttributes.getInt(35, 0);
            this.C = typedArrayObtainStyledAttributes.getBoolean(33, false);
            this.x = typedArrayObtainStyledAttributes.getColor(29, -6447715);
            this.A = typedArrayObtainStyledAttributes.getDimension(32, 0.0f);
            this.y = typedArrayObtainStyledAttributes.getDimension(34, 0.0f);
            this.z = typedArrayObtainStyledAttributes.getDimension(31, 0.0f);
            this.F = typedArrayObtainStyledAttributes.getResourceId(30, 0);
            this.D = typedArrayObtainStyledAttributes.getBoolean(27, true);
            this.E = typedArrayObtainStyledAttributes.getBoolean(28, false);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.ran.ran1", "inatt6", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.N.setFlags(1);
        this.N.setStyle(Paint.Style.FILL);
        this.N.setColor(this.p);
        this.N.setTextSize(this.h);
        this.T = new SeekBar(this, attributeSet, true);
        SeekBar seekBar = new SeekBar(this, attributeSet, false);
        this.U = seekBar;
        seekBar.LJJIJL = this.e != 1;
        LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(float r7, float r8, float r9) {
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
            r6.H = r8
            r6.G = r7
            r6.u = r9
            float r9 = r9 / r3
            r6.L = r9
            int r1 = r6.e
            r0 = 2
            if (r1 != r0) goto L36
            com.bytedance.android.livesdk.widget.rangeseekbar.SeekBar r3 = r6.T
            float r4 = r3.LJJII
            float r1 = r4 + r9
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L3a
            float r2 = r4 + r9
            com.bytedance.android.livesdk.widget.rangeseekbar.SeekBar r1 = r6.U
            float r0 = r1.LJJII
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3a
            float r4 = r4 + r9
            r1.LJJII = r4
        L36:
            r6.invalidate()
            return
        L3a:
            com.bytedance.android.livesdk.widget.rangeseekbar.SeekBar r0 = r6.U
            float r1 = r0.LJJII
            float r0 = r1 - r9
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto L36
            float r0 = r1 - r9
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L36
            float r1 = r1 - r9
            r3.LJJII = r1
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar.LJIIJ(float, float, float):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float fMax;
        super.onSizeChanged(i, i2, i3, i4);
        int paddingBottom = (i2 - getPaddingBottom()) - getPaddingTop();
        if (i2 > 0) {
            int i5 = this.v;
            if (i5 == 0) {
                SeekBar seekBar = this.T;
                if (seekBar.LIZ == 1 && this.U.LIZ == 1) {
                    fMax = 0.0f;
                } else {
                    fMax = Math.max(seekBar.LIZLLL(), this.U.LIZLLL());
                }
                float fMax2 = Math.max(this.T.LJFF(), this.U.LJFF());
                float f = this.s;
                float f2 = fMax2 - (f / 2.0f);
                this.a = (int) (((f2 - f) / 2.0f) + fMax);
                if (this.f6958m != null && this.j == 0) {
                    this.a = (int) Math.max(getTickMarkRawHeight(), fMax + ((f2 - this.s) / 2.0f));
                }
                this.b = this.a + this.s;
            } else if (i5 == 1) {
                if (this.f6958m != null && this.j == 1) {
                    this.b = paddingBottom - getTickMarkRawHeight();
                } else {
                    this.b = (int) ((paddingBottom - (Math.max(this.T.LJFF(), this.U.LJFF()) / 2.0f)) + (this.s / 2.0f));
                }
                this.a = this.b - this.s;
            } else {
                int i6 = this.s;
                int i7 = (paddingBottom - i6) / 2;
                this.a = i7;
                this.b = i7 + i6;
            }
            int iMax = ((int) Math.max(this.T.LJI(), this.U.LJI())) / 2;
            this.c = getPaddingLeft() + iMax;
            int paddingRight = (i - iMax) - getPaddingRight();
            this.d = paddingRight;
            this.f6959t = paddingRight - this.c;
            this.f6957O.set(getProgressLeft(), getProgressTop(), getProgressRight(), getProgressBottom());
            this.P0 = i - this.d;
            if (this.n <= 0.0f) {
                this.n = (int) ((getProgressBottom() - getProgressTop()) * 0.45f);
            }
            LIZLLL();
        }
        LJIIJ(this.G, this.H, this.u);
        int progressBottom = (getProgressBottom() + getProgressTop()) / 2;
        this.T.LJIIJ(getProgressLeft(), progressBottom);
        if (this.e == 2) {
            this.U.LJIIJ(getProgressLeft(), progressBottom);
        }
    }
}
