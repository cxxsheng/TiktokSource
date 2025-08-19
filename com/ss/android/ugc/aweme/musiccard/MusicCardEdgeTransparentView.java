package com.ss.android.ugc.aweme.musiccard;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MusicCardEdgeTransparentView extends FrameLayout {
    public final Paint a;
    public final int[] b;
    public final float[] c;
    public final int[] d;
    public final float[] e;
    public LinearGradient f;
    public LinearGradient g;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.MusicCardEdgeTransparentView", "com_ss_android_ugc_aweme_musiccard_MusicCardEdgeTransparentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicCardEdgeTransparentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new int[]{-1, 0};
        this.c = new float[]{0.0f, 1.0f};
        this.d = new int[]{ViewCompat.MEASURED_STATE_MASK, -167772160, Integer.MIN_VALUE};
        this.e = new float[]{0.0f, 0.2f, 1.0f};
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, view, j);
        LinearGradient linearGradient = this.f;
        if (linearGradient != null) {
            this.a.setShader(linearGradient);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
        }
        LinearGradient linearGradient2 = this.g;
        if (linearGradient2 != null) {
            this.a.setShader(linearGradient2);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f = new LinearGradient(0.0f, i2, 0.0f, 0.0f, this.d, this.e, Shader.TileMode.CLAMP);
        this.g = new LinearGradient(i, 0.0f, 0.0f, 0.0f, this.b, this.c, Shader.TileMode.CLAMP);
    }
}
