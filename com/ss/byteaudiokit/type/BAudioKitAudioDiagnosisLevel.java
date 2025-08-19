package com.ss.byteaudiokit.type;

/* loaded from: classes3.dex */
public enum BAudioKitAudioDiagnosisLevel {
    NORMAL(0),
    LOW(-1),
    HIGH(-2);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioDiagnosisLevel fromId(int i) {
        for (BAudioKitAudioDiagnosisLevel bAudioKitAudioDiagnosisLevel : values()) {
            if (bAudioKitAudioDiagnosisLevel.value() == i) {
                return bAudioKitAudioDiagnosisLevel;
            }
        }
        return NORMAL;
    }

    BAudioKitAudioDiagnosisLevel(int i) {
        this.value = i;
    }
}
