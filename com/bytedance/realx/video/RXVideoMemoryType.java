package com.bytedance.realx.video;

/* loaded from: classes48.dex */
public enum RXVideoMemoryType {
    kUNKNOWN(0),
    kBYTE_MEMORY(1),
    kOPENGL_TEXTURE(3);

    public int value;

    public int value() {
        return this.value;
    }

    public static RXVideoMemoryType fromId(int i) {
        for (RXVideoMemoryType rXVideoMemoryType : values()) {
            if (rXVideoMemoryType.value() == i) {
                return rXVideoMemoryType;
            }
        }
        return null;
    }

    RXVideoMemoryType(int i) {
        this.value = i;
    }
}
