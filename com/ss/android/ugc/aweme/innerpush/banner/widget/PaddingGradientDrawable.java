package com.ss.android.ugc.aweme.innerpush.banner.widget;

import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class PaddingGradientDrawable extends GradientDrawable {
    public Rect rect;

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public boolean getPadding(Rect padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        Rect rect = this.rect;
        if (rect != null) {
            padding.set(rect);
            return true;
        }
        return super.getPadding(padding);
    }

    public final void setPaddingCompat(int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            setPadding(i, i2, i3, i4);
        } else {
            setPaddingByExtend(i, i2, i3, i4);
        }
    }

    private final void setPaddingByExtend(int i, int i2, int i3, int i4) {
        if (this.rect == null) {
            this.rect = new Rect();
        }
        Rect rect = this.rect;
        if (rect != null) {
            rect.left = i;
            rect.top = i2;
            rect.right = i3;
            rect.bottom = i4;
        }
        invalidateSelf();
    }
}
