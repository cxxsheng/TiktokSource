package com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RoundCornerLayout extends RelativeLayout {
    public final Lazy a;

    private final RoundCornerHelper getMRcHelper() {
        return (RoundCornerHelper) this.a.getValue();
    }

    public final void setClipBackground(boolean z) {
        getMRcHelper().LJFF = z;
        invalidate();
    }

    public final void setStrokeColor(int i) {
        getMRcHelper().LIZLLL = i;
        invalidate();
    }

    public final void setStrokeWidth(float f) {
        getMRcHelper().LJ = f;
        invalidate();
    }

    public final void setBottomLeftRadius(float f) {
        getMRcHelper().LIZ[6] = f;
        getMRcHelper().LIZ[7] = f;
        invalidate();
    }

    public final void setBottomRightRadius(float f) {
        getMRcHelper().LIZ[4] = f;
        getMRcHelper().LIZ[5] = f;
        invalidate();
    }

    public final void setRadius(float f) {
        int length = getMRcHelper().LIZ.length;
        for (int i = 0; i < length; i++) {
            getMRcHelper().LIZ[i] = f;
        }
        invalidate();
    }

    public final void setTopLeftRadius(float f) {
        getMRcHelper().LIZ[0] = f;
        getMRcHelper().LIZ[1] = f;
        invalidate();
    }

    public final void setTopRightRadius(float f) {
        getMRcHelper().LIZ[2] = f;
        getMRcHelper().LIZ[3] = f;
        invalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getMRcHelper().LIZJ(this);
        if (getMRcHelper().LJFF) {
            canvas.saveLayer((RectF) getMRcHelper().LJIIIZ.getValue(), null);
            canvas.clipPath(getMRcHelper().LIZ());
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.sca4.alb17.RoundCornerLayout", "com_ss_android_ugc_aweme_shortvideo_scan_scanguide_albumguide_RoundCornerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.saveLayer((RectF) getMRcHelper().LJIIIZ.getValue(), null);
        super.dispatchDraw(canvas);
        RoundCornerHelper mRcHelper = getMRcHelper();
        mRcHelper.getClass();
        if (mRcHelper.LJ > 0.0f) {
            mRcHelper.LIZIZ().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            mRcHelper.LIZIZ().setColor(-1);
            mRcHelper.LIZIZ().setStrokeWidth(mRcHelper.LJ * 2);
            mRcHelper.LIZIZ().setStyle(Paint.Style.STROKE);
            canvas.drawPath(mRcHelper.LIZ(), mRcHelper.LIZIZ());
            mRcHelper.LIZIZ().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            mRcHelper.LIZIZ().setColor(mRcHelper.LIZLLL);
            mRcHelper.LIZIZ().setStyle(Paint.Style.STROKE);
            canvas.drawPath(mRcHelper.LIZ(), mRcHelper.LIZIZ());
        }
        mRcHelper.LIZIZ().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        mRcHelper.LIZIZ().setColor(-1);
        mRcHelper.LIZIZ().setStyle(Paint.Style.FILL);
        canvas.drawPath(mRcHelper.LIZ(), mRcHelper.LIZIZ());
        canvas.restore();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (getMRcHelper().LJI) {
            i2 = i;
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(583));
        RoundCornerHelper mRcHelper = getMRcHelper();
        mRcHelper.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040bea, R.attr.__res_0x7f040beb, R.attr.__res_0x7f040bec, R.attr.__res_0x7f040bed, R.attr.__res_0x7f040bee, R.attr.__res_0x7f040bef, R.attr.__res_0x7f040bf3, R.attr.__res_0x7f040bf4, R.attr.__res_0x7f040bf5});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        mRcHelper.LIZLLL = typedArrayObtainStyledAttributes.getColor(7, -1);
        mRcHelper.LJ = typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
        mRcHelper.LJFF = typedArrayObtainStyledAttributes.getBoolean(0, false);
        mRcHelper.LJI = typedArrayObtainStyledAttributes.getBoolean(6, false);
        float dimension = typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        float dimension5 = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        if (dimension == -1.0f) {
            float[] fArr = mRcHelper.LIZ;
            fArr[0] = dimension2;
            fArr[1] = dimension2;
            fArr[2] = dimension3;
            fArr[3] = dimension3;
            fArr[4] = dimension5;
            fArr[5] = dimension5;
            fArr[6] = dimension4;
            fArr[7] = dimension4;
        } else {
            ArraysKt___ArraysJvmKt.fill$default(mRcHelper.LIZ, dimension, 0, 0, 6, (Object) null);
        }
        mRcHelper.LIZIZ().setColor(-1);
        mRcHelper.LIZIZ().setAntiAlias(true);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RoundCornerHelper mRcHelper = getMRcHelper();
        ((RectF) mRcHelper.LJIIIZ.getValue()).set(0.0f, 0.0f, i, i2);
        mRcHelper.LIZJ(this);
    }
}
