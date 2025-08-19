package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas;

import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CanvasBorderDecoration implements ICanvasDecoration {

    @SerializedName("borderColor")
    public final int borderColor;

    @SerializedName("borderWidth")
    public final int borderWidth;

    public final int getBorderColor() {
        return this.borderColor;
    }

    public final int getBorderWidth() {
        return this.borderWidth;
    }

    public CanvasBorderDecoration() {
        this(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.ICanvasDecoration
    public void applyToCanvas(NLEStyCanvas styleCanvas) {
        Intrinsics.checkNotNullParameter(styleCanvas, "styleCanvas");
        int i = this.borderWidth;
        if (i > 0) {
            styleCanvas.LJIILL(i);
            styleCanvas.LJIILJJIL(this.borderColor);
        }
    }

    public CanvasBorderDecoration(int i, int i2) {
        this.borderWidth = i;
        this.borderColor = i2;
    }
}
