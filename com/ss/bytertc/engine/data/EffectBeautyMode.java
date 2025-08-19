package com.ss.bytertc.engine.data;

/* loaded from: classes13.dex */
public enum EffectBeautyMode {
    WHITE(0),
    SMOOTH(1),
    SHARPEN(2),
    CLEAR(3);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == WHITE) {
            return "kEffectBeautyWhiteMode";
        }
        if (this == SMOOTH) {
            return "kEffectBeautySmoothMode";
        }
        if (this == SHARPEN) {
            return "kEffectBeautySharpenMode";
        }
        if (this == CLEAR) {
            return "kEffectBeautyClearMode";
        }
        return "";
    }

    public static EffectBeautyMode fromId(int i) {
        for (EffectBeautyMode effectBeautyMode : values()) {
            if (effectBeautyMode.value() == i) {
                return effectBeautyMode;
            }
        }
        return null;
    }

    EffectBeautyMode(int i) {
        this.value = i;
    }
}
