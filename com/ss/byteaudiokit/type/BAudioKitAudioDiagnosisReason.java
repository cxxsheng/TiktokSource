package com.ss.byteaudiokit.type;

/* loaded from: classes3.dex */
public enum BAudioKitAudioDiagnosisReason {
    NO_ABNORMALITY(0),
    CAPTURE_MUTED_DATA(-1000),
    CAPTURE_FRAME_RATE_ZERO(-1001),
    PLAYBACK_FRAME_RATE_ZERO(-1002),
    PERMISSION_DENIED(-1005),
    ANDROID_DEVICE_OCCUPIED(-2005),
    SPEAKER_SYSTEM_MUTED(-2006),
    LOW_SPEAKER_SYSTEM_VOLUME(-2007),
    LOW_CAPTURE_LEVEL(-2008),
    HIGH_AEC_SUPPRESSION(-2009),
    HIGH_MEDIA_PLAYER_LEVEL(-2010),
    CAPTURE_DEVICE_NOT_START(-2011),
    LOW_CAPTURE_VOLUME(-2013),
    CAPTURE_FRAME_RATE_ERROR(-2015),
    PLAYBACK_FRAME_RATE_ERROR(-2016);

    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitAudioDiagnosisReason fromId(int i) {
        for (BAudioKitAudioDiagnosisReason bAudioKitAudioDiagnosisReason : values()) {
            if (bAudioKitAudioDiagnosisReason.value() == i) {
                return bAudioKitAudioDiagnosisReason;
            }
        }
        return NO_ABNORMALITY;
    }

    BAudioKitAudioDiagnosisReason(int i) {
        this.value = i;
    }
}
