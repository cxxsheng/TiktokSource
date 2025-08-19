package com.bytedance.android.ui.base.widget.icon;

import X.C0XNL;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class IconImageView extends AppCompatImageView {
    public ColorStateList a;
    public float b;

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        LIZJ();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LIZJ() {
        ColorStateList colorStateList = this.a;
        if (colorStateList != null) {
            setColorFilter(new PorterDuffColorFilter(colorStateList.getColorForState(getDrawableState(), ViewCompat.MEASURED_STATE_MASK), PorterDuff.Mode.SRC_IN));
        }
    }

    public final void LJ() {
        if (getDrawable() != null && this.b != 0.0f && getMeasuredWidth() > 0) {
            int intrinsicWidth = getDrawable().getIntrinsicWidth();
            int intrinsicHeight = getDrawable().getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                ImageView.ScaleType scaleType = getScaleType();
                ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
                if (scaleType != scaleType2) {
                    setScaleType(scaleType2);
                }
                float fMin = Math.min(this.b, getMeasuredWidth());
                float f = fMin / intrinsicWidth;
                float fMin2 = Math.min(this.b, getMeasuredHeight()) / intrinsicHeight;
                float fRint = (float) Math.rint((getMeasuredWidth() - fMin) * 0.5f);
                float fRint2 = (float) Math.rint((getMeasuredHeight() - r3) * 0.5f);
                Matrix matrix = new Matrix();
                matrix.setScale(f, fMin2);
                matrix.postTranslate(fRint, fRint2);
                setImageMatrix(matrix);
            }
        }
    }

    public final void setIconColor(ColorStateList colorStateList) {
        Intrinsics.checkNotNullParameter(colorStateList, "colorStateList");
        this.a = colorStateList;
        LIZJ();
    }

    public final void setIconSize(float f) {
        if (this.b != f) {
            this.b = f;
            LJ();
        }
    }

    public static void LJIIIIZZ(IconImageView iconImageView) {
        iconImageView.a = ContextCompat.getColorStateList(iconImageView.getContext(), R.color.__res_0x7f0607aa);
        iconImageView.LIZJ();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.ui.ba.w.ic.IconImageView", "com_bytedance_android_ui_base_widget_icon_IconImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        LJ();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IconImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040567, R.attr.__res_0x7f04056d});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.a = typedArrayObtainStyledAttributes.getColorStateList(0);
            this.b = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            LIZJ();
        }
    }
}
