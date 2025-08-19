package com.ss.avframework.engine;

/* loaded from: classes8.dex */
public enum AudioDiagnosisType {
    AudioDiagnosisTypeLoop(0),
    AudioDiagnosisTypeOneShot(1);

    public final int value;

    public int value() {
        return this.value;
    }

    public static AudioDiagnosisType fromId(int i) {
        for (AudioDiagnosisType audioDiagnosisType : values()) {
            if (audioDiagnosisType.value() == i) {
                return audioDiagnosisType;
            }
        }
        return AudioDiagnosisTypeLoop;
    }

    AudioDiagnosisType(int i) {
        this.value = i;
    }
}
