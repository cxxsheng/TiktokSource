package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class GradientTextView extends AppCompatTextView {
    public int[] a;
    public boolean b;
    public boolean c;

    public void setColorList(int[] iArr) {
        this.a = iArr;
    }

    public void setGradient(boolean z) {
        this.b = z;
    }

    public void setHorizontal(boolean z) {
        this.c = z;
    }

    public GradientTextView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.GradientTextView", "com_bytedance_android_livesdk_widget_GradientTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public GradientTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = true;
        this.a = new int[]{-3511839, -8891905};
    }

    public void setGradientColor(boolean z, int i, int i2) {
        this.c = z;
        this.a = new int[]{i, i2};
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float width;
        float height;
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            if (this.b) {
                TextPaint paint = getPaint();
                if (this.c) {
                    width = getWidth();
                } else {
                    width = 0.0f;
                }
                if (this.c) {
                    height = 0.0f;
                } else {
                    height = getHeight();
                }
                int[] iArr = this.a;
                paint.setShader(new LinearGradient(0.0f, 0.0f, width, height, iArr[0], iArr[1], Shader.TileMode.CLAMP));
                return;
            }
            getPaint().setShader(null);
        }
    }
}
