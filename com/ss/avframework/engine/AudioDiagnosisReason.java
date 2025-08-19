package com.ss.avframework.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public enum AudioDiagnosisReason {
    AudioDiagnosisReasonNoAbnormality(0),
    AudioDiagnosisReasonCaptureMutedData(-1000),
    AudioDiagnosisReasonCaptureFrameRateZero(-1001),
    AudioDiagnosisReasonPlaybackFrameRateZero(-1002),
    AudioDiagnosisReasonPermissionDenied(-1005),
    AudioDiagnosisReasonAndroidDeviceOccupied(-2005),
    AudioDiagnosisReasonSpeakerSystemMuted(-2006),
    AudioDiagnosisReasonLowSpeakerSystemVolume(-2007),
    AudioDiagnosisReasonLowCaptureLevel(-2008),
    AudioDiagnosisReasonHighAecSuppression(-2009),
    AudioDiagnosisReasonHighMediaPlayerLevel(-2010),
    AudioDiagnosisReasonCaptureDeviceNotStart(-2011),
    AudioDiagnosisReasonLowCaptureVolume(-2013),
    AudioDiagnosisReasonCaptureFrameRateError(-2015),
    AudioDiagnosisReasonPlaybackFrameRateError(-2016);

    public final int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append("(");
        sb.append(this.value);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static AudioDiagnosisReason fromId(int i) {
        for (AudioDiagnosisReason audioDiagnosisReason : values()) {
            if (audioDiagnosisReason.value() == i) {
                return audioDiagnosisReason;
            }
        }
        return AudioDiagnosisReasonNoAbnormality;
    }

    AudioDiagnosisReason(int i) {
        this.value = i;
    }
}
