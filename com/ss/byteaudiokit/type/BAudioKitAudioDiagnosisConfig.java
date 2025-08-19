package com.ss.byteaudiokit.type;

/* loaded from: classes13.dex */
public class BAudioKitAudioDiagnosisConfig {
    public BAudioKitAudioDiagnosisType type;
    public int loop_callback_time = -1;
    public int dianosis_duration = -1;

    public int getDianosisDuration() {
        return this.dianosis_duration;
    }

    public int getLoopCallbackTime() {
        return this.loop_callback_time;
    }

    public int getDianosisType() {
        return this.type.value();
    }
}
