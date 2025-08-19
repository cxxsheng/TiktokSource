package com.bytedance.android.shopping.widget;

import X.C0XNL;
import Y.AObjectS139S0000000_49;
import Y.AObjectS13S0100001_49;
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
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.widget.PriceView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class PriceView extends com.bytedance.android.ec.core.widget.price.PriceView {
    public static final /* synthetic */ int A = 0;
    public Paint a;
    public Paint b;
    public Paint c;
    public final Paint d;
    public int e;
    public String f;
    public boolean g;
    public String h;
    public String i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f7291m;
    public final float n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public String f7292t;
    public float u;
    public int v;
    public Paint w;
    public float x;
    public Boolean y;
    public String z;

    @Override // com.bytedance.android.ec.core.widget.price.PriceView
    public final boolean enablePriceFeature() {
        if (this.y == null) {
            this.y = Boolean.valueOf(ECSettingKeys.getPRICE_VIEW_REFACTOR());
        }
        return this.y.booleanValue();
    }

    private float getCalculateViewWidth() {
        float fMeasureText;
        float f;
        float fMeasureText2 = 0.0f;
        if (!TextUtils.isEmpty(this.h)) {
            fMeasureText = this.b.measureText(this.h);
            if (!TextUtils.isEmpty(this.i)) {
                fMeasureText += this.c.measureText(this.i);
            }
            if (!TextUtils.isEmpty(null)) {
                fMeasureText += this.b.measureText(null);
                if (!TextUtils.isEmpty(null)) {
                    fMeasureText += this.c.measureText(null);
                }
            }
        } else {
            fMeasureText = 0.0f;
        }
        if (!this.g) {
            f = this.s + this.f7291m;
        } else {
            f = 0.0f;
        }
        if (!TextUtils.isEmpty(this.f7292t)) {
            fMeasureText2 = this.w.measureText(this.f7292t);
        }
        return f + fMeasureText + fMeasureText2 + getPaddingRight() + getPaddingLeft() + 0.5f;
    }

    public final String generateContentDescription() {
        int i;
        if (TextUtils.isEmpty(this.h)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(this.z)) {
            Context context = getContext();
            if (this.q) {
                i = R.string.__res_0x7f1182d3;
            } else {
                i = R.string.__res_0x7f118277;
            }
            sb.append(context.getString(i));
        } else {
            sb.append(this.z);
        }
        sb.append(this.h);
        if (!TextUtils.isEmpty(this.i)) {
            sb.append(this.i);
        }
        if (TextUtils.isEmpty(null)) {
            sb.append(getContext().getString(R.string.__res_0x7f118276));
            if (!TextUtils.isEmpty(this.f7292t)) {
                sb.append(this.f7292t);
            }
            return sb.toString();
        }
        throw null;
    }

    public void setupCustomPrefix4ContentDescription(String str) {
        if (!enablePriceFeature()) {
            this.z = str;
            setContentDescription(generateContentDescription());
        }
    }

    public void setExtraText(String str) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS28S1000000_49(str, 3));
            return;
        }
        this.f7292t = str;
        requestLayout();
        invalidate();
    }

    public void setExtraTextColor(int i) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS6S0001000_49(i, 2));
            return;
        }
        this.v = i;
        this.w.setColor(i);
        requestLayout();
        invalidate();
    }

    public void setHideYang(boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0010000_49(z, 4));
            return;
        }
        this.g = z;
        invalidate();
        requestLayout();
    }

    public void setShowDeleteLine(boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0010000_49(z, 2));
            return;
        }
        this.q = z;
        invalidate();
        requestLayout();
    }

    public void setSpaceSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0000001_49(f, 5));
            return;
        }
        this.f7291m = f;
        invalidate();
        requestLayout();
    }

    public void setYangTextSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS13S0100001_49(this, f, 1));
            return;
        }
        this.j = f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.PriceView", "com_bytedance_android_shopping_widget_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.core.widget.price.PriceView, com.bytedance.android.ec.core.widget.IPriceView
    public void setMaxWidth(float f) {
        if (enablePriceFeature()) {
            if (f > 0.0f) {
                super.setMaxWidth(f);
            } else {
                super.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
            }
            updatePrice(new AObjectS139S0000000_49(3));
            return;
        }
        this.x = f;
        requestLayout();
        invalidate();
    }

    public void setPriceText(String str) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS28S1000000_49(str, 2));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.r && str.contains(".")) {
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

    public void setPriceTextColor(int i) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS6S0001000_49(i, 1));
            return;
        }
        this.e = i;
        this.a.setColor(i);
        this.b.setColor(this.e);
        this.c.setColor(this.e);
        this.d.setColor(this.e);
        invalidate();
        requestLayout();
    }

    public void setThinDecimal(final boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new Function1() { // from class: X.1ETu
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    PriceView priceView = this.a;
                    PriceBuilder priceBuilder = (PriceBuilder) obj;
                    if (z) {
                        float f = priceView.l;
                        if (f == 0.0f) {
                            priceBuilder.setPriceDecimalTextSizeRatio(0.8f);
                            return null;
                        }
                        priceBuilder.setPriceDecimalTextSizeRatio(f / priceView.k);
                        return null;
                    }
                    priceView.getClass();
                    priceBuilder.setPriceDecimalTextSizeRatio(1.0f);
                    return null;
                }
            });
            return;
        }
        this.r = z;
        if (z) {
            if (this.l == 0.0f) {
                this.l = this.k * 0.8f;
            }
            this.c.setTextSize(this.l);
        } else {
            this.c.setTextSize(this.k);
        }
        invalidate();
        requestLayout();
    }

    public void setYangBold(boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS3S0010000_49(z, 3));
            return;
        }
        this.p = z;
        if (z) {
            this.a.setTypeface(Typeface.DEFAULT_BOLD);
        }
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float f;
        float fMeasureText;
        super.draw(canvas);
        if (enablePriceFeature()) {
            return;
        }
        if (!TextUtils.isEmpty(this.f) || !TextUtils.isEmpty(this.h)) {
            float height = getHeight();
            Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
            Paint.FontMetrics fontMetrics2 = this.b.getFontMetrics();
            if (this.j > this.k) {
                float paddingTop = getPaddingTop();
                float f2 = fontMetrics.descent;
                f = (paddingTop + (((height + f2) - fontMetrics.ascent) / 2.0f)) - f2;
            } else {
                float paddingTop2 = getPaddingTop();
                float f3 = fontMetrics2.descent;
                f = (paddingTop2 + (((height + f3) - fontMetrics2.ascent) / 2.0f)) - f3;
            }
            float paddingLeft = getPaddingLeft();
            if (!this.g && !TextUtils.isEmpty(this.f)) {
                canvas.drawText(this.f, getPaddingLeft(), f, this.a);
                paddingLeft += this.s + this.f7291m;
            }
            if (!TextUtils.isEmpty(this.h)) {
                canvas.drawText(this.h, paddingLeft, f, this.b);
                float fMeasureText2 = this.b.measureText(this.h);
                if (!TextUtils.isEmpty(this.i)) {
                    fMeasureText = this.c.measureText(this.i);
                } else {
                    fMeasureText = 0.0f;
                }
                if (!TextUtils.isEmpty(this.i)) {
                    canvas.drawText(this.i, paddingLeft + fMeasureText2, f, this.c);
                }
                if (!TextUtils.isEmpty(null)) {
                    float f4 = paddingLeft + fMeasureText + fMeasureText2;
                    canvas.drawText(null, f4, f, this.b);
                    if (!TextUtils.isEmpty(null)) {
                        canvas.drawText(null, f4 + this.b.measureText(null), f, this.c);
                    }
                } else if (!TextUtils.isEmpty(this.f7292t)) {
                    canvas.drawText(this.f7292t, paddingLeft + fMeasureText + fMeasureText2, f, this.w);
                }
            }
            if (this.q) {
                this.d.setColor(this.e);
                this.d.setStrokeWidth(this.n);
                canvas.drawLine(3.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth(), getMeasuredHeight() / 2.0f, this.d);
            }
        }
    }

    @Override // com.bytedance.android.ec.core.widget.price.PriceView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (enablePriceFeature()) {
            super.onMeasure(i, i2);
            return;
        }
        if (!TextUtils.isEmpty(this.f)) {
            Rect rect = new Rect();
            Paint paint = this.a;
            String str = this.f;
            paint.getTextBounds(str, 0, str.length(), rect);
            this.s = rect.width();
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            float calculateViewWidth = getCalculateViewWidth();
            float f = this.x;
            if (f > 0.0f && calculateViewWidth > f) {
                while (calculateViewWidth > this.x) {
                    float f2 = this.k;
                    if (f2 <= 1.0f) {
                        break;
                    }
                    float f3 = f2 - 1.0f;
                    if (f3 >= 0.0f) {
                        Paint paint2 = this.b;
                        this.k = f3;
                        paint2.setTextSize(f3);
                    }
                    float f4 = this.l - 1.0f;
                    if (f4 >= 0.0f) {
                        Paint paint3 = this.c;
                        this.l = f4;
                        paint3.setTextSize(f4);
                    }
                    float f5 = this.j - 1.0f;
                    if (f5 >= 0.0f) {
                        Paint paint4 = this.a;
                        this.j = f5;
                        paint4.setTextSize(f5);
                    }
                    float f6 = this.u - 1.0f;
                    if (f6 >= 0.0f) {
                        Paint paint5 = this.w;
                        this.u = f6;
                        paint5.setTextSize(f6);
                    }
                    calculateViewWidth = getCalculateViewWidth();
                }
            }
            if (size == 0) {
                size = (int) calculateViewWidth;
            } else {
                size = (int) Math.min(calculateViewWidth, size);
            }
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int defaultSize = TextView.getDefaultSize(getMinimumHeight(), i2);
        if (mode2 != 1073741824) {
            float paddingBottom = this.k + getPaddingBottom() + getPaddingTop() + 0.5f;
            if (defaultSize == 0) {
                defaultSize = Math.round(paddingBottom);
            } else {
                defaultSize = Math.round(Math.min(paddingBottom, defaultSize));
            }
        }
        setMeasuredDimension(size, defaultSize);
    }

    public PriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new Paint();
        this.e = -364470;
        this.g = false;
        this.k = UIUtils.sp2px(getContext(), 20.0f);
        this.f7291m = UIUtils.dip2Px(getContext(), 5.0f);
        this.n = UIUtils.sp2px(getContext(), 1.0f);
        this.s = 0.0f;
        this.u = UIUtils.sp2px(getContext(), 10.0f);
        this.v = -364470;
        this.x = 0.0f;
        this.y = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04014b, R.attr.__res_0x7f0405b7, R.attr.__res_0x7f0405b8, R.attr.__res_0x7f0405b9, R.attr.__res_0x7f040649, R.attr.__res_0x7f0408e0, R.attr.__res_0x7f040912, R.attr.__res_0x7f040945, R.attr.__res_0x7f040a0c, R.attr.__res_0x7f040a0d, R.attr.__res_0x7f040a0e, R.attr.__res_0x7f040a0f, R.attr.__res_0x7f040a10, R.attr.__res_0x7f040a18, R.attr.__res_0x7f040a19, R.attr.__res_0x7f040a1b, R.attr.__res_0x7f040a1c, R.attr.__res_0x7f040a1d, R.attr.__res_0x7f040a1f, R.attr.__res_0x7f040c3c, R.attr.__res_0x7f040c75, R.attr.__res_0x7f040d28, R.attr.__res_0x7f040dba, R.attr.__res_0x7f040f4c});
            this.h = typedArrayObtainStyledAttributes.getString(15);
            this.e = typedArrayObtainStyledAttributes.getColor(16, -364470);
            this.k = typedArrayObtainStyledAttributes.getDimension(17, this.k);
            this.l = typedArrayObtainStyledAttributes.getDimension(14, this.l);
            this.j = typedArrayObtainStyledAttributes.getDimension(23, 0.0f);
            this.g = typedArrayObtainStyledAttributes.getBoolean(4, false);
            this.f7291m = typedArrayObtainStyledAttributes.getDimension(20, this.f7291m);
            this.o = typedArrayObtainStyledAttributes.getBoolean(13, this.o);
            this.q = typedArrayObtainStyledAttributes.getBoolean(19, this.q);
            this.r = typedArrayObtainStyledAttributes.getBoolean(22, false);
            this.f7292t = typedArrayObtainStyledAttributes.getString(1);
            this.v = typedArrayObtainStyledAttributes.getColor(2, -364470);
            this.u = typedArrayObtainStyledAttributes.getDimension(3, this.u);
            this.x = typedArrayObtainStyledAttributes.getDimension(18, this.x);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (enablePriceFeature()) {
            updatePrice(new AObjectS336S0100000_49(this, 3));
            float f = this.x;
            if (f > 0.0f) {
                setMaxWidth(f);
                return;
            }
            return;
        }
        setFocusable(true);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1ESM
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (accessibilityNodeInfoCompat == null) {
                    return;
                }
                accessibilityNodeInfoCompat.setText(this.a.generateContentDescription());
            }
        });
        setPriceText(this.h);
        setWillNotDraw(false);
        if (this.j == 0.0f) {
            this.j = this.k * 0.8f;
        }
        this.f = context.getString(R.string.__res_0x7f116bb1);
        Paint paint = new Paint();
        this.a = paint;
        paint.setTextSize(this.j);
        this.a.setColor(this.e);
        this.a.setAntiAlias(true);
        if (this.p) {
            this.a.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setTextSize(this.k);
        this.b.setColor(this.e);
        this.b.setAntiAlias(true);
        if (this.o) {
            this.b.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint3 = new Paint();
        this.c = paint3;
        if (this.r) {
            if (this.l == 0.0f) {
                this.l = this.k * 0.8f;
            }
            paint3.setTextSize(this.l);
        } else {
            paint3.setTextSize(this.k);
        }
        this.c.setColor(this.e);
        this.c.setAntiAlias(true);
        if (this.o) {
            this.c.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint4 = new Paint();
        this.w = paint4;
        paint4.setColor(this.v);
        this.w.setAntiAlias(true);
        this.w.setTextSize(this.u);
    }
}
