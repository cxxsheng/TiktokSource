package com.ss.android.ugc.aweme.challenge.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChallengeNumTextView extends TextView {
    public Paint a;
    public int b;
    public final Rect c;

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.ChallengeNumTextView", "com_ss_android_ugc_aweme_challenge_ui_ChallengeNumTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.b = getMeasuredWidth();
        this.a = getPaint();
        String string = getText().toString();
        Paint paint = this.a;
        if (paint != null) {
            paint.getTextBounds(string, 0, string.length(), this.c);
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.b, 0.0f, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FA9E15")}, (float[]) null, Shader.TileMode.REPEAT);
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setShader(linearGradient);
            canvas.drawText(string, (getMeasuredWidth() / 2) - (this.c.width() / 2), (getMeasuredHeight() / 2) + (this.c.height() / 2), paint2);
        }
    }

    public ChallengeNumTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
    }
}
