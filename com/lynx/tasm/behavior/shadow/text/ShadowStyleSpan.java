package com.lynx.tasm.behavior.shadow.text;

import android.os.Build;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import com.lynx.tasm.behavior.ui.ShadowData;

/* loaded from: classes43.dex */
public class ShadowStyleSpan extends CharacterStyle {
    public final ShadowData mTextShadow;

    public ShadowStyleSpan(ShadowData shadowData) {
        this.mTextShadow = shadowData;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        float fMin = this.mTextShadow.blurRadius;
        if (Build.VERSION.SDK_INT <= 23) {
            fMin = Math.min(Math.max(0.0f, fMin), 25.0f);
        }
        ShadowData shadowData = this.mTextShadow;
        textPaint.setShadowLayer(fMin, shadowData.offsetX, shadowData.offsetY, shadowData.color);
    }
}
