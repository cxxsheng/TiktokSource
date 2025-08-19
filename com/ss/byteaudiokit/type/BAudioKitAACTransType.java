package com.ss.byteaudiokit.type;

/* loaded from: classes13.dex */
public enum BAudioKitAACTransType {
    TTRAW(0),
    TTADTS(1),
    TTADIF(2),
    TTLATM_MCP1(3),
    TTLATM_MCP0(4),
    TTInvalid(5);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAACTransType fromId(int i) {
        for (BAudioKitAACTransType bAudioKitAACTransType : values()) {
            if (bAudioKitAACTransType.value() == i) {
                return bAudioKitAACTransType;
            }
        }
        return TTInvalid;
    }

    BAudioKitAACTransType(int i) {
        this.value = i;
    }
}
