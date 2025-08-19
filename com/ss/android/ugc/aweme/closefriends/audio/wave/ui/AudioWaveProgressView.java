package com.ss.android.ugc.aweme.closefriends.audio.wave.ui;

import X.C0XNL;
import X.InterfaceC1406600mb9;
import Y.ATListenerS635S0100000_29;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AudioWaveProgressView extends ProgressBar {
    public AudioWaveViewConfig a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public int e;
    public List<Float> f;
    public int g;

    public final InterfaceC1406600mb9 getListener() {
        return null;
    }

    public final void setListener(InterfaceC1406600mb9 interfaceC1406600mb9) {
    }

    public final int getMaxWaveSize() {
        return this.g;
    }

    private final float getWaveRadius() {
        return getWaveWidth() / 2;
    }

    private final float getIndicatorHeight() {
        AudioWaveIndicatorConfig audioWaveIndicatorConfig;
        AudioWaveViewConfig audioWaveViewConfig = this.a;
        if (audioWaveViewConfig != null && (audioWaveIndicatorConfig = audioWaveViewConfig.LIZIZ) != null) {
            return audioWaveIndicatorConfig.LIZ;
        }
        return 0.0f;
    }

    private final float getIndicatorWidth() {
        AudioWaveIndicatorConfig audioWaveIndicatorConfig;
        AudioWaveViewConfig audioWaveViewConfig = this.a;
        if (audioWaveViewConfig != null && (audioWaveIndicatorConfig = audioWaveViewConfig.LIZIZ) != null) {
            return audioWaveIndicatorConfig.LIZIZ;
        }
        return 0.0f;
    }

    private final float getWaveInterval() {
        AudioWaveConfig audioWaveConfig;
        AudioWaveViewConfig audioWaveViewConfig = this.a;
        if (audioWaveViewConfig != null && (audioWaveConfig = audioWaveViewConfig.LIZ) != null) {
            return audioWaveConfig.LJFF;
        }
        return 0.0f;
    }

    private final float getWaveViewHeight() {
        Integer num;
        AudioWaveViewConfig audioWaveViewConfig = this.a;
        if (audioWaveViewConfig != null && (num = audioWaveViewConfig.LIZLLL) != null) {
            return num.intValue();
        }
        return 0.0f;
    }

    private final float getWaveWidth() {
        AudioWaveConfig audioWaveConfig;
        AudioWaveViewConfig audioWaveViewConfig = this.a;
        if (audioWaveViewConfig != null && (audioWaveConfig = audioWaveViewConfig.LIZ) != null) {
            return audioWaveConfig.LIZJ;
        }
        return 0.0f;
    }

    private final int getViewHeight() {
        int indicatorHeight;
        int paddingBottom;
        if (getIndicatorHeight() == 0.0f && getWaveViewHeight() != 0.0f) {
            indicatorHeight = ((int) getWaveViewHeight()) + getPaddingTop();
            paddingBottom = getPaddingBottom();
        } else {
            indicatorHeight = ((int) getIndicatorHeight()) + getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        return indicatorHeight + paddingBottom;
    }

    private final int getViewWidth() {
        return Math.max(0, ((int) (((this.e * (getWaveWidth() + getWaveInterval())) - getWaveInterval()) + (getWaveWidth() / 2))) + getPaddingLeft() + getPaddingRight());
    }

    public final void LIZIZ() {
        AudioWaveIndicatorConfig audioWaveIndicatorConfig;
        AudioWaveViewConfig audioWaveViewConfig = this.a;
        if (audioWaveViewConfig != null && (audioWaveIndicatorConfig = audioWaveViewConfig.LIZIZ) != null) {
            this.d.setAntiAlias(true);
            if (!audioWaveIndicatorConfig.LIZJ.isEmpty() && audioWaveIndicatorConfig.LIZJ.size() == audioWaveIndicatorConfig.LIZLLL.size()) {
                this.d.setShader(new LinearGradient(0.0f, 0.0f + getPaddingTop(), 0.0f, getPaddingTop() + getIndicatorHeight(), CollectionsKt___CollectionsKt.toIntArray(audioWaveIndicatorConfig.LIZJ), CollectionsKt___CollectionsKt.toFloatArray(audioWaveIndicatorConfig.LIZLLL), Shader.TileMode.CLAMP));
            }
        }
    }

    public final void setMaxWaveSize(int i) {
        this.g = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.au.wave.ui.AudioWaveProgressView", "com_ss_android_ugc_aweme_closefriends_audio_wave_ui_AudioWaveProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        float progress;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        List<Float> list = this.f;
        if (list != null && !list.isEmpty()) {
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            if (getProgress() == 0) {
                progress = 0.0f;
            } else {
                progress = (getProgress() * 1.0f) / getMax();
            }
            float viewWidth = (((getViewWidth() - getPaddingLeft()) - getPaddingRight()) * progress) + getPaddingLeft();
            if (viewWidth < r6 + getPaddingLeft() && progress != 0.0f) {
                LIZIZ();
                canvas.drawRect(viewWidth, getPaddingTop(), viewWidth + getIndicatorWidth(), getIndicatorHeight() + getPaddingTop(), this.d);
            }
            List<Float> list2 = this.f;
            if (list2 != null) {
                int i = 0;
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    float fFloatValue = ((Number) obj).floatValue();
                    if (i >= this.e) {
                        return;
                    }
                    float waveWidth = (i * (getWaveWidth() + getWaveInterval())) + getPaddingLeft();
                    float waveWidth2 = waveWidth + getWaveWidth();
                    float paddingTop = ((height - fFloatValue) / 2.0f) + getPaddingTop();
                    float f = paddingTop + fFloatValue;
                    if (waveWidth2 <= viewWidth) {
                        LIZ(canvas, waveWidth, paddingTop, waveWidth2, f, this.b);
                    } else if (waveWidth > viewWidth) {
                        LIZ(canvas, waveWidth, paddingTop, waveWidth2, f, this.c);
                    } else {
                        LIZ(canvas, waveWidth, paddingTop, waveWidth2, f, this.c);
                        double dAcos = Math.acos((((waveWidth + waveWidth2) / 2) - viewWidth) / getWaveRadius());
                        double d = (dAcos / 3.141592653589793d) * 180.0f;
                        float waveRadius = (float) (getWaveRadius() * Math.sin(dAcos));
                        Path path = new Path();
                        RectF rectF = new RectF(waveWidth, paddingTop, waveWidth2, (getWaveRadius() * 2.0f) + paddingTop);
                        RectF rectF2 = new RectF(waveWidth, f - (getWaveRadius() * 2.0f), waveWidth2, f);
                        path.moveTo(waveWidth, getWaveRadius() + paddingTop);
                        float f2 = (float) d;
                        path.arcTo(rectF, -180.0f, f2, false);
                        path.lineTo(viewWidth, (getWaveRadius() + paddingTop) - waveRadius);
                        path.lineTo(viewWidth, (f - getWaveRadius()) + waveRadius);
                        path.arcTo(rectF2, 180.0f - f2, f2, false);
                        path.lineTo(waveWidth, f - getWaveRadius());
                        path.lineTo(waveWidth, paddingTop + getWaveRadius());
                        path.close();
                        canvas.drawPath(path, this.b);
                    }
                    i = i2;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioWaveProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new Paint();
        this.c = new Paint();
        this.d = new Paint();
        setMax(10000);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS635S0100000_29(this, 21));
        this.g = UserPublishActiveness.INVALID_VALUE;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int viewWidth = getViewWidth();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                viewWidth = size;
            }
        } else {
            viewWidth = Math.min(viewWidth, size);
        }
        int viewHeight = getViewHeight();
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 1073741824) {
                viewHeight = size2;
            }
        } else {
            viewHeight = Math.min(viewHeight, size2);
        }
        setMeasuredDimension(viewWidth, viewHeight);
    }

    public final void LIZ(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        Path path = new Path();
        RectF rectF = new RectF(f, f2, f3, (getWaveRadius() * 2.0f) + f2);
        RectF rectF2 = new RectF(f, f4 - (getWaveRadius() * 2.0f), f3, f4);
        path.moveTo(f, getWaveRadius() + f2);
        path.arcTo(rectF, -180.0f, 180.0f, true);
        path.lineTo(f3, f4 - getWaveRadius());
        path.arcTo(rectF2, 0.0f, 180.0f, true);
        path.lineTo(f, f2 + getWaveRadius());
        path.close();
        if (canvas != null) {
            canvas.drawPath(path, paint);
        }
    }
}
