package com.bytedance.codecx.video;

/* loaded from: classes48.dex */
public enum CodecXVideoMemoryType {
    kUNKNOWN(0),
    kBYTE_MEMORY(1),
    kOPENGL_TEXTURE(3);

    public int value;

    public int value() {
        return this.value;
    }

    public static CodecXVideoMemoryType fromId(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return kUNKNOWN;
                }
                return kOPENGL_TEXTURE;
            }
            return kBYTE_MEMORY;
        }
        return kUNKNOWN;
    }

    CodecXVideoMemoryType(int i) {
        this.value = i;
    }
}
