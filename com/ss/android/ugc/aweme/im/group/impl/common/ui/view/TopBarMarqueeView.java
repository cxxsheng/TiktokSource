package com.ss.android.ugc.aweme.im.group.impl.common.ui.view;

import X.C0XNL;
import X.RunnableC1753360vcR;
import X.RunnableC1753370vcS;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.impl.common.ui.view.TopBarMarqueeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class TopBarMarqueeView extends DuxTextView {
    public boolean i;
    public boolean j;
    public int k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f10633m;
    public float n;
    public final Paint.FontMetrics o;
    public int p;
    public float q;
    public long r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC1753370vcS f10634t;
    public final RunnableC1753360vcR u;

    public final long getCyclePauseTimeMs() {
        return this.f10633m;
    }

    public final float getEndOffsetBlank() {
        return this.n;
    }

    public final int getSpeed() {
        return this.k;
    }

    public final long getStartPauseTimeMs() {
        return this.l;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.p == 0) {
            LJIJJLI();
        }
    }

    public final void LJIJJLI() {
        if (this.p != 1) {
            this.p = 1;
            this.q = 0.0f;
            this.r = 0L;
            invalidate();
        }
        this.i = false;
        invalidate();
        TimonTransmit.android_view_View_removeCallbacks(this, this.f10634t);
        TimonTransmit.android_view_View_removeCallbacks(this, this.u);
    }

    public final void setCyclePauseTimeMs(long j) {
        this.f10633m = j;
    }

    public final void setEndOffsetBlank(float f) {
        this.n = f;
    }

    public final void setSpeed(int i) {
        this.k = i;
    }

    public final void setStartPauseTimeMs(long j) {
        this.l = j;
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.com.ui.v.TopBarMarqueeView", "com_ss_android_ugc_aweme_im_group_impl_common_ui_view_TopBarMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.i && this.j) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.s < 0.0f) {
                this.s = getPaint().measureText(getText().toString()) + this.n;
            }
            int i3 = 1;
            if (this.r > 0) {
                float f = ((jUptimeMillis - r0) * this.k) / 1000.0f;
                if (this.p == 0) {
                    float f2 = this.q;
                    if (ViewCompat.getLayoutDirection(this) == 1) {
                        i = 1;
                    } else {
                        i = -1;
                    }
                    float f3 = f2 + (f * i);
                    this.q = f3;
                    if (ViewCompat.getLayoutDirection(this) == 1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    if ((f3 * i2) + getMeasuredWidth() >= this.s) {
                        this.q = 0.0f;
                        this.p = 2;
                        TimonTransmit.android_view_View_postDelayed(this, this.u, this.f10633m);
                    }
                }
            }
            getPaint().setColor(getCurrentTextColor());
            getPaint().getFontMetrics(this.o);
            String string = getText().toString();
            float f4 = this.q;
            if (ViewCompat.getLayoutDirection(this) == 1) {
                i3 = -1;
            }
            canvas.drawText(string, f4 * i3, -this.o.top, getPaint());
            if (this.p == 0) {
                this.r = jUptimeMillis;
                postInvalidateOnAnimation();
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopBarMarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.s = -1.0f;
        if (this.i) {
            LJIJJLI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vcS] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0vcR] */
    public TopBarMarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = 100;
        this.o = new Paint.FontMetrics();
        this.p = 1;
        this.s = -1.0f;
        this.f10634t = new Runnable() { // from class: X.0vcS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TopBarMarqueeView topBarMarqueeView = this.a;
                if (topBarMarqueeView.p != 0) {
                    topBarMarqueeView.p = 0;
                    topBarMarqueeView.invalidate();
                }
            }
        };
        this.u = new Runnable() { // from class: X.0vcR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TopBarMarqueeView topBarMarqueeView = this.a;
                topBarMarqueeView.p = 0;
                topBarMarqueeView.r = SystemClock.uptimeMillis();
                this.a.invalidate();
            }
        };
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (getPaint().measureText(getText(), 0, getText().length()) > getWidth()) {
            this.j = true;
            if (this.i) {
                invalidate();
                return;
            }
            return;
        }
        this.j = false;
        if (!this.i) {
            return;
        }
        invalidate();
    }
}
