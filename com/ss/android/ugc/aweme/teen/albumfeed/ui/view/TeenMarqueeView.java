package com.ss.android.ugc.aweme.teen.albumfeed.ui.view;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C1692760u2h;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;

/* loaded from: classes14.dex */
public class TeenMarqueeView extends View {
    public TextPaint a;
    public final Paint.FontMetrics b;
    public String c;
    public int d;
    public final long e;
    public float f;
    public float g;
    public int h;
    public long i;
    public boolean j;
    public int k;
    public boolean l;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.h == 0) {
            this.h = 2;
            this.f = 0.0f;
            this.i = 0L;
            invalidate();
        }
    }

    public void setSpeed(int i) {
        this.d = i;
    }

    public void setmMaxWidth(int i) {
        this.k = i;
    }

    public void setTextColor(int i) {
        TextPaint textPaint = this.a;
        if (textPaint != null) {
            textPaint.setColor(i);
        }
    }

    public void setTextShadow(int i) {
        TextPaint textPaint = this.a;
        if (textPaint != null) {
            textPaint.setShadowLayer(1.0f, 1.0f, 1.0f, i);
        }
    }

    public void setTextSize(int i) {
        TextPaint textPaint = this.a;
        if (textPaint != null) {
            textPaint.setTextSize(i);
            this.a.getFontMetrics(this.b);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.alb12.ui.v.TeenMarqueeView", "com_ss_android_ugc_aweme_teen_albumfeed_ui_view_TeenMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(this, onClickListener);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(this, onClickListener);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(onClickListener);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        super.onDraw(canvas);
        if (!TextUtils.isEmpty(this.c)) {
            float f = 0.0f;
            if (this.g != 0.0f) {
                if (!this.l) {
                    canvas.drawText(this.c, 0.0f, -this.b.top, this.a);
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.i > 0) {
                    float f2 = ((jUptimeMillis - r8) * this.d) / 1000.0f;
                    float f3 = this.f;
                    if (this.j) {
                        i3 = 1;
                    } else {
                        i3 = -1;
                    }
                    this.f = (f3 + (f2 * i3)) % this.g;
                }
                if (this.h == 0) {
                    this.i = jUptimeMillis;
                }
                while (true) {
                    float measuredWidth = getMeasuredWidth();
                    float f4 = this.f;
                    boolean z = this.j;
                    if (z) {
                        i = 1;
                    } else {
                        i = -1;
                    }
                    if (f >= measuredWidth + (i * f4)) {
                        break;
                    }
                    String str = this.c;
                    if (z) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                    canvas.drawText(str, f4 + (i2 * f), -this.b.top, this.a);
                    f += this.g;
                }
                if (this.h == 0) {
                    postInvalidateDelayed(this.e);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        super.onMeasure(i, i2);
        this.a.getFontMetrics(this.b);
        boolean z = false;
        if (!TextUtils.isEmpty(this.c)) {
            size = (int) this.a.measureText(this.c);
        } else {
            size = 0;
        }
        if (ViewCompat.getLayoutDirection(this) == 1) {
            z = true;
        }
        this.j = z;
        Paint.FontMetrics fontMetrics = this.b;
        int i3 = (int) (fontMetrics.bottom - fontMetrics.top);
        if (View.MeasureSpec.getSize(i) <= size) {
            size = View.MeasureSpec.getSize(i);
        }
        setMeasuredDimension(size, i3);
    }

    public TeenMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = new Paint.FontMetrics();
        this.d = 25;
        this.e = 16L;
        this.k = 0;
        ObjectAnimator.ofFloat(0.0f, 360.0f);
        this.l = false;
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        textPaint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040c78, R.attr.__res_0x7f040ec3, R.attr.__res_0x7f040ec4, R.attr.__res_0x7f040ec5});
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.d);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 28);
        int color2 = typedArrayObtainStyledAttributes.getColor(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.a.setTextSize(dimensionPixelSize);
        this.a.setShadowLayer(1.0f, 1.0f, 1.0f, color2);
        this.a.setColor(color);
        synchronized (C1692760u2h.LIZ()) {
        }
        this.h = 2;
        this.k = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a86);
    }
}
