package com.ss.byteaudiokit.type;

/* loaded from: classes54.dex */
public enum BAudioKitRecordingState {
    ERROR(0),
    PROCESSING(1),
    SUCCESS(2);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitRecordingState fromId(int i) {
        for (BAudioKitRecordingState bAudioKitRecordingState : values()) {
            if (bAudioKitRecordingState.value() == i) {
                return bAudioKitRecordingState;
            }
        }
        return ERROR;
    }

    BAudioKitRecordingState(int i) {
        this.value = i;
    }
}
