package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Rect;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.lynx.tasm.behavior.ui.background.BackgroundGradientLayer;

/* loaded from: classes46.dex */
public class LynxTextGradientSpan extends MetricAffectingSpan {
    public Rect mBounds = new Rect();
    public final BackgroundGradientLayer mGradient;

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
    }

    public void updateBounds(Rect rect) {
        this.mBounds.set(rect);
    }

    public LynxTextGradientSpan(BackgroundGradientLayer backgroundGradientLayer) {
        this.mGradient = backgroundGradientLayer;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (this.mBounds.width() != 0 && this.mBounds.height() != 0) {
            this.mGradient.setBounds(this.mBounds);
            textPaint.setShader(this.mGradient.getShader());
        }
    }
}
