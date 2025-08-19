package com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ClassroomRoundImageView extends AppCompatImageView {
    public final RectF mDrawRect;
    public Path mPath;
    public float mRadius;
    public float mRadiusBottomLeft;
    public float mRadiusBottomRight;
    public boolean mRadiusChanged;
    public float mRadiusTopLeft;
    public float mRadiusTopRight;

    public void com_bytedance_ies_ugc_aweme_classroom_player_seekbar_view_ClassroomRoundImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_ies_ugc_aweme_classroom_player_seekbar_view_ClassroomRoundImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_ies_ugc_aweme_classroom_player_seekbar_view_ClassroomRoundImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_ugc_aweme_classroom_player_seekbar_view_ClassroomRoundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private final void updateClipPath() {
        this.mPath.reset();
        this.mDrawRect.top = getPaddingTop();
        this.mDrawRect.left = getPaddingLeft();
        this.mDrawRect.right = getMeasuredWidth() - getPaddingRight();
        this.mDrawRect.bottom = getMeasuredHeight() - getPaddingBottom();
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
                    this.mPath.addRoundRect(this.mDrawRect, fArr, Path.Direction.CW);
                    return;
                }
            }
        }
    }

    public static void com_bytedance_ies_ugc_aweme_classroom_player_seekbar_view_ClassroomRoundImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(ClassroomRoundImageView classroomRoundImageView) {
        classroomRoundImageView.com_bytedance_ies_ugc_aweme_classroom_player_seekbar_view_ClassroomRoundImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(classroomRoundImageView);
    }

    public ClassroomRoundImageView(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipPath(this.mPath);
        super.onDraw(canvas);
    }

    public ClassroomRoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 9);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mRadiusChanged) {
            updateClipPath();
        }
    }

    public static boolean com_bytedance_ies_ugc_aweme_classroom_player_seekbar_view_ClassroomRoundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ClassroomRoundImageView classroomRoundImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(classroomRoundImageView.com_bytedance_ies_ugc_aweme_classroom_player_seekbar_view_ClassroomRoundImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, classroomRoundImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.see.v.ClassroomRoundImageView", "com_bytedance_ies_ugc_aweme_classroom_player_seekbar_view_ClassroomRoundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
        this.mRadiusTopLeft = -1.0f;
        this.mRadiusTopRight = -1.0f;
        this.mRadiusBottomLeft = -1.0f;
        this.mRadiusBottomRight = -1.0f;
        this.mPath = new Path();
        this.mDrawRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04093b, R.attr.__res_0x7f040a8e, R.attr.__res_0x7f040a8f, R.attr.__res_0x7f040a97, R.attr.__res_0x7f040a98});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.mRadius = dimension;
        float f = dimension >= 0.0f ? dimension : 0.0f;
        this.mRadius = f;
        this.mRadiusTopLeft = typedArrayObtainStyledAttributes.getDimension(3, f);
        this.mRadiusTopRight = typedArrayObtainStyledAttributes.getDimension(4, this.mRadius);
        this.mRadiusBottomLeft = typedArrayObtainStyledAttributes.getDimension(1, this.mRadius);
        this.mRadiusBottomRight = typedArrayObtainStyledAttributes.getDimension(2, this.mRadius);
        this.mRadiusChanged = true;
        typedArrayObtainStyledAttributes.recycle();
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
