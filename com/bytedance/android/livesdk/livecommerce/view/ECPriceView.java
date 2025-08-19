package com.bytedance.android.livesdk.livecommerce.view;

import X.C0XNL;
import X.C1800306uc;
import Y.AObjectS0S0000001_7;
import Y.AObjectS139S0000000_49;
import Y.AObjectS13S0100001_49;
import Y.AObjectS20S1000000_7;
import Y.AObjectS28S1000000_49;
import Y.AObjectS336S0100000_49;
import Y.AObjectS3S0000001_49;
import Y.AObjectS3S0010000_49;
import Y.AObjectS6S0001000_49;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ECPriceView extends PriceView {
    public static final /* synthetic */ int K = 0;
    public final float A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public float G;
    public float H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f6872J;
    public Paint a;
    public Paint b;
    public Paint c;
    public final Paint d;
    public int e;
    public String f;
    public boolean g;
    public String h;
    public String i;
    public String j;
    public String k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f6873m;
    public float n;
    public float o;
    public float p;
    public float q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public float f6874t;
    public Paint u;
    public String v;
    public float w;
    public Paint x;
    public float y;
    public float z;

    @Override // com.bytedance.android.ec.core.widget.price.PriceView
    public final boolean enablePriceFeature() {
        if (this.f6872J == null) {
            this.f6872J = Boolean.valueOf(ECSettingKeys.getPRICE_VIEW_REFACTOR());
        }
        return this.f6872J.booleanValue();
    }

    public final void measureYangIcon() {
        if (!TextUtils.isEmpty(this.f)) {
            Rect rect = new Rect();
            Paint paint = this.a;
            String str = this.f;
            paint.getTextBounds(str, 0, str.length(), rect);
            this.G = rect.width();
            rect.height();
        }
    }

    public float getCalculateViewWidth() {
        float fMeasureText;
        float f;
        float f2;
        float fMeasureText2;
        if (enablePriceFeature()) {
            TextView textView = getBuilder().getTextView();
            return textView.getPaint().measureText(textView.getText().toString()) + textView.getPaddingLeft() + textView.getPaddingRight() + 0.5f;
        }
        float fMeasureText3 = 0.0f;
        if (!TextUtils.isEmpty(this.h)) {
            fMeasureText = this.b.measureText(this.h);
            if (!TextUtils.isEmpty(this.i)) {
                fMeasureText += this.c.measureText(this.i);
            }
        } else {
            fMeasureText = 0.0f;
        }
        if (!TextUtils.isEmpty(this.j)) {
            float fMeasureText4 = this.b.measureText(this.j);
            if (!TextUtils.isEmpty(this.k)) {
                fMeasureText4 += this.c.measureText(this.k);
            }
            f = fMeasureText4 + this.y;
        } else {
            f = 0.0f;
        }
        if (!this.g) {
            if (this.G == 0.0f) {
                measureYangIcon();
            }
            f2 = this.G + this.y;
        } else {
            f2 = 0.0f;
        }
        if (!TextUtils.isEmpty(this.s)) {
            fMeasureText2 = this.u.measureText(this.s) + this.z;
        } else {
            fMeasureText2 = 0.0f;
        }
        if (!TextUtils.isEmpty(this.v)) {
            fMeasureText3 = this.x.measureText(this.v);
        }
        return f2 + fMeasureText + f + fMeasureText2 + fMeasureText3 + getPaddingRight() + getPaddingLeft() + 0.5f;
    }

    public void setAlignPrefixToBaseline(boolean z) {
        this.I = z;
        requestLayout();
        invalidate();
    }

    public void setAutoResizeByMeasureWidth(boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0010000_49(z, 0));
            return;
        }
        this.r = z;
        requestLayout();
        invalidate();
    }

    public void setHideYang(boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0010000_49(z, 1));
            return;
        }
        this.g = z;
        requestLayout();
        invalidate();
    }

    public void setPrefixSpaceSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0000001_49(f, 1));
            return;
        }
        this.z = f;
        requestLayout();
        invalidate();
    }

    public void setPrefixText(final String str) {
        if (enablePriceFeature()) {
            updatePrice(new Function1() { // from class: X.15bA
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((PriceBuilder) obj).setPrefixText(str);
                    return null;
                }
            });
            return;
        }
        this.s = str;
        requestLayout();
        invalidate();
    }

    public void setPrefixTextSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0000001_49(f, 3));
            return;
        }
        this.f6874t = f;
        this.u.setTextSize(f);
        requestLayout();
        invalidate();
    }

    public void setPriceBold(boolean z) {
        this.B = z;
        this.C = z;
        if (z) {
            this.b.setTypeface(Typeface.DEFAULT_BOLD);
        }
        if (this.C) {
            this.c.setTypeface(Typeface.DEFAULT_BOLD);
        }
        requestLayout();
        invalidate();
    }

    public void setPriceDecimalTextSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0000001_49(f, 0));
            return;
        }
        this.n = f;
        requestLayout();
        invalidate();
    }

    public void setSpaceSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0000001_49(f, 2));
            return;
        }
        this.y = f;
        requestLayout();
        invalidate();
    }

    public void setSuffixText(String str) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS28S1000000_49(str, 0));
            return;
        }
        this.v = str;
        requestLayout();
        invalidate();
    }

    public void setSuffixTextSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS0S0000001_7(f, 3));
            return;
        }
        this.w = f;
        this.x.setTextSize(f);
        requestLayout();
        invalidate();
    }

    public void setYangTextSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS13S0100001_49(this, f, 0));
            return;
        }
        this.l = f;
        this.a.setTextSize(f);
        requestLayout();
        invalidate();
    }

    @Override // com.bytedance.android.ec.core.widget.price.PriceView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.ECPriceView", "com_bytedance_android_livesdk_livecommerce_view_ECPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setPriceText(String str) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS28S1000000_49(str, 1));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.F && str.contains(".")) {
            int iIndexOf = str.indexOf(".");
            this.h = str.substring(0, iIndexOf);
            this.i = str.substring(iIndexOf);
        } else {
            this.h = str;
            this.i = null;
        }
        requestLayout();
        invalidate();
    }

    public void setPriceTextSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0000001_49(f, 4));
            return;
        }
        this.f6873m = f;
        this.b.setTextSize(f);
        if (this.F) {
            this.c.setTextSize((f * 2.0f) / 3.0f);
        } else {
            this.c.setTextSize(f);
        }
        requestLayout();
        invalidate();
    }

    public void setMaxPriceText(String str) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS20S1000000_7(str, 4));
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            if (this.F && str.contains(".")) {
                int iIndexOf = str.indexOf(".");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(str.substring(0, iIndexOf));
                this.j = StringBuilderCache.release(sb);
                this.k = str.substring(iIndexOf);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(str);
                this.j = StringBuilderCache.release(sb2);
                this.k = null;
            }
        } else {
            this.j = null;
            this.k = null;
        }
        requestLayout();
        invalidate();
    }

    @Override // com.bytedance.android.ec.core.widget.price.PriceView, com.bytedance.android.ec.core.widget.IPriceView
    public void setMaxWidth(float f) {
        if (enablePriceFeature()) {
            if (f > 0.0f) {
                super.setMaxWidth(f);
            } else {
                super.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
            }
            updatePrice(new AObjectS139S0000000_49(2));
            return;
        }
        if (enablePriceFeature()) {
            if (this.H != 0.0f) {
                setMaxWidth(0);
            }
        } else {
            float textSize = this.b.getTextSize();
            float f2 = this.f6873m;
            if (textSize < f2) {
                setPriceTextSize(f2);
            }
            float textSize2 = this.a.getTextSize();
            float f3 = this.l;
            if (textSize2 < f3) {
                setYangTextSize(f3);
            }
            float textSize3 = this.u.getTextSize();
            float f4 = this.f6874t;
            if (textSize3 < f4) {
                setPrefixTextSize(f4);
            }
            float textSize4 = this.x.getTextSize();
            float f5 = this.w;
            if (textSize4 < f5) {
                setSuffixTextSize(f5);
            }
            this.H = 0.0f;
        }
        this.H = f;
        requestLayout();
        invalidate();
    }

    public void setPriceTextColor(int i) {
        if (enablePriceFeature()) {
            this.e = i;
            updatePrice(new AObjectS6S0001000_49(i, 0));
            return;
        }
        this.e = i;
        this.u.setColor(i);
        this.a.setColor(this.e);
        this.x.setColor(this.e);
        this.b.setColor(this.e);
        this.c.setColor(this.e);
        this.d.setColor(this.e);
        this.u.setColor(this.e);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float f;
        float fLIZ;
        super.draw(canvas);
        if (!enablePriceFeature()) {
            if (!TextUtils.isEmpty(this.f) || !TextUtils.isEmpty(this.h)) {
                float height = getHeight();
                Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
                Paint.FontMetrics fontMetrics2 = this.b.getFontMetrics();
                this.c.getFontMetrics();
                if (this.l > this.f6873m) {
                    float paddingTop = getPaddingTop();
                    float f2 = fontMetrics.descent;
                    f = (paddingTop + (((height + f2) - fontMetrics.ascent) / 2.0f)) - f2;
                } else {
                    float paddingTop2 = getPaddingTop();
                    float f3 = fontMetrics2.descent;
                    f = (paddingTop2 + (((height + f3) - fontMetrics2.ascent) / 2.0f)) - f3;
                }
                float paddingLeft = getPaddingLeft();
                if (!TextUtils.isEmpty(this.s)) {
                    if (this.I) {
                        fLIZ = f - C1800306uc.LIZ(0.7f);
                    } else {
                        fLIZ = f;
                    }
                    canvas.drawText(this.s, paddingLeft, fLIZ, this.u);
                    paddingLeft += this.u.measureText(this.s) + this.z;
                }
                if (!this.g && !TextUtils.isEmpty(this.f)) {
                    canvas.drawText(this.f, paddingLeft, f, this.a);
                    paddingLeft += this.G + this.y;
                }
                if (!TextUtils.isEmpty(this.h)) {
                    float fMeasureText = this.b.measureText(this.h);
                    canvas.drawText(this.h, paddingLeft, f, this.b);
                    paddingLeft += fMeasureText;
                    if (!TextUtils.isEmpty(this.i)) {
                        float fMeasureText2 = this.c.measureText(this.i);
                        canvas.drawText(this.i, paddingLeft, f, this.c);
                        paddingLeft += fMeasureText2;
                    }
                }
                if (!TextUtils.isEmpty(this.j)) {
                    float f4 = paddingLeft + this.y;
                    float fMeasureText3 = this.b.measureText(this.j);
                    canvas.drawText(this.j, f4, f, this.b);
                    paddingLeft = f4 + fMeasureText3;
                    if (!TextUtils.isEmpty(this.k)) {
                        float fMeasureText4 = this.c.measureText(this.k);
                        canvas.drawText(this.k, paddingLeft, f, this.c);
                        paddingLeft += fMeasureText4;
                    }
                }
                if (!TextUtils.isEmpty(this.v)) {
                    canvas.drawText(this.v, paddingLeft, f, this.x);
                }
                if (this.E) {
                    this.d.setColor(this.e);
                    this.d.setStrokeWidth(this.A);
                    canvas.drawLine(3.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth(), getMeasuredHeight() / 2.0f, this.d);
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.core.widget.price.PriceView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (enablePriceFeature()) {
            super.onMeasure(i, i2);
            return;
        }
        measureYangIcon();
        int mode = View.MeasureSpec.getMode(i);
        int defaultSize = TextView.getDefaultSize(getMinimumWidth(), i);
        int calculateViewWidth = (int) getCalculateViewWidth();
        if (mode != 1073741824 || this.r) {
            if (this.r) {
                this.H = defaultSize;
            }
            float f = this.H;
            if (f > 0.0f && calculateViewWidth > f) {
                this.o = this.f6873m;
                while (calculateViewWidth > this.H) {
                    float f2 = this.o;
                    if (f2 <= this.q) {
                        break;
                    }
                    float f3 = f2 - 1.0f;
                    this.o = f3;
                    if (this.F) {
                        this.p = (2.0f * f3) / 3.0f;
                    } else {
                        this.p = f3;
                    }
                    this.b.setTextSize(f3);
                    this.c.setTextSize(this.p);
                    this.a.setTextSize(this.p);
                    this.u.setTextSize(this.o);
                    this.x.setTextSize(this.p);
                    calculateViewWidth = (int) getCalculateViewWidth();
                }
            }
            if (defaultSize == 0) {
                defaultSize = calculateViewWidth;
            } else {
                defaultSize = Math.min(calculateViewWidth, defaultSize);
            }
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int defaultSize2 = TextView.getDefaultSize(getMinimumHeight(), i2);
        if (mode2 != 1073741824) {
            float paddingBottom = this.f6873m + getPaddingBottom() + getPaddingTop() + 0.5f;
            if (defaultSize2 == 0) {
                defaultSize2 = Math.round(paddingBottom);
            } else {
                defaultSize2 = Math.round(Math.min(paddingBottom, defaultSize2));
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    public ECPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new Paint();
        this.e = -364470;
        this.g = false;
        float fApplyDimension = TypedValue.applyDimension(2, 20.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.f6873m = fApplyDimension;
        this.o = fApplyDimension;
        this.q = 8.0f;
        this.r = false;
        this.y = C1800306uc.LIZ(2.0f);
        this.z = C1800306uc.LIZ(2.0f);
        this.A = TypedValue.applyDimension(2, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.G = 0.0f;
        this.H = 0.0f;
        this.I = false;
        this.f6872J = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04014b, R.attr.__res_0x7f0405b7, R.attr.__res_0x7f0405b8, R.attr.__res_0x7f0405b9, R.attr.__res_0x7f040649, R.attr.__res_0x7f0408e0, R.attr.__res_0x7f040912, R.attr.__res_0x7f040945, R.attr.__res_0x7f040a0c, R.attr.__res_0x7f040a0d, R.attr.__res_0x7f040a0e, R.attr.__res_0x7f040a0f, R.attr.__res_0x7f040a10, R.attr.__res_0x7f040a18, R.attr.__res_0x7f040a19, R.attr.__res_0x7f040a1b, R.attr.__res_0x7f040a1c, R.attr.__res_0x7f040a1d, R.attr.__res_0x7f040a1f, R.attr.__res_0x7f040c3c, R.attr.__res_0x7f040c75, R.attr.__res_0x7f040d28, R.attr.__res_0x7f040dba, R.attr.__res_0x7f040f4c});
            this.h = typedArrayObtainStyledAttributes.getString(15);
            this.e = typedArrayObtainStyledAttributes.getColor(16, -364470);
            this.j = typedArrayObtainStyledAttributes.getString(5);
            this.f6873m = typedArrayObtainStyledAttributes.getDimension(17, this.f6873m);
            this.n = typedArrayObtainStyledAttributes.getDimension(14, 0.0f);
            this.l = typedArrayObtainStyledAttributes.getDimension(23, 0.0f);
            this.g = typedArrayObtainStyledAttributes.getBoolean(4, false);
            this.y = typedArrayObtainStyledAttributes.getDimension(20, this.y);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(13, false);
            this.B = z;
            this.C = z;
            this.D = z;
            this.E = typedArrayObtainStyledAttributes.getBoolean(19, this.E);
            this.F = typedArrayObtainStyledAttributes.getBoolean(22, false);
            this.f6874t = typedArrayObtainStyledAttributes.getDimension(12, this.f6873m);
            this.z = typedArrayObtainStyledAttributes.getDimension(8, this.z);
            this.w = typedArrayObtainStyledAttributes.getDimension(21, this.f6873m);
            this.H = typedArrayObtainStyledAttributes.getDimension(18, this.H);
            this.q = typedArrayObtainStyledAttributes.getDimension(6, 8.0f);
            this.r = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            this.p = this.l;
        }
        this.e = -119723;
        if (enablePriceFeature()) {
            updatePrice(new AObjectS336S0100000_49(this, 2));
            float f = this.H;
            if (f > 0.0f) {
                setMaxWidth(f);
                return;
            }
            return;
        }
        setPriceText(this.h);
        setMaxPriceText(this.j);
        if (this.n == 0.0f) {
            this.n = (this.f6873m * 2.0f) / 3.0f;
        }
        if (this.l == 0.0f) {
            float f2 = (this.f6873m * 2.0f) / 3.0f;
            this.l = f2;
            this.p = f2;
        }
        this.f = context.getString(R.string.__res_0x7f112898);
        Paint paint = new Paint();
        this.a = paint;
        paint.setTextSize(this.l);
        this.a.setColor(this.e);
        this.a.setAntiAlias(true);
        if (this.D) {
            this.a.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setTextSize(this.f6873m);
        this.b.setColor(this.e);
        this.b.setAntiAlias(true);
        if (this.B) {
            this.b.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint3 = new Paint();
        this.c = paint3;
        if (this.F) {
            paint3.setTextSize(this.n);
        } else {
            paint3.setTextSize(this.f6873m);
        }
        this.c.setColor(this.e);
        this.c.setAntiAlias(true);
        if (this.C) {
            this.c.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint4 = new Paint();
        this.u = paint4;
        paint4.setColor(this.e);
        this.u.setTextSize(this.f6874t);
        this.u.setAntiAlias(true);
        if (this.B) {
            this.u.setTypeface(Typeface.DEFAULT);
        }
        Paint paint5 = new Paint();
        this.x = paint5;
        paint5.setColor(this.e);
        this.x.setTextSize(this.w);
        this.x.setAntiAlias(true);
        if (!this.B) {
            return;
        }
        this.x.setTypeface(Typeface.DEFAULT);
    }
}
