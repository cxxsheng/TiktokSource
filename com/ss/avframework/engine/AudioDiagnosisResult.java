package com.ss.avframework.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class AudioDiagnosisResult {
    public AudioDiagnosisInfo diagnosis_info;
    public AudioDiagnosisLevel diagnosis_level;
    public AudioDiagnosisReason diagnosis_reason;

    public static AudioDiagnosisResult create() {
        return new AudioDiagnosisResult();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDiagnosisResult{diagnosis_reason=");
        sb.append(this.diagnosis_reason);
        sb.append(", diagnosis_info=");
        sb.append(this.diagnosis_info);
        sb.append(", diagnosis_level=");
        sb.append(this.diagnosis_level);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    private void setAudioDiagnosisInfo(AudioDiagnosisInfo audioDiagnosisInfo) {
        this.diagnosis_info = audioDiagnosisInfo;
    }

    private void setAudioDiagnosisReason(int i) {
        this.diagnosis_reason = AudioDiagnosisReason.fromId(i);
    }

    public void setAudioDiagnosisLevel(int i) {
        this.diagnosis_level = AudioDiagnosisLevel.fromId(i);
    }
}
