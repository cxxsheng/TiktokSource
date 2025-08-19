package com.ss.bytertc.engine.data;

/* loaded from: classes30.dex */
public enum MirrorType {
    MIRROR_TYPE_NONE(0),
    MIRROR_TYPE_RENDER(1),
    MIRROR_TYPE_ENCODER(2),
    MIRROR_TYPE_RENDER_AND_ENCODER(3);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == MIRROR_TYPE_NONE) {
            return "kMirrorTypeNone";
        }
        if (this == MIRROR_TYPE_RENDER) {
            return "kMirrorTypeRender";
        }
        if (this == MIRROR_TYPE_RENDER_AND_ENCODER) {
            return "kMirrorTypeRenderAndEncoder";
        }
        return "";
    }

    public static MirrorType fromId(int i) {
        for (MirrorType mirrorType : values()) {
            if (mirrorType.value() == i) {
                return mirrorType;
            }
        }
        return null;
    }

    MirrorType(int i) {
        this.value = i;
    }
}
