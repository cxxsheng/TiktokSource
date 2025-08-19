package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum VideoBufferType {
    RAW_MEMORY(0),
    GL_TEXTURE(2),
    UNKNOWN(65535);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == RAW_MEMORY) {
            return "kVideoBufferTypeRawMemory";
        }
        return "kVideoBufferTypeGLTexture";
    }

    public static VideoBufferType fromId(int i) {
        for (VideoBufferType videoBufferType : values()) {
            if (videoBufferType.value() == i) {
                return videoBufferType;
            }
        }
        return null;
    }

    VideoBufferType(int i) {
        this.value = i;
    }
}
