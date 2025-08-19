package com.google.android.material.transformation;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.google.android.material.circularreveal.cardview.CircularRevealCardView;
import defpackage.v2;

/* loaded from: classes12.dex */
public class TransformationChildCard extends CircularRevealCardView {
    public boolean com_google_android_material_transformation_TransformationChildCard__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.google.android.material.circularreveal.cardview.CircularRevealCardView, androidx.cardview.widget.CardView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_google_android_material_transformation_TransformationChildCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public TransformationChildCard(Context context) {
        this(context, null);
    }

    public TransformationChildCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_google_android_material_transformation_TransformationChildCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TransformationChildCard transformationChildCard, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(transformationChildCard.com_google_android_material_transformation_TransformationChildCard__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, transformationChildCard);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
