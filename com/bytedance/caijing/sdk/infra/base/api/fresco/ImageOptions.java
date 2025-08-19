package com.bytedance.caijing.sdk.infra.base.api.fresco;

import android.graphics.drawable.Drawable;

/* loaded from: classes32.dex */
public final class ImageOptions {
    public final float[] cornerRadii;
    public final Float cornerRadius;
    public final Drawable placeholderImage;
    public final boolean roundAsCircle;

    public final float[] getCornerRadii() {
        return this.cornerRadii;
    }

    public final Float getCornerRadius() {
        return this.cornerRadius;
    }

    public final Drawable getPlaceholderImage() {
        return this.placeholderImage;
    }

    public final boolean getRoundAsCircle() {
        return this.roundAsCircle;
    }

    public ImageOptions() {
        this(null, null, false, null);
    }

    public ImageOptions(Float f, float[] fArr, boolean z, Drawable drawable) {
        this.cornerRadius = f;
        this.cornerRadii = fArr;
        this.roundAsCircle = z;
        this.placeholderImage = drawable;
    }
}
