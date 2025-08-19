package com.google.android.material.internal;

import X.C0IU1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.Transition;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes45.dex */
public class TextScale extends Transition {
    @Override // androidx.transition.Transition
    public void captureEndValues(C0IU1 c0iu1) {
        captureValues(c0iu1);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(C0IU1 c0iu1) {
        captureValues(c0iu1);
    }

    private void captureValues(C0IU1 c0iu1) {
        View view = c0iu1.LIZIZ;
        if (view instanceof TextView) {
            ((HashMap) c0iu1.LIZ).put("android:textscale:scale", Float.valueOf(view.getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, C0IU1 c0iu1, C0IU1 c0iu12) {
        float fFloatValue;
        if (c0iu1 == null || c0iu12 == null || !(c0iu1.LIZIZ instanceof TextView)) {
            return null;
        }
        View view = c0iu12.LIZIZ;
        if (!(view instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) view;
        Map<String, Object> map = c0iu1.LIZ;
        Map<String, Object> map2 = c0iu12.LIZ;
        HashMap map3 = (HashMap) map;
        float fFloatValue2 = 1.0f;
        if (map3.get("android:textscale:scale") != null) {
            fFloatValue = ((Float) map3.get("android:textscale:scale")).floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        HashMap map4 = (HashMap) map2;
        if (map4.get("android:textscale:scale") != null) {
            fFloatValue2 = ((Float) map4.get("android:textscale:scale")).floatValue();
        }
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.TextScale.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                textView.setScaleX(fFloatValue3);
                textView.setScaleY(fFloatValue3);
            }
        });
        return valueAnimatorOfFloat;
    }
}
