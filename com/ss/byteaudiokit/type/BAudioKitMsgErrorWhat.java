package com.ss.byteaudiokit.type;

/* loaded from: classes42.dex */
public enum BAudioKitMsgErrorWhat {
    NONE(0),
    INVALID_SAMI_APP_KEY_OR_TOKEN(1),
    INVALID_SAMI_RESOURCE_PATH(2),
    LOAD_SAMI_LIBRARY_FAILED(3),
    INVALID_SAMI_EFFECT_TYPE(4),
    ADM_BASE(15000),
    ADM_STATE_RUN_TIME_ERROR(15001),
    ADM_RECORDING_STREAM_ERROR(15002),
    ASM_BASE(16000),
    AUX_BASE(17000),
    PROCESSOR_BASE(18000),
    MISC_BASE(19000),
    UNKNOWN(19999);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitMsgErrorWhat fromId(int i) {
        for (BAudioKitMsgErrorWhat bAudioKitMsgErrorWhat : values()) {
            if (bAudioKitMsgErrorWhat.value() == i) {
                return bAudioKitMsgErrorWhat;
            }
        }
        return NONE;
    }

    BAudioKitMsgErrorWhat(int i) {
        this.value = i;
    }
}
