package com.bytedance.commerce.uikit.roundedlayout;

import X.C617020O1x;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes7.dex */
public class RoundedLayoutHelper {
    public Path LIZ;
    public int LIZIZ;
    public final ViewGroup LIZJ;

    public final boolean shouldSuperDispatchDrawDirectly() {
        return true;
    }

    public final void setRadius(int i) {
        this.LIZIZ = i;
        if (this.LIZJ.getHeight() != 0 && this.LIZJ.getWidth() != 0) {
            int width = this.LIZJ.getWidth();
            int height = this.LIZJ.getHeight();
            if (this.LIZIZ > 0) {
                this.LIZJ.setClipToOutline(true);
                this.LIZJ.setOutlineProvider(new C617020O1x(this.LIZIZ, width, height));
            }
        }
    }

    public final void dispatchDraw(Canvas canvas) {
        if (this.LIZ == null && this.LIZIZ > 0) {
            int width = this.LIZJ.getWidth();
            int height = this.LIZJ.getHeight();
            if (width > 0 && height > 0) {
                Path path = new Path();
                RectF rectF = new RectF(0.0f, 0.0f, width, height);
                int i = this.LIZIZ;
                path.addRoundRect(rectF, new float[]{i, i, i, i, i, i, i, i}, Path.Direction.CW);
                this.LIZ = path;
            }
        }
        Path path2 = this.LIZ;
        if (path2 != null) {
            canvas.clipPath(path2);
        }
    }

    public final void onSizeChanged(int i, int i2) {
        if (this.LIZIZ > 0) {
            this.LIZJ.setClipToOutline(true);
            this.LIZJ.setOutlineProvider(new C617020O1x(this.LIZIZ, i, i2));
        }
    }

    public RoundedLayoutHelper(int i, Context context, AttributeSet attributeSet, ViewGroup viewGroup) {
        this.LIZJ = viewGroup;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040401}, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.LIZIZ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
