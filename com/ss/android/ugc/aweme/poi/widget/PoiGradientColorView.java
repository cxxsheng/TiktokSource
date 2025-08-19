package com.ss.android.ugc.aweme.poi.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiGradientColorView extends SmartImageView {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public int f;
    public int g;
    public int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f11772m;
    public final boolean n;
    public final float o;
    public final Paint p;
    public LinearGradient q;
    public LinearGradient r;
    public final RectF s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiGradientColorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setCenterPosition(Float f) {
        if (f != null) {
            this.e = f.floatValue();
        }
        invalidate();
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.PoiGradientColorView", "com_ss_android_ugc_aweme_poi_widget_PoiGradientColorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float[] fArr;
        float f;
        char c;
        int i;
        float f2;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        float f3 = width;
        float paddingStart = getPaddingStart() + (this.a * f3);
        float f4 = height;
        float paddingTop = getPaddingTop() + (this.b * f4);
        float paddingStart2 = getPaddingStart() + (this.c * f3);
        float paddingTop2 = getPaddingTop() + (this.d * f4);
        Paint paint = this.p;
        LinearGradient linearGradient = this.q;
        float[] fArr2 = null;
        if (linearGradient != null) {
            Intrinsics.checkNotNull(linearGradient);
            f = 0.0f;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.f));
            int i3 = this.g;
            if (i3 != -1) {
                arrayList.add(Integer.valueOf(i3));
            }
            arrayList.add(Integer.valueOf(this.h));
            int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
            float f5 = this.e;
            if (f5 == -1.0f) {
                fArr = null;
            } else {
                fArr = new float[]{0.0f, f5, 1.0f};
            }
            f = 0.0f;
            linearGradient = new LinearGradient(paddingStart, paddingTop, paddingStart2, paddingTop2, intArray, fArr, Shader.TileMode.CLAMP);
            this.q = linearGradient;
        }
        paint.setShader(linearGradient);
        this.p.setStyle(Paint.Style.FILL);
        RectF rectF = this.s;
        rectF.left = f;
        rectF.top = f;
        rectF.right = f3;
        rectF.bottom = f4;
        if (this.l == f) {
            f2 = 0.0f;
            i2 = 3;
            c = 2;
            i = -1;
            canvas.drawRect(0.0f, 0.0f, f3, f4, this.p);
        } else {
            canvas.save();
            c = 2;
            float f6 = f4 / 2;
            canvas.clipRect(f, f, f3, f6);
            if (this.f11772m) {
                RectF rectF2 = this.s;
                float f7 = this.l;
                canvas.drawRoundRect(rectF2, f7, f7, this.p);
                f2 = 0.0f;
                i2 = 3;
                i = -1;
            } else {
                i = -1;
                f2 = 0.0f;
                i2 = 3;
                canvas.drawRect(0.0f, 0.0f, f3, f4, this.p);
            }
            canvas.restore();
            canvas.save();
            canvas.clipRect(f2, f6, f3, f4);
            if (this.n) {
                RectF rectF3 = this.s;
                float f8 = this.l;
                canvas.drawRoundRect(rectF3, f8, f8, this.p);
            } else {
                canvas.drawRect(f2, f2, f3, f4, this.p);
            }
            canvas.restore();
        }
        if (this.i != i && this.k != i) {
            Paint paint2 = this.p;
            LinearGradient linearGradient2 = this.r;
            if (linearGradient2 != null) {
                Intrinsics.checkNotNull(linearGradient2);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(this.i));
                int i4 = this.j;
                if (i4 != i) {
                    arrayList2.add(Integer.valueOf(i4));
                }
                arrayList2.add(Integer.valueOf(this.k));
                int[] intArray2 = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
                float f9 = this.e;
                if (f9 != -1.0f) {
                    fArr2 = new float[i2];
                    fArr2[0] = f2;
                    fArr2[1] = f9;
                    fArr2[c] = 1.0f;
                }
                linearGradient2 = new LinearGradient(paddingStart, paddingTop, paddingStart2, paddingTop2, intArray2, fArr2, Shader.TileMode.CLAMP);
                this.r = linearGradient2;
            }
            paint2.setShader(linearGradient2);
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeWidth(this.o);
            RectF rectF4 = this.s;
            float f10 = this.l;
            canvas.drawRoundRect(rectF4, f10, f10, this.p);
        }
    }

    public final void LJI(int i, int i2, Integer num) {
        this.f = i;
        this.h = i2;
        if (num != null) {
            this.g = num.intValue();
        }
        this.q = null;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiGradientColorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = -1.0f;
        this.g = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.f11772m = true;
        this.n = true;
        this.p = new Paint(1);
        this.s = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0409b1, R.attr.__res_0x7f0409b2, R.attr.__res_0x7f0409c0, R.attr.__res_0x7f0409c1, R.attr.__res_0x7f0409c2, R.attr.__res_0x7f0409d9, R.attr.__res_0x7f0409db, R.attr.__res_0x7f0409dc, R.attr.__res_0x7f0409e0, R.attr.__res_0x7f0409e1, R.attr.__res_0x7f0409e2, R.attr.__res_0x7f0409e3, R.attr.__res_0x7f0409e4, R.attr.__res_0x7f0409e5, R.attr.__res_0x7f0409e6});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        this.b = typedArrayObtainStyledAttributes.getFloat(10, 0.0f);
        this.c = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.d = typedArrayObtainStyledAttributes.getFloat(4, 0.0f);
        this.e = typedArrayObtainStyledAttributes.getFloat(1, -1.0f);
        this.f = typedArrayObtainStyledAttributes.getColor(8, 0);
        this.g = typedArrayObtainStyledAttributes.getColor(0, -1);
        this.h = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.i = typedArrayObtainStyledAttributes.getColor(13, -1);
        this.j = typedArrayObtainStyledAttributes.getColor(11, -1);
        this.k = typedArrayObtainStyledAttributes.getColor(12, -1);
        this.l = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f11772m = typedArrayObtainStyledAttributes.getBoolean(7, true);
        this.n = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.o = typedArrayObtainStyledAttributes.getDimension(14, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ PoiGradientColorView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
