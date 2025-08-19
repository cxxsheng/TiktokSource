package com.ss.avframework.engine;

/* loaded from: classes8.dex */
public class AudioDiagnosisConfig {
    public AudioDiagnosisType type;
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
