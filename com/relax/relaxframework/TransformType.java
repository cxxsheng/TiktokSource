package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum TransformType {
    None(0),
    Translate(1),
    TranslateX(2),
    TranslateY(4),
    TranslateZ(8),
    Translate3d(16),
    Rotate(32),
    RotateX(64),
    RotateY(128),
    RotateZ(256),
    Scale(512),
    ScaleX(1024),
    ScaleY(2048),
    Skew(4096),
    SkewX(8192),
    SkewY(16384);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    TransformType(int i) {
        this.value = i;
    }
}
