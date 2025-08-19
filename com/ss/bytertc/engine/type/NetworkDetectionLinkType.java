package com.ss.bytertc.engine.type;

/* loaded from: classes8.dex */
public enum NetworkDetectionLinkType {
    UP(0),
    DOWN(1);

    public int value;

    public int value() {
        return this.value;
    }

    public static NetworkDetectionLinkType fromId(int i) {
        for (NetworkDetectionLinkType networkDetectionLinkType : values()) {
            if (networkDetectionLinkType.value() == i) {
                return networkDetectionLinkType;
            }
        }
        return UP;
    }

    NetworkDetectionLinkType(int i) {
        this.value = i;
    }
}
