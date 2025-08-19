package com.ss.android.ugc.aweme.feed.danmaku.ui.setting;

import X.C0XNL;
import X.InterfaceC830280Wat;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DanmakuSettingSeekbar extends AppCompatSeekBar implements SeekBar.OnSeekBarChangeListener {
    public final int a;
    public int b;
    public boolean c;
    public final Paint d;
    public int e;
    public final Lazy f;
    public final Lazy g;
    public float h;
    public float i;
    public InterfaceC830280Wat j;
    public int k;

    public final InterfaceC830280Wat getCallback() {
        return this.j;
    }

    public final float getMaxPercent() {
        return this.i;
    }

    public final float getMinPercent() {
        return this.h;
    }

    private final int getAdaptMin() {
        if (Build.VERSION.SDK_INT >= 26) {
            return getMin();
        }
        return this.e;
    }

    private final int getSelectedColor() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final int getThumbColor() {
        return ((Number) this.f.getValue()).intValue();
    }

    public final void LIZIZ() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            Vibrator vibrator = (Vibrator) getContext().getSystemService(Vibrator.class);
            if (vibrator.hasVibrator()) {
                vibrator.vibrate(VibrationEffect.createPredefined(2));
                return;
            }
            return;
        }
        if (i >= 27) {
            performHapticFeedback(9);
        } else {
            performHapticFeedback(4);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.c = true;
    }

    public final void setCallback(InterfaceC830280Wat interfaceC830280Wat) {
        this.j = interfaceC830280Wat;
    }

    public final void setMaxPercent(float f) {
        this.i = f;
    }

    public final void setMinPercent(float f) {
        this.h = f;
    }

    private final void setAdaptMin(int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            setMin(i);
        } else {
            this.e = i;
        }
    }

    public final void setProgressPercent(float f) {
        float max = getMax() - getAdaptMin();
        float f2 = this.h;
        setProgress((int) ((max * (f - f2)) / (this.i - f2)));
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.set.DanmakuSettingSeekbar", "com_ss_android_ugc_aweme_feed_danmaku_ui_setting_DanmakuSettingSeekbar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        int i = 0;
        this.c = false;
        if (this.b <= 0) {
            return;
        }
        float progress = getProgress() / (getMax() - getAdaptMin());
        int i2 = this.b + 1;
        if (i2 >= 0) {
            float f = Float.MAX_VALUE;
            int i3 = 0;
            while (true) {
                float fAbs = Math.abs((i / (this.b + 1)) - progress);
                if (fAbs < f) {
                    i3 = i;
                    f = fAbs;
                }
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
            i = i3;
        }
        if (seekBar != null) {
            seekBar.setProgress((int) ((i / (this.b + 1)) * (getMax() - getAdaptMin())));
        }
        if (i != this.k) {
            this.k = i;
            LIZIZ();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.d.setStrokeWidth(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d.setColor(getSelectedColor());
        float width = (((getWidth() - getPaddingLeft()) - getPaddingRight()) - this.a) * (getProgress() / (getMax() - getAdaptMin()));
        float height = (((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2.0f) + getPaddingTop();
        canvas.drawLine((this.a / 2) + getPaddingLeft(), height, getPaddingLeft() + (this.a / 2) + width, height, this.d);
        this.d.setColor(-2302754);
        canvas.drawLine(getPaddingLeft() + (this.a / 2) + width, height, (getWidth() - getPaddingRight()) - (this.a / 2), height, this.d);
        if (this.b != 0 && this.c) {
            this.d.setStrokeWidth(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.d.setColor(getSelectedColor());
            float progress = getProgress() / (getMax() - getAdaptMin());
            float height2 = (((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2.0f) + getPaddingTop();
            float height3 = height2 - (((getHeight() - getPaddingTop()) - getPaddingBottom()) / 5.0f);
            float height4 = height2 + (((getHeight() - getPaddingTop()) - getPaddingBottom()) / 5.0f);
            int i = this.b + 1;
            if (i >= 0) {
                boolean z = true;
                int i2 = 0;
                while (true) {
                    float f = i2 / (this.b + 1);
                    if (f > progress && z) {
                        this.d.setColor(-2302754);
                        z = false;
                    }
                    float width2 = (f * (((getWidth() - getPaddingLeft()) - getPaddingRight()) - this.a)) + getPaddingLeft() + (this.a / 2);
                    canvas.drawLine(width2, height3, width2, height4, this.d);
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.d.setColor(getThumbColor());
        this.d.setStrokeWidth(0.0f);
        float f2 = this.a / 2;
        canvas.drawCircle(((getProgress() / (getMax() - getAdaptMin())) * (((getWidth() - getPaddingLeft()) - getPaddingRight()) - this.a)) + getPaddingLeft() + f2, (((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2.0f) + getPaddingTop(), f2, this.d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DanmakuSettingSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZJ(int i, int i2) {
        this.b = i;
        setProgress((int) ((i2 / (i + 1)) * (getMax() - getAdaptMin())));
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            size2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuSettingSeekbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.d = paint;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 210));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 366));
        this.i = 1.0f;
        this.e = 0;
        setMax(10000);
        setOnSeekBarChangeListener(this);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (i < getAdaptMin()) {
            if (seekBar != null) {
                seekBar.setProgress(getAdaptMin());
                return;
            }
            return;
        }
        float max = i / (getMax() - getAdaptMin());
        int i2 = this.b + 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                float f = i3 / (this.b + 1);
                if (Math.abs(f - max) < 0.02d) {
                    if (z) {
                        if (seekBar != null) {
                            seekBar.setProgress((int) ((getMax() - getAdaptMin()) * f));
                        }
                        if (i3 != this.k) {
                            LIZIZ();
                        }
                    }
                    this.k = i3;
                } else if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        InterfaceC830280Wat interfaceC830280Wat = this.j;
        if (interfaceC830280Wat != null) {
            float f2 = this.i;
            float f3 = this.h;
            interfaceC830280Wat.LJJIJLIJ((max * (f2 - f3)) + f3, this.k);
        }
    }
}
