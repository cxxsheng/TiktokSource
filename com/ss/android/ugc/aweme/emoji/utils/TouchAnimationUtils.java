package com.ss.android.ugc.aweme.emoji.utils;

import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;

/* loaded from: classes29.dex */
public class TouchAnimationUtils {
    public static void alphaAnimation(View view) {
        LIZIZ(0.5f, view);
    }

    public static void LIZIZ(final float f, View view) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0vGC
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    TouchAnimationUtils.LIZ(f, view2, false);
                    return false;
                }
                TouchAnimationUtils.LIZ(f, view2, true);
                return false;
            }
        });
    }

    public static void LIZ(float f, View view, boolean z) {
        float f2;
        float[] fArr = new float[2];
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = f;
        }
        fArr[0] = f2;
        if (!z) {
            f = 1.0f;
        }
        fArr[1] = f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.start();
    }
}
