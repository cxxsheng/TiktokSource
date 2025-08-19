package com.ss.byteaudiokit.type;

/* loaded from: classes13.dex */
public enum BAudioKitAudioDiagnosisType {
    LOOP(0),
    ONE_SHOT(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioDiagnosisType fromId(int i) {
        for (BAudioKitAudioDiagnosisType bAudioKitAudioDiagnosisType : values()) {
            if (bAudioKitAudioDiagnosisType.value() == i) {
                return bAudioKitAudioDiagnosisType;
            }
        }
        return LOOP;
    }

    BAudioKitAudioDiagnosisType(int i) {
        this.value = i;
    }
}
