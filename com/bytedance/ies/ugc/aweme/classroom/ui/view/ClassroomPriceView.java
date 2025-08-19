package com.bytedance.ies.ugc.aweme.classroom.ui.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class ClassroomPriceView extends View {
    public static final /* synthetic */ int B = 0;
    public final RectF A;
    public float a;
    public float b;
    public int c;
    public float d;
    public float e;
    public float f;
    public String g;
    public boolean h;
    public float i;
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7645m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;
    public final String r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final float f7646t;
    public final float u;
    public final float v;
    public final String w;
    public final int x;
    public final TextPaint y;
    public final Paint z;

    public final int getDiscountBgColor() {
        return this.k;
    }

    public final boolean getDiscountBgColorEnableInList() {
        return this.l;
    }

    public final float getDiscountFontSize() {
        return this.d;
    }

    public final String getDiscountPrefix() {
        return this.g;
    }

    public final float getDiscountPrefixFontSize() {
        return this.f;
    }

    public final int getDiscountTextColor() {
        return this.j;
    }

    public final float getDiscountUnitFontSize() {
        return this.e;
    }

    public final float getFreeFontSize() {
        return this.i;
    }

    public final float getOriginPriceFontSize() {
        return this.a;
    }

    public final float getOriginPriceUnitFontSize() {
        return this.b;
    }

    public final int getOriginTextColor() {
        return this.c;
    }

    public final boolean getUseZeroPrice() {
        return this.h;
    }

    private final int getContentHeight() {
        this.y.setTextSize(this.a);
        Paint.FontMetrics fontMetrics = this.y.getFontMetrics();
        return (int) ((fontMetrics.bottom - fontMetrics.top) + getPaddingTop() + getPaddingBottom());
    }

    private final float getDiscountBgRadius() {
        float f = this.v;
        if (f > 0.0f) {
            return f;
        }
        return this.A.height() / 2.0f;
    }

    private final String getDiscountPriceNum() {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String str = decimalFormat.format(this.o / 100.0d);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String getOriginPriceNum() {
        if (this.p && !this.h) {
            return this.w;
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String str = decimalFormat.format(this.n / 100.0d);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final float LIZLLL() {
        this.y.setTextSize(this.d);
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        LJFF(this.a);
        float discountBgRadius = getDiscountBgRadius();
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        this.y.setTextSize(this.f);
        float fMeasureText = this.y.measureText(this.g) + 0.0f;
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        this.y.setTextSize(this.d);
        float fMeasureText2 = fMeasureText + this.y.measureText(getDiscountPriceNum());
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        this.y.setTextSize(this.e);
        return fMeasureText2 + this.y.measureText(this.r) + (LIZ(this.f7646t) * 2) + (discountBgRadius * 2);
    }

    private final int getContentWidth() {
        float fMeasureText;
        float fLIZLLL;
        float fMeasureText2;
        if (this.p) {
            if (!this.h) {
                this.y.setTextSize(this.i);
                this.y.setTypeface(Typeface.DEFAULT_BOLD);
                fMeasureText = this.y.measureText(this.w);
            } else {
                this.y.setTextSize(this.a);
                this.y.setTypeface(Typeface.DEFAULT_BOLD);
                fLIZLLL = this.y.measureText(getOriginPriceNum());
                this.y.setTextSize(this.b);
                this.y.setTypeface(Typeface.DEFAULT_BOLD);
                fMeasureText2 = this.y.measureText(this.r);
                fMeasureText = fLIZLLL + fMeasureText2;
            }
        } else {
            if (this.q && this.f7645m == 0) {
                this.y.setTextSize(this.d);
                this.y.setTypeface(Typeface.DEFAULT_BOLD);
                this.y.setTextSize(this.f);
                float fMeasureText3 = this.y.measureText(this.g) + 0.0f + this.u;
                this.y.setTypeface(Typeface.DEFAULT_BOLD);
                this.y.setTextSize(this.d);
                fLIZLLL = fMeasureText3 + this.y.measureText(getDiscountPriceNum());
                this.y.setTypeface(Typeface.DEFAULT_BOLD);
                this.y.setTextSize(this.e);
                fMeasureText2 = this.y.measureText(this.r);
            } else {
                this.y.setTextSize(this.a);
                this.y.setTypeface(Typeface.DEFAULT_BOLD);
                float fMeasureText4 = this.y.measureText(getOriginPriceNum());
                this.y.setTextSize(this.b);
                this.y.setTypeface(Typeface.DEFAULT_BOLD);
                fMeasureText = fMeasureText4 + this.y.measureText(this.r);
                if (this.q) {
                    fLIZLLL = fMeasureText + LIZLLL();
                    fMeasureText2 = this.u;
                }
            }
            fMeasureText = fLIZLLL + fMeasureText2;
        }
        return getPaddingLeft() + getPaddingRight() + ((int) fMeasureText);
    }

    public final void setDiscountBgColor(int i) {
        this.k = i;
    }

    public final void setDiscountBgColorEnableInList(boolean z) {
        this.l = z;
    }

    public final void setDiscountFontSize(float f) {
        this.d = f;
    }

    public final void setDiscountPrefixFontSize(float f) {
        this.f = f;
    }

    public final void setDiscountTextColor(int i) {
        this.j = i;
    }

    public final void setDiscountUnitFontSize(float f) {
        this.e = f;
    }

    public final void setFreeFontSize(float f) {
        this.i = f;
    }

    public final void setOriginPriceFontSize(float f) {
        this.a = f;
    }

    public final void setOriginPriceUnitFontSize(float f) {
        this.b = f;
    }

    public final void setOriginTextColor(int i) {
        this.c = i;
    }

    public final void setUseZeroPrice(boolean z) {
        this.h = z;
    }

    public final void setDiscountPrefix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public final int LIZ(float f) {
        if (getContext() != null) {
            float f2 = 1000000;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(0.0f * f2);
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(f2 * f);
            if (iRoundToInt > iRoundToInt2 || iRoundToInt < iRoundToInt2) {
                return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
            }
        }
        return 0;
    }

    public final void LJFF(float f) {
        float textSize = this.y.getTextSize();
        this.y.setTextSize(f);
        Paint.FontMetrics fontMetrics = this.y.getFontMetrics();
        float f2 = 2;
        this.A.top = (getMeasuredHeight() / 2.0f) - ((fontMetrics.bottom - fontMetrics.top) / f2);
        this.A.bottom = (getMeasuredHeight() / 2.0f) + ((fontMetrics.bottom - fontMetrics.top) / f2);
        this.y.setTextSize(textSize);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.ClassroomPriceView", "com_bytedance_ies_ugc_aweme_classroom_ui_view_ClassroomPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Canvas canvas) {
        Typeface typeface;
        canvas.save();
        float fLIZJ = LIZJ(this.y, this.a);
        float paddingLeft = getPaddingLeft() * 1.0f;
        this.y.setTextSize(this.a);
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        this.y.setColor(this.c);
        canvas.drawText(getOriginPriceNum(), paddingLeft, this.x + fLIZJ, this.y);
        float fMeasureText = paddingLeft + this.y.measureText(getOriginPriceNum());
        this.y.setTextSize(this.b);
        TextPaint textPaint = this.y;
        if (this.s) {
            typeface = Typeface.DEFAULT_BOLD;
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        canvas.drawText(this.r, fMeasureText, fLIZJ, this.y);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Typeface typeface;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.p) {
            if (!this.h) {
                f = this.i;
            } else {
                f = this.a;
            }
            this.y.setTextSize(f);
            if (this.p) {
                if (!this.h) {
                    this.y.setTypeface(Typeface.DEFAULT_BOLD);
                    canvas.drawText(getOriginPriceNum(), getPaddingLeft(), LIZJ(this.y, f) + this.x, this.y);
                    return;
                } else {
                    if (!this.h) {
                        return;
                    }
                    this.y.setTypeface(Typeface.DEFAULT_BOLD);
                    LIZIZ(canvas);
                    return;
                }
            }
            return;
        }
        if (!this.q) {
            LIZIZ(canvas);
            return;
        }
        int i = this.f7645m;
        if (i == 0) {
            if (this.l) {
                LJFF(this.a);
                this.z.setColor(this.k);
                RectF rectF = this.A;
                rectF.top = 0.0f;
                rectF.bottom = getMeasuredHeight() * 1.0f;
                RectF rectF2 = this.A;
                rectF2.left = 0.0f;
                rectF2.right = getMeasuredWidth() * 1.0f;
                canvas.drawRoundRect(this.A, getDiscountBgRadius(), getDiscountBgRadius(), this.z);
            }
            float paddingLeft = getPaddingLeft() * 1.0f;
            float fLIZJ = LIZJ(this.y, this.a);
            this.y.setTextSize(this.f);
            this.y.setTypeface(Typeface.DEFAULT_BOLD);
            canvas.drawText(this.g, paddingLeft, fLIZJ, this.y);
            float fMeasureText = paddingLeft + this.y.measureText(this.g);
            this.y.setTextSize(this.d);
            this.y.setTypeface(Typeface.DEFAULT_BOLD);
            canvas.drawText(getDiscountPriceNum(), fMeasureText, this.x + fLIZJ, this.y);
            float fMeasureText2 = fMeasureText + this.y.measureText(getDiscountPriceNum());
            this.y.setTextSize(this.e);
            TextPaint textPaint = this.y;
            if (this.s) {
                typeface = Typeface.DEFAULT_BOLD;
            } else {
                typeface = Typeface.DEFAULT;
            }
            textPaint.setTypeface(typeface);
            canvas.drawText(this.r, fMeasureText2, fLIZJ, this.y);
            return;
        }
        if (i != 1) {
            return;
        }
        LIZIZ(canvas);
        this.y.setTextSize(this.a);
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        float paddingLeft2 = (getPaddingLeft() * 1.0f) + this.y.measureText(getOriginPriceNum());
        this.y.setTextSize(this.b);
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        float fMeasureText3 = paddingLeft2 + this.y.measureText(this.r);
        RectF rectF3 = this.A;
        float f2 = fMeasureText3 + this.u;
        rectF3.left = f2;
        rectF3.right = f2 + LIZLLL();
        canvas.drawRoundRect(this.A, getDiscountBgRadius(), getDiscountBgRadius(), this.z);
        float discountBgRadius = this.A.left + getDiscountBgRadius();
        this.y.setTextSize(this.e);
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        this.y.setColor(this.j);
        float fLIZJ2 = LIZJ(this.y, this.e);
        canvas.drawText(this.g, discountBgRadius, fLIZJ2, this.y);
        float fMeasureText4 = discountBgRadius + this.y.measureText(this.g) + LIZ(this.f7646t);
        this.y.setTextSize(this.d);
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        float fLIZJ3 = LIZJ(this.y, this.d);
        this.y.setColor(this.j);
        canvas.drawText(getDiscountPriceNum(), fMeasureText4, fLIZJ3 + this.x, this.y);
        float fMeasureText5 = fMeasureText4 + this.y.measureText(getDiscountPriceNum()) + LIZ(this.f7646t);
        this.y.setTextSize(this.e);
        this.y.setTypeface(Typeface.DEFAULT_BOLD);
        canvas.drawText(this.r, fMeasureText5, fLIZJ2, this.y);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getContentWidth(), getContentHeight());
    }

    public final float LIZJ(Paint paint, float f) {
        paint.setTextSize(f);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = fontMetrics.bottom;
        return (getMeasuredHeight() / 2.0f) + (((f2 - fontMetrics.top) / 2) - f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -65536;
        this.g = "券后";
        this.j = -1;
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE6320");
        this.r = "元";
        this.s = true;
        this.f7646t = 2.0f;
        this.u = LIZ(2.0f);
        this.w = "免费";
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        this.y = textPaint;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.z = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404f2, R.attr.__res_0x7f0404f3, R.attr.__res_0x7f0404f4, R.attr.__res_0x7f0404f5, R.attr.__res_0x7f0404f6, R.attr.__res_0x7f0404f7, R.attr.__res_0x7f0404f8, R.attr.__res_0x7f0404f9, R.attr.__res_0x7f0404fa, R.attr.__res_0x7f0404fb, R.attr.__res_0x7f040611, R.attr.__res_0x7f040756, R.attr.__res_0x7f040979, R.attr.__res_0x7f04097a, R.attr.__res_0x7f04097b, R.attr.__res_0x7f04097d, R.attr.__res_0x7f040a1a, R.attr.__res_0x7f040a1e});
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, LIZ(12.0f)) * 1.0f;
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, (int) r0) * 1.0f;
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0) * 1.0f;
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, LIZ(2.0f)) * 1.0f;
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, LIZ(12.0f)) * 1.0f;
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, LIZ(12.0f)) * 1.0f;
        this.n = typedArrayObtainStyledAttributes.getInt(12, 0);
        this.c = typedArrayObtainStyledAttributes.getColor(15, this.c);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, LIZ(12.0f)) * 1.0f;
        this.h = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, LIZ(12.0f)) * 1.0f;
        this.f7645m = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.k = typedArrayObtainStyledAttributes.getColor(0, this.k);
        this.j = typedArrayObtainStyledAttributes.getColor(8, this.j);
        this.o = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.l = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, this.x);
        this.s = typedArrayObtainStyledAttributes.getBoolean(11, true);
        typedArrayObtainStyledAttributes.recycle();
        this.q = this.n == 0 || this.o != 0;
        textPaint.setColor(this.c);
        paint.setColor(this.k);
        LJ(this.n, Long.valueOf(this.o), "券后");
        this.A = new RectF();
    }

    public final void LJ(long j, Long l, String discountPrefix) {
        Intrinsics.checkNotNullParameter(discountPrefix, "discountPrefix");
        boolean z = false;
        this.p = false;
        this.n = 0L;
        this.o = 0L;
        this.q = false;
        this.g = discountPrefix;
        if (j == 0) {
            z = true;
        }
        this.p = z;
        if (j != 0 || this.h) {
            this.n = j;
        }
        if (l != null && l.longValue() != 0) {
            this.o = l.longValue();
            this.q = true;
        }
        requestLayout();
        invalidate();
    }
}
