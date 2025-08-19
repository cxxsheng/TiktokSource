package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IAudioDiagnosisTypeEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IAudioDiagnosisTypeEnumParam[] $VALUES;
    public static final IAudioDiagnosisTypeEnumParam AudioDiagnosisTypeLoop;
    public static final IAudioDiagnosisTypeEnumParam AudioDiagnosisTypeOneShot;
    public final int value;

    public static EnumEntries<IAudioDiagnosisTypeEnumParam> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static IAudioDiagnosisTypeEnumParam[] values() {
        return (IAudioDiagnosisTypeEnumParam[]) $VALUES.clone();
    }

    static {
        IAudioDiagnosisTypeEnumParam iAudioDiagnosisTypeEnumParam = new IAudioDiagnosisTypeEnumParam("AudioDiagnosisTypeLoop", 0, 0);
        AudioDiagnosisTypeLoop = iAudioDiagnosisTypeEnumParam;
        IAudioDiagnosisTypeEnumParam iAudioDiagnosisTypeEnumParam2 = new IAudioDiagnosisTypeEnumParam("AudioDiagnosisTypeOneShot", 1, 1);
        AudioDiagnosisTypeOneShot = iAudioDiagnosisTypeEnumParam2;
        IAudioDiagnosisTypeEnumParam[] iAudioDiagnosisTypeEnumParamArr = {iAudioDiagnosisTypeEnumParam, iAudioDiagnosisTypeEnumParam2};
        $VALUES = iAudioDiagnosisTypeEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iAudioDiagnosisTypeEnumParamArr);
    }

    public static IAudioDiagnosisTypeEnumParam valueOf(String str) {
        return (IAudioDiagnosisTypeEnumParam) Enum.valueOf(IAudioDiagnosisTypeEnumParam.class, str);
    }

    public IAudioDiagnosisTypeEnumParam(String str, int i, int i2) {
        this.value = i2;
    }
}
