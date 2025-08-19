package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0XNL;
import X.C0YWY;
import X.C871930Y2i;
import X.InterfaceC877940YPl;
import X.RunnableC877930YPk;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class VideoPlayerProgressbar extends ProgressBar {
    public final Paint a;
    public float b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public C0YWY h;
    public long i;
    public long j;
    public final RunnableC877930YPk k;

    public void setOnProgressChangeListener(InterfaceC877940YPl interfaceC877940YPl) {
    }

    private long getProgressbarThreshold() {
        return this.i;
    }

    public final void LIZIZ() {
        RunnableC877930YPk runnableC877930YPk = this.k;
        long j = this.j;
        if (j <= 0) {
            j = 50;
        }
        TimonTransmit.android_view_View_postDelayed(this, runnableC877930YPk, j);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.k);
    }

    public ObjectAnimator getHideAnim() {
        return ObjectAnimator.ofFloat(this, "alpha", getAlpha(), 0.0f).setDuration(0L);
    }

    public ObjectAnimator getShowAnim() {
        return ObjectAnimator.ofFloat(this, "alpha", getAlpha(), 1.0f).setDuration(150L);
    }

    public void setPlayVideoHelper(C0YWY c0ywy) {
        this.h = c0ywy;
    }

    public void setProgressbarThreshold(long j) {
        this.i = j;
    }

    public void setReachedBarColor(int i) {
        this.d = i;
    }

    public void setReachedProgressBarHeight(float f) {
        this.b = f;
    }

    public void setUpdateProgressInterval(long j) {
        this.j = j;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.VideoPlayerProgressbar", "com_ss_android_ugc_aweme_shortvideo_ui_VideoPlayerProgressbar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        float progress = (int) (this.c * ((getProgress() * 1.0f) / getMax()));
        if (progress > 0.0f) {
            this.a.setColor(this.d);
            this.a.setStrokeWidth(this.b);
            canvas.drawLine(0.0f, getHeight() / 2, progress, getHeight() / 2, this.a);
        }
        canvas.restore();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0YPk] */
    public VideoPlayerProgressbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new Paint();
        this.b = (int) TypedValue.applyDimension(1, 6, getResources().getDisplayMetrics());
        this.f = true;
        this.g = 0;
        this.i = 30000L;
        this.j = -1L;
        this.k = new Runnable() { // from class: X.0YPk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                VideoPlayerProgressbar videoPlayerProgressbar = this.a;
                C0YWY c0ywy = videoPlayerProgressbar.h;
                if (c0ywy != null && c0ywy.LJI != null) {
                    float max = videoPlayerProgressbar.getMax();
                    int iLIZLLL = (int) ((this.a.h.LIZLLL() / this.a.h.LJI()) * max);
                    VideoPlayerProgressbar videoPlayerProgressbar2 = this.a;
                    if (iLIZLLL > max) {
                        iLIZLLL = (int) max;
                    }
                    videoPlayerProgressbar2.e = iLIZLLL;
                    videoPlayerProgressbar2.setProgress(iLIZLLL);
                } else {
                    videoPlayerProgressbar.incrementProgressBy(50);
                    VideoPlayerProgressbar videoPlayerProgressbar3 = this.a;
                    videoPlayerProgressbar3.e = videoPlayerProgressbar3.getProgress();
                }
                this.a.getClass();
                int max2 = this.a.getMax();
                VideoPlayerProgressbar videoPlayerProgressbar4 = this.a;
                if (max2 < videoPlayerProgressbar4.e) {
                    TimonTransmit.android_view_View_removeCallbacks(videoPlayerProgressbar4, videoPlayerProgressbar4.k);
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                VideoPlayerProgressbar videoPlayerProgressbar5 = this.a;
                long j = videoPlayerProgressbar5.j;
                if (j <= 0) {
                    j = 50 - (jUptimeMillis % 50);
                }
                long j2 = jUptimeMillis + j;
                if (videoPlayerProgressbar5.getHandler() == null) {
                    return;
                }
                videoPlayerProgressbar5.getHandler().postAtTime(videoPlayerProgressbar5.k, j2);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040abd, R.attr.__res_0x7f040abe});
        this.d = typedArrayObtainStyledAttributes.getColor(0, -261935);
        this.b = typedArrayObtainStyledAttributes.getDimension(1, this.b);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            int paddingTop = (int) (getPaddingTop() + getPaddingBottom() + Math.max(this.b, Math.abs(this.a.descent() - this.a.ascent())));
            if (mode == Integer.MIN_VALUE) {
                size2 = Math.min(paddingTop, size2);
            } else {
                size2 = paddingTop;
            }
        }
        setMeasuredDimension(size, size2);
        this.c = (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
    }

    public final void LIZ(int i, C871930Y2i c871930Y2i) {
        if (i != 0) {
            this.g = i;
        }
        switch (c871930Y2i.LIZJ) {
            case 3:
                if (this.g >= getProgressbarThreshold()) {
                    setVisibility(0);
                    LIZIZ();
                    break;
                } else {
                    setVisibility(4);
                    setProgress(0);
                    break;
                }
            case 4:
                TimonTransmit.android_view_View_removeCallbacks(this, this.k);
                break;
            case 5:
                if (this.g >= getProgressbarThreshold()) {
                    setVisibility(0);
                    int i2 = this.g;
                    int i3 = (int) c871930Y2i.LIZIZ;
                    TimonTransmit.android_view_View_removeCallbacks(this, this.k);
                    setMax(i2);
                    setProgress(i3);
                    LIZIZ();
                    break;
                } else {
                    setVisibility(4);
                    setProgress(0);
                    break;
                }
            case 6:
                if (this.g >= getProgressbarThreshold()) {
                    setVisibility(0);
                    int i4 = this.g;
                    TimonTransmit.android_view_View_removeCallbacks(this, this.k);
                    setMax(i4);
                    setProgress(0);
                    LIZIZ();
                    break;
                } else {
                    setVisibility(4);
                    setProgress(0);
                    break;
                }
            case 7:
                this.f = false;
                if (this.g >= getProgressbarThreshold()) {
                    setVisibility(0);
                    int i5 = this.g;
                    TimonTransmit.android_view_View_removeCallbacks(this, this.k);
                    setMax(i5);
                    setProgress(0);
                    LIZIZ();
                    break;
                } else {
                    setVisibility(4);
                    setProgress(0);
                    break;
                }
            case 8:
                if (this.f) {
                    if (c871930Y2i.LIZLLL) {
                        setVisibility(4);
                        TimonTransmit.android_view_View_removeCallbacks(this, this.k);
                        break;
                    } else if (this.g >= getProgressbarThreshold()) {
                        setVisibility(0);
                        LIZIZ();
                        break;
                    }
                }
                break;
            case 10:
                this.f = true;
                setProgress(0);
                break;
            case 11:
                if (this.g >= getProgressbarThreshold()) {
                    setVisibility(0);
                    int i6 = this.g;
                    int i7 = (int) c871930Y2i.LIZIZ;
                    TimonTransmit.android_view_View_removeCallbacks(this, this.k);
                    setMax(i6);
                    setProgress(i7);
                    LIZIZ();
                    break;
                } else {
                    setVisibility(4);
                    setProgress(0);
                    break;
                }
            case 12:
                if (this.g >= getProgressbarThreshold()) {
                    setVisibility(0);
                    int i8 = this.g;
                    int i9 = (int) c871930Y2i.LIZIZ;
                    TimonTransmit.android_view_View_removeCallbacks(this, this.k);
                    setMax(i8);
                    setProgress(i9);
                    TimonTransmit.android_view_View_removeCallbacks(this, this.k);
                    break;
                } else {
                    setVisibility(4);
                    setProgress(0);
                    break;
                }
        }
    }
}
