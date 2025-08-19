package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDMarqueeView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class MusicChartMarqueeView extends MDMarqueeView {
    public static final float s = TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());

    /* renamed from: t, reason: collision with root package name */
    public static final int f9584t = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public Paint q;
    public Paint r;

    public final RectF LIZJ() {
        return new RectF((getMeasuredWidth() - getPaddingRight()) - f9584t, 0.0f, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.widget.MDMarqueeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.br.mu.cha63.MusicChartMarqueeView", "com_ss_android_ugc_aweme_dsp_bridge_music_chart_MusicChartMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.widget.MDMarqueeView
    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipRect(getPaddingLeft(), 0, getWidth() - getPaddingRight(), getHeight());
        float paddingLeft = getPaddingLeft();
        float height = (getHeight() + getMBaseLine()) / 2.0f;
        canvas.save();
        canvas.translate((-getMCurrentAnimPercent()) * (getMTextRect().width() + 100), 0.0f);
        String mContent = getMContent();
        TextPaint mTextPaint = getMTextPaint();
        Intrinsics.checkNotNull(mTextPaint);
        canvas.drawText(mContent, paddingLeft, height, mTextPaint);
        TextPaint mTextPaint2 = getMTextPaint();
        Intrinsics.checkNotNull(mTextPaint2);
        canvas.drawText(getMContent(), paddingLeft + getMTextRect().width() + 100, height, mTextPaint2);
        canvas.restore();
        Paint paint = this.q;
        if (paint != null) {
            canvas.drawRect(new RectF(getPaddingLeft(), 0.0f, getPaddingLeft() + f9584t, getMeasuredHeight()), paint);
        }
        Paint paint2 = this.r;
        if (paint2 != null) {
            canvas.drawRect(LIZJ(), paint2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicChartMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TextPaint mTextPaint = getMTextPaint();
        if (mTextPaint != null) {
            mTextPaint.setTextSize(s);
        }
    }

    public static Paint LIZIZ(float f, float f2) {
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setStyle(Paint.Style.FILL);
        paint.setShader(new LinearGradient(f, 0.0f, f2, 0.0f, -1, 0, Shader.TileMode.CLAMP));
        return paint;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.widget.MDMarqueeView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        RectF rectF = new RectF(getPaddingLeft(), 0.0f, getPaddingLeft() + f9584t, getMeasuredHeight());
        RectF rectFLIZJ = LIZJ();
        this.q = LIZIZ(rectF.left, rectF.right);
        this.r = LIZIZ(rectFLIZJ.right, rectFLIZJ.left);
    }
}
