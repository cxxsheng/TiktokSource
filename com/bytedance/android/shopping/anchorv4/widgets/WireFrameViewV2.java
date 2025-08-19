package com.bytedance.android.shopping.anchorv4.widgets;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class WireFrameViewV2 extends View {
    public final Lazy a;
    public final RectF b;
    public final float c;
    public LinearGradient d;

    private final Paint getPaint() {
        return (Paint) this.a.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.wid.WireFrameViewV2", "com_bytedance_android_shopping_anchorv4_widgets_WireFrameViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float fLIZ = C357840Dtj.LIZ(266);
        Paint paint = getPaint();
        LinearGradient linearGradient = this.d;
        if (linearGradient == null) {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, fLIZ, -1, -657671, Shader.TileMode.CLAMP);
            this.d = linearGradient;
        }
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), getPaint());
        getPaint().setShader(null);
        getPaint().setColor(-591877);
        float f2 = 2;
        float fLIZ2 = C357840Dtj.LIZ(1) / f2;
        canvas.drawLine(0.0f, fLIZ2, getWidth(), fLIZ2, getPaint());
        float fLIZ3 = C357840Dtj.LIZ(16);
        float width = getWidth() - (fLIZ3 * f2);
        getPaint().setColor(-789257);
        float fLIZ4 = C357840Dtj.LIZ(12);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(C357840Dtj.LIZ(24)), Float.valueOf(C357840Dtj.LIZ(16)), Float.valueOf(C357840Dtj.LIZ(16))});
        Float[] fArr = {Float.valueOf(0.54f), Float.valueOf(1.0f), Float.valueOf(0.45f)};
        float f3 = fLIZ3;
        int i3 = 0;
        int i4 = 0;
        do {
            this.b.set(fLIZ3, f3, (fArr[i3].floatValue() * width) + fLIZ3, ((Number) listListOf.get(i4)).floatValue() + f3);
            RectF rectF = this.b;
            float f4 = this.c;
            canvas.drawRoundRect(rectF, f4, f4, getPaint());
            f3 = this.b.bottom + fLIZ4;
            i3++;
            i4++;
        } while (i3 < 3);
        float f5 = this.b.bottom + fLIZ3;
        float fLIZ5 = C357840Dtj.LIZ(8);
        float f6 = fLIZ5 * f2;
        float width2 = getWidth() - f6;
        getPaint().setColor(-1);
        float fLIZ6 = C357840Dtj.LIZ(12);
        float fLIZ7 = C357840Dtj.LIZ(156) + f5;
        this.b.set(fLIZ5, f5, fLIZ5 + width2, fLIZ7);
        canvas.drawRoundRect(this.b, fLIZ6, fLIZ6, getPaint());
        float fLIZ8 = C357840Dtj.LIZ(20);
        float fLIZ9 = C357840Dtj.LIZ(32);
        float fLIZ10 = C357840Dtj.LIZ(8);
        float fLIZ11 = C357840Dtj.LIZ(12);
        float f7 = (width2 - (f2 * fLIZ11)) - fLIZ10;
        float fLIZ12 = f5 + C357840Dtj.LIZ(16);
        Float[] fArr2 = {Float.valueOf(0.72f), Float.valueOf(0.6f), Float.valueOf(1.0f)};
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 3; i6 < i7; i7 = 3) {
            int i8 = i5 + 1;
            float fFloatValue = fArr2[i6].floatValue();
            Paint paint2 = getPaint();
            if (i5 == 0) {
                i2 = -657671;
            } else if (i5 == 1) {
                i2 = -856295687;
            } else {
                i2 = -1695156487;
            }
            paint2.setColor(i2);
            float f8 = fLIZ5 + fLIZ11;
            this.b.set(f8, fLIZ12, f8 + fLIZ8, fLIZ12 + fLIZ8);
            RectF rectF2 = this.b;
            float f9 = this.c;
            canvas.drawRoundRect(rectF2, f9, f9, getPaint());
            RectF rectF3 = this.b;
            float f10 = rectF3.right;
            float f11 = f10 - rectF3.left;
            float f12 = f10 + fLIZ10;
            rectF3.left = f12;
            if (i5 == 2) {
                f = fFloatValue * ((f7 - f11) - fLIZ10);
            } else {
                f = fFloatValue * f7;
            }
            rectF3.right = f12 + f;
            float f13 = this.c;
            canvas.drawRoundRect(rectF3, f13, f13, getPaint());
            fLIZ12 = this.b.bottom + fLIZ9;
            i6++;
            i5 = i8;
        }
        float fLIZ13 = fLIZ7 + C357840Dtj.LIZ(12);
        int i9 = 1;
        while (fLIZ13 < getHeight()) {
            float width3 = getWidth() - f6;
            int i10 = i9 + 1;
            getPaint().setColor(-1);
            float fLIZ14 = C357840Dtj.LIZ(12);
            float fLIZ15 = C357840Dtj.LIZ(156) + fLIZ13;
            this.b.set(fLIZ5, fLIZ13, fLIZ5 + width3, fLIZ15);
            canvas.drawRoundRect(this.b, fLIZ14, fLIZ14, getPaint());
            List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(C357840Dtj.LIZ(20)), Float.valueOf(C357840Dtj.LIZ(204))});
            float fLIZ16 = C357840Dtj.LIZ(16);
            C357840Dtj.LIZ(8);
            float fLIZ17 = C357840Dtj.LIZ(12);
            float f14 = width3 - (f2 * fLIZ17);
            float fLIZ18 = fLIZ13 + C357840Dtj.LIZ(16);
            Float[] fArr3 = {Float.valueOf(0.54f), Float.valueOf(1.0f)};
            int i11 = 0;
            int i12 = 0;
            do {
                int i13 = i12 + 1;
                float fFloatValue2 = fArr3[i11].floatValue();
                Paint paint3 = getPaint();
                if (i12 == 0 && i9 == 0) {
                    i = -657671;
                } else if (i12 == 1 && i9 == 0) {
                    i = -856295687;
                } else {
                    i = -1695156487;
                }
                paint3.setColor(i);
                float f15 = fLIZ5 + fLIZ17;
                this.b.set(f15, fLIZ18, (fFloatValue2 * f14) + f15, ((Number) listListOf2.get(i12)).floatValue() + fLIZ18);
                RectF rectF4 = this.b;
                float f16 = this.c;
                canvas.drawRoundRect(rectF4, f16, f16, getPaint());
                fLIZ18 = this.b.bottom + fLIZ16;
                i11++;
                i12 = i13;
            } while (i11 < 2);
            fLIZ13 = fLIZ15 + C357840Dtj.LIZ(12);
            i9 = i10;
        }
        float fLIZ19 = C357840Dtj.LIZ(60);
        float width4 = getWidth();
        float height = getHeight() - fLIZ19;
        getPaint().setColor(-1);
        float f17 = 0.0f + width4;
        this.b.set(0.0f, height, f17, height + fLIZ19);
        canvas.drawRect(this.b, getPaint());
        getPaint().setColor(-591877);
        canvas.drawLine(0.0f, height, f17, height, getPaint());
        getPaint().setColor(-657671);
        float fLIZ20 = C357840Dtj.LIZ(16);
        float fLIZ21 = C357840Dtj.LIZ(36);
        float f18 = (width4 - (fLIZ20 * f2)) - (3 * fLIZ21);
        float f19 = height + (fLIZ19 / f2);
        float f20 = fLIZ21 / f2;
        float f21 = 0.0f + fLIZ20 + f20;
        int i14 = 0;
        do {
            canvas.drawCircle(f21, f19, f20, getPaint());
            if (i14 >= 2) {
                break;
            }
            f21 += (0.06f * f18) + fLIZ21;
            i14++;
        } while (i14 < 3);
        this.b.set(f21 + f20 + (f18 * 0.09f), f19 - C357840Dtj.LIZ(22), f17 - fLIZ20, f19 + C357840Dtj.LIZ(22));
        float fLIZ22 = C357840Dtj.LIZ(22);
        canvas.drawRoundRect(this.b, fLIZ22, fLIZ22, getPaint());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WireFrameViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(27));
        this.b = new RectF();
        this.c = C357840Dtj.LIZ(6);
    }
}
