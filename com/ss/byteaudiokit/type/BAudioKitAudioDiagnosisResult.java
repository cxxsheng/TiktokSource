package com.ss.byteaudiokit.type;

/* loaded from: classes3.dex */
public class BAudioKitAudioDiagnosisResult {
    public BAudioKitAudioDiagnosisInfo diagnosis_info;
    public BAudioKitAudioDiagnosisLevel diagnosis_level;
    public BAudioKitAudioDiagnosisReason diagnosis_reason;

    public static BAudioKitAudioDiagnosisResult create() {
        return new BAudioKitAudioDiagnosisResult();
    }

    private void setAudioDiagnosisInfo(BAudioKitAudioDiagnosisInfo bAudioKitAudioDiagnosisInfo) {
        this.diagnosis_info = bAudioKitAudioDiagnosisInfo;
    }

    private void setAudioDiagnosisReason(int i) {
        this.diagnosis_reason = BAudioKitAudioDiagnosisReason.fromId(i);
    }

    public void setAudioDiagnosisLevel(int i) {
        this.diagnosis_level = BAudioKitAudioDiagnosisLevel.fromId(i);
    }
}
