package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IAudioDiagnosisLevelEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IAudioDiagnosisLevelEnumParam[] $VALUES;
    public static final IAudioDiagnosisLevelEnumParam AudioDiagnosisLevelHigh;
    public static final IAudioDiagnosisLevelEnumParam AudioDiagnosisLevelLow;
    public static final IAudioDiagnosisLevelEnumParam AudioDiagnosisLevelNormal;
    public final int value;

    public static EnumEntries<IAudioDiagnosisLevelEnumParam> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static IAudioDiagnosisLevelEnumParam[] values() {
        return (IAudioDiagnosisLevelEnumParam[]) $VALUES.clone();
    }

    static {
        IAudioDiagnosisLevelEnumParam iAudioDiagnosisLevelEnumParam = new IAudioDiagnosisLevelEnumParam("AudioDiagnosisLevelNormal", 0, 0);
        AudioDiagnosisLevelNormal = iAudioDiagnosisLevelEnumParam;
        IAudioDiagnosisLevelEnumParam iAudioDiagnosisLevelEnumParam2 = new IAudioDiagnosisLevelEnumParam("AudioDiagnosisLevelLow", 1, -1);
        AudioDiagnosisLevelLow = iAudioDiagnosisLevelEnumParam2;
        IAudioDiagnosisLevelEnumParam iAudioDiagnosisLevelEnumParam3 = new IAudioDiagnosisLevelEnumParam("AudioDiagnosisLevelHigh", 2, -2);
        AudioDiagnosisLevelHigh = iAudioDiagnosisLevelEnumParam3;
        IAudioDiagnosisLevelEnumParam[] iAudioDiagnosisLevelEnumParamArr = {iAudioDiagnosisLevelEnumParam, iAudioDiagnosisLevelEnumParam2, iAudioDiagnosisLevelEnumParam3};
        $VALUES = iAudioDiagnosisLevelEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iAudioDiagnosisLevelEnumParamArr);
    }

    public static IAudioDiagnosisLevelEnumParam valueOf(String str) {
        return (IAudioDiagnosisLevelEnumParam) Enum.valueOf(IAudioDiagnosisLevelEnumParam.class, str);
    }

    public IAudioDiagnosisLevelEnumParam(String str, int i, int i2) {
        this.value = i2;
    }
}
