package com.ss.android.ugc.aweme.services.social;

/* loaded from: classes5.dex */
public abstract class StickerPosition {
    public static final Companion Companion = new Companion();
    public final float offsetX;
    public final float offsetY;

    public static final class Companion {
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public StickerPosition() {
        this(-1.0f, -1.0f);
    }

    public StickerPosition(float f, float f2) {
        this.offsetX = f;
        this.offsetY = f2;
    }
}
