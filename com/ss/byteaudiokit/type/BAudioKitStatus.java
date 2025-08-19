package com.ss.byteaudiokit.type;

/* loaded from: classes42.dex */
public enum BAudioKitStatus {
    OK(0),
    INVALID_STATE(1000),
    INVALID_PARAM(1001),
    FAILED(1002),
    NOT_SUPPORT_OPERATION(1003),
    RESOURCE_OVERFLOW(1004),
    INVALID_HANDLE(1005),
    UNSUPPORT_OPERATION(1006),
    BAD_AUDIO_FRAME(1007),
    INVALID_COMPONENT_NAME(1100),
    COMPONENT_NOT_FOUND(1101),
    COMPONENT_INDEX_OVERFLOW(1102),
    PIPELINE_INVALID(1200),
    METHOD_NOT_IMPLEMENT(1201),
    UNKNOWN(1999);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitStatus fromId(int i) {
        for (BAudioKitStatus bAudioKitStatus : values()) {
            if (bAudioKitStatus.value() == i) {
                return bAudioKitStatus;
            }
        }
        return UNKNOWN;
    }

    BAudioKitStatus(int i) {
        this.value = i;
    }
}
