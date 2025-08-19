package com.bytedance.dux.button;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class DuxRightIconButton extends DuxButton {
    public int y;
    public Drawable z;

    public final void LJFF() {
        int iconSize;
        if (this.z != null && getLayout() != null) {
            TextPaint paint = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            String string = getText().toString();
            if (getTransformationMethod() != null) {
                string = getTransformationMethod().getTransformation(string, this).toString();
            }
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) paint.measureText(string), getLayout().getWidth());
            if (getIconSize() == 0) {
                Drawable drawable = this.z;
                Intrinsics.checkNotNull(drawable);
                iconSize = drawable.getIntrinsicWidth();
            } else {
                iconSize = getIconSize();
            }
            int i = -((((((getMeasuredWidth() - iCoerceAtMost) - ViewCompat.getPaddingEnd(this)) - iconSize) - getIconPadding()) - ViewCompat.getPaddingStart(this)) / 2);
            if (this.y != i) {
                this.y = i;
                updateIcon();
            }
        }
    }

    public final void updateIcon() {
        int intrinsicWidth;
        int intrinsicHeight;
        Drawable drawable = this.z;
        if (drawable != null) {
            Intrinsics.checkNotNull(drawable);
            Drawable drawableMutate = drawable.mutate();
            this.z = drawableMutate;
            Intrinsics.checkNotNull(drawableMutate);
            DrawableCompat.setTintList(drawableMutate, getIconTint());
            if (getIconTintMode() != null) {
                Drawable drawable2 = this.z;
                Intrinsics.checkNotNull(drawable2);
                DrawableCompat.setTintMode(drawable2, getIconTintMode());
            }
            if (getIconSize() != 0) {
                intrinsicWidth = getIconSize();
            } else {
                Drawable drawable3 = this.z;
                Intrinsics.checkNotNull(drawable3);
                intrinsicWidth = drawable3.getIntrinsicWidth();
            }
            if (getIconSize() != 0) {
                intrinsicHeight = getIconSize();
            } else {
                Drawable drawable4 = this.z;
                Intrinsics.checkNotNull(drawable4);
                intrinsicHeight = drawable4.getIntrinsicHeight();
            }
            Drawable drawable5 = this.z;
            Intrinsics.checkNotNull(drawable5);
            int i = this.y;
            drawable5.setBounds(i, 0, intrinsicWidth + i, intrinsicHeight);
        }
        TextViewCompat.setCompoundDrawablesRelative(this, null, null, this.z, null);
    }

    @Override // com.bytedance.dux.button.DuxButton
    public final void LIZ(int i) throws Resources.NotFoundException {
        super.LIZ(i);
        updateIcon();
    }

    public final void setRightIcon(Drawable icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        if (!Intrinsics.areEqual(this.z, icon)) {
            this.z = icon;
            LJFF();
        }
    }

    @Override // com.bytedance.dux.button.DuxButton, com.google.android.material.button.MaterialButton, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.but.DuxRightIconButton", "com_bytedance_dux_button_DuxRightIconButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.dux.button.DuxButton, com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        LJFF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxRightIconButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040436}, 0, 0);
        try {
            this.z = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            setCompoundDrawablePadding(getIconPadding());
            updateIcon();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        LJFF();
    }
}
