package org.apache.commons.imaging.formats.png;

import java.util.Arrays;

/* loaded from: classes19.dex */
public enum PngColorType {
    GREYSCALE(0, true, false, 1, new int[]{1, 2, 4, 8, 16}),
    TRUE_COLOR(2, false, false, 3, new int[]{8, 16}),
    INDEXED_COLOR(3, false, false, 1, new int[]{1, 2, 4, 8}),
    GREYSCALE_WITH_ALPHA(4, true, true, 2, new int[]{8, 16}),
    TRUE_COLOR_WITH_ALPHA(6, false, true, 4, new int[]{8, 16});

    public final int[] allowedBitDepths;
    public final boolean alpha;
    public final boolean greyscale;
    public final int samplesPerPixel;
    public final int value;

    public int getSamplesPerPixel() {
        return this.samplesPerPixel;
    }

    public int getValue() {
        return this.value;
    }

    public boolean hasAlpha() {
        return this.alpha;
    }

    public boolean isGreyscale() {
        return this.greyscale;
    }

    public boolean isBitDepthAllowed(int i) {
        if (Arrays.binarySearch(this.allowedBitDepths, i) >= 0) {
            return true;
        }
        return false;
    }

    public static PngColorType getColorType(int i) {
        for (PngColorType pngColorType : values()) {
            if (pngColorType.value == i) {
                return pngColorType;
            }
        }
        return null;
    }

    public static PngColorType getColorType(boolean z, boolean z2) {
        if (z2) {
            if (z) {
                return GREYSCALE_WITH_ALPHA;
            }
            return GREYSCALE;
        }
        if (z) {
            return TRUE_COLOR_WITH_ALPHA;
        }
        return TRUE_COLOR;
    }

    PngColorType(int i, boolean z, boolean z2, int i2, int[] iArr) {
        this.value = i;
        this.greyscale = z;
        this.alpha = z2;
        this.samplesPerPixel = i2;
        this.allowedBitDepths = iArr;
    }
}
