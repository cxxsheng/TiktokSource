package com.ss.android.ugc.aweme.setting.theme.views;

import X.C0XNL;
import X.C1112604Gr;
import X.InterfaceC511610JvA;
import Y.AUListenerS0S0202000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ThemedGradAnimView extends View implements InterfaceC511610JvA {
    public final C1112604Gr a;
    public int b;
    public ValueAnimator c;

    public final ValueAnimator getAlphaAnimator() {
        return this.c;
    }

    public final void setAlphaAnimator(ValueAnimator valueAnimator) {
        this.c = valueAnimator;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.vie3.ThemedGradAnimView", "com_ss_android_ugc_aweme_setting_theme_views_ThemedGradAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC511610JvA
    public final void onThemeChanged(int i) {
        int i2;
        int i3;
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        C1112604Gr c1112604Gr = this.a;
        if (c1112604Gr != null) {
            if (this.b != 0) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0202000_1(this.b, c1112604Gr, i, this, 2));
                valueAnimatorOfFloat.setDuration(300L);
                this.c = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            } else {
                if (i == 0) {
                    i2 = c1112604Gr.LIZIZ;
                } else {
                    i2 = c1112604Gr.LIZ;
                }
                setBackgroundColor(i2);
            }
            if (i == 0) {
                i3 = c1112604Gr.LIZIZ;
            } else {
                i3 = c1112604Gr.LIZ;
            }
            this.b = i3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedGradAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404b8, R.attr.__res_0x7f040951});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, 0);
        if (color != 0 && color2 != 0) {
            this.a = new C1112604Gr(color, color2);
        }
        this.b = 0;
        typedArrayObtainStyledAttributes.recycle();
    }
}
