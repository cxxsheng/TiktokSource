package com.ss.android.ugc.aweme;

import X.C0XNL;
import X.RunnableC839970WqW;
import X.RunnableC839980WqX;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DmtMarqueeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class DmtMarqueeView extends DmtTextView {
    public int a;
    public long b;
    public long c;
    public float d;
    public int e;
    public final RunnableC839980WqX f;
    public final RunnableC839970WqW g;

    public final long getCyclePauseTimeMs() {
        return this.c;
    }

    public final float getRightFadeWidth() {
        return this.d;
    }

    public final int getSpeed() {
        return this.a;
    }

    public final long getStartPauseTimeMs() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.e == 0) {
            this.e = 1;
            invalidate();
            getPaint().setShader(null);
            invalidate();
            TimonTransmit.android_view_View_removeCallbacks(this, this.f);
            TimonTransmit.android_view_View_removeCallbacks(this, this.g);
        }
    }

    public final void setCyclePauseTimeMs(long j) {
        this.c = j;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView
    public void setFontType(String str) {
        super.setFontType(str);
    }

    public final void setRightFadeWidth(float f) {
        this.d = f;
    }

    public final void setSpeed(int i) {
        this.a = i;
    }

    public final void setStartPauseTimeMs(long j) {
        this.b = j;
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.DmtMarqueeView", "com_ss_android_ugc_aweme_DmtMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    public DmtMarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0WqX] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0WqW] */
    public DmtMarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 100;
        new Paint.FontMetrics();
        this.e = 1;
        this.f = new Runnable() { // from class: X.0WqX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtMarqueeView dmtMarqueeView = this.a;
                if (dmtMarqueeView.e != 0) {
                    dmtMarqueeView.e = 0;
                    dmtMarqueeView.invalidate();
                }
            }
        };
        this.g = new Runnable() { // from class: X.0WqW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.e = 0;
                SystemClock.uptimeMillis();
                this.a.invalidate();
            }
        };
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        getPaint().measureText(getText(), 0, getText().length());
        getWidth();
    }
}
