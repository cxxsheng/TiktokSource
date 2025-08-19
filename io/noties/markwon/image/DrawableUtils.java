package io.noties.markwon.image;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes38.dex */
public abstract class DrawableUtils {
    public static void applyIntrinsicBounds(Drawable drawable) {
        drawable.setBounds(LIZ(drawable));
    }

    public static Rect LIZ(Drawable drawable) {
        return new Rect(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }
}
