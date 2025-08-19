package com.bytedance.ies.ugc.aweme.classroom.ui.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.OneShotPreDrawListener;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class VerticalGradientDuxTextView extends DuxTextView {
    public int i;
    public int j;
    public int[] k;

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.VerticalGradientDuxTextView", "com_bytedance_ies_ugc_aweme_classroom_ui_view_VerticalGradientDuxTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalGradientDuxTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalGradientDuxTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFEDD2");
        this.j = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.k = new int[]{this.i, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor};
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0WiP
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                float f = i4 - i2;
                TextPaint paint = this.a.getPaint();
                int[] iArr = this.a.k;
                paint.setShader(new LinearGradient(f, 0.0f, f, i5 - i3, iArr[0], iArr[1], Shader.TileMode.CLAMP));
            }
        });
        getPaint().getColor();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040598, R.attr.__res_0x7f040cff});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.i = typedArrayObtainStyledAttributes.getColor(1, this.i);
        this.j = typedArrayObtainStyledAttributes.getColor(0, this.j);
        typedArrayObtainStyledAttributes.recycle();
        int i2 = this.i;
        int i3 = this.j;
        if (i2 != 0) {
            this.i = i2;
        }
        if (i3 != 0) {
            this.j = i3;
        }
        this.k = new int[]{this.i, this.j};
        OneShotPreDrawListener.add(this, new Runnable() { // from class: X.0WiO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextPaint paint = this.getPaint();
                float width = this.getWidth();
                float width2 = this.getWidth();
                float height = this.getHeight();
                int[] iArr = this.k;
                paint.setShader(new LinearGradient(width, 0.0f, width2, height, iArr[0], iArr[1], Shader.TileMode.CLAMP));
            }
        });
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        TextPaint paint = getPaint();
        float f = i;
        int[] iArr = this.k;
        paint.setShader(new LinearGradient(f, 0.0f, f, i2, iArr[0], iArr[1], Shader.TileMode.CLAMP));
    }
}
