package com.ss.android.ugc.aweme.sticker.interact.animator;

import X.C0XNL;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SocialTouchableEditText extends AppCompatEditText {
    public boolean a;
    public int[] b;

    public final int[] getShaderColors() {
        return this.b;
    }

    public final void setIsDisableTouch(boolean z) {
        this.a = z;
    }

    public final void setIsDisableTouchWithFocus(boolean z) {
        setIsDisableTouch(z);
        setFocusable(!z);
        setFocusableInTouchMode(!z);
    }

    public final void setShaderColors(final int[] iArr) {
        this.b = iArr;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0DYd
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                float height;
                float width;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                int[] iArr2 = iArr;
                if (iArr2 != null) {
                    SocialTouchableEditText socialTouchableEditText = this.a;
                    TextPaint paint = socialTouchableEditText.getPaint();
                    if (iArr2[2] == 0) {
                        width = socialTouchableEditText.getWidth();
                        height = 0.0f;
                    } else {
                        height = socialTouchableEditText.getHeight();
                        width = 0.0f;
                    }
                    paint.setShader(new LinearGradient(0.0f, 0.0f, width, height, iArr2[0], iArr2[1], Shader.TileMode.CLAMP));
                }
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.a) {
            zOnTouchEvent = false;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.SocialTouchableEditText", "com_ss_android_ugc_aweme_sticker_interact_animator_SocialTouchableEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialTouchableEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
