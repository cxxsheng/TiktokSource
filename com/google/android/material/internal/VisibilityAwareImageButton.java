package com.google.android.material.internal;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageButton;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes38.dex */
public class VisibilityAwareImageButton extends ImageButton {
    public int userSetVisibility;

    public boolean com_google_android_material_internal_VisibilityAwareImageButton__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_google_android_material_internal_VisibilityAwareImageButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final int getUserSetVisibility() {
        return this.userSetVisibility;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        internalSetVisibility(i, true);
    }

    public VisibilityAwareImageButton(Context context) {
        this(context, null);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void internalSetVisibility(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.userSetVisibility = i;
        }
    }

    public static boolean com_google_android_material_internal_VisibilityAwareImageButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(VisibilityAwareImageButton visibilityAwareImageButton, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(visibilityAwareImageButton.com_google_android_material_internal_VisibilityAwareImageButton__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, visibilityAwareImageButton);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.userSetVisibility = getVisibility();
    }
}
