package com.ss.android.ugc.aweme.services.social;

/* loaded from: classes5.dex */
public final class RelativePosition extends StickerPosition {
    public static final Companion Companion = new Companion();
    public final int alignSide;
    public final int marginPix;

    public static final class Companion {
    }

    public final int getAlignSide() {
        return this.alignSide;
    }

    public final int getMarginPix() {
        return this.marginPix;
    }

    public RelativePosition(int i, int i2, float f, float f2) {
        super(f, f2);
        this.alignSide = i;
        this.marginPix = i2;
    }
}
