package com.ss.android.ugc.aweme.feed.widget;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C1692760u2h;
import X.C20037113Li;
import X.C835310Wj0;
import X.InterfaceC772910UDm;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.AUListenerS205S0100000_20;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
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
import androidx.core.app.ComponentActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.MarqueeDrawWasteOptV1;
import com.ss.android.ugc.aweme.experiment.MusicAnimationResumeFix;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;

/* loaded from: classes14.dex */
public class MarqueeView extends View implements InterfaceC772910UDm {
    public TextPaint a;
    public final Paint.FontMetrics b;
    public String c;
    public int d;
    public final long e;
    public float f;
    public float g;
    public int h;
    public long i;
    public long j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f10174m;
    public int n;
    public final ValueAnimator o;
    public final C835310Wj0 p;
    public long q;

    public final void LIZ() {
        if (this.h == 1) {
            return;
        }
        this.h = 1;
        if (MarqueeDrawWasteOptV1.LIZ()) {
            this.o.pause();
        }
        if (MusicAnimationResumeFix.LIZ()) {
            this.j = SystemClock.uptimeMillis();
        }
    }

    public final void LIZJ() {
        if (this.h == 2) {
            return;
        }
        this.h = 2;
        this.f = 0.0f;
        this.i = 0L;
        this.k = 0L;
        invalidate();
        if (MarqueeDrawWasteOptV1.LIZ()) {
            this.o.removeAllUpdateListeners();
            this.o.end();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (MarqueeDrawWasteOptV1.LIZ()) {
            this.o.removeAllUpdateListeners();
        }
        if (this.h == 0) {
            LIZJ();
        }
        if (MarqueeDrawWasteOptV1.LIZ() && ViewLeakFixV3.LIZ() && (getContext() instanceof FragmentActivity)) {
            ((ComponentActivity) getContext()).getLifecycle().removeObserver(this.p);
        }
    }

    public void LIZIZ() {
        int i = this.h;
        if (i == 0) {
            return;
        }
        if (i == 1 && MusicAnimationResumeFix.LIZ() && this.j > 0) {
            this.k = SystemClock.uptimeMillis() - this.j;
        }
        if (this.h == 2) {
            this.f = 0.0f;
            this.i = 0L;
            this.k = 0L;
        }
        this.h = 0;
        if (MarqueeDrawWasteOptV1.LIZIZ()) {
            invalidate();
            return;
        }
        this.o.removeAllUpdateListeners();
        this.o.addUpdateListener(new AUListenerS205S0100000_20(this, 65));
        if (getContext() instanceof FragmentActivity) {
            ((ComponentActivity) getContext()).getLifecycle().addObserver(this.p);
        }
        this.o.setDuration(1000L);
        this.o.setRepeatMode(1);
        this.o.setRepeatCount(-1);
        this.o.start();
    }

    public void setLineHeight(int i) {
        this.n = i;
    }

    public void setMaxWidth(int i) {
        this.f10174m = i;
    }

    public void setSpeed(int i) {
        this.d = i;
    }

    public void setTextColor(int i) {
        TextPaint textPaint = this.a;
        if (textPaint != null) {
            textPaint.setColor(i);
        }
    }

    public void setText(int i) {
        setText(getResources().getString(i));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.MarqueeView", "com_ss_android_ugc_aweme_feed_widget_MarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    public void setText(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("    ");
        String strRelease = StringBuilderCache.release(sb);
        this.c = strRelease;
        this.g = this.a.measureText(strRelease);
        while (this.g < this.f10174m) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.c);
            sb2.append(this.c);
            String strRelease2 = StringBuilderCache.release(sb2);
            this.c = strRelease2;
            this.g = this.a.measureText(strRelease2);
        }
        this.f = 0.0f;
        this.i = 0L;
        this.k = 0L;
        requestLayout();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        super.onDraw(canvas);
        if (!TextUtils.isEmpty(this.c)) {
            float f = 0.0f;
            if (this.g != 0.0f) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                int i4 = this.d;
                int i5 = C20037113Li.LIZIZ().LJI;
                if (i5 > 0) {
                    i4 = i5;
                }
                if (this.i > 0) {
                    float f2 = (((jUptimeMillis - r5) - this.k) * i4) / 1000.0f;
                    float f3 = this.f;
                    if (this.l) {
                        i3 = 1;
                    } else {
                        i3 = -1;
                    }
                    this.f = (f3 + (f2 * i3)) % this.g;
                }
                if (this.h == 0) {
                    this.i = jUptimeMillis;
                    this.k = 0L;
                }
                this.a.getFontMetrics(this.b);
                Paint.FontMetrics fontMetrics = this.b;
                float f4 = fontMetrics.top;
                float f5 = -f4;
                int i6 = (int) (fontMetrics.bottom - f4);
                if (this.n > i6) {
                    f5 += (r0 - i6) / 2;
                }
                float measuredWidth = getMeasuredWidth();
                float f6 = this.f;
                if (this.l) {
                    i = 1;
                } else {
                    i = -1;
                }
                float f7 = measuredWidth + (f6 * i);
                while (f < f7) {
                    String str = this.c;
                    float f8 = this.f;
                    if (this.l) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                    canvas.drawText(str, f8 + (i2 * f), f5, this.a);
                    f += this.g;
                }
                if (MarqueeDrawWasteOptV1.LIZIZ() && this.h == 0) {
                    postInvalidateDelayed(MarqueeDrawWasteOptV1.LIZJ());
                }
            }
        }
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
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
        this.l = z;
        if (this.n <= -1) {
            Paint.FontMetrics fontMetrics = this.b;
            this.n = (int) (fontMetrics.bottom - fontMetrics.top);
        }
        if (View.MeasureSpec.getSize(i) <= size) {
            size = View.MeasureSpec.getSize(i);
        }
        setMeasuredDimension(size, this.n);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Wj0] */
    public MarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new Paint.FontMetrics();
        this.d = 25;
        this.e = 16L;
        this.f10174m = 0;
        this.o = ObjectAnimator.ofFloat(0.0f, 360.0f);
        this.p = new ByteXGenericLifecycleObserver() { // from class: X.0Wj0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                this.a.o.removeAllUpdateListeners();
            }
        };
        this.q = 0L;
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        textPaint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040868, R.attr.__res_0x7f040c78, R.attr.__res_0x7f040ec3, R.attr.__res_0x7f040ec4, R.attr.__res_0x7f040ec5});
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, this.d);
        int color = typedArrayObtainStyledAttributes.getColor(2, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 28);
        int color2 = typedArrayObtainStyledAttributes.getColor(3, 0);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        this.a.setTextSize(dimensionPixelSize);
        this.a.setShadowLayer(1.0f, 1.0f, 1.0f, color2);
        this.a.setColor(color);
        synchronized (C1692760u2h.LIZ()) {
        }
        this.h = 2;
        this.f10174m = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070304);
    }
}
