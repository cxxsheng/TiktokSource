package com.ss.android.ugc.aweme.feed.ui.seekbar.ui;

import X.C0XNL;
import X.C1682550tmE;
import X.C840440WrH;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RoundImageView extends AppCompatImageView {
    public final Lazy backgroundColor$delegate;
    public final Lazy fourCorners$delegate;
    public boolean hasInflated;
    public boolean isUseThumbSeekBar;
    public final Lazy mDrawRect$delegate;
    public final Lazy mPath$delegate;
    public float mRadius;
    public float mRadiusBottomLeft;
    public float mRadiusBottomRight;
    public boolean mRadiusChanged;
    public float mRadiusTopLeft;
    public float mRadiusTopRight;
    public final Lazy paint$delegate;
    public float progress;
    public final Lazy progressColor$delegate;
    public final Lazy progressPath$delegate;
    public final Lazy twoCorners$delegate;

    public void com_ss_android_ugc_aweme_feed_ui_seekbar_ui_RoundImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_ss_android_ugc_aweme_feed_ui_seekbar_ui_RoundImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_ss_android_ugc_aweme_feed_ui_seekbar_ui_RoundImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_feed_ui_seekbar_ui_RoundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final float getProgress() {
        return this.progress;
    }

    public final boolean isUseThumbSeekBar() {
        return this.isUseThumbSeekBar;
    }

    private final int getBackgroundColor() {
        return ((Number) this.backgroundColor$delegate.getValue()).intValue();
    }

    private final float[] getFourCorners() {
        return (float[]) this.fourCorners$delegate.getValue();
    }

    private final RectF getMDrawRect() {
        return (RectF) this.mDrawRect$delegate.getValue();
    }

    private final Path getMPath() {
        return (Path) this.mPath$delegate.getValue();
    }

    private final Paint getPaint() {
        return (Paint) this.paint$delegate.getValue();
    }

    private final int getProgressColor() {
        return ((Number) this.progressColor$delegate.getValue()).intValue();
    }

    private final Path getProgressPath() {
        return (Path) this.progressPath$delegate.getValue();
    }

    private final float[] getTwoCorners() {
        return (float[]) this.twoCorners$delegate.getValue();
    }

    public final void clearRadius() {
        this.mRadius = 0.0f;
        this.mRadiusTopLeft = 0.0f;
        this.mRadiusTopRight = 0.0f;
        this.mRadiusBottomLeft = 0.0f;
        this.mRadiusBottomRight = 0.0f;
        this.mRadiusChanged = true;
    }

    private final void initValuesWhenVisible() {
        float fApplyDimension = this.mRadius;
        if (fApplyDimension <= 0.0f) {
            fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        this.mRadius = fApplyDimension;
        float f = this.mRadiusTopLeft;
        if (f < 0.0f) {
            f = fApplyDimension;
        }
        this.mRadiusTopLeft = f;
        float f2 = this.mRadiusTopRight;
        if (f2 < 0.0f) {
            f2 = fApplyDimension;
        }
        this.mRadiusTopRight = f2;
        float f3 = this.mRadiusBottomLeft;
        if (f3 < 0.0f) {
            f3 = fApplyDimension;
        }
        this.mRadiusBottomLeft = f3;
        float f4 = this.mRadiusBottomRight;
        if (f4 >= 0.0f) {
            fApplyDimension = f4;
        }
        this.mRadiusBottomRight = fApplyDimension;
        this.mRadiusChanged = true;
    }

    private final void updateClipPath() {
        getMPath().reset();
        getMDrawRect().top = getPaddingTop();
        getMDrawRect().left = getPaddingLeft();
        getMDrawRect().right = getMeasuredWidth() - getPaddingRight();
        getMDrawRect().bottom = getMeasuredHeight() - getPaddingBottom();
        float[] fArr = new float[8];
        int i = 0;
        while (true) {
            float f = this.mRadiusTopLeft;
            while (true) {
                fArr[i] = f;
                i++;
                if (i < 8) {
                    if (i == 0 || i == 1) {
                        break;
                    }
                    if (i != 2 && i != 3) {
                        if (i != 4 && i != 5) {
                            f = this.mRadiusBottomLeft;
                        } else {
                            f = this.mRadiusBottomRight;
                        }
                    } else {
                        f = this.mRadiusTopRight;
                    }
                } else {
                    getMPath().addRoundRect(getMDrawRect(), fArr, Path.Direction.CW);
                    return;
                }
            }
        }
    }

    public final void setUseThumbSeekBar(boolean z) {
        this.isUseThumbSeekBar = z;
    }

    public RoundImageView(Context context) {
        this(context, null, 0);
    }

    public static void com_ss_android_ugc_aweme_feed_ui_seekbar_ui_RoundImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(RoundImageView roundImageView) {
        roundImageView.com_ss_android_ugc_aweme_feed_ui_seekbar_ui_RoundImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(roundImageView);
    }

    public final void setProgress(float f) {
        this.progress = f;
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        if (!this.hasInflated && i != 8) {
            if (i == 0 || i == 4) {
                initValuesWhenVisible();
                this.hasInflated = true;
                super.setVisibility(i);
                return;
            }
            return;
        }
        super.setVisibility(i);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.hasInflated) {
            canvas.clipPath(getMPath());
            try {
                super.onDraw(canvas);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.see.ui.RoundImageView", "odra", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            if (this.isUseThumbSeekBar) {
                drawProgress(canvas);
            }
        }
    }

    private final void drawProgress(Canvas canvas) {
        getProgressPath().reset();
        getPaint().setColor(getBackgroundColor());
        float f = C840440WrH.LIZ;
        int height = getHeight();
        int i = C1682550tmE.LIZIZ;
        RectF rectF = new RectF(f, getHeight() - C1682550tmE.LIZJ, getWidth() - f, height - i);
        if (canvas != null) {
            canvas.drawRoundRect(rectF, 80.0f, 80.0f, getPaint());
        }
        getPaint().setColor(getProgressColor());
        float f2 = 100;
        RectF rectF2 = new RectF(f, getHeight() - r4, (((getWidth() - (2 * f)) * this.progress) / f2) + f, getHeight() - i);
        if (this.progress / f2 == 1.0f) {
            getProgressPath().addRoundRect(rectF2, getFourCorners(), Path.Direction.CW);
        } else {
            getProgressPath().addRoundRect(rectF2, getTwoCorners(), Path.Direction.CW);
        }
        if (canvas != null) {
            canvas.drawPath(getProgressPath(), getPaint());
        }
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 9);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.hasInflated) {
            super.onMeasure(i, i2);
            if (this.mRadiusChanged) {
                updateClipPath();
                return;
            }
            return;
        }
        setMeasuredDimension(0, 0);
    }

    public static boolean com_ss_android_ugc_aweme_feed_ui_seekbar_ui_RoundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RoundImageView roundImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(roundImageView.com_ss_android_ugc_aweme_feed_ui_seekbar_ui_RoundImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, roundImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.see.ui.RoundImageView", "com_ss_android_ugc_aweme_feed_ui_seekbar_ui_RoundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
        this.mRadiusTopLeft = -1.0f;
        this.mRadiusTopRight = -1.0f;
        this.mRadiusBottomLeft = -1.0f;
        this.mRadiusBottomRight = -1.0f;
        this.mPath$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(398));
        this.mDrawRect$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(397));
        this.paint$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(399));
        this.backgroundColor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(395));
        this.progressColor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(428));
        this.progressPath$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(400));
        this.twoCorners$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(401));
        this.fourCorners$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(396));
        if (getVisibility() != 8) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0401cd, R.attr.__res_0x7f0401d0, R.attr.__res_0x7f0402a3, R.attr.__res_0x7f040633, R.attr.__res_0x7f04093b, R.attr.__res_0x7f040a8e, R.attr.__res_0x7f040a8f, R.attr.__res_0x7f040a97, R.attr.__res_0x7f040a98});
            if (typedArrayObtainStyledAttributes != null) {
                float dimension = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
                this.mRadius = dimension;
                float f = dimension >= 0.0f ? dimension : 0.0f;
                this.mRadius = f;
                this.mRadiusTopLeft = typedArrayObtainStyledAttributes.getDimension(7, f);
                this.mRadiusTopRight = typedArrayObtainStyledAttributes.getDimension(8, this.mRadius);
                this.mRadiusBottomLeft = typedArrayObtainStyledAttributes.getDimension(5, this.mRadius);
                this.mRadiusBottomRight = typedArrayObtainStyledAttributes.getDimension(6, this.mRadius);
                this.mRadiusChanged = true;
                typedArrayObtainStyledAttributes.recycle();
            }
            this.hasInflated = true;
        }
    }

    public final void updateRadius(Float f, Float f2, Float f3, Float f4, Float f5) {
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (fFloatValue != this.mRadius && fFloatValue >= 0.0f) {
                float fFloatValue2 = f.floatValue();
                this.mRadius = fFloatValue2;
                this.mRadiusTopLeft = fFloatValue2;
                this.mRadiusTopRight = fFloatValue2;
                this.mRadiusBottomLeft = fFloatValue2;
                this.mRadiusBottomRight = fFloatValue2;
            }
        }
        if (f2 != null) {
            float fFloatValue3 = f2.floatValue();
            if (fFloatValue3 != this.mRadiusTopLeft && fFloatValue3 >= 0.0f) {
                this.mRadiusTopLeft = f2.floatValue();
            }
        }
        if (f3 != null) {
            float fFloatValue4 = f3.floatValue();
            if (fFloatValue4 != this.mRadiusTopRight && fFloatValue4 >= 0.0f) {
                this.mRadiusTopRight = f3.floatValue();
            }
        }
        if (f4 != null) {
            float fFloatValue5 = f4.floatValue();
            if (fFloatValue5 != this.mRadiusBottomLeft && fFloatValue5 >= 0.0f) {
                this.mRadiusBottomLeft = f4.floatValue();
            }
        }
        if (f5 != null) {
            float fFloatValue6 = f5.floatValue();
            if (fFloatValue6 != this.mRadiusBottomRight && fFloatValue6 >= 0.0f) {
                this.mRadiusBottomRight = f5.floatValue();
            }
        }
        this.mRadiusChanged = true;
    }
}
