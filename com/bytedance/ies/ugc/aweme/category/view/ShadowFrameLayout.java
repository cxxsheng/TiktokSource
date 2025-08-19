package com.bytedance.ies.ugc.aweme.category.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShadowFrameLayout extends FrameLayout {
    public final float a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public boolean f;
    public boolean g;
    public final Lazy h;
    public final Lazy i;

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return 0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return 0;
    }

    private final Paint getShadowPaint() {
        return (Paint) this.h.getValue();
    }

    private final RectF getShadowRect() {
        return (RectF) this.i.getValue();
    }

    public final void setEnableShadow(boolean z) {
        this.f = z;
    }

    public final void setInvalidateShadowOnSizeChanged(boolean z) {
        this.g = z;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cat.v.ShadowFrameLayout", "com_bytedance_ies_ugc_aweme_category_view_ShadowFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
        this.g = true;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(48));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(49));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04034b, R.attr.__res_0x7f0406cd, R.attr.__res_0x7f0406e8, R.attr.__res_0x7f04096c, R.attr.__res_0x7f04096d, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c16, R.attr.__res_0x7f040c17, R.attr.__res_0x7f040c1c, R.attr.__res_0x7f040c1e, R.attr.__res_0x7f040c20, R.attr.__res_0x7f040c73});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.a = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            float dimension = typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
            this.c = dimension;
            this.b = typedArrayObtainStyledAttributes.getColor(5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#88757575"));
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            this.d = dimension2;
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
            this.e = dimension3;
            typedArrayObtainStyledAttributes.recycle();
            int iAbs = (int) (Math.abs(dimension2) + dimension);
            int iAbs2 = (int) (dimension + Math.abs(dimension3));
            setPadding(iAbs, iAbs2, iAbs, iAbs2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void LIZ(int i, int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getResources().getDisplayMetrics(), i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNull(bitmapCreateBitmap);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        RectF shadowRect = getShadowRect();
        float f = this.c;
        shadowRect.set(f, f, i - f, i2 - f);
        float f2 = this.e;
        if (f2 > 0.0f) {
            getShadowRect().top += this.e;
            getShadowRect().bottom -= this.e;
        } else if (f2 < 0.0f) {
            getShadowRect().top += Math.abs(this.e);
            getShadowRect().bottom -= Math.abs(this.e);
        }
        float f3 = this.d;
        if (f3 > 0.0f) {
            getShadowRect().left += this.d;
            getShadowRect().right -= this.d;
        } else if (f3 < 0.0f) {
            getShadowRect().left += Math.abs(this.d);
            getShadowRect().right -= Math.abs(this.d);
        }
        if (!isInEditMode()) {
            getShadowPaint().setShadowLayer(this.c, this.e, this.d, this.b);
        }
        RectF shadowRect2 = getShadowRect();
        float f4 = this.a;
        canvas.drawRoundRect(shadowRect2, f4, f4, getShadowPaint());
        setBackground(new BitmapDrawable(getResources(), bitmapCreateBitmap));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f && i > 0 && i2 > 0) {
            if (getBackground() != null && !this.g) {
                return;
            }
            LIZ(i, i2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
