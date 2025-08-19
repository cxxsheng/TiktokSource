package com.lynx.tasm.ui.image;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils;

/* loaded from: classes6.dex */
public class LynxCoverStartScaleType implements ScalingUtils.ScaleType {
    @Override // com.facebook.drawee.drawable.ScalingUtils.ScaleType
    public Matrix getTransform(Matrix matrix, Rect rect, int i, int i2, float f, float f2) {
        float fWidth = rect.width() / i;
        float fHeight = rect.height() / i2;
        float fMax = Math.max(fWidth, fHeight);
        float f3 = rect.left;
        float f4 = rect.top;
        if (fWidth > fHeight) {
            matrix.postTranslate(f3, 0.0f);
        } else {
            matrix.postTranslate(0.0f, f4);
        }
        matrix.setScale(fMax, fMax);
        return matrix;
    }
}
