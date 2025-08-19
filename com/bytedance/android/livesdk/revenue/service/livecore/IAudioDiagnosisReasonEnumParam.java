package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IAudioDiagnosisReasonEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IAudioDiagnosisReasonEnumParam[] $VALUES;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonAndroidDeviceOccupied;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonCaptureDeviceNotStart;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonCaptureFrameRateError;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonCaptureFrameRateZero;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonCaptureMutedData;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonHighAecSuppression;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonHighMediaPlayerLevel;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonLowCaptureLevel;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonLowCaptureVolume;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonLowSpeakerSystemVolume;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonNoAbnormality;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonPermissionDenied;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonPlaybackFrameRateError;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonPlaybackFrameRateZero;
    public static final IAudioDiagnosisReasonEnumParam AudioDiagnosisReasonSpeakerSystemMuted;
    public final int value;

    public static EnumEntries<IAudioDiagnosisReasonEnumParam> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static IAudioDiagnosisReasonEnumParam[] values() {
        return (IAudioDiagnosisReasonEnumParam[]) $VALUES.clone();
    }

    static {
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonNoAbnormality", 0, 0);
        AudioDiagnosisReasonNoAbnormality = iAudioDiagnosisReasonEnumParam;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam2 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonCaptureMutedData", 1, -1000);
        AudioDiagnosisReasonCaptureMutedData = iAudioDiagnosisReasonEnumParam2;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam3 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonCaptureFrameRateZero", 2, -1001);
        AudioDiagnosisReasonCaptureFrameRateZero = iAudioDiagnosisReasonEnumParam3;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam4 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonPlaybackFrameRateZero", 3, -1002);
        AudioDiagnosisReasonPlaybackFrameRateZero = iAudioDiagnosisReasonEnumParam4;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam5 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonPermissionDenied", 4, -1005);
        AudioDiagnosisReasonPermissionDenied = iAudioDiagnosisReasonEnumParam5;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam6 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonAndroidDeviceOccupied", 5, -2005);
        AudioDiagnosisReasonAndroidDeviceOccupied = iAudioDiagnosisReasonEnumParam6;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam7 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonSpeakerSystemMuted", 6, -2006);
        AudioDiagnosisReasonSpeakerSystemMuted = iAudioDiagnosisReasonEnumParam7;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam8 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonLowSpeakerSystemVolume", 7, -2007);
        AudioDiagnosisReasonLowSpeakerSystemVolume = iAudioDiagnosisReasonEnumParam8;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam9 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonLowCaptureLevel", 8, -2008);
        AudioDiagnosisReasonLowCaptureLevel = iAudioDiagnosisReasonEnumParam9;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam10 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonHighAecSuppression", 9, -2009);
        AudioDiagnosisReasonHighAecSuppression = iAudioDiagnosisReasonEnumParam10;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam11 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonHighMediaPlayerLevel", 10, -2010);
        AudioDiagnosisReasonHighMediaPlayerLevel = iAudioDiagnosisReasonEnumParam11;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam12 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonCaptureDeviceNotStart", 11, -2011);
        AudioDiagnosisReasonCaptureDeviceNotStart = iAudioDiagnosisReasonEnumParam12;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam13 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonLowCaptureVolume", 12, -2013);
        AudioDiagnosisReasonLowCaptureVolume = iAudioDiagnosisReasonEnumParam13;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam14 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonCaptureFrameRateError", 13, -2015);
        AudioDiagnosisReasonCaptureFrameRateError = iAudioDiagnosisReasonEnumParam14;
        IAudioDiagnosisReasonEnumParam iAudioDiagnosisReasonEnumParam15 = new IAudioDiagnosisReasonEnumParam("AudioDiagnosisReasonPlaybackFrameRateError", 14, -2016);
        AudioDiagnosisReasonPlaybackFrameRateError = iAudioDiagnosisReasonEnumParam15;
        IAudioDiagnosisReasonEnumParam[] iAudioDiagnosisReasonEnumParamArr = {iAudioDiagnosisReasonEnumParam, iAudioDiagnosisReasonEnumParam2, iAudioDiagnosisReasonEnumParam3, iAudioDiagnosisReasonEnumParam4, iAudioDiagnosisReasonEnumParam5, iAudioDiagnosisReasonEnumParam6, iAudioDiagnosisReasonEnumParam7, iAudioDiagnosisReasonEnumParam8, iAudioDiagnosisReasonEnumParam9, iAudioDiagnosisReasonEnumParam10, iAudioDiagnosisReasonEnumParam11, iAudioDiagnosisReasonEnumParam12, iAudioDiagnosisReasonEnumParam13, iAudioDiagnosisReasonEnumParam14, iAudioDiagnosisReasonEnumParam15};
        $VALUES = iAudioDiagnosisReasonEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iAudioDiagnosisReasonEnumParamArr);
    }

    public static IAudioDiagnosisReasonEnumParam valueOf(String str) {
        return (IAudioDiagnosisReasonEnumParam) Enum.valueOf(IAudioDiagnosisReasonEnumParam.class, str);
    }

    public IAudioDiagnosisReasonEnumParam(String str, int i, int i2) {
        this.value = i2;
    }
}
