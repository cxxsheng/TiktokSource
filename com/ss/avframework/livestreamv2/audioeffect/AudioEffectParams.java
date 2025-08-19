package com.ss.avframework.livestreamv2.audioeffect;

import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public class AudioEffectParams {
    public float centtone;
    public float octave;
    public int phaseAdjustMethod;
    public int phaseResetMode;
    public int pitchTunerMode;
    public float semitone;
    public boolean smoothOn;
    public int transientDetectMode;
    public int windowMode;
    public boolean formatShiftOn = true;
    public int blockSize = 1024;
    public float speedRatio = 1.0f;

    public String getParamsAsString() {
        return (this.formatShiftOn ? 1 : 0) + Constants.ACCEPT_TIME_SEPARATOR_SP + (this.smoothOn ? 1 : 0) + Constants.ACCEPT_TIME_SEPARATOR_SP + this.transientDetectMode + Constants.ACCEPT_TIME_SEPARATOR_SP + this.phaseResetMode + Constants.ACCEPT_TIME_SEPARATOR_SP + this.phaseAdjustMethod + Constants.ACCEPT_TIME_SEPARATOR_SP + this.windowMode + Constants.ACCEPT_TIME_SEPARATOR_SP + this.pitchTunerMode + Constants.ACCEPT_TIME_SEPARATOR_SP + this.blockSize + Constants.ACCEPT_TIME_SEPARATOR_SP + this.centtone + Constants.ACCEPT_TIME_SEPARATOR_SP + this.semitone + Constants.ACCEPT_TIME_SEPARATOR_SP + this.octave + Constants.ACCEPT_TIME_SEPARATOR_SP + this.speedRatio;
    }
}
