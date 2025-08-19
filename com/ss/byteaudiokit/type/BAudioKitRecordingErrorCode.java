package com.ss.byteaudiokit.type;

/* loaded from: classes42.dex */
public enum BAudioKitRecordingErrorCode {
    OK(0),
    NO_PERMISSION(-1),
    AlREADY_STARTED(-2),
    NOT_STATED(-3),
    NOT_SUPPORT(-4),
    NO_ENOUGH_MEMORY(-5),
    FFMPEG_INIT_FAILED(-6),
    FFMPEG_RUNNING_FAILED(-7),
    FFMPEG_UNINIT_FAILED(-8),
    OTHER(-9);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitRecordingErrorCode fromId(int i) {
        for (BAudioKitRecordingErrorCode bAudioKitRecordingErrorCode : values()) {
            if (bAudioKitRecordingErrorCode.value() == i) {
                return bAudioKitRecordingErrorCode;
            }
        }
        return OTHER;
    }

    BAudioKitRecordingErrorCode(int i) {
        this.value = i;
    }
}
